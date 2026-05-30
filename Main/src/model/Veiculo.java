package model;

public class Veiculo {
	private String modeloVeiculo;
	private String corVeiculo;
	private String placaVeiculo;
	private String tamanhoVeiculo;
	private Cliente cliente;
	
	public Veiculo(String modeloVeiculo, String corVeiculo, String placaVeiculo, String tamanhoVeiculo,
			Cliente cliente) {
		this.modeloVeiculo = modeloVeiculo;
		this.corVeiculo = corVeiculo;
		this.placaVeiculo = placaVeiculo;
		this.tamanhoVeiculo = tamanhoVeiculo;
		this.cliente = cliente;
	}

	public String getModeloVeiculo() {
		return modeloVeiculo;
	}

	public void setModeloVeiculo(String modeloVeiculo) {
		this.modeloVeiculo = modeloVeiculo;
	}

	public String getCorVeiculo() {
		return corVeiculo;
	}

	public void setCorVeiculo(String corVeiculo) {
		this.corVeiculo = corVeiculo;
	}

	public String getPlacaVeiculo() {
		return placaVeiculo;
	}

	public void setPlacaVeiculo(String placaVeiculo) {
		this.placaVeiculo = placaVeiculo;
	}

	public String getTamanhoVeiculo() {
		return tamanhoVeiculo;
	}

	public void setTamanhoVeiculo(String tamanhoVeiculo) {
		this.tamanhoVeiculo = tamanhoVeiculo;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
	
	
	
	
	
	
}
