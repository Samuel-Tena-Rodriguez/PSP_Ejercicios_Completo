package Unidad_3.Ejercicios.DelTemario.Ejercicio1;

import java.net.ConnectException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class ClienteTCP1 {
	public static void main(String[] args) {
		try {
			// Recibimos los datos pasados por parámetros.
			if (args.length == 2) {
				// Hay parámetros
				String host = args[0];
				int puerto = Integer.parseInt(args[1]);
				Socket sCliente = new Socket(host, puerto);
				InetAddress direccion = InetAddress.getByName(host);
				
				if (sCliente.isConnected()) {
					System.out.println("El cliente se ha conectado correctamente.");
					// Mostrar el nombre del servidor y el puerto
					System.out.println("Nombre del servidor: " + direccion.getHostName().toString());
					System.out.println("Puerto del servidor: " + sCliente.getPort());
				} else if (sCliente.getReuseAddress()) {
					System.out.println("No es posible conectar con el servidor.");
				}
				// Cerrar el socket
				sCliente.close();
			} else {
				// No hay parámetros introducidos.
				System.out.println("No hay parámetros, introduce los parámetros:");
				System.out.println("Nombre_del_servidor numero_del_puerto");
			}
		} catch (UnknownHostException uhe) {
			System.out.println("Nombre del servidor desconocido.");
		} catch (ConnectException e) {
			System.out.println("No es posible realizar la conexión.");
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
