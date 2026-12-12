import { ConsoleLogger, LogLevel } from '@nestjs/common';

/** LOG_LEVEL values (LLD §11.1), most to least severe. */
export const LOG_LEVELS = ['error', 'warn', 'info', 'debug'] as const;
export type LogLevelName = (typeof LOG_LEVELS)[number];

/** Nest calls the `info` level `log`; `fatal` is always on. */
const NEST_LEVEL: Record<LogLevelName, LogLevel> = {
  error: 'error',
  warn: 'warn',
  info: 'log',
  debug: 'debug',
};

/**
 * Structured JSON logger, enabling every level up to and
 * including `level`. Callers pass data through `redact()` before logging.
 */
export function createAppLogger(level: LogLevelName): ConsoleLogger {
  const enabled = LOG_LEVELS.slice(0, LOG_LEVELS.indexOf(level) + 1);
  return new ConsoleLogger({
    json: true,
    logLevels: ['fatal', ...enabled.map((l) => NEST_LEVEL[l])],
  });
}
