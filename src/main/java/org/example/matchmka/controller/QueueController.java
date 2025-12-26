package org.example.matchmka.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.matchmka.model.Player;
import org.example.matchmka.model.QueueEntry;
import org.example.matchmka.model.dto.EnqueueRequest;
import org.example.matchmka.queue.MatchmakingQueue;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/queue")
@AllArgsConstructor
@Slf4j
public class QueueController {

    private final MatchmakingQueue queue;

    @PostMapping("/join")
    public ResponseEntity<String> joinQueue(@RequestBody EnqueueRequest r) {

        QueueEntry qe = new QueueEntry(
                new Player(
                        r.getPlayerId(),
                        Instant.now()),
                r.getGameMode());

        try {
            queue.enqueue(qe);
        } catch (Exception e) {
            log.info("Enqueue failed for player with id {}", r.getPlayerId());
            return ResponseEntity.internalServerError()
                    .body("Something went wrong while trying to enqueue the player");
        }
        log.info("Player with id {} successfully enqueued", r.getPlayerId());
        return ResponseEntity.ok("Player successfully enqueued");
    }

}
