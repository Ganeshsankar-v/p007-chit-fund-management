import { Injectable, OnApplicationBootstrap } from '@nestjs/common';
import { METHOD_METADATA } from '@nestjs/common/constants';
import { DiscoveryService, MetadataScanner, Reflector } from '@nestjs/core';
import { POLICY_PUBLIC_KEY, POLICY_ROLES_KEY } from './policy.decorators';

/**
 * LLD §2.2 deny-by-default startup check: every route handler must carry
 * @Public() or @Roles(), on the handler or its controller. Otherwise boot
 * fails and the error names each uncovered handler.
 */
@Injectable()
export class PolicyCoverageCheck implements OnApplicationBootstrap {
  constructor(
    private readonly discovery: DiscoveryService,
    private readonly scanner: MetadataScanner,
    private readonly reflector: Reflector,
  ) {}

  onApplicationBootstrap(): void {
    const uncovered = this.findUncovered();
    if (uncovered.length > 0) {
      throw new Error(
        `Route handlers without @Public() or @Roles(): ${uncovered.join(', ')}`,
      );
    }
  }

  findUncovered(): string[] {
    const uncovered: string[] = [];
    for (const wrapper of this.discovery.getControllers()) {
      const instance = wrapper.instance as object | undefined;
      if (!instance) continue;
      const proto = Object.getPrototypeOf(instance) as Record<string, unknown>;
      for (const name of this.scanner.getAllMethodNames(proto)) {
        const handler = proto[name] as () => unknown;
        if (Reflect.getMetadata(METHOD_METADATA, handler) === undefined) {
          continue;
        }
        const targets = [handler, wrapper.metatype as () => unknown];
        const isPublic = this.reflector.getAllAndOverride<boolean>(
          POLICY_PUBLIC_KEY,
          targets,
        );
        const roles = this.reflector.getAllAndOverride<unknown[]>(
          POLICY_ROLES_KEY,
          targets,
        );
        if (!isPublic && !roles?.length) {
          uncovered.push(`${wrapper.name}.${name}`);
        }
      }
    }
    return uncovered;
  }
}
