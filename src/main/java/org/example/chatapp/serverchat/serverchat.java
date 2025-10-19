package org.example.chatapp.serverchat;
import org.example.chatapp.clientchat.ClientHandler;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class serverchat {

        private static final int PUERTO = 5000;
        private static final int MAX_CLIENTES = 50;

        public static void main(String[] args) {
            ExecutorService pool = Executors.newFixedThreadPool(MAX_CLIENTES);

            System.out.println("=== Servidor ChatApp ===");
            try (ServerSocket servidor = new ServerSocket(PUERTO)) {
                System.out.println("Servidor escuchando en el puerto " + PUERTO + "...");

                while (true) {
                    Socket socketCliente = servidor.accept();
                    System.out.println("Cliente conectado desde: " + socketCliente.getRemoteSocketAddress());
                    pool.execute(new ClientHandler(socketCliente));
                }
            } catch (IOException e) {
                System.err.println("Error en el servidor: " + e.getMessage());
            } finally {
                pool.shutdown();
            }
        }
    }


