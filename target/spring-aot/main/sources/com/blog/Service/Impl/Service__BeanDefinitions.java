package com.blog.Service.Impl;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.InstanceSupplier;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link Service}.
 */
@Generated
public class Service__BeanDefinitions {
  /**
   * Get the bean definition for 'service'.
   */
  public static BeanDefinition getServiceBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(Service.class);
    InstanceSupplier<Service> instanceSupplier = InstanceSupplier.using(Service::new);
    instanceSupplier = instanceSupplier.andThen(Service__Autowiring::apply);
    beanDefinition.setInstanceSupplier(instanceSupplier);
    return beanDefinition;
  }
}
