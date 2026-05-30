package model;


public class Reserva {
	private Integer idReserva;
	private Periodo periodo;
	private Vaga vagaReserva;
	private String statusReserva;
	private Double ValorTotal;
	private Integer HorasPagas;
	private Cliente cliente;
	private Veiculo veiculo;
	
	public Reserva(Integer idReserva, Periodo periodo, Vaga vagaReserva, String statusReserva, Double valorTotal,
		Integer horasPagas, Cliente cliente, Veiculo veiculo) {
		this.idReserva = idReserva;
		this.periodo = periodo;
		this.vagaReserva = vagaReserva;
		this.statusReserva = statusReserva;
		ValorTotal = valorTotal;
		HorasPagas = horasPagas;
		this.cliente = cliente;
		this.veiculo = veiculo;
	}

	public Integer getIdReserva() {
		return idReserva;
	}

	public void setIdReserva(Integer idReserva) {
		this.idReserva = idReserva;
	}

	public Periodo getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Periodo periodo) {
		this.periodo = periodo;
	}

	public Vaga getVagaReserva() {
		return vagaReserva;
	}

	public void setVagaReserva(Vaga vagaReserva) {
		this.vagaReserva = vagaReserva;
	}

	public String getStatusReserva() {
		return statusReserva;
	}

	public void setStatusReserva(String statusReserva) {
		this.statusReserva = statusReserva;
	}

	public Double getValorTotal() {
		return ValorTotal;
	}

	public void setValorTotal(Double valorTotal) {
		ValorTotal = valorTotal;
	}

	public Integer getHorasPagas() {
		return HorasPagas;
	}

	public void setHorasPagas(Integer horasPagas) {
		HorasPagas = horasPagas;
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

}
