# Java Multi-Threading Learning Marathon

## Project: FileForge — File Processing Pipeline
**Stack:** Java 21, Maven, Spring Boot, PostgreSQL, Docker, Grafana
**Approach:** One stage = one standalone project. Learn, build, observe, move on.

---

## Stage Overview

| # | Stage | Type | Key Concepts |
|---|-------|------|-------------|
| 1 | Thread Fundamentals | Plain Java + Maven | `Thread`, `Runnable`, lifecycle, `join()`, `sleep()` |
| 2 | Shared State & Synchronization | Plain Java + Maven | Race conditions, `synchronized`, `volatile`, `AtomicInteger`, deadlocks |
| 3 | Thread Pools, ExecutorService & Thread Dump Analysis | Plain Java + Maven | `ExecutorService`, `Callable`, `Future`, pool sizing, **jstack**, **thread dumps** |
| 4 | CompletableFuture & Async Pipelines | Plain Java + Maven | `thenApply`, `thenCompose`, `allOf`, error handling |
| 5 | Producer-Consumer & BlockingQueue | Plain Java + Maven | `BlockingQueue`, backpressure, poison pills |
| 6 | Spring Boot @Async & TaskExecutor | Spring Boot | `@Async`, `ThreadPoolTaskExecutor`, `@Scheduled`, REST API |
| 7 | Virtual Threads (Java 21) | Spring Boot | Project Loom, virtual vs platform threads, structured concurrency |
| 8 | Database Concurrency | Spring Boot + PostgreSQL | Optimistic/pessimistic locking, connection pools, `@Version` |
| 9 | Monitoring & Observability | Spring Boot + Grafana + Prometheus | Micrometer, Actuator, Grafana dashboards, thread pool metrics |
| 10 | Production Patterns — Full Pipeline | Spring Boot (all) | Graceful shutdown, retry, rate limiting, circuit breakers |

---

## Key Principles

1. **One concept at a time** — no rushing, no code dumps
2. **See it break first** — understand the problem before the solution
3. **Observe threads visually** — logs, metrics, thread dumps, dashboards
4. **Build toward production** — every stage adds a real-world skill
5. **Separate projects** — each stage is self-contained and runnable

---

## Project Structure

```
C:\Java-workspace\Thread\
├── LEARNING-PLAN.md          ← This file
├── PROGRESS.md               ← Track completion
├── stage-01-thread-fundamentals\
├── stage-02-synchronization\
├── stage-03-thread-pools\
├── stage-04-completable-future\
├── stage-05-producer-consumer\
├── stage-06-spring-async\
├── stage-07-virtual-threads\
├── stage-08-db-concurrency\
├── stage-09-observability\
└── stage-10-production-pipeline\
```

## Technology Progression

- **Stages 1–5:** Plain Java + Maven (focus on core JDK threading, no framework noise)
- **Stages 6–10:** Spring Boot + Maven (apply threading in real-world framework context)
- **Stage 8+:** PostgreSQL (concurrent database access)
- **Stage 9:** Grafana + Prometheus (production monitoring)
- **Stage 10:** Everything combined into a production-grade system
