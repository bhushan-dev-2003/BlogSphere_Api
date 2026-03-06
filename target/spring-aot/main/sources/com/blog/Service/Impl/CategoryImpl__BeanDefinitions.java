package com.blog.Service.Impl;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.InstanceSupplier;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link CategoryImpl}.
 */
@Generated
public class CategoryImpl__BeanDefinitions {
  /**
   * Get the bean definition for 'categoryImpl'.
   */
  public static BeanDefinition getCategoryImplBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(CategoryImpl.class);
    InstanceSupplier<CategoryImpl> instanceSupplier = InstanceSupplier.using(CategoryImpl::new);
    instanceSupplier = instanceSupplier.andThen(CategoryImpl__Autowiring::apply);
    beanDefinition.setInstanceSupplier(instanceSupplier);
    return beanDefinition;
  }
}
