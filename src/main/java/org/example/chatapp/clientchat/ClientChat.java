package org.example.chatapp.clientchat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

    public class ClientChat {
        private static final String HOST = "localhost";
        private static final int PUERTO = 5000;

        public static void main(String[] args) {
            System.out.println("=== Cliente ChatApp ===");
            try (
                    Socket socket = new Socket(HOST, PUERTO);
                    BufferedReader entradaServidor = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    PrintWriter salidaServidor = new PrintWriter(socket.getOutputStream(), true);
                    BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))
            ) {
                String mensajeServidor = entradaServidor.readLine();
                System.out.println("[Servidor] " + mensajeServidor);

                String linea;
                System.out.print("Tú: ");
                while ((linea = teclado.readLine()) != null) {
                    salidaServidor.println(linea);
                    String respuesta = entradaServidor.readLine();
                    if (respuesta == null) {
                        System.out.println("Servidor cerró la conexión.");
                        break;
                    }
                    System.out.println("[Servidor] " + respuesta);

                    if ("bye".equalsIgnoreCase(linea.trim())) break;
                    System.out.print("Tú: ");
                }
            } catch (IOException e) {
                System.err.println("Error en el cliente: " + e.getMessage());
            }
        }
    }


