package controller;

import dao.ReservaDAO;
import dao.EstadiaDAO;
import model.Reserva;
import model.RegistroEstadia;
//import model.Patio;
import model.Periodo;

import java.sql.SQLException;

public class ReservaController {

    private ReservaDAO reservaDAO;
    private EstadiaDAO estadiaDAO;
    // private Patio patio;

    public ReservaController() {
    	
        this.reservaDAO = new ReservaDAO();
        this.estadiaDAO = new EstadiaDAO();
        
    }
    public int calcularHoras(Periodo periodo) {
        if (periodo.getHorarioEntrada() == null || periodo.getHorarioSaida() == null) return 0;

        // Calcula a diferença em minutos
        long minutos = java.time.temporal.ChronoUnit.MINUTES.between(periodo.getHorarioEntrada(), periodo.getHorarioSaida());
        
        // Regra de estacionamento: Divisão por 60 e arredonda para cima
        // Ex: 65 minutos viram 2 horas
        int horas = (int) Math.ceil(minutos / 60.0);
        
        // Garante que cobra pelo menos 1 hora
        return Math.max(1, horas);
    }

    public boolean verificarDisponibilidade(Periodo periodo) {
        try {
            return reservaDAO.verificarDisponibilidade(periodo);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean realizarReserva(Reserva reserva) {
    	if(pagamentoRealizado()) {
            try {
            	if(reservaDAO.inserirReserva(reserva)) {
            		RegistroEstadia estadia = new RegistroEstadia(null, null, null, null, null, null, null, null);
            		
            		estadia.setIdEstadia(null);
            		estadia.setCliente(reserva.getCliente());
            		estadia.setVeiculo(reserva.getVeiculo());
            		estadia.setPeriodo(reserva.getPeriodo());
            		estadia.setValorTotal(reserva.getValorTotal());
            		estadia.setHorasPagas(reserva.getHorasPagas());
            		estadia.setHorasEfetivas(0);
            		estadia.setMulta(null);
            		          		
            		estadiaDAO.inserirEstadiaBanco(estadia);
            		
            		//patio.verificarDisponibilidadeVaga();
            		return true;
            	}              
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return false;
    	}
    	return false;
    }
    
    public double calcularPrecoReserva(Periodo periodo) {
        if (periodo.getHorarioEntrada() == null || periodo.getHorarioSaida() == null) return 0.0;

        long horas = java.time.temporal.ChronoUnit.HOURS.between(periodo.getHorarioEntrada(), periodo.getHorarioSaida());
        long dias = java.time.temporal.ChronoUnit.DAYS.between(periodo.getHorarioEntrada(), periodo.getHorarioSaida());
        if (horas < 1) horas = 1; 
        if (dias < 1) dias = 1;   
        
        boolean diaria = (horas >= 8); 
        
        double preco;
        
        if (diaria) {
            preco = (dias < 1 ? 1 : dias) * 40.00;
        } else {
            preco = ((horas - 1) * 4.00) + 10.00;
        }
        
        return preco;
    }
    
    public boolean pagamentoRealizado() {
    	//TEORICAMENTE FARIA CONTATO COM O TAF E RETORNARIA 
    	//FALSE CASO O PAGAMENTO NÃO FOSSE REALIZADO.
    	return true;
    }
    
    
}