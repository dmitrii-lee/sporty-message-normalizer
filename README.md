# Message Normalizer

A Spring Boot microservice that normalizes sports betting feed messages from multiple providers into a unified internal format.

## Prerequisites

- Java 21+

## Build & Run

```bash
./gradlew bootRun
```

The application starts on port **8080**.

## Run Tests

```bash
./gradlew test
```

## API Endpoints

### Provider Alpha

**POST** `/provider-alpha/feed`

Odds change:
```bash
curl -X POST http://localhost:8080/provider-alpha/feed \
  -H "Content-Type: application/json" \
  -d '{
    "msg_type": "odds_update",
    "event_id": "ev123",
    "values": {"1": 2.0, "X": 3.1, "2": 3.8}
  }'
```

Bet settlement:
```bash
curl -X POST http://localhost:8080/provider-alpha/feed \
  -H "Content-Type: application/json" \
  -d '{
    "msg_type": "settlement",
    "event_id": "ev123",
    "outcome": "1"
  }'
```

### Provider Beta

**POST** `/provider-beta/feed`

Odds change:
```bash
curl -X POST http://localhost:8080/provider-beta/feed \
  -H "Content-Type: application/json" \
  -d '{
    "type": "ODDS",
    "event_id": "ev456",
    "odds": {"home": 1.95, "draw": 3.2, "away": 4.0}
  }'
```

Bet settlement:
```bash
curl -X POST http://localhost:8080/provider-beta/feed \
  -H "Content-Type: application/json" \
  -d '{
    "type": "SETTLEMENT",
    "event_id": "ev456",
    "result": "away"
  }'
```

## Architecture

```
Provider Alpha  --POST-->  AlphaController  -->  AlphaNormalizer  --\
                                                                     -->  MessageProcessingService  -->  MessageQueue (logged)
Provider Beta   --POST-->  BetaController   -->  BetaNormalizer   --/
```

Both providers' messages are normalized into a unified format with two message types:

- **NormalizedOddsChange** — event ID + odds map (`HOME`, `DRAW`, `AWAY` → `BigDecimal`)
- **NormalizedBetSettlement** — event ID + outcome (`HOME`, `DRAW`, or `AWAY`)

The message queue is mocked via logging. Normalized messages are logged to the console when received.
