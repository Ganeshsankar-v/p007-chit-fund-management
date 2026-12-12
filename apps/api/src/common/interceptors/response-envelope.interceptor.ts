import {
  CallHandler,
  ExecutionContext,
  Injectable,
  NestInterceptor,
} from '@nestjs/common';
import { Request } from 'express';
import { Observable, map } from 'rxjs';

/** The success envelope body (LLD §2.1). */
export interface SuccessEnvelope<T> {
  data: T;
  meta: { requestId: string };
}

/** Wraps every success payload as `{ data, meta: { requestId } }` (LLD §2.1). */
@Injectable()
export class ResponseEnvelopeInterceptor<T>
  implements NestInterceptor<T, SuccessEnvelope<T>>
{
  intercept(
    context: ExecutionContext,
    next: CallHandler<T>,
  ): Observable<SuccessEnvelope<T>> {
    const req = context
      .switchToHttp()
      .getRequest<Request & { requestId?: string }>();
    return next
      .handle()
      .pipe(map((data) => ({ data, meta: { requestId: req.requestId ?? '' } })));
  }
}
