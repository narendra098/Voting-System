package com.narendra.voting_system.Repository;

import com.narendra.voting_system.Entity.VotedData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VotedDataRepository extends JpaRepository<VotedData, Integer> {
}
