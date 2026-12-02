# Cloud Observability & Incident Management Platform

## Objective

Build a distributed observability platform that monitors
microservices, collects application telemetry, detects
incidents and uses AI to assist in incident investigation.

## Services

### Order Service
Responsible for order creation and order lifecycle.

### Payment Service
Responsible for payment processing and payment status.

### Incident Service
Responsible for incident creation, tracking and management.

## Infrastructure

- PostgreSQL: Incident persistence
- Kafka: Asynchronous incident events
- Prometheus: Metrics collection
- Grafana: Metrics visualisation
- OpenTelemetry: Distributed tracing
- Jaeger: Trace visualisation

## Technology Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Apache Kafka
- PostgreSQL
- React and TypeScript
- Docker
- Prometheus and Grafana
- OpenTelemetry
- LLM API

## Architectural Principles

- Separation of responsibilities
- Independent service deployment
- Event-driven communication
- Centralised observability
- Fault tolerance
- Secure handling of application data