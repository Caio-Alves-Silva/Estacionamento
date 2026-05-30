package model;


public class RegistroEstadia {
	private Integer idEstadia;
	private Periodo periodo;
	private Double valorTotal;
    private Integer horasPagas;
    private Integer horasEfetivas;
    private Cliente cliente;
    private Veiculo veiculo;
    private Multa multa;
    
	public RegistroEstadia(Integer idEstadia, Periodo periodo, Double valorTotal, Integer horasPagas,
		Integer horasEfetivas, Cliente cliente, Veiculo veiculo, Multa multa) {
		this.idEstadia = idEstadia;
		this.periodo = periodo;
		this.valorTotal = valorTotal;
		this.horasPagas = horasPagas;
		this.horasEfetivas = horasEfetivas;
		this.cliente = cliente;
		this.veiculo = veiculo;
		this.multa = multa;
	}

	public Integer getIdEstadia() {
		return idEstadia;
	}

	public void setIdEstadia(Integer idEstadia) {
		this.idEstadia = idEstadia;
	}

	public Periodo getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Periodo periodo) {
		this.periodo = periodo;
	}

	public Double getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(Double valorTotal) {
		this.valorTotal = valorTotal;
	}

	public Integer getHorasPagas() {
		return horasPagas;
	}

	public void setHorasPagas(Integer horasPagas) {
		this.horasPagas = horasPagas;
	}

	public Integer getHorasEfetivas() {
		return horasEfetivas;
	}

	public void setHorasEfetivas(Integer horasEfetivas) {
		this.horasEfetivas = horasEfetivas;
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

	public Multa getMulta() {
		return multa;
	}

	public void setMulta(Multa multa) {
		this.multa = multa;
	}
    
	@Override
    public String toString() {
    	return "Veículo: " + this.getVeiculo().getPlacaVeiculo() + " - Entrada: " + this.getPeriodo().getHorarioEntrada();
    }
	
    
}