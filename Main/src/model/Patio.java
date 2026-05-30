package model;

import java.util.List;

public class Patio {
	private Integer idPatio;
	private Integer numeroVagasPatio;
	
		
	public Patio(Integer idPatio, Integer numeroVagasPatio, List<Vaga> vaga) {
		this.idPatio = idPatio;
		this.numeroVagasPatio = numeroVagasPatio;
	}

	
	public Integer getIdPatio() {
		return idPatio;
	}


	public void setIdPatio(Integer idPatio) {
		this.idPatio = idPatio;
	}


	public Integer getNumeroVagasPatio() {
		return numeroVagasPatio;
	}


	public void setNumeroVagasPatio(Integer numeroVagasPatio) {
		this.numeroVagasPatio = numeroVagasPatio;
	}



}
