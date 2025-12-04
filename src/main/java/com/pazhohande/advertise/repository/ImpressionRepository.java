package com.pazhohande.advertise.repository;

import com.pazhohande.advertise.model.entity.ImpressionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImpressionRepository extends JpaRepository<ImpressionEntity, String> {

    @Query("""
            SELECT e FROM ImpressionEntity e LEFT JOIN FETCH e.clicks
                            WHERE (:appId IS NULL OR e.appId = :appId)
                  AND (:countryCode IS NULL OR e.countryCode = :countryCode)
            """)
    List<ImpressionEntity> findAllFetchingClicks(@Param("appId") Integer appId, @Param("countryCode") String countryCode);
}
