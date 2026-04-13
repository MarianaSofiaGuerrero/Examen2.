package co.edu.poli.Guerrero.modelo;

public class Miniserie extends Serie {
	/**
	 * 
	 */
	private static final long serialVersionUID = -448193593882667218L;
	private String fechafin;
	
	public Miniserie (String codigo, String titulo, String fechaestreno, int duracion, int numerotemporadas, String fechafin) {
		super(codigo, titulo, fechaestreno, fechafin, duracion, numerotemporadas, fechafin);
		this.fechafin = fechafin;
		
	}

	public String getFechafin() {
		return fechafin;
	}

	public void setFechafin(String fechafin) {
		this.fechafin = fechafin;
	}
}
