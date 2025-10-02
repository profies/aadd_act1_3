package es.palomafp.aadd.inm;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import es.palomafp.aadd.inm.vo.Continente;
import es.palomafp.aadd.inm.vo.Pais;

/**
 *
 * GestorMapaMundi: Clase que procesa el fichero con información de países y
 * continentes
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 26 sept 2025
 */

public class GestorMapaMundi {
	private final static String RUTA_FICHERO_PAISES = "C:\\Users\\IsidoroNM.A13PROFESOR\\aadd\\inm\\act13\\informacion_paises.txt";
	private final static String RUTA_FICHERO_CONTINENTES = "C:\\Users\\IsidoroNM.A13PROFESOR\\aadd\\inm\\act13\\informacion_continentes.csv";

	public static void main(String[] args) {
		String codigoContinente = args[0];
		
		GestorMapaMundi app = new GestorMapaMundi();

		Continente continente = app.obtenerContinente(codigoContinente);
		//  System.out.println(continente);

		List<Pais> listPaises = app.obtenerListaPaises(codigoContinente);
		// System.out.println(listPaises);
		
		for (Pais pais : listPaises) {
			if (pais.getNombre().startsWith("S")) {
				String informacionPais= "%s, capital de %s – %d, pertenece al continente %s (%s)";
				informacionPais=String.format(informacionPais, pais.getCapital(), pais.getNombre(), pais.getIdentificador(), pais.getContinente().getNombre(), pais.getContinente().getCodigo());
				System.out.println(informacionPais);
			}
		}
		
	}

	private Continente obtenerContinente(String codigoContinente) {
		Continente continente = null;
		try (BufferedReader bf = new BufferedReader(new FileReader(RUTA_FICHERO_CONTINENTES))) {
			String linea;
			bf.readLine(); // Saltamos la línea de cabecera.
			while ((linea = bf.readLine()) != null) {

				// Procesar información del Continente
				String[] camposContinente = linea.split("\\|");
				String codContinente = camposContinente[0].trim().replace("\"", "");
				String nombreContinente = camposContinente[1].trim().replace("\"", "");

				if (codigoContinente != null && codigoContinente.equals(codContinente)) {
					// Se crea objeto continente cuando coincide con el código
					continente = new Continente();
					continente.setCodigo(codigoContinente);
					continente.setNombre(nombreContinente);
				}
			}
		} catch (

		FileNotFoundException e) {
			System.err.println("Fichero no encontrado: " + RUTA_FICHERO_CONTINENTES);
			e.printStackTrace();
		} catch (IOException e) {
			System.err.println("Error al leer el fichero: " + RUTA_FICHERO_CONTINENTES);
			e.printStackTrace();
		}

		return continente;
	}

	private List<Pais> obtenerListaPaises(String codigoContinente) {
		List<Pais> listaPaises = null;

		try (BufferedReader bf = new BufferedReader(new FileReader(RUTA_FICHERO_PAISES))) {
			String linea;
			listaPaises =new ArrayList<Pais>();
			Continente continente = null;

			while ((linea = bf.readLine()) != null) {

				// Procesa las líneas que NO empeiecen por '--' ni por '#'
				if (!(linea.startsWith("--") || linea.startsWith("#"))) {
					// Procesar información del País
					String[] camposPais = linea.split(",");
					String codContinente = camposPais[0].trim().replace("\"", "");
					String identificador = camposPais[1].trim();
					String nombrePais = camposPais[2].trim().replace("\"", "");
					String capital = camposPais[3].trim().replace("\"", "");
					
					if (codigoContinente.equals(codContinente)) {
						if (continente==null) {
							continente= obtenerContinente(codigoContinente);
						}						
						Pais pais =new Pais();
						pais.setIdentificador(Integer.parseInt(identificador));
						pais.setNombre(nombrePais);
						pais.setCapital(capital);
						pais.setContinente(continente);
						
						listaPaises.add(pais);
					}
				}
			}
		} catch (FileNotFoundException e) {
			System.err.println("Fichero no encontrado: " + RUTA_FICHERO_PAISES);
			e.printStackTrace();
		} catch (IOException e) {
			System.err.println("Error al leer el fichero: " + RUTA_FICHERO_PAISES);
			e.printStackTrace();
		}

		return listaPaises;
	}

}
