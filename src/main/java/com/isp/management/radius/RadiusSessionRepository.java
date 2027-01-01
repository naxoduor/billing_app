package com.isp.management.radius;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface RadiusSessionRepository
        extends JpaRepository<RadiusSession, Long> {

    List<RadiusSession> findByStopTimeIsNull();

    List<RadiusSession> findByUsernameOrderByStartTimeDesc(
            String username
    );

    Optional<RadiusSession> findFirstByUsernameAndStopTimeIsNullOrderByStartTimeDesc(
            String username
    );

    @Query(value = """
        SELECT COALESCE(SUM(acctinputoctets), 0)
             + COALESCE(SUM(acctoutputoctets), 0)
        FROM radacct
        WHERE username = :username
        """, nativeQuery = true)
    Long getTotalUsage(@Param("username") String username);
}