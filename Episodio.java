package co.edu.poli.Guerrero.modelo;

import java.io.Serializable;

public class Episodio implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String titulo; 
	private int duracion;
	private int nepisodio; 
	
	public Episodio (String titulo, int duracion, int nepisodio) {
		this.titulo = titulo; 
		this.duracion = duracion;
		this.nepisodio = nepisodio;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getDuracion() {
		return duracion;
	}

	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}

	public int getNepisodio() {
		return nepisodio;
	}

	public void setNepisodio(int nepisodio) {
		this.nepisodio = nepisodio;
	}	
}
