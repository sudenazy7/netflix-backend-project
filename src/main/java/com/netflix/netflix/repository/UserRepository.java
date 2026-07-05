package com.netflix.netflix.repository;

import com.netflix.netflix.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /* 1. Users with subscription plan and end date */
    @Query(value = """
        SELECT u.name, u.email, s.plan_type, s.end_date
        FROM users u
        JOIN subscriptions s ON u.id = s.user_id
        ORDER BY s.end_date
        """, nativeQuery = true)
    List<Object[]> findUsersWithSubscriptions();


    /* 6. Average rating given by each user */
    @Query(value = """
        SELECT u.name, ROUND(AVG(r.rating), 2) AS avg_rating
        FROM users u
        JOIN ratings r ON u.id = r.user_id
        GROUP BY u.name
        """, nativeQuery = true)
    List<Object[]> findAverageRatingByUsers();


    /* 8. Users with active Premium subscription */
    @Query(value = """
        SELECT u.name, s.plan_type
        FROM users u
        JOIN subscriptions s ON u.id = s.user_id
        WHERE s.plan_type = 'Premium'
          AND s.end_date > CURRENT_DATE
        """, nativeQuery = true)
    List<Object[]> findActivePremiumUsers();


    /* 10. Users who watched more than one content */
    @Query(value = """
        SELECT u.name, COUNT(*) AS total_watched
        FROM users u
        JOIN watch_history w ON u.id = w.user_id
        GROUP BY u.name
        HAVING COUNT(*) > 1
        ORDER BY total_watched DESC
        """, nativeQuery = true)
    List<Object[]> findUsersWhoWatchedMoreThanOneContent();
}
