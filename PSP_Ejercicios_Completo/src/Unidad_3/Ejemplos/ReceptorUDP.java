package Unidad_3.Ejemplos;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class ReceptorUDP {

	public static void main(String[] args) {
		int puerto = 1500;
		try {
			DatagramSocket sSocket = new DatagramSocket(puerto);
			System.out.println("Receptor UDP escuchando en el puerto: " + puerto);
			while (true) {
				byte[] buffer = new byte[1024];
				DatagramPacket paquete = new DatagramPacket(buffer, buffer.length);
				sSocket.receive(paquete);
				String mensaje = new String(paquete.getData());
				System.out.println("Mensaje recibido: " + mensaje);
			}
		} catch (Exception e) {
			System.out.println("Error al recibir los mensajes: " + e.getMessage());
			e.printStackTrace();
		}
	}

}
