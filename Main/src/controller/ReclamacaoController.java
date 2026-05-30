package controller;

import model.Cliente;
import model.Multa;
import model.Periodo;
import model.Problema;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import model.RegistroEstadia;
import model.Veiculo;
import dao.ReclamacaoDAO;

public class ReclamacaoController {

	public ArrayList<RegistroEstadia> consultarEstadia(Cliente cliente){
		ReclamacaoDAO recD = new ReclamacaoDAO();
		ArrayList<RegistroEstadia> estadias = new ArrayList<>();
		try {
			ResultSet rs = recD.buscarEstadiasCliente(cliente);
			while(rs.next()) {
				LocalDateTime et = rs.getTimestamp("dataHoraEntrada").toLocalDateTime();
				LocalDateTime sd = rs.getTimestamp("dataHoraSaida").toLocalDateTime();
				
				Periodo p = new Periodo(et, sd);
				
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
						rs.getInt("idEstadia"), p,
						rs.getDouble("valorTotal"),
						rs.getInt("horasPagas"),
						rs.getInt("horasEfetivas"),
						cliente, veiculo, multa);
				
				estadias.add(re);
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		return estadias;
	}
	
	public boolean registrarReclamacao(String problema, RegistroEstadia estadia) {
		if (estadia == null || problema == null || problema.trim().isEmpty()) {
	        return false;
	    }
		
		Problema reclamacao = new Problema();
		reclamacao.setidProblema(null);
		reclamacao.setDescricaoProblema(problema);
        reclamacao.setDataHoraProblema(LocalDateTime.now());
        reclamacao.setEstadia(estadia); 
        reclamacao.setStatusProblema("PENDENTE");
        
        ReclamacaoDAO dao = new ReclamacaoDAO(); 
        return dao.inserirReclamacaoBanco(reclamacao);
	}
}
