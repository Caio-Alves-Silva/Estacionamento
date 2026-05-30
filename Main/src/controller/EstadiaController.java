package controller;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import dao.EstadiaDAO;
import dao.MultaDAO;
import model.Cliente;
import model.Multa;
import model.Periodo;
import model.RegistroEstadia;
import model.Veiculo;

public class EstadiaController {
	
	private EstadiaDAO estadiaDAO;
	private MultaDAO multaDAO;
	
	public EstadiaController() {
		this.estadiaDAO = new EstadiaDAO();
		this.multaDAO = new MultaDAO();

		
	}
	public List<RegistroEstadia> consultarEstadias(Periodo periodo, boolean excedida) {
		ArrayList<RegistroEstadia> estadias = new ArrayList<>();
		ResultSet rs = estadiaDAO.buscarEstadiasBanco(periodo);
		
		try {
			while(rs.next()) {
				
				Cliente cliente = new Cliente(
					rs.getString("nome"),
					rs.getString("CPF"),
					rs.getString("endereco"));
				
				Veiculo veiculo = new Veiculo(
					rs.getString("modelo"),
					rs.getString("cor"),
					rs.getString("placa"),
					rs.getString("tamanho"),
					cliente);
				
				Timestamp ts = rs.getTimestamp("dataAplicacao");
				LocalDateTime dataAplicacao = (ts != null ? ts.toLocalDateTime() : null);
				
				Multa multa = new Multa(
					rs.getInt("idMulta"), null,
					cliente, veiculo, dataAplicacao,
					rs.getDouble("valorMulta"),
					rs.getString("motivo"));
				
				RegistroEstadia re = new RegistroEstadia(
					rs.getInt("idEstadia"), periodo,
					rs.getDouble("valorTotal"),
					rs.getInt("horasPagas"),
					rs.getInt("horasEfetivas"),
					cliente, veiculo, multa);
				
				estadias.add(re);
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		if (!excedida) return estadias;
		else return selecionarTemposExcedidos(estadias);
	}
	
	public List<RegistroEstadia> selecionarTemposExcedidos(ArrayList<RegistroEstadia> estadia) {
		ArrayList<RegistroEstadia> listE = new ArrayList<>();
		
		for(int i = 0; i < estadia.size(); i++) {
			if((estadia.get(i).getHorasEfetivas() - estadia.get(i).getHorasPagas()) > 0) {
				listE.add(estadia.get(i));
			}
		}
		return listE;
	}
	
	//APLICA AS MULTAS
	public void aplicarMultas(ArrayList<RegistroEstadia> estadia) {
		ArrayList<Multa> multas = new ArrayList<>();
		
		double valorMultaPadrao = 40.00;
		
		for(int i = 0; i < estadia.size(); i++) {
			double valorMulta = estadia.get(i).getMulta().getValorMulta();
			if(valorMulta == 0) {
				Multa mt = new Multa(
					null,
					estadia.get(i),
					estadia.get(i).getCliente(),
					estadia.get(i).getVeiculo(),
					LocalDateTime.now(),
					valorMultaPadrao,
					"Multa Por Atraso");
				
				multas.add(mt);
			}
		}
		
		multaDAO.inserirMultasNoBanco(multas);
		
		
	}

}
