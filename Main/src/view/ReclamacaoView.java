package view;

import controller.ReclamacaoController;
import model.Cliente;
import model.RegistroEstadia;
import model.Veiculo;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;

public class ReclamacaoView extends JFrame{
	
	private static final long serialVersionUID = 1L;
	
	private ReclamacaoController controller;
	private Cliente clienteLogado;
    
    private JComboBox<RegistroEstadia> cbEstadias;
    private JButton btnEnviar;

	
	public ReclamacaoView(Cliente cliente, Veiculo veiculo) {
		this.clienteLogado = cliente;
        this.controller = new ReclamacaoController();

		
		setTitle("Registrar Reclamação");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 500);
		
		JPanel panel = new JPanel();
		getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("FAÇA A SUA RECLAMAÇÃO");
		lblNewLabel.setBounds(65, 11, 300, 37);
		lblNewLabel.setFont(new Font("Arial", Font.BOLD, 22));
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Selecione a estadias:");
		lblNewLabel_1.setBounds(136, 62, 159, 37);
		lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 16));
		panel.add(lblNewLabel_1);
		
		cbEstadias = new JComboBox<>();
		cbEstadias.setBounds(65, 110, 300, 28);
		panel.add(cbEstadias);
		
		JLabel lblNewLabel_2 = new JLabel("Escreva sua reclamação:");
		lblNewLabel_2.setBounds(29, 175, 189, 25);
		lblNewLabel_2.setFont(new Font("Arial", Font.PLAIN, 15));
		panel.add(lblNewLabel_2);
		
		JButton btnEnviar = new JButton("Enviar Reclamação");
		btnEnviar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btnEnviar.setBounds(31, 407, 372, 28);
		btnEnviar.setFont(new Font("Arial", Font.PLAIN, 16));
		panel.add(btnEnviar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(31, 211, 372, 170);
		panel.add(scrollPane);
		
		JTextArea textReclamacao = new JTextArea();
		scrollPane.setViewportView(textReclamacao);
		
		
		
		btnEnviar.addActionListener(e -> {
		    RegistroEstadia estadiaSelecionada = (RegistroEstadia) cbEstadias.getSelectedItem();
		    String texto = textReclamacao.getText();

		    if (estadiaSelecionada == null) {
		        JOptionPane.showMessageDialog(this, "Por favor, escolha uma reserva");
		        return;
		    }

		    // Chama o controller e guarda a resposta (true/false)
		    boolean sucesso = controller.registrarReclamacao(texto, estadiaSelecionada);

		    if (sucesso) {
		        JOptionPane.showMessageDialog(this, "Reclamação registrada com sucesso!");
		        dispose(); 
		    } else {
		        JOptionPane.showMessageDialog(this, "Erro ao registrar. Verifique os campos.");
		    }
		});
		carregarEstadiasDoCliente();
	}
	
	private void carregarEstadiasDoCliente() {
        if (clienteLogado != null) {
            // Busca no banco através do Controller
            List<RegistroEstadia> lista = controller.consultarEstadia(clienteLogado);
            
            cbEstadias.removeAllItems(); // Limpa
            
            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhuma estadia encontrada para este veículo.");
                btnEnviar.setEnabled(false); // Bloqueia botão se não tem estadia
            } else {
                for (RegistroEstadia re : lista) {
                    cbEstadias.addItem(re); // Adiciona o objeto inteiro
                }
            }
        }
    }
	
	
	public static void main(String[] args) {
        EventQueue.invokeLater(() -> {

            Cliente c = new Cliente( "Fabio Henrique", "12598736234", "Vila Rio, 285 - GRU");
            Veiculo v = new Veiculo( "Renault Sandero 2004", "Vermelho", "Medio","CMU3492", c);
            
            ReclamacaoView frame = new ReclamacaoView(c, v);
            frame.setVisible(true);
        });
    }
}
