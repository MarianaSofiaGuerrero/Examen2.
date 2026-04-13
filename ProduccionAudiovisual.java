package co.edu.poli.Guerrero.modelo;

import java.io.Serializable;

public abstract class ProduccionAudiovisual implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected String codigo; 
	protected String titulo;
	protected String fechaestreno; 
	protected int duracionmn; 
	
	public ProduccionAudiovisual (String codigo, String titulo, String fechaestreno, int duracion) {
		
		this.codigo = codigo;
		this.titulo = titulo; 
		this.fechaestreno = fechaestreno; 
		this.duracionmn = duracion ; 
	}
	
	public String obtenerResumen() {
		return titulo + "  " + fechaestreno; 
	}
	
	public String duracionmn () {
		if (duracionmn < 60) return "Corta";
		else if ( duracionmn <= 120) return "Media";
		else return "Larga";	
	}
	
	public String getCodigo () {
		return codigo;
	}
	
	public String setTitulo (String titulo) {
		return this.titulo =  titulo;
	}
	
}
