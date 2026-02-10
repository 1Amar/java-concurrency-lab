package com.fileforge.thread.lesson01;

/**
 * LESSON 1.1 — Your First Thread
 *
 * GOAL: Understand the two ways to create a thread in Java
 *       and observe that threads run CONCURRENTLY with main.
 *
 * KEY CONCEPT:
 *   - Every Java program has a "main" thread.
 *   - You can create additional threads that run alongside main.
 *   - Two ways: (1) extend Thread, (2) implement Runnable ← preferred
 *
 * WHAT TO OBSERVE when you run this:
 *   - The output from main and the other threads is INTERLEAVED
 *   - The ORDER is unpredictable — run it multiple times!
 *   - This is concurrency in action
 */
public class FirstThread {

    // ===== WAY 1: Extend Thread class =====
    // Simple but inflexible — Java has single inheritance,
    // so extending Thread means you can't extend anything else.
    static class FileProcessor extends Thread {

        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println("[" + Thread.currentThread().getName() + "] Processing file chunk " + i);
            }
        }
    }

    // ===== WAY 2: Implement Runnable =====
    // Preferred! Separates "what to do" from "how to run it"
    // You can also use a lambda since Runnable is a functional interface.
    static class FileValidator implements Runnable {

        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println("[" + Thread.currentThread().getName() + "] Validating file chunk " + i);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lesson 1.1: Your First Thread ===\n");
        System.out.println("[" + Thread.currentThread().getName() + "] Main thread starting\n");

        // --- Way 1: Extending Thread ---
        FileProcessor processor = new FileProcessor();

        // --- Way 2: Implementing Runnable ---
        Thread validator = new Thread(new FileValidator());

        // --- Way 3: Lambda (cleanest for simple tasks) ---
        Thread logger = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("[" + Thread.currentThread().getName() + "] Logging file event " + i);
            }
        });

        // Start all three threads — they run CONCURRENTLY
        processor.start();    // Don't call run()! start() creates a new OS thread.
        validator.start();
        logger.start();

        // Main thread continues doing its own work
        for (int i = 1; i <= 5; i++) {
            System.out.println("[" + Thread.currentThread().getName() + "] Main thread working " + i);
        }

        System.out.println("\n[" + Thread.currentThread().getName() + "] Main thread done.");
        // NOTE: The other threads may still be running when main finishes!
        // We'll fix this with join() in Lesson 1.3
    }
}
