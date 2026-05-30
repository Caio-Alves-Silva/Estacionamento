package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import banco.dbConnection;
import model.Cliente;
import model.Problema;

public class ReclamacaoDAO {
	
	public ResultSet buscarEstadiasCliente(Cliente cliente) {
		ResultSet rs = null;
		String sql = "{CALL consultarEstadiasCliente(?)}";

		
		try {
			Connection conexao = dbConnection.getConnection();
			CallableStatement stmt = conexao.prepareCall(sql);
			
			stmt.setString(1, cliente.getCpfCliente());
			rs = stmt.executeQuery();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		return rs;
		
	}
	
	public boolean inserirReclamacaoBanco(Problema reclamacao) {
		String sql = "{CALL inserirProblema(?,?,?,?)}";
		try {
			Connection conexao = dbConnection.getConnection();
			CallableStatement stmt = conexao.prepareCall(sql);
			
			// 1. ID da Estadia
	        stmt.setInt(1, reclamacao.getEstadia().getIdEstadia());
	        
	        // 2. Descrição do Problema
	        stmt.setString(2, reclamacao.getDescricaoProblema());
	        
	        // 3. Data e Hora (Convertendo LocalDateTime para Timestamp do SQL)
	        stmt.setTimestamp(3, Timestamp.valueOf(reclamacao.getDataHoraProblema()));
	        
	        // 4. Status
	        stmt.setString(4, reclamacao.getStatusProblema());
			
			//stmt.setInt(1,);
			stmt.execute();
			
			return true;
			
		}catch(SQLException e) {
			e.printStackTrace();
			return false;
		}		
	}

}
