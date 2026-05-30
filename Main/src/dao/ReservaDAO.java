package dao;

import banco.dbConnection;
import model.Periodo;
import model.Reserva;
import java.sql.*;


public class ReservaDAO {

    public boolean verificarDisponibilidade(Periodo periodo) throws SQLException {

        String sql = "{CALL verificarDisponibilidadeVagas(?, ?)}";
        
        try {
        	Connection conn = dbConnection.getConnection();
            CallableStatement stmt = conn.prepareCall(sql);
             

            stmt.setTimestamp(1, Timestamp.valueOf(periodo.getHorarioEntrada()));
            stmt.setTimestamp(2, Timestamp.valueOf(periodo.getHorarioSaida()));
            
            ResultSet rs = stmt.executeQuery(); 
            
            if(rs.next()) {
                if(rs.getInt("Disponivel") != 1) return false;
            }

            
        }catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean inserirReserva(Reserva reserva) throws SQLException {
    	
        String sql = "{CALL inserirReserva(?,?,?,?)}";
        
        try { 
        	Connection conn = dbConnection.getConnection();
            CallableStatement stmt = conn.prepareCall(sql);

            stmt.setString(1, String.valueOf(reserva.getCliente().getCpfCliente()));
            stmt.setString(2, reserva.getVeiculo().getPlacaVeiculo());
            stmt.setTimestamp(3, Timestamp.valueOf(reserva.getPeriodo().getHorarioEntrada()));
            stmt.setTimestamp(4, Timestamp.valueOf(reserva.getPeriodo().getHorarioSaida()));
            stmt.execute();
            
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}