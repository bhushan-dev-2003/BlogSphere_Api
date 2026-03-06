package com.blog.Service.Impl;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.AutowiredFieldValueResolver;
import org.springframework.beans.factory.support.RegisteredBean;

/**
 * Autowiring for {@link CategoryImpl}.
 */
@Generated
public class CategoryImpl__Autowiring {
  /**
   * Apply the autowiring.
   */
  public static CategoryImpl apply(RegisteredBean registeredBean, CategoryImpl instance) {
    AutowiredFieldValueResolver.forRequiredField("categoryReprository").resolveAndSet(registeredBean, instance);
    AutowiredFieldValueResolver.forRequiredField("modelMapper").resolveAndSet(registeredBean, instance);
    return instance;
  }
}
