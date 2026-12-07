package Unidad_3.Ejemplos.Multiconexiones;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {
	public static void main(String[] args) {
		try (Socket socket = new Socket("localhost", 5000);
		BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
			// Hilo para recibir mensajes del servidor
			new Thread(() -> {
				try {
					String msg;
					while ((msg = in.readLine()) != null) {
						System.out.println(msg);
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			}).start();
			System.out.println("Escribe mensajes: ");
			String mensaje;
			while ((mensaje = teclado.readLine()) != null) {
				out.println(mensaje);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
