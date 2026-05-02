package com.narendra.voting_system.Repository;


import com.narendra.voting_system.Entity.CountingEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CountingRepository extends JpaRepository<CountingEntity, Integer> {

    @Modifying
    @Transactional
    @Query(value = "UPDATE actor_vote_count SET vote_count = vote_count + 1 WHERE actor_id = :actorId", nativeQuery = true)
    void increaseCount(@Param("actorId") Integer actorId);


    @Modifying
    @Transactional
    @Query(value = "INSERT INTO actor_vote_count (actor_id, vote_count) VALUES (1,0),(2,0),(3,0),(4,0)", nativeQuery = true)
    void insertDefaultValues();


}
