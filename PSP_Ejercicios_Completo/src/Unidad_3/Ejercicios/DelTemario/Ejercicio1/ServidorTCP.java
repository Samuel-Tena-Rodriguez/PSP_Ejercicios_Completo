package Unidad_3.Ejercicios.DelTemario.Ejercicio1;

import java.net.ServerSocket;
import java.net.Socket;

public class ServidorTCP {

	public static void main(String[] args) {
		int puerto = 1500;
		try {
			// Inicio el servidor por el puerto
			ServerSocket servidor = new ServerSocket(puerto);
			System.out.println("Escuchando por el puerto '" + puerto + "'");
			// Espero a que se conecte un cliente
			Socket sCliente = servidor.accept();
			sCliente.close();
		} catch (Exception e) {
			System.out.println("Error en el servidor: " + e.getMessage());
		}
	}

}
