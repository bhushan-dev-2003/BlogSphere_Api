package com.blog.Service.Impl;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.AutowiredFieldValueResolver;
import org.springframework.beans.factory.support.RegisteredBean;

/**
 * Autowiring for {@link Service}.
 */
@Generated
public class Service__Autowiring {
  /**
   * Apply the autowiring.
   */
  public static Service apply(RegisteredBean registeredBean, Service instance) {
    AutowiredFieldValueResolver.forRequiredField("UserReprository").resolveAndSet(registeredBean, instance);
    AutowiredFieldValueResolver.forRequiredField("modelmapper").resolveAndSet(registeredBean, instance);
    return instance;
  }
}
