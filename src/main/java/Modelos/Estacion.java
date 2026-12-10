package Modelos;

import java.util.List;

public class Estacion {
	private String idCodi;
	private String nombre;
	private List<Bicicleta> listadoBicis;
	
	
	
	public Estacion(String idCodi, String nombres, List<Bicicleta> listadoBicis) {
		this.idCodi = idCodi;
		this.nombre = nombres;
		this.listadoBicis = listadoBicis;
	}
	
	public String getNombres() {
		return nombre;
	}
	public void setNombres(String nombres) {
		this.nombre = nombres;
	}
	public List<Bicicleta> getListadoBicis() {
		return listadoBicis;
	}
	public void setListadoBicis(List<Bicicleta> listadoBicis) {
		this.listadoBicis = listadoBicis;
	}
	public String getIdCodi() {
		return idCodi;
	}

	@Override
	public String toString() {
		return "Estacion [idCodi=" + idCodi + ", nombres=" + nombre + "]";
	}
	
	
	
}
