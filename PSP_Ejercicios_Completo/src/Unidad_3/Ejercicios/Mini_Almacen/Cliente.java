package Unidad_3.Ejercicios.Mini_Almacen;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {
	// Socket del cliente
	private static Socket cliente;
	// Entrada de para los datos del servidor
	private static InputStream auxEntrada;
	// Entrada para los datos del servidor
	private static BufferedReader flujo_entrada;

	public static void main(String[] args) {
		try {
			String host = "localhost";
			int puerto = 5000;
			// Conectarse al servidor
			cliente = new Socket(host, puerto);
			System.out.println("Conectando al servidor en " + cliente.getLocalAddress() + ":" + cliente.getPort());
			// Recibo lo que me envia el servidor.
			auxEntrada = cliente.getInputStream();
			flujo_entrada = new BufferedReader(new InputStreamReader(auxEntrada));
			String respuesta;
			while ((respuesta = flujo_entrada.readLine()) != null) {
				if (respuesta.contains("Seleccione")) {
					System.out.print(respuesta);
					break;
				} else {
					System.out.println(respuesta);
				}
			}
			leerTeclado();
		} catch (Exception e) {
			System.out.println("Error en el clienteMiniAlmacen: " + e.getMessage());
		}
	}

	private static void leerTeclado() {
		try {
			// Se crea un lector para que el usuario pueda introducir datos por consola.
			BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

			// Enviamos al cliente el menu
			OutputStream auxSalida = cliente.getOutputStream();
			PrintWriter flujo_salida = new PrintWriter(auxSalida, true);
			int opcion;
			while (true) {
				opcion = Integer.parseInt(teclado.readLine());
				switch (opcion) {
					case 1: {
						System.out.println(">>> ENVIANDO COMANDO: LISTA ");
						flujo_salida.println("LISTA");
						// Recibimos los datos del servidor
						System.out.println("<<< RESPUESTA DEL SERVIDOR:");
						String mensaje;
						while ((mensaje = flujo_entrada.readLine()) != null) {
							if (mensaje.contains("Seleccione")) {
								// Para que no haga un salto de línea cuando muestre la opción Seleccione.
								System.out.print(mensaje);
								break;
							} else {
								System.out.println(mensaje);
							}
						}
						break;
					}
					case 2: {
						// Buscar por código el producto
						System.out.print("Introduzca código del producto: ");
						String codigoBuscar = teclado.readLine();
						System.out.println(">>> Enviando comando: STOCK " + codigoBuscar);
						flujo_salida.println("STOCK");
						flujo_salida.println(codigoBuscar);
						System.out.println("<<< RESPUESTA DEL SERVIDOR:");
						String rec;
						while ((rec = flujo_entrada.readLine()) != null) {
							if (rec.contains("Seleccione")) {
								System.out.print(rec);
								break;
							} else {
								System.out.println(rec);
							}
						}
						break;
					}
					case 3: {
						// Mostrar producto elegido por el usuario y mostrar el precio del producto
						System.out.print("Introduzca código del producto: ");
						String codigoBuscar = teclado.readLine();
						System.out.println(">>> Enviando comando: PRECIO " + codigoBuscar);
						flujo_salida.println("PRECIO");
						flujo_salida.println(codigoBuscar);
						System.out.println("<<< RESPUESTA DEL SERVIDOR:");
						String resp;
						while ((resp = flujo_entrada.readLine()) != null) {
							if (resp.contains("Seleccione")) {
								System.out.print(resp);
								break;
							} else {
								System.out.println(resp);
							}
						}
						break;
					}
					case 4: {
						// Mostrar información completa de un producto según su código.
						System.out.print("Introduzca código del producto: ");
						String codigoInfo = teclado.readLine();
						System.out.println(">>> Enviando comando: INFO " + codigoInfo);
						flujo_salida.println("INFO");
						flujo_salida.println(codigoInfo);
						System.out.println("<<< RESPUESTA DEL SERVIDOR:");
						String respuestaInfo;
						while ((respuestaInfo = flujo_entrada.readLine()) != null) {
							if (respuestaInfo.contains("Seleccione")) {
								System.out.print(respuestaInfo);
								break;
							} else {
								System.out.println(respuestaInfo);
							}
						}
						break;
					}
					case 5: {
						// El cliente quiere salir.
						System.out.println(">>> Enviando comando: FIN");
						flujo_salida.println("FIN");
						System.out.println("<<< Respuesta del servidor:");
						String salir = flujo_entrada.readLine();
						System.out.println(salir);
						flujo_salida.close();
						flujo_entrada.close();
						teclado.close();
						cliente.close();
						System.out.println("Cliente desconectado.");
						// Cerramos la aplicación
						return;
					}
					default: {
						System.out.println("\n\nEsta opción no está disponible.\nPorfavor seleccione una opción disponible.");
						System.out.print("Seleccione una opción: ");
						break;
					}
				}

			}
		} catch (NumberFormatException nfe) {
			System.out.println("No se permite la entrada de letras. Solo números.");
			System.out.println("ERROR leerTeclado: " + nfe.getMessage());
		} catch (Exception e) {
			System.out.println("Error en el teclado " + e.getMessage());
			e.printStackTrace();
		}

	}

}

