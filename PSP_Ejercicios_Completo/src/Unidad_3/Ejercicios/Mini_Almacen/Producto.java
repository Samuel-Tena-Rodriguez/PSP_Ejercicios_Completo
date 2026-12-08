package Unidad_3.Ejercicios.Mini_Almacen;

import java.util.ArrayList;

public class Producto {
	private String codigo;
	private String nombre;
	private int stock;
	private double precio;
	private ArrayList<Producto> listado = new ArrayList<>();
	
	public Producto() {}

	public Producto(String codigo, String nombre, int stock, double precio) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.stock = stock;
		this.precio = precio;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public String infoCompleta() {
		return "Codigo: " + codigo + "\n" + "Nombre: " + nombre + "\nStock: " + stock + "\nPrecio: " + precio + "€";
	}

	public String lineaLista() {
		return codigo + " - " + nombre + " - Stock:" + stock + " - Precio:" + precio + "€";
	}
	
	public ArrayList<Producto> devolverListado() {
		return listado;
	}
	

}
