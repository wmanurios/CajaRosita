package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ejercicio02 implements ActionListener {

	private JFrame frmLibreriaByManu;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JScrollPane scrollPane;
	private JTextArea textArea;
	private JButton btnNewButton;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio02 window = new Ejercicio02();
					window.frmLibreriaByManu.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmLibreriaByManu = new JFrame();
		frmLibreriaByManu.setTitle("Libreria By Manu");
		frmLibreriaByManu.setBounds(100, 100, 450, 300);
		frmLibreriaByManu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLibreriaByManu.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Marca");
		lblNewLabel.setBounds(10, 11, 46, 14);
		frmLibreriaByManu.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 46, 68, 14);
		frmLibreriaByManu.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Standford", "Alpha", "Justus", "Loro"}));
		comboBox.setBounds(88, 7, 132, 22);
		frmLibreriaByManu.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(88, 43, 132, 20);
		frmLibreriaByManu.getContentPane().add(textField);
		textField.setColumns(10);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 74, 414, 176);
		frmLibreriaByManu.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(335, 7, 89, 23);
		frmLibreriaByManu.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Desaparecer");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setBounds(335, 42, 89, 23);
		frmLibreriaByManu.getContentPane().add(btnNewButton_1);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton_1) {
			do_btnNewButton_1_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	protected static void do_btnNewButton_actionPerformed(ActionEvent e) {
	}
	protected static void do_btnNewButton_1_actionPerformed(ActionEvent e) {
	}
}
