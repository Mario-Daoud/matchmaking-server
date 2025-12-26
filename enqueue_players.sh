#!/bin/bash

SERVER_URL="http://localhost:8080/queue/join"

NUM_PLAYERS=${1:-10}

for i in $(seq 1 $NUM_PLAYERS)
do
    PLAYER_ID="player_$i"

    curl -s -X POST "$SERVER_URL" \
        -H "Content-Type: application/json" \
        -d "{
              \"playerId\": \"$PLAYER_ID\",
              \"gameMode\": \"NORMAL_RAID\"
            }"

    echo "Queued $PLAYER_ID"
    # sleep 0.2
done

