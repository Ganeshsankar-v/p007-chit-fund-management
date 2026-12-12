import { HttpException } from '@nestjs/common';
import { ERROR_CODES, ErrorCode, ErrorDetail } from '../errors/error-codes';

/**
 * The app-wide exception. Services throw it with a catalogue code; the global
 * exception filter turns it into the LLD §2.1 error envelope.
 */
export class AppException extends HttpException {
  constructor(
    readonly code: ErrorCode,
    readonly details?: ErrorDetail[],
  ) {
    super(ERROR_CODES[code].message, ERROR_CODES[code].status);
  }
}
