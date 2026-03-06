package com.blog.Controller;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.InstanceSupplier;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link PostController}.
 */
@Generated
public class PostController__BeanDefinitions {
  /**
   * Get the bean definition for 'postController'.
   */
  public static BeanDefinition getPostControllerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(PostController.class);
    InstanceSupplier<PostController> instanceSupplier = InstanceSupplier.using(PostController::new);
    instanceSupplier = instanceSupplier.andThen(PostController__Autowiring::apply);
    beanDefinition.setInstanceSupplier(instanceSupplier);
    return beanDefinition;
  }
}
