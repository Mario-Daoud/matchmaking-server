package org.example.matchmka.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.example.matchmka.model.enums.GameMode;

@Getter
@Setter
@Data
@AllArgsConstructor
public class QueueEntry {
    private Player player;
    private GameMode gameMode;
}
