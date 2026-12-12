import { ValidationError } from 'class-validator';
import { ErrorDetail } from '../errors/error-codes';
import { AppException } from '../exceptions/app.exception';

/**
 * `exceptionFactory` for the global ValidationPipe: 422 COMMON_VALIDATION with
 * one `{ field, code }` per failed constraint (LLD §2.1, §9). Nested fields use
 * dotted paths. Submitted values are never echoed back.
 */
export function validationExceptionFactory(
  errors: ValidationError[],
): AppException {
  return new AppException('COMMON_VALIDATION', flatten(errors));
}

function flatten(errors: ValidationError[], parent = ''): ErrorDetail[] {
  return errors.flatMap((e) => {
    const field = parent ? `${parent}.${e.property}` : e.property;
    const own = Object.keys(e.constraints ?? {}).map((code) => ({
      field,
      code,
    }));
    return [...own, ...flatten(e.children ?? [], field)];
  });
}
