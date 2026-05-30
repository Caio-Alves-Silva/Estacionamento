package view;

import java.awt.EventQueue;

import javax.swing.*;
import java.awt.BorderLayout;
import com.toedter.calendar.JDateChooser;


import controller.ReservaController;
import model.Reserva;
import model.Vaga;
import model.Cliente;
import model.Periodo;
import model.Veiculo;

import java.awt.Font;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.awt.Color;

public class ReservaView extends JFrame{
	
private static final long serialVersionUID = 1L;

	private Boolean horarioEscolhido;
	private LocalDateTime dataInicio;
	private LocalDateTime dataFinal;
	@SuppressWarnings("unused")
	private Cliente cliente;
	@SuppressWarnings("unused")
	private Veiculo veiculo;
	
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
            try {
                ReservaView frame = new ReservaView();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
	}
	
	public ReservaView() {	
		
		// ------------ BAGUNÇA DE BOTÕES ------------------
		
		setTitle("Realizar Reserva");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 300);
		
		JPanel panel = new JPanel();
		getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Entrada:");
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 24));
		lblNewLabel.setBounds(10, 41, 96, 18);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Saída:");
		lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 24));
		lblNewLabel_1.setBounds(10, 83, 96, 18);
		panel.add(lblNewLabel_1);
		
		JButton btnDisponibilidade = new JButton("Verificar Disponibilidade");
		btnDisponibilidade.setFont(new Font("Arial", Font.PLAIN, 16));
		btnDisponibilidade.setBounds(76, 129, 293, 27);
		panel.add(btnDisponibilidade);
		
		JLabel lblValor = new JLabel("R$ 0,00");
		lblValor.setForeground(new Color(0, 0, 0));
		lblValor.setFont(new Font("Arial", Font.PLAIN, 30));
		lblValor.setBounds(35, 194, 155, 41);
		panel.add(lblValor);

		
		JButton btnReserva = new JButton("REALIZAR RESERVA");
		btnReserva.setFont(new Font("Arial", Font.PLAIN, 16));
		btnReserva.setBounds(200, 194, 215, 41);
		panel.add(btnReserva);
		
		JDateChooser dataEntrada = new JDateChooser();
		dataEntrada.setBounds(112, 41, 150, 18);
		panel.add(dataEntrada);
		
		JDateChooser dataSaida = new JDateChooser();
		dataSaida.setBounds(112, 83, 150, 20);
		panel.add(dataSaida);
		
		JComboBox<String> cbHoraInicio = new JComboBox();
		cbHoraInicio.setFont(new Font("Arial", Font.PLAIN, 12));
		cbHoraInicio.setBounds(286, 41, 64, 18);
		panel.add(cbHoraInicio);
		
		JComboBox<String> cbHoraFim = new JComboBox();
		cbHoraFim.setFont(new Font("Arial", Font.PLAIN, 12));
		cbHoraFim.setBounds(286, 85, 64, 18);
		panel.add(cbHoraFim);
		
		//--------------- PARTE DO CÓDIGO REAL ------------------
		
		ReservaController controller = new ReservaController();
		Periodo p = new Periodo(null, null);
		Vaga va = new Vaga(null, null, null);
		Cliente c = new Cliente("Fabio Henrique","12598736234", "Vila Rio, 285 - GRU");
		Veiculo vi = new Veiculo("Renault Sandero 2004", "Vermelho","CMU3492", "Medio", c);
		
		//SUBSTITUI OS DADOS DO CLIENTE COM LOGIN ATIVO (JÁ QUE ESSE CASO DE USO NÃO FOI IMPLEMENTADO)
		Reserva reserva = new Reserva(null, p, va, "ATIVA", 0.0, 0, c, vi);
		

		
		//PREENCHE O CAMPO DOS HORÁRIOS
		 for (int h = 0; h < 24; h++) {
	            String hora = String.format("%02d:00", h);
	            cbHoraInicio.addItem(hora);
	            cbHoraFim.addItem(hora);
		 }
		 
		 //PREÇO DINÂMICO

		 
		 
		 //DEFINE AS AÇÕES
		 btnDisponibilidade.addActionListener( e -> {
	        dataInicio = getLocalDateTime(dataEntrada, cbHoraInicio);
	        dataFinal = getLocalDateTime(dataSaida, cbHoraFim);
	        p.setHorarioEntrada(dataInicio);
	        p.setHorarioSaida(dataFinal);


			
			if(controller.verificarDisponibilidade(p)) {
				lblValor.setText(String.format("R$%.2f", controller.calcularPrecoReserva(p)));
				lblValor.setForeground(Color.green);
	            JOptionPane.showMessageDialog(this, "Horário disponível para reserva! :)");
	            horarioEscolhido = true;
			}else {
				lblValor.setText("R$0,00");
				JOptionPane.showMessageDialog(this, "Horário Indisponível! :(");
				horarioEscolhido = false;
			}


		 });
		 
		 btnReserva.addActionListener(e -> {
			 if(!horarioEscolhido) {
				 JOptionPane.showMessageDialog(this, "Por favor, escolha o horário da Reserva!");
			 }else {
				 reserva.setPeriodo(p);
				 reserva.setValorTotal(controller.calcularPrecoReserva(p));
				 reserva.setHorasPagas(controller.calcularHoras(p));
				 controller.realizarReserva(reserva);
				 JOptionPane.showMessageDialog(this, "Reserva realizada com sucesso!");
			 }
			 
		 });
		 
		 
	}

	public LocalDateTime getLocalDateTime(JDateChooser dateChooser, JComboBox<String> comboHora) {
	    Date date = dateChooser.getDate();
	    if (date == null) return null;

	    LocalDate localDate = date.toInstant()
	            .atZone(ZoneId.systemDefault())
	            .toLocalDate();

	    String horaString = comboHora.getSelectedItem().toString();
	    LocalTime localTime = LocalTime.parse(horaString); 

	    return LocalDateTime.of(localDate, localTime);
	}

}
