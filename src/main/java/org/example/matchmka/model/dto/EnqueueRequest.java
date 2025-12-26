package org.example.matchmka.model.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.matchmka.model.enums.GameMode;

@Getter
@Setter
public class EnqueueRequest {
    private String playerId;
    private GameMode gameMode;
}
