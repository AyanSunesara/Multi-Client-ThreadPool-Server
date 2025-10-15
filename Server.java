package Servers.ThreadPool;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/*
 * Listens for clients on a given port.
 * Uses a fixed-size thread pool (10 threads in this case).
 * When a new client connects, instead of creating a new Thread every time (expensive), it gives that job to one of the pre-created threads in the pool.
 * Efficient, scalable, and prevents your system from spawning 1000 threads and dying
 */

public class Server {
    //ExecutorService = Java’s built-in framework for managing threads.
    private final ExecutorService threadPool;
    
    private Server(int poolSize){
        //Executors.newFixedThreadPool(poolSize) creates a pool with a fixed number of worker threads
        this.threadPool = Executors.newFixedThreadPool(poolSize);
    }

    /*
     * Takes a single client connection
     * and sents message to client
     */
    private void handleClient(Socket clientSocket){
        try (PrintWriter toSocket = new PrintWriter(clientSocket.getOutputStream(), true)){
            toSocket.println("Hello from Server " + clientSocket.getInetAddress());
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        int port = 8010;
        int poolSize = 10; //adjust as needed
        Server server = new Server(poolSize);

        try{
            ServerSocket serverSocket = new ServerSocket(port);
            serverSocket.setSoTimeout(60000); //60sec
            System.out.println("Server is Listening on port : "+ port);

            while (true) {
                Socket acceptedSocket = serverSocket.accept();

                server.threadPool.execute(()-> server.handleClient(acceptedSocket));
            }
        } catch (IOException e){
            e.printStackTrace();
        }finally{
            server.threadPool.shutdown();
        }
    }
}
