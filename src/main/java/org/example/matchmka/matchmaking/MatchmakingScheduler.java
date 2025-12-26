package org.example.matchmka.matchmaking;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class MatchmakingScheduler {

    private final MatchmakingWorker worker;

    @Scheduled(fixedRate = 2000)
    public void scheduleMatchmaking() {
        log.info("Starting matchmaking");
        worker.matchPlayers();
    }

}
