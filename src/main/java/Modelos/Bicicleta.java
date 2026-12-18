package Modelos;

import java.util.Date;

public class Bicicleta {
	private int idCodi;
	private int fechaFabricacion;
	private Estacion estacion;
	private Date fechaAlta;
	private String estado;
	private String bastidor;
	private String observaciones;
	private int kms;
	
	public Bicicleta(int idCodi, int fechaFabricacion, Estacion estacion, Date fechaAlta, String estado, String bastidor,
			String observaciones, int kms) {
		this.idCodi = idCodi;
		this.fechaFabricacion = fechaFabricacion;
		this.estacion = estacion;
		this.fechaAlta = fechaAlta;
		this.estado = estado;
		this.bastidor = bastidor;
		this.observaciones = observaciones;
		this.kms = kms;
	}

	public int getFechaFabricacion() {
		return fechaFabricacion;
	}

	public void setFechaFabricacion(int fechaFabricacion) {
		this.fechaFabricacion = fechaFabricacion;
	}

	public Estacion getEstacion() {
		return estacion;
	}

	public void setEstacion(Estacion estacion) {
		this.estacion = estacion;
	}

	public Date getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getBastidor() {
		return bastidor;
	}

	public void setBastidor(String bastidor) {
		this.bastidor = bastidor;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public int getKms() {
		return kms;
	}

	public void setKms(int kms) {
		this.kms = kms;
	}
	public int getIdCodi() {
		return idCodi;
	}
	
	
}
