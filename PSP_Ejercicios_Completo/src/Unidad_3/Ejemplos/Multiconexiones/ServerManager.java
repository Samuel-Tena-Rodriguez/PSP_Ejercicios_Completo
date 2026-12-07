package Unidad_3.Ejemplos.Multiconexiones;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;

public class ServerManager {
	private int port;
	private ExecutorService pool;
	private ClientRegistry registry;
	public ServerManager(int port) {
		super();
		this.port = port;
		this.pool = pool;
		this.registry = registry;
	}
	
	public void startServer() {
		try (ServerSocket serverSocket = new ServerSocket(port)) {
			System.out.println("Servidor iniciado en el puerto " + port);
			while (true) {
				Socket clientSocket = serverSocket.accept();
				System.out.println("Nuevo cliente conectado: " + clientSocket.getInetAddress());
				ClientHandler handler = new ClientHandler(clientSocket, registry);
				pool.execute(handler);
			}
		} catch (IOException e) {
			System.out.println("Error al iniciar el servidor: " + e.getMessage());
			e.printStackTrace();
		}
	}

}
