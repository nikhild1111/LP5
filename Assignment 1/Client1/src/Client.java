import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        try {

            // Connect to server
            Socket socket = new Socket("localhost", 5000);

            System.out.println("Connected to Server!");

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

                        System.out.println("\nServer: " + msg);

                    }

                } catch (Exception e) {

                    System.out.println(e);

                }

            });

            receive.start();

            // Sending messages
            while (true) {

                String clientMsg = sc.nextLine();

                output.println(clientMsg);

            }

        } catch (Exception e) {

            System.out.println(e);

        }
    }
}