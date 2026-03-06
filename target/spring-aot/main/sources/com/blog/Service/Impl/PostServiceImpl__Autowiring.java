package com.blog.Service.Impl;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.AutowiredFieldValueResolver;
import org.springframework.beans.factory.support.RegisteredBean;

/**
 * Autowiring for {@link PostServiceImpl}.
 */
@Generated
public class PostServiceImpl__Autowiring {
  /**
   * Apply the autowiring.
   */
  public static PostServiceImpl apply(RegisteredBean registeredBean, PostServiceImpl instance) {
    AutowiredFieldValueResolver.forRequiredField("postReprository").resolveAndSet(registeredBean, instance);
    AutowiredFieldValueResolver.forRequiredField("modelMapper").resolveAndSet(registeredBean, instance);
    AutowiredFieldValueResolver.forRequiredField("userReprository").resolveAndSet(registeredBean, instance);
    AutowiredFieldValueResolver.forRequiredField("categoryReprository").resolveAndSet(registeredBean, instance);
    return instance;
  }
}
