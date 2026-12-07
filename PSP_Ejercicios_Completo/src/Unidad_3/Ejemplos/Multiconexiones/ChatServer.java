package Unidad_3.Ejemplos.Multiconexiones;

public class ChatServer {

	public static void main(String[] args) {
		ServerManager manager = new ServerManager(5000);
		manager.startServer();
	}

}
