package Unidad_3.Ejemplos;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class EmisorUDP {

	public static void main(String[] args) {
		int puerto = 1500;
		try {
			DatagramSocket socket = new DatagramSocket();
			BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
			InetAddress destino = InetAddress.getByName("localhost");
			System.out.println("Introduce un mensaje para enviar (Ctrl+c para salir): ");
			while (true) {
				String mensaje = teclado.readLine();
				byte[] buffer = mensaje.getBytes();
				DatagramPacket paquete = new DatagramPacket(buffer, buffer.length, destino, puerto);
				socket.send(paquete);
				System.out.println("Mensaje enviado: " + mensaje);
			}
		} catch (Exception e) {
			System.out.println("Error al enviar el mensaje: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
