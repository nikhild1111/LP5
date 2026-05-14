import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Server {

    public static void main(String[] args) {

        try {

            // Create server socket
            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Server Started...");
            System.out.println("Waiting for Client...");

            // Accept client connection
            Socket socket = serverSocket.accept();

            System.out.println("Client Connected!");

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            // Thread for receiving messages
            Thread receive = new Thread(() -> {

                try {

                    String msg;

                    while ((msg = input.readLine()) != null) {

                        System.out.println("\nClient: " + msg);

                    }

                } catch (Exception e) {

                    System.out.println(e);

                }

            });

            receive.start();

            // Sending messages
            while (true) {

                String serverMsg = sc.nextLine();

                output.println(serverMsg);

            }

        } catch (Exception e) {

            System.out.println(e);

        }
    }
}