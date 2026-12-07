package Unidad_3.Ejemplos.EnvioRecepObjetos;

import java.io.ObjectOutputStream;
import java.net.Socket;

public class EmisorObj {

	public static void main(String[] args) {
		int puerto = 1500;
		String host = "localhost";
		try {
			System.out.println("Enviando el objeto");
			Alumno alu = new Alumno("Samuel", 34);
			Socket soc = new Socket(host, puerto);
			ObjectOutputStream salida = new ObjectOutputStream(soc.getOutputStream());
			System.out.println("Objeto enviado.");
			salida.writeObject(alu);
			salida.close();
			soc.close();
		} catch (Exception e) {
			System.out.println("Error al enviar: " + e.getMessage());
			e.printStackTrace();
		}
	}

}
