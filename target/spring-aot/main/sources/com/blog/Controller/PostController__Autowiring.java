package com.blog.Controller;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.AutowiredFieldValueResolver;
import org.springframework.beans.factory.support.RegisteredBean;

/**
 * Autowiring for {@link PostController}.
 */
@Generated
public class PostController__Autowiring {
  /**
   * Apply the autowiring.
   */
  public static PostController apply(RegisteredBean registeredBean, PostController instance) {
    AutowiredFieldValueResolver.forRequiredField("postServiceImpl").resolveAndSet(registeredBean, instance);
    return instance;
  }
}
