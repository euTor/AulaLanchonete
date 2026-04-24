package Teste;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JList;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.JButton;

public class AulaY extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AulaY frame = new AulaY();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AulaY() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Faça seu pedido: ");
		lblTitulo.setFont(new Font("Onyx", Font.PLAIN, 31));
		lblTitulo.setBounds(87, 22, 137, 37);
		contentPane.add(lblTitulo);
		
		JLabel lblLanche = new JLabel("Lanche:");
		lblLanche.setFont(new Font("Onyx", Font.PLAIN, 23));
		lblLanche.setBounds(20, 86, 57, 25);
		contentPane.add(lblLanche);
		
		JComboBox comboBoxLanche = new JComboBox();
		comboBoxLanche.setModel(new DefaultComboBoxModel(new String[] {"", "X-Burguer", "X-Frango", "X-Bacon"}));
		comboBoxLanche.setBounds(87, 91, 130, 22);
		contentPane.add(comboBoxLanche);
		
		JLabel lblImgBurguer = new JLabel("");
		lblImgBurguer.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-hamburger-64.png"));
		lblImgBurguer.setBounds(10, 11, 64, 61);
		contentPane.add(lblImgBurguer);
		
		JLabel lblTamanho = new JLabel("Tamanho:");
		lblTamanho.setFont(new Font("Onyx", Font.PLAIN, 23));
		lblTamanho.setBounds(20, 122, 57, 25);
		contentPane.add(lblTamanho);
		
		JRadioButton rdbtnSelecaoPequeno = new JRadioButton("Pequeno");
		rdbtnSelecaoPequeno.setBounds(97, 118, 80, 29);
		contentPane.add(rdbtnSelecaoPequeno);
		
		JLabel lblBebida = new JLabel("Bebida:");
		lblBebida.setFont(new Font("Onyx", Font.PLAIN, 23));
		lblBebida.setBounds(20, 160, 57, 25);
		contentPane.add(lblBebida);
		
		JComboBox comboBoxBebida = new JComboBox();
		comboBoxBebida.setModel(new DefaultComboBoxModel(new String[] {"", "Coca-Cola", "Fanta Laranja ", "Fanta Guarana ", "Chá "}));
		comboBoxBebida.setBounds(87, 165, 130, 22);
		contentPane.add(comboBoxBebida);
		
		JLabel lblAdicional = new JLabel("Adicional:");
		lblAdicional.setFont(new Font("Onyx", Font.PLAIN, 23));
		lblAdicional.setBounds(20, 204, 57, 25);
		contentPane.add(lblAdicional);
		
		JRadioButton rdbtnMedio = new JRadioButton("Médio");
		rdbtnMedio.setBounds(176, 118, 68, 29);
		contentPane.add(rdbtnMedio);
		
		JRadioButton rdbtnNewRadioButtonGrande = new JRadioButton("Grande");
		rdbtnNewRadioButtonGrande.setBounds(246, 118, 80, 29);
		contentPane.add(rdbtnNewRadioButtonGrande);
		
		JCheckBox chckbxSelecaoAdicional = new JCheckBox("Bacon");
		chckbxSelecaoAdicional.setBounds(97, 209, 71, 23);
		contentPane.add(chckbxSelecaoAdicional);
		
		JCheckBox chckbxCheddar = new JCheckBox("Cheddar");
		chckbxCheddar.setBounds(170, 209, 74, 23);
		contentPane.add(chckbxCheddar);
		
		JCheckBox chckbxCatupiry = new JCheckBox("Catupiry");
		chckbxCatupiry.setBounds(246, 209, 74, 23);
		contentPane.add(chckbxCatupiry);
		
		JButton btnNewButton = new JButton("Pedir");
		btnNewButton.setBounds(335, 227, 89, 23);
		contentPane.add(btnNewButton);

	}
}
