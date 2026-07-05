package com.netflix.netflix.repository;

import com.netflix.netflix.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContentRepository extends JpaRepository<Content, Long> {

    /* 3. Top 5 most watched contents */
    @Query(value = """
        SELECT ct.title, COUNT(*) AS watch_count
        FROM contents ct
        JOIN watch_history w ON ct.id = w.content_id
        GROUP BY ct.title
        ORDER BY watch_count DESC
        LIMIT 5
        """, nativeQuery = true)
    List<Object[]> findTop5MostWatchedContents();


    /* 4. Watch history with user and content info */
    @Query(value = """
        SELECT u.name, ct.title, ct.content_type, w.watch_date
        FROM watch_history w
        JOIN users u ON w.user_id = u.id
        JOIN contents ct ON w.content_id = ct.id
        ORDER BY w.watch_date DESC
        """, nativeQuery = true)
    List<Object[]> findWatchHistoryDetails();


    /* 5. Contents with average rating > 4 */
    @Query(value = """
        SELECT ct.title, ROUND(AVG(r.rating), 2) AS avg_rating
        FROM ratings r
        JOIN contents ct ON r.content_id = ct.id
        GROUP BY ct.title
        HAVING AVG(r.rating) > 4
        """, nativeQuery = true)
    List<Object[]> findHighlyRatedContents();


    /* 7. Count movies and series */
    @Query(value = """
        SELECT content_type, COUNT(*) AS total
        FROM contents
        GROUP BY content_type
        """, nativeQuery = true)
    List<Object[]> countContentsByType();


    /* 9. Contents never watched */
    @Query(value = """
        SELECT ct.title
        FROM contents ct
        LEFT JOIN watch_history w ON ct.id = w.content_id
        WHERE w.content_id IS NULL
        """, nativeQuery = true)
    List<String> findNeverWatchedContents();
}
