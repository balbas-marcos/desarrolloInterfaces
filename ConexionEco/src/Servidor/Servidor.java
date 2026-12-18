/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servidor;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

/**
 *
 * @author Alumno Mañana
 */
public class Servidor {

    private Socket socket;
    private ServerSocket serverSocket;
    private DataInputStream bufferDeEntrada = null;
    private DataInputStream bufferDeSalida = null;

    Scanner sc = new Scanner(System.in);

    private void levantarConexion(int puerto) {
        try {
            serverSocket = new ServerSocket();
            System.out.println("Esperando conexión entrante en el puerto " + String.valueOf(puerto) + "...");

        } catch (IOException ex) {
            System.getLogger(Servidor.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

}
