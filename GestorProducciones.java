package co.edu.poli.Guerrero.Servicios;
import co.edu.poli.Guerrero.modelo.*;
import java.io.*;

	public class GestorProducciones {
		
	private ProduccionAudiovisual[] producciones = new ProduccionAudiovisual[10];
	
	private int contador = 0;

	public void agregar(ProduccionAudiovisual p) {
		if (contador < producciones.length) {
			producciones[contador++] = p;
		}
	}

	public void listar() {
		for (int i = 0; i < contador; i++) {
			System.out.println(producciones[i].obtenerResumen());
		}
	}

	public ProduccionAudiovisual buscar(String codigo) {
		for (int i = 0; i < contador; i++) {
			if (producciones[i].getCodigo().equals(codigo)) {
				return producciones[i];
			}
		}
		return null;
	}
	
	public void eliminar(String codigo) {
		for (int i = 0; i < contador; i++) {
			if (producciones [i].getCodigo().equals(codigo)) {
				producciones[i] = producciones[contador - 1];
				producciones[contador - 1] = null;
				contador--;
				break;
			}
		}
	}

	public void guardar() throws Exception {
		ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("datos.bin"));
		oos.writeObject(producciones);
		oos.close();
	}

	public void cargar() throws Exception {
		ObjectInputStream ois = new ObjectInputStream(new FileInputStream("datos.bin"));
		producciones = (ProduccionAudiovisual[]) ois.readObject();
		ois.close();
	
		contador = 0;
		for (ProduccionAudiovisual p : producciones) {
			if (p != null) contador++;
		}
	}

	public void modificar(String cod, String t) {
		// TODO Auto-generated method stub
		
	}

	public void Leer() {
		// TODO Auto-generated method stub
		
	}
}

