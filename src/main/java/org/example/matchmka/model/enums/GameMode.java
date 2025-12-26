package org.example.matchmka.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum GameMode {
    NORMAL_RAID(30);

    private final int playerCount;
}
