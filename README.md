# Kafka Idempotent Payment Processor
Java 17 • Spring Boot 3 • Kafka • PostgreSQL • JPA • Actuator

Production-style payment service showing exactly-once business effect on at-least-once Kafka delivery.

## Design
- `paymentId` is the idempotency key and database primary key
- Duplicate Kafka deliveries are detected and ignored safely
- Transactional processing with JPA/PostgreSQL
- REST endpoint for local testing, Kafka consumer for events
- Actuator health/metrics, structured logging
- Unit test proves duplicate handling

## Architecture
Producer -> Kafka topic `payments` -> PaymentKafkaConsumer -> PaymentService -> PostgreSQL
Duplicate event -> existsById check -> DUPLICATE_IGNORED (no double charge)

## Run
```bash
docker compose up -d
mvn spring-boot:run
curl -X POST localhost:8080/api/payments -H 'Content-Type: application/json' -d '{"paymentId":"p1","accountId":"a1","amount":10.00,"currency":"USD","occurredAt":"2026-12-21T00:00:00Z"}'
```
Second same request returns DUPLICATE_IGNORED.

Author: Deepak Ranabhatt, Senior/Staff Backend Engineer, Tampa FL Remote.
