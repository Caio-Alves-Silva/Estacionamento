package model;

public class Vaga {
	private Integer idVaga;
	private String tipoVaga;
	private String statusVaga;
	
	public Vaga(Integer idVaga, String tipoVaga, String statusVaga) {
		this.idVaga = idVaga;
		this.statusVaga = statusVaga;
	}

	public Integer getidVaga() {
		return idVaga;
	}

	public void setIDVaga(Integer idVaga) {
		this.idVaga = idVaga;
	}

	public String getTipoVaga() {
		return tipoVaga;
	}
	
	public void setTipoVaga(String tipoVaga) {
		this.tipoVaga = tipoVaga;
	}

	public String getStatusVaga() {
		return statusVaga;
	}
	

	public void setStatusVaga(String statusVaga) {
		this.statusVaga = statusVaga;
	}
	
	
}
