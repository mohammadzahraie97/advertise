package com.pazhohande.advertise.repository;

import com.pazhohande.advertise.model.entity.ClickEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClickRepository extends JpaRepository<ClickEntity, String> {

    @Query("SELECT c FROM ClickEntity c JOIN FETCH c.impression")
    List<ClickEntity> findAllWithImpression();
}
