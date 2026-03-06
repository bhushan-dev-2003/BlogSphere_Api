package com.blog;

import org.modelmapper.ModelMapper;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.context.annotation.ConfigurationClassUtils;

/**
 * Bean definitions for {@link BlogSphereApisApplication}.
 */
@Generated
public class BlogSphereApisApplication__BeanDefinitions {
  /**
   * Get the bean definition for 'blogSphereApisApplication'.
   */
  public static BeanDefinition getBlogSphereApisApplicationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(BlogSphereApisApplication.class);
    beanDefinition.setTargetType(BlogSphereApisApplication.class);
    ConfigurationClassUtils.initializeConfigurationClass(BlogSphereApisApplication.class);
    beanDefinition.setInstanceSupplier(BlogSphereApisApplication$$SpringCGLIB$$0::new);
    return beanDefinition;
  }

  /**
   * Get the bean instance supplier for 'modelMapper'.
   */
  private static BeanInstanceSupplier<ModelMapper> getModelMapperInstanceSupplier() {
    return BeanInstanceSupplier.<ModelMapper>forFactoryMethod(BlogSphereApisApplication$$SpringCGLIB$$0.class, "modelMapper")
            .withGenerator((registeredBean) -> registeredBean.getBeanFactory().getBean("blogSphereApisApplication", BlogSphereApisApplication.class).modelMapper());
  }

  /**
   * Get the bean definition for 'modelMapper'.
   */
  public static BeanDefinition getModelMapperBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(ModelMapper.class);
    beanDefinition.setFactoryBeanName("blogSphereApisApplication");
    beanDefinition.setInstanceSupplier(getModelMapperInstanceSupplier());
    return beanDefinition;
  }
}
