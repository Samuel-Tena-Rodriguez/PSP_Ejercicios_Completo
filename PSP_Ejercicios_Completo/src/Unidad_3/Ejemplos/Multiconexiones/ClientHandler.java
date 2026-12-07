package Unidad_3.Ejemplos.Multiconexiones;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {

	private Socket socket;
	private ClientRegistry registry;

	public ClientHandler(Socket socket, ClientRegistry registry) {
		this.socket = socket;
		this.registry = registry;
	}

	public void run() {
		try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
			registry.addClient(out);
			out.println("Conectado al servidor de chat.");
			String mensaje;
			while ((mensaje = in.readLine()) != null) {
				registry.broadcast("Cliente " + socket.getPort() + ": " + mensaje);
			}
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
			e.printStackTrace();
		}
	}

}
