package es.palomafp.aadd.inm.vo;

/**
 * Continente: Clase que se encarga de almacenar información de un Continente.
 * 
 * @author: Isidoro Nevares Martín (IES Virgen de la Paloma)
 * @date: 2 oct 2025
 */
public class Continente {

	private String codigo;
	private String nombre;

	@Override
	public String toString() {
		return "Continente [codigo=" + codigo + ", nombre=" + nombre + "]";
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

}
