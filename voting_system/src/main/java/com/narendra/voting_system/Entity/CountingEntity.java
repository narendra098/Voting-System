package com.narendra.voting_system.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "actor_vote_count")
public class CountingEntity {

    @Id
    private Integer actorId;

    private Long voteCount;
}
