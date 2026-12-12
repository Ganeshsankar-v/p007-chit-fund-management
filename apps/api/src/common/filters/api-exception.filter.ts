import {
  ArgumentsHost,
  Catch,
  ExceptionFilter,
  HttpException,
  Logger,
} from '@nestjs/common';
import { Request, Response } from 'express';
import { ERROR_CODES, ErrorCode, ErrorEnvelope } from '../errors/error-codes';
import { AppException } from '../exceptions/app.exception';

/** Framework HttpException statuses mapped to catalogue codes (LLD §9). */
const STATUS_TO_CODE: Record<number, ErrorCode> = {
  401: 'AUTH_UNAUTHENTICATED',
  403: 'AUTH_PERMISSION_DENIED',
  404: 'COMMON_NOT_FOUND',
  422: 'COMMON_VALIDATION',
  429: 'COMMON_RATE_LIMITED',
};

/**
 * The only error handler. Writes the LLD §2.1 error envelope
 * `{ error: { code, message, details?, requestId } }`. Unknown errors become
 * 500 COMMON_INTERNAL and are logged with the request id; stack traces, SQL and
 * driver messages never reach the response.
 */
@Catch()
export class ApiExceptionFilter implements ExceptionFilter {
  private readonly logger = new Logger(ApiExceptionFilter.name);

  catch(exception: unknown, host: ArgumentsHost): void {
    const ctx = host.switchToHttp();
    const req = ctx.getRequest<Request & { requestId?: string }>();
    const res = ctx.getResponse<Response>();
    const requestId = req.requestId ?? '';

    const { code, details } = this.resolve(exception);
    if (code === 'COMMON_INTERNAL') {
      const err = exception instanceof Error ? exception : undefined;
      this.logger.error(
        `requestId=${requestId} ${err?.name ?? 'UnknownError'}: ${err?.message ?? ''}`,
        err?.stack,
      );
    }

    const { status, message } = ERROR_CODES[code];
    const body: ErrorEnvelope = {
      error: { code, message, ...(details ? { details } : {}), requestId },
    };
    res.status(status).json(body);
  }

  private resolve(exception: unknown): Pick<AppException, 'code' | 'details'> {
    if (exception instanceof AppException) {
      return { code: exception.code, details: exception.details };
    }
    if (exception instanceof HttpException) {
      const status = exception.getStatus();
      const mapped = STATUS_TO_CODE[status];
      if (mapped) {
        return { code: mapped };
      }
      // Assumption (Q-004 item 5): other client errors, e.g. malformed JSON
      // (400) or an oversized body (413), have no §9 code; treat as invalid input.
      if (status >= 400 && status < 500) {
        return { code: 'COMMON_VALIDATION' };
      }
    }
    return { code: 'COMMON_INTERNAL' };
  }
}
