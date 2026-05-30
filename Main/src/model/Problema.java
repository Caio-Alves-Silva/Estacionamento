package model;

import java.time.LocalDateTime;

public class Problema {

	private Integer idProblema;
	private String  descricaoProblema;
	private LocalDateTime dataHoraProblema;
	private String statusProblema;
	private RegistroEstadia estadia;
	
	public Problema(Integer idProblema, String descricaoProblema, LocalDateTime dataHoraProblema, String statusProblema, RegistroEstadia estadia) {
		this.idProblema = idProblema;
		this.descricaoProblema = descricaoProblema;
		this.dataHoraProblema = dataHoraProblema;
		this.statusProblema = statusProblema;
		this.estadia = estadia;
	}
	
	public Problema() {
    }
	
	public Integer getidProblema() {
		return idProblema;
	}

	public void setidProblema(Integer idProblema) {
		this.idProblema = idProblema;
	}

	public String getDescricaoProblema() {
		return descricaoProblema;
	}

	public void setDescricaoProblema(String descricaoProblema) {
		this.descricaoProblema = descricaoProblema;
	}

	public LocalDateTime getDataHoraProblema() {
		return dataHoraProblema;
	}

	public void setDataHoraProblema(LocalDateTime dataHoraProblema) {
		this.dataHoraProblema = dataHoraProblema;
	}

	public String getStatusProblema() {
		return statusProblema;
	}

	public void setStatusProblema(String statusProblema) {
		this.statusProblema = statusProblema;
	}
	public RegistroEstadia getEstadia() {
        return estadia;
    }

    public void setEstadia(RegistroEstadia estadia) {
        this.estadia = estadia;
    }


}
