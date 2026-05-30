package dao;

import model.Multa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

import banco.dbConnection;

public class MultaDAO {
	
	public void inserirMultasNoBanco(ArrayList<Multa> multas) {
		
		try {
			Connection conexao = dbConnection.getConnection();
			
			for(int i = 0; i < multas.size(); i++) {
				String sql = "{CALL inserirMultas(?,?,?,?,?,?)}";
				PreparedStatement stmt = conexao.prepareCall(sql);
				stmt.setInt(1, multas.get(i).getEstadia().getIdEstadia());
				stmt.setString(2, multas.get(i).getCliente().getCpfCliente());
				stmt.setString(3, multas.get(i).getVeiculo().getPlacaVeiculo());
				stmt.setDouble(4, multas.get(i).getValorMulta());
				stmt.setTimestamp(5, Timestamp.valueOf(multas.get(i).getHoraMulta()));
				stmt.setString(6, multas.get(i).getMotivoMulta());
				
				stmt.execute();
			}			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
