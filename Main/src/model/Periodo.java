package model;

import java.time.LocalDateTime;

public class Periodo {
	
	private LocalDateTime horarioEntrada;
	private LocalDateTime horarioSaida;
	
	public Periodo(LocalDateTime horarioEntrada, LocalDateTime horarioSaida) {
		this.horarioEntrada = horarioEntrada;
		this.horarioSaida = horarioSaida;
	}

	public LocalDateTime getHorarioEntrada() {
		return horarioEntrada;
	}

	public void setHorarioEntrada(LocalDateTime horarioEntrada) {
		this.horarioEntrada = horarioEntrada;
	}

	public LocalDateTime getHorarioSaida() {
		return horarioSaida;
	}

	public void setHorarioSaida(LocalDateTime horarioSaida) {
		this.horarioSaida = horarioSaida;
	}
	
	
	
	

}
