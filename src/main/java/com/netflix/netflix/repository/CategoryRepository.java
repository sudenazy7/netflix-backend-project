package com.netflix.netflix.repository;

import com.netflix.netflix.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    /* 2. Content count by category */
    @Query(value = """
        SELECT c.category_name, COUNT(ct.id) AS total_contents
        FROM categories c
        LEFT JOIN contents ct ON c.id = ct.category_id
        GROUP BY c.category_name
        """, nativeQuery = true)
    List<Object[]> countContentsByCategory();
}
