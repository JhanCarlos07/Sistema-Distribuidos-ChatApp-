package org.example.chatapp.clientchat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
        private final Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                    BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
            ) {
                salida.println("Bienvenido a ChatApp! Escribe 'bye' para salir.");

                String mensaje;
                while ((mensaje = entrada.readLine()) != null) {
                    System.out.println("[" + socket.getRemoteSocketAddress() + "] " + mensaje);
                    if ("bye".equalsIgnoreCase(mensaje.trim())) {
                        salida.println("Adiós!");
                        break;
                    }
                    salida.println("Eco: " + mensaje);
                }
            } catch (IOException e) {
                System.err.println("Error con cliente " + socket.getRemoteSocketAddress() + ": " + e.getMessage());
            } finally {
                try {
                    socket.close();
                    System.out.println("Conexión cerrada con " + socket.getRemoteSocketAddress());
                } catch (IOException e) {
                    // Ignorar
                }
            }
        }
    }



