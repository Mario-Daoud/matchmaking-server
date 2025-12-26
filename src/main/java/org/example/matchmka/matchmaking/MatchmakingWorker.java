package org.example.matchmka.matchmaking;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.matchmka.model.Player;
import org.example.matchmka.model.QueueEntry;
import org.example.matchmka.model.enums.GameMode;
import org.example.matchmka.queue.MatchmakingQueue;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@AllArgsConstructor
@Slf4j
public class MatchmakingWorker {

    private final MatchmakingQueue queue;

    @Async("matchmakingExecutor")
    protected void matchPlayers() {
        Map<GameMode, List<Player>> playersByMode = new HashMap<>();

        long drained = queue.size();
        log.info("Amount of players in queue: {}", drained);

        for (int i = 0; i < drained; i++) {
            QueueEntry entry = queue.poll();
            if (entry == null) {
                break;
            }

            playersByMode
                    .computeIfAbsent(entry.getGameMode(), k -> new ArrayList<>())
                    .add(entry.getPlayer());
        }

        for (Map.Entry<GameMode, List<Player>> entry : playersByMode.entrySet()) {
            GameMode mode = entry.getKey();
            log.info("Matchmaking players in queue for game mode: {}", mode);
            List<Player> players = entry.getValue();

            int required = mode.getPlayerCount();

            while (players.size() >= required) {
                List<Player> matchPlayers = players.subList(0, required);
                createMatch(mode, new ArrayList<>(matchPlayers));
                matchPlayers.clear();
            }

            for (Player leftover : players) {
                queue.enqueue(new QueueEntry(leftover, mode));
            }
        }
    }

    private void createMatch(GameMode mode, List<Player> players) {
        log.info("Creating new {} match for {} players\n{}", mode, players.size(), players);
    }
}
