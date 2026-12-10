package Modelos;

import java.util.Date;

public class Revision {
	private int idCodi;
	private Bicicleta bicicleta;
	private String descripcion;
	private Date fechaRevision;
	private String tipo;
	
	public Revision(int idCodi, Bicicleta bicicleta, String descripcion, Date fechaRevision, String tipo) {
		this.idCodi = idCodi;
		this.bicicleta = bicicleta;
		this.descripcion = descripcion;
		this.fechaRevision = fechaRevision;
		this.tipo = tipo;
	}

	public Bicicleta getBicicleta() {
		return bicicleta;
	}

	public void setBicicleta(Bicicleta bicicleta) {
		this.bicicleta = bicicleta;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getFechaRevision() {
		return fechaRevision;
	}

	public void setFechaRevision(Date fechaRevision) {
		this.fechaRevision = fechaRevision;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public int getIdCodi() {
		return idCodi;
	}

	@Override
	public String toString() {
		return "Revision [idCodi=" + idCodi + ", bicicletaId=" + bicicleta.getIdCodi() + ", descripcion=" + descripcion
				+ ", fechaRevision=" + fechaRevision + ", tipo=" + tipo + "]";
	}
	
	
	
	
	
}
