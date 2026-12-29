package LOGICA;

//Librerias
import java.math.BigDecimal;//Bigdecimal es un alibreria enfocada a calculos directos en donde los decimales de la escritura de datos no nos afectan en el futuro

public class Producto_General_Listado {
	//vals
	private String Codigo;
	private String Nombre;
	private String Categoria;
	private BigDecimal costo;
	private BigDecimal precio;
	private BigDecimal stock_inicial;
	private BigDecimal vendidos;
	private BigDecimal stock_final;
	private BigDecimal stock_minimo;
	private String estado;
	
	//constructores
	
	public Producto_General_Listado(String codigo, String nombre, String categoria, BigDecimal costo, BigDecimal precio,
			BigDecimal stock_inicial, BigDecimal vendidos, BigDecimal stock_final, BigDecimal stock_minimo,
			String estado) {
		super();
		Codigo = codigo;
		Nombre = nombre;
		Categoria = categoria;
		this.costo = costo;
		this.precio = precio;
		this.stock_inicial = stock_inicial;
		this.vendidos = vendidos;
		this.stock_final = stock_final;
		this.stock_minimo = stock_minimo;
		this.estado = estado;
	}
	public Producto_General_Listado() {
		super();
	}

	//gets sets
	
	public String getCodigo() {
		return Codigo;
	}
	public void setCodigo(String codigo) {
		Codigo = codigo;
	}
	public String getNombre() {
		return Nombre;
	}
	public void setNombre(String nombre) {
		Nombre = nombre;
	}
	public String getCategoria() {
		return Categoria;
	}
	public void setCategoria(String categoria) {
		Categoria = categoria;
	}
	public BigDecimal getCosto() {
		return costo;
	}
	public void setCosto(BigDecimal costo) {
		this.costo = costo;
	}
	public BigDecimal getPrecio() {
		return precio;
	}
	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}
	public BigDecimal getStock_inicial() {
		return stock_inicial;
	}
	public void setStock_inicial(BigDecimal stock_inicial) {
		this.stock_inicial = stock_inicial;
	}
	public BigDecimal getVendidos() {
		return vendidos;
	}
	public void setVendidos(BigDecimal vendidos) {
		this.vendidos = vendidos;
	}
	public BigDecimal getStock_final() {
		return stock_final;
	}
	public void setStock_final(BigDecimal stock_final) {
		this.stock_final = stock_final;
	}
	public BigDecimal getStock_minimo() {
		return stock_minimo;
	}
	public void setStock_minimo(BigDecimal stock_minimo) {
		this.stock_minimo = stock_minimo;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	//Metodos
	
}
