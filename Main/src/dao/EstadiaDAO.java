package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import banco.dbConnection;
import model.Periodo;
import model.RegistroEstadia;

public class EstadiaDAO {
	
	
	public ResultSet buscarEstadiasBanco(Periodo periodo) {
		ResultSet rs = null;
		try{
			Connection conexao = dbConnection.getConnection();

			String sql = "{CALL consultarEstadias(?, ?)}";
			CallableStatement stmt = conexao.prepareCall(sql);
			
			stmt.setTimestamp(1, Timestamp.valueOf(periodo.getHorarioEntrada()));
			stmt.setTimestamp(2,  Timestamp.valueOf(periodo.getHorarioSaida()));
			rs = stmt.executeQuery();
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return rs;
		
	}
	
	public void inserirEstadiaBanco(RegistroEstadia estadia) {
		
		try {
			Connection conexao = dbConnection.getConnection();
			String sql = "{CALL inserirEstadias(?, ?, ?, ?, ?, ?, ?)}";
			CallableStatement stmt = conexao.prepareCall(sql);
			
			stmt.setString(1, estadia.getCliente().getCpfCliente());
			stmt.setString(2, estadia.getVeiculo().getPlacaVeiculo());
			stmt.setTimestamp(3, Timestamp.valueOf(estadia.getPeriodo().getHorarioEntrada()));
			stmt.setTimestamp(4, Timestamp.valueOf(estadia.getPeriodo().getHorarioSaida()));
			stmt.setDouble(5, estadia.getValorTotal());
			stmt.setInt(6, estadia.getHorasPagas());
			stmt.setInt(7, estadia.getHorasEfetivas());
			
			stmt.executeQuery();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	

}
