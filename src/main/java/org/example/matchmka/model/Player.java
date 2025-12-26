package org.example.matchmka.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Data
@Getter
@Setter
@AllArgsConstructor
public class Player {
    private String id;
    private Instant joinedAt;
}
