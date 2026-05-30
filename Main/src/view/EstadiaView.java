package view;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.toedter.calendar.JDateChooser;

import controller.EstadiaController;
import model.RegistroEstadia;
import model.Periodo;

import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.Color;

public class EstadiaView extends JFrame {

    private static final long serialVersionUID = 1L;

    // ------------------------ ATRIBUTOS -------------------------
    private List<RegistroEstadia> listaEstadias = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table_1;
    
    JPanel panelBtnBuscar = new JPanel();

    private JDateChooser data1;
    private JDateChooser data2;
    private JCheckBox chkboxExcederam;

    private final EstadiaController controller = new EstadiaController();

    // ------------------------ MAIN ------------------------------
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                EstadiaView frame = new EstadiaView();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    
    public EstadiaView() {
        setTitle("Gerenciamento de Estadias e Multas");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        //CÓDIGO CONFUSO DE BOTÕES
        
        JPanel panel = new JPanel(new GridLayout(3, 3, 0, 0));
        getContentPane().add(panel, BorderLayout.NORTH);
        JPanel panelDatas = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 5));

        JLabel lblPeriodo = new JLabel("Período Das Estadias");
        panelDatas.add(lblPeriodo);

        data1 = new JDateChooser();
        data1.setPreferredSize(new Dimension(130, 20));
        data1.setDate(new Date());
        panelDatas.add(data1);

        data2 = new JDateChooser();
        data2.setPreferredSize(new Dimension(130, 20));
        data2.setDate(new Date());
        panelDatas.add(data2);

        panel.add(panelDatas);

        JPanel panelCheck = new JPanel(new FlowLayout(FlowLayout.LEFT));
        chkboxExcederam = new JCheckBox("Excederam Tempo Limite");
        panelCheck.add(chkboxExcederam);

        panel.add(panelCheck);

        JPanel panelBtnBuscar = new JPanel();
        
        FlowLayout fl_panelInferior = new FlowLayout(FlowLayout.RIGHT);
        JPanel panelInferior = new JPanel(fl_panelInferior);
        getContentPane().add(panelInferior, BorderLayout.SOUTH);



    // TABELAA (AINDA NÃO ENTENDO :/  )
        
        tableModel = new DefaultTableModel(
                new Object[][]{},
                new String[]{"", "ID Estadia", "CLIENTE", "VEICULO", "DATA"}
        ) {
            Class<?>[] columnTypes = new Class[]{
                    Boolean.class, Object.class, Object.class, Object.class, Object.class
            };

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnTypes[columnIndex];
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 0;
            }
        };

        table_1 = new JTable(tableModel);
        table_1.setFont(new Font("Arial", Font.PLAIN, 14));
        table_1.setRowSelectionAllowed(false);
        
        table_1.getColumnModel().getColumn(0).setPreferredWidth(30); 
        table_1.getColumnModel().getColumn(0).setMaxWidth(30);
        
        JScrollPane scroll = new JScrollPane(table_1);
        getContentPane().add(scroll, BorderLayout.CENTER);

        
        // BOTÕES
        
        JButton btnBuscar = new JButton("BUSCAR");
        btnBuscar.setFont(new Font("Arial", Font.PLAIN, 17));
        panelBtnBuscar.add(btnBuscar);
        panel.add(panelBtnBuscar);

        JButton btnAplicar = new JButton("Aplicar Multa");
        btnAplicar.setBackground(new Color(255, 55, 55));
        btnAplicar.setForeground(new Color(0, 0, 0));
        btnAplicar.setFont(new Font("Arial", Font.PLAIN, 20));
        panelInferior.add(btnAplicar);
        

    
        btnBuscar.addActionListener(e -> {
        	
            LocalDateTime dataInicio = data1.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().with(LocalTime.MIN);
            LocalDateTime dataFim = data2.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().with(LocalTime.MAX);
            Periodo periodo = new Periodo(dataInicio, dataFim);
            boolean excedidas = chkboxExcederam.isSelected();

            listaEstadias = controller.consultarEstadias(periodo, excedidas);

            atualizarTabela();
        });

        btnAplicar.addActionListener(e -> {
        	
        	ArrayList<RegistroEstadia> selecionados = new ArrayList<>();

        for (int i = 0; i < table_1.getRowCount(); i++) {

            boolean marcado = Boolean.TRUE.equals(table_1.getValueAt(i, 0));

            if (marcado) {
                selecionados.add(listaEstadias.get(i));
            }
        }

        if (selecionados.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhuma estadia selecionada!");
            return;
        }

        controller.aplicarMultas(selecionados);
        JOptionPane.showMessageDialog(this, "Multas aplicadas com sucesso!");});
       }


    private void atualizarTabela() {

        tableModel.setRowCount(0);
        
     

        for (RegistroEstadia r : listaEstadias) {
            tableModel.addRow(new Object[]{
                    false,
                    r.getIdEstadia(),
                    r.getCliente().getCpfCliente(),
                    r.getVeiculo().getPlacaVeiculo(),
                    r.getPeriodo().getHorarioEntrada()
            });
        }
    }
}
