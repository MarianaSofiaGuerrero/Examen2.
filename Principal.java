package co.edu.poli.Guerrero.vista;

import co.edu.poli.Guerrero.Servicios.GestorProducciones;
import co.edu.poli.Guerrero.Servicios.ImplementacionOperacionCRUD;
import co.edu.poli.Guerrero.modelo.*;

import java.util.Scanner;

	public class Principal {
		private static ImplementacionOperacionCRUD crud;
		private static Object archivo;

		public static void main(String[] args) {

			Scanner sc = new Scanner(System.in);
			GestorProducciones gestor = new GestorProducciones();

			int opcion;

			do {
				System.out.println("1. Crear serie");
				System.out.println("2. Crear miniserie");
				System.out.println("3. Listar todas las producciones");
				System.out.println("4. Listar una producción específica");
				System.out.println("5. Modificar");
				System.out.println("6. Eliminar");
				System.out.println("7. Guardar");
				System.out.println("8. Leer");
				System.out.println("9. Salir");

				opcion = sc.nextInt();
				sc.nextLine();
				

				switch (opcion) {
				case 1:
					System.out.println("Codigo:");
					String c = sc.nextLine();
					gestor.agregar(new Serie(c, "Seriex", "2026", c, 100, 2, c));
					System.out.println ("Se creó la serie ");
					break;

				case 2:
					System.out.println("Codigo:");
					String cm = sc.nextLine();
					gestor.agregar(new Miniserie(cm, "MiniX", "2025", 90, 1, "2026"));
					System.out.println ("Se creó la Miniserie ");
					break;

				case 3:
					gestor.listar();
					break;

				case 4:
					System.out.println("Ingrese el codigo de la serie o miniserie:");
					System.out.println(gestor.buscar(sc.nextLine()));
					break;
				
				case 5: 
					System.out.println("Codigo:");
					String cod = sc.nextLine ();
					System.out.println ("Nuevo titulo: ");
					String t = sc.nextLine (); 
					gestor.modificar(cod, t);
					System.out.println ("Se modificó ");
					break; 

				case 6:
					System.out.println("Codigo:");
					gestor.eliminar(sc.nextLine());
					System.out.println ("Eliminado Correctamente ");
					break;

				case 7:
					Serie[] datos = ((Serie) archivo).deserializar();
                    crud = new ImplementacionOperacionCRUD();
                    for (Serie a : datos) {
                        if (a != null) co.edu.poli.Guerrero.Servicios.crud.crear(a);
                    }
                    System.out.println("Datos cargados desde archivo .bin");
                    break;

				case 8:
					try { gestor.Leer(); } catch(Exception e){}
					System.out.println ("Se Leyo correctamente ");
					break;
				}

			} while (opcion != 9);
			System.out.println("Saliendo...");
		}
	}
