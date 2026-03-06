package com.blog.reprository;

import com.blog.entity.Category;
import com.blog.entity.Post;
import com.blog.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.lang.String;
import java.util.List;
import org.springframework.aot.generate.Generated;
import org.springframework.data.jpa.repository.aot.AotRepositoryFragmentSupport;
import org.springframework.data.jpa.repository.query.QueryEnhancerSelector;
import org.springframework.data.repository.core.support.RepositoryFactoryBeanSupport;

/**
 * AOT generated JPA repository implementation for {@link PostReprository}.
 */
@Generated
public class PostReprositoryImpl__AotRepository extends AotRepositoryFragmentSupport {
  private final RepositoryFactoryBeanSupport.FragmentCreationContext context;

  private final EntityManager entityManager;

  public PostReprositoryImpl__AotRepository(EntityManager entityManager,
      RepositoryFactoryBeanSupport.FragmentCreationContext context) {
    super(QueryEnhancerSelector.DEFAULT_SELECTOR, context);
    this.entityManager = entityManager;
    this.context = context;
  }

  /**
   * AOT generated implementation of {@link PostReprository#findByCategory(com.blog.entity.Category)}.
   */
  public List<Post> findByCategory(Category category) {
    String queryString = "SELECT p FROM Post p WHERE p.category = :category";
    Query query = this.entityManager.createQuery(queryString);
    query.setParameter("category", category);

    return (List<Post>) query.getResultList();
  }

  /**
   * AOT generated implementation of {@link PostReprository#findByUser(com.blog.entity.User)}.
   */
  public List<Post> findByUser(User user) {
    String queryString = "SELECT p FROM Post p WHERE p.user = :user";
    Query query = this.entityManager.createQuery(queryString);
    query.setParameter("user", user);

    return (List<Post>) query.getResultList();
  }
}
