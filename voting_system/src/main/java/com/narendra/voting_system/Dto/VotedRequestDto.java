package com.narendra.voting_system.Dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class VotedRequestDto {
    Integer userId;
    Integer votedActorId;
}
