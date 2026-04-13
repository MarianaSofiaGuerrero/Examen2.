package co.edu.poli.Guerrero.modelo;

public class Serie extends ProduccionAudiovisual {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected int numerotemporadas;
	protected Episodio [] episodios;
	
	public Serie (String codigo, String titulo, String fechaestreno, String string, int duracion, int numerotemporadas, String fechafin) {
		super (codigo, titulo, fechaestreno, duracion);
		this.numerotemporadas = numerotemporadas; 
		
		episodios = new Episodio [3];
		episodios [0] = new Episodio ("Ep1", 40, 1);
		episodios [1] = new Episodio ("Ep2", 45, 2);
		episodios [2] = new Episodio ("Ep3", 50, 3);				
	}

	public Serie[] deserializar() {
		// TODO Auto-generated method stub
		return null;
	}

	
		// TODO Auto-generated constructor stub
	}



