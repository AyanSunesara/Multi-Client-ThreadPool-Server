# Multi-Client Thread Pool Server in Java

## Overview
This project implements a multi-client TCP server in Java that uses a fixed-size thread pool to handle multiple clients concurrently. Instead of creating a new thread for each client (which is resource-intensive), the server delegates tasks to a reusable pool of worker threads managed by Java’s `ExecutorService`.

## Features
- **Multi-client support:** Handles multiple clients simultaneously using a thread pool.  
- **Thread pool management:** Reuses a fixed number of threads to efficiently process client requests.  
- **Scalable:** Tasks exceeding the pool size are queued, ensuring the server remains stable under load.  
- **Safe resource handling:** Uses `try-with-resources` to automatically close client sockets and streams.  
- **Timeouts:** Server socket has a configurable timeout to prevent indefinite blocking on `accept()`.  

## How It Works

### 1. Server Initialization
- The server listens on a configurable port (default: 8010).  
- A fixed-size thread pool is created using `Executors.newFixedThreadPool(poolSize)`.

### 2. Accepting Connections
- The main thread blocks on `serverSocket.accept()` until a client connects.  
- When a client connects, a `Socket` object representing that client is created.

### 3. Handling Clients
- Each client connection is submitted to the thread pool as a task:
  `threadPool.execute(() -> handleClient(clientSocket))`
