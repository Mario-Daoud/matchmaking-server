package org.example.matchmka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@Slf4j
@EnableScheduling
@EnableAsync
public class MatchmkaApplication {

    public static void main(String[] args) {
        log.info("Starting matching server");
        SpringApplication.run(MatchmkaApplication.class, args);
        log.info("Matchmaking server started");
    }

}
