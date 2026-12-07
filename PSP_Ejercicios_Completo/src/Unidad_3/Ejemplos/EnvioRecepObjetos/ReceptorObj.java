package Unidad_3.Ejemplos.EnvioRecepObjetos;

import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ReceptorObj {

	public static void main(String[] args) {
		int puerto = 1500;
		String host = "localhost";
		try {
			ServerSocket servidor = new ServerSocket(puerto);
			Socket socket = servidor.accept();
			ObjectInputStream recibir = new ObjectInputStream(socket.getInputStream());
			System.out.println("Se reciben los datos del objeto");
			Alumno alum = (Alumno) recibir.readObject();
			System.out.println("Datos recibidos:");
			System.out.println("Datos: " + alum.toString());
		} catch (Exception e) {
			System.out.println("Error al recibir: " + e.getMessage());
			e.printStackTrace();
		}
	}

}
