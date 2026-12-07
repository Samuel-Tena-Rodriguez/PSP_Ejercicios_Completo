package Unidad_3.Ejemplos.Multiconexiones;

import java.io.PrintWriter;
import java.util.concurrent.CopyOnWriteArrayList;

public class ClientRegistry {
	private CopyOnWriteArrayList<PrintWriter> clientes = new CopyOnWriteArrayList<>();
	public void addClient(PrintWriter out) {
		clientes.add(out);
	}

	public void removeClient(PrintWriter out) {
		clientes.remove(out);
	}

	public void broadcast(String mensaje) {
		for (PrintWriter cliente : clientes) {
			cliente.println(mensaje);
			cliente.flush();
		}
	}
}
