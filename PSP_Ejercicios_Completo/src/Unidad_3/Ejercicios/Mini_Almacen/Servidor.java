package Unidad_3.Ejercicios.Mini_Almacen;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {
	private static ArrayList<Producto> listado = new ArrayList<>();

	public static void main(String[] args) {
		try {
			// Indicamos el puerto para el servidor
			int puerto = 5000;
			// Iniciamos el servidor
			ServerSocket servidor = new ServerSocket(puerto);
			System.out.println("Servidor iniciado en el puerto " + puerto + "...");
			// Leemos el archivo CSV
			leerCSV();
			// Esperamos a que se conecte el cliente
			Socket sCliente = servidor.accept();
			System.out.println("Cliente conectado desde " + sCliente.getInetAddress());
			// Salida de datos para el cliente
			OutputStream auxSalida = sCliente.getOutputStream();
			PrintWriter flujo_salida = new PrintWriter(auxSalida, true);
			// Se le envía el menú
			flujo_salida.println(menuCliente());
			// Lectura de los datos del cliente
			InputStream auxEntrada = sCliente.getInputStream();
			BufferedReader flujo_entrada = new BufferedReader(new InputStreamReader(auxEntrada));
			String opcion;
			while ((opcion = flujo_entrada.readLine()) != null) {
				// Verificamos la opción escogida por el usuario
				switch (opcion.toLowerCase()) {
					case "lista":
						// Mostramos la lista completa de los productos
						System.out.println("[COMANDO] LISTA");
						System.out.println("Enviando lista completa de productos...");
						// Le enviamos al cliente la lista completa
						for (Producto mostrar : listado) {
							// Le enviamos al cliente los datos de los productos
							flujo_salida.println(mostrar.lineaLista());
						}
						// Le enviamos al cliente de nuevo los datos para que pueda seleccionar otra opción del menú
						flujo_salida.println("\n-----------------------------------------");
						flujo_salida.println("Seleccione una opción: ");
						break;
					case "stock":
						// Buscamos el producto según el stock
						String codigoBuscar = flujo_entrada.readLine();
						System.out.println("[COMANDO] STOCK " + codigoBuscar);
						System.out.println("Consultando stock del producto: " + codigoBuscar);
						// Recibimos el código del producto a buscar
						// Buscamos en el ArrayList el código del producto
						boolean encontradoStock = false;
						for (Producto buscar : listado) {
							if (buscar.getCodigo().equals(codigoBuscar)) {
								// Se ha encontrado, se lo mandamos al cliente
								flujo_salida.println("");
								flujo_salida.println("Stock disponible de " + buscar.getCodigo() + ": "
										+ buscar.getStock() + " unidades.");
								encontradoStock = true;
								flujo_salida.println("\n-----------------------------------------");
								flujo_salida.println("Seleccione una opción: ");
							}
						}
						if (!encontradoStock) {
							// Producto no encontrado, se lo indicamos al cliente.
							flujo_salida.println("ERROR: El producto con código " + codigoBuscar + " no existe.");
							flujo_salida.println("\n-----------------------------------------");
							flujo_salida.println("Seleccione una opción: ");
							productoNoEncontrado(codigoBuscar);
						}
						break;
					case "precio":
						// Buscamos el precio de un producto según su código
						String buscarPrecio = flujo_entrada.readLine();
						System.out.println("[COMANDO] PRECIO " + buscarPrecio);
						System.out.println("Consultando precio del producto " + buscarPrecio);
						boolean encontrado = false;
						for (Producto buscara : listado) {
							if (buscara.getCodigo().equals(buscarPrecio)) {
								// Se ha encontrado, se lo mandamos al cliente
								flujo_salida.println("");
								flujo_salida.println(
										"Precio de " + buscara.getCodigo() + ": " + buscara.getPrecio() + "€.");
								encontrado = true;
								flujo_salida.println("\n-----------------------------------------");
								flujo_salida.println("Seleccione una opción: ");
							} 
						}
						if (!encontrado) {
							// Producto no encontrado, se lo indicamos al cliente.
							flujo_salida.println("ERROR: El producto con código " + buscarPrecio + " no existe.");
							flujo_salida.println("\n-----------------------------------------");
							flujo_salida.println("Seleccione una opción: ");
							productoNoEncontrado(buscarPrecio);
						}
						break;
					case "info":
						// Buscar información del producto según su código
						String buscarInfo = flujo_entrada.readLine();
						System.out.println("[COMANDO] INFO " + buscarInfo);
						System.out.println("Mostrando información completa del producto " + buscarInfo);
						boolean infoEncontrado = false;
						for (Producto infoBuscar : listado) {
							if (infoBuscar.getCodigo().equals(buscarInfo)) {
								// El producto existe, se lo enviamos al cliente
								flujo_salida.println("");
								flujo_salida.println(infoBuscar.infoCompleta());
								infoEncontrado = true;
								flujo_salida.println("\n-----------------------------------------");
								flujo_salida.println("Seleccione una opción: ");
							}
						}

						if (!infoEncontrado) {
							// El producto no ha sido encontrado, le enviamos el mensaje al cliente.
							// Producto no encontrado, se lo indicamos al cliente.
							flujo_salida.println("ERROR: El producto con código " + buscarInfo + " no existe.");
							flujo_salida.println("\n-----------------------------------------");
							flujo_salida.println("Seleccione una opción: ");
							productoNoEncontrado(buscarInfo);
						}
						break;
					case "fin":
						// El cliente quiere cerrar la sesión.
						System.out.println("[COMANDO] FIN");
						System.out.println("Cliente solicita finalizar conexión.");
						// Le enviamos al cliente que su conexión ha sido finalizada.
						flujo_salida.println("Conexión finalizada. Gracias por usar el sistema.");
						System.out.println("Cerrando conexión...");
						// Cerramos los flujos de entrada y salida de datos.
						flujo_entrada.close();
						flujo_salida.close();
						// Se cierra la conexión del cliente
						sCliente.close();
						// Se cierra el servidor.
						servidor.close();
						System.out.println("Servidor finalizado.");
						// Cerramos la aplicación.
						return;
				}
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
			e.printStackTrace();
		}

	}

	private static void leerCSV() {
		System.out.println("Cargando archivo productos.csv...");
		String ficheroCSV = "productos.csv";
		int totalProductos = 0;
		try (BufferedReader leer = new BufferedReader(new FileReader(ficheroCSV))) {
			String linea;
			while ((linea = leer.readLine()) != null) {
				// Separamos los datos del archivo CSV
				String[] partes = linea.split(";");
				// Comprobamos que las líneas tengan siempre 4 partes.
				if (partes.length == 4) {
					// Se crea un nuevo producto por cada línea del CSV leída
					Producto nuevo = new Producto();
					nuevo.setCodigo(partes[0]);
					nuevo.setNombre(partes[1]);
					nuevo.setStock(Integer.parseInt(partes[2]));
					nuevo.setPrecio(Double.parseDouble(partes[3].replace(",", ".")));
					// Se añaden los productos al ArrayList
					listado.add(nuevo);
					totalProductos++;
				}
			}
			// Se muestra por consola el total de los productos cargados.
			System.out.println("Productos cargados: " + totalProductos);
			leer.close();
		} catch (Exception e) {
			System.out.println("Error al cargar los productos.\nDetalles: " + e.getMessage());
		}
	}

	private static String menuCliente() {
		String opciones = "";
		String[] menu = {
				"-----------------------------------------\n",
				"     MENÚ DE CONSULTAS DE PRODUCTOS\n",
				"-----------------------------------------\n",
				"1. Ver lista de productos.\n",
				"2. Consultar stock por código.\n",
				"3. Consultar precio por código.\n",
				"4. Información completa de un producto.\n",
				"5. Salir\n",
				"-----------------------------------------\n",
				"Seleccione una opción: " };
		for (int i = 0; i < menu.length; i++) {
			opciones = opciones + menu[i];
		}
		return opciones;
	}

	// Método que devuelve el mensaje de código no existente con su código.
	private static void productoNoEncontrado(String codigo) {
		System.out.println("ERROR: Código de producto no existente -> " + codigo);
	}
}

// String ficheroCSV = "src/Unidad_3/Ejercicios/Mini_Almacen/productos.csv";

