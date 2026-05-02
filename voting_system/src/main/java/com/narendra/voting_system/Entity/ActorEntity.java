package com.narendra.voting_system.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


public class ActorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int actorId;

    String actorName;
}
