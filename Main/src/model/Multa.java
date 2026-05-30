package model;

import java.time.LocalDateTime;

public class Multa {
	private Integer idMulta;
	private RegistroEstadia estadia;
	private Cliente cliente;
	private Veiculo veiculo;
	private LocalDateTime horaMulta;
	private Double valorMulta;
	private String motivoMulta;
	
	public Multa(Integer idMulta, RegistroEstadia estadia, Cliente cliente, Veiculo veiculo, LocalDateTime horaMulta,
			Double valorMulta, String motivoMulta) {
		this.idMulta = idMulta;
		this.estadia = estadia;
		this.cliente = cliente;
		this.veiculo = veiculo;
		this.horaMulta = horaMulta;
		this.valorMulta = valorMulta;
		this.motivoMulta = motivoMulta;
	}

	public Integer getIdMulta() {
		return idMulta;
	}

	public void setIdMulta(Integer idMulta) {
		this.idMulta = idMulta;
	}

	public RegistroEstadia getEstadia() {
		return estadia;
	}

	public void setEstadia(RegistroEstadia estadia) {
		this.estadia = estadia;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Veiculo getVeiculo() {
		return veiculo;
	}

	public void setVeiculo(Veiculo veiculo) {
		this.veiculo = veiculo;
	}

	public LocalDateTime getHoraMulta() {
		return horaMulta;
	}

	public void setHoraMulta(LocalDateTime horaMulta) {
		this.horaMulta = horaMulta;
	}

	public Double getValorMulta() {
		return valorMulta;
	}

	public void setValorMulta(Double valorMulta) {
		this.valorMulta = valorMulta;
	}

	public String getMotivoMulta() {
		return motivoMulta;
	}

	public void setMotivoMulta(String motivoMulta) {
		this.motivoMulta = motivoMulta;
	}
	
	
}
	