# Stage 1: Thread Fundamentals

## Goal
Understand what a Java thread is, how to create one, observe its lifecycle,
and control basic thread behavior. By the end, you'll read multiple files
in parallel using raw threads.

## Why This Matters
Every Java program runs on at least one thread (the `main` thread).
Understanding threads is the foundation for ALL concurrency in Java —
Spring's @Async, virtual threads, ExecutorService — everything builds on this.

## What You'll Learn

| Lesson | Concept | File |
|--------|---------|------|
| 1.1 | Your First Thread | `lesson01/FirstThread.java` |
| 1.2 | Thread Lifecycle & States | `lesson02/ThreadLifecycle.java` |
| 1.3 | join() — Waiting for Threads | `lesson03/JoinDemo.java` |
| 1.4 | sleep() & interrupt() | `lesson04/SleepInterruptDemo.java` |
| 1.5 | Naming & Priority | `lesson05/NamingPriorityDemo.java` |
| 1.6 | Daemon vs User Threads | `lesson06/DaemonThreadDemo.java` |
| 1.7 | Mini Project: Parallel File Reader | `lesson07/ParallelFileReader.java` |

## How to Run

Each lesson has its own `main()` method. Run individually:

```bash
# Compile
#cd stage-01-thread-fundamentals
mvn compile

# Run a specific lesson
mvn exec:java -Dexec.mainClass="com.fileforge.thread.lesson01.FirstThread"
```

## Key Mental Model

```
main thread
    │
    ├──► creates Thread-1  ──► runs task ──► finishes
    ├──► creates Thread-2  ──► runs task ──► finishes
    │
    ▼
main continues (or waits with join())
```

The operating system decides WHEN each thread runs. You control WHAT they do.
