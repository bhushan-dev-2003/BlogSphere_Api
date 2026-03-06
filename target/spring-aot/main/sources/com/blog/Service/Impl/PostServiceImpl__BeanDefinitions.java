package com.blog.Service.Impl;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.InstanceSupplier;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link PostServiceImpl}.
 */
@Generated
public class PostServiceImpl__BeanDefinitions {
  /**
   * Get the bean definition for 'postServiceImpl'.
   */
  public static BeanDefinition getPostServiceImplBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(PostServiceImpl.class);
    InstanceSupplier<PostServiceImpl> instanceSupplier = InstanceSupplier.using(PostServiceImpl::new);
    instanceSupplier = instanceSupplier.andThen(PostServiceImpl__Autowiring::apply);
    beanDefinition.setInstanceSupplier(instanceSupplier);
    return beanDefinition;
  }
}
