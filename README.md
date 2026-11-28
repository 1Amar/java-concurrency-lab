# Java Concurrency Lab

Learning Java concurrency one stage at a time while building **FileForge**, a file-processing pipeline. Each stage is a standalone Maven project. The rule is to see each problem break before learning the fix.

**Stack:** Java 21 · Maven · Spring Boot · PostgreSQL · Prometheus + Grafana

| # | Stage | Key concepts |
|---|---|---|
| 1 | Thread fundamentals | `Thread`, `Runnable`, lifecycle, `join()`, interrupts |
| 2 | Shared state | Race conditions, `synchronized`, `volatile`, atomics, deadlocks |
| 3 | Thread pools | `ExecutorService`, `Future`, pool sizing, thread dumps with `jstack` |
| 4 | Async pipelines | `CompletableFuture` composition and error handling |
| 5 | Producer–consumer | `BlockingQueue`, backpressure, poison pills |
| 6 | Spring async | `@Async`, `ThreadPoolTaskExecutor`, `@Scheduled` |
| 7 | Virtual threads | Project Loom, structured concurrency |
| 8 | Database concurrency | Optimistic and pessimistic locking, connection pools |
| 9 | Observability | Micrometer, thread-pool metrics in Grafana |
| 10 | Production patterns | Graceful shutdown, retry, rate limiting, circuit breakers |

Progress is tracked in [PROGRESS.md](./PROGRESS.md), and the full plan is in [LEARNING-PLAN.md](./LEARNING-PLAN.md).
