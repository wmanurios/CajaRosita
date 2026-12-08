package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ejercicio03 implements ActionListener {

	private JFrame frmSueldo;
	private JLabel lblNewLabel;
	private JTextField txtSueldo;
	private JButton btnProcesarSueldo;
	private JButton btnBorrarSueldo;
	private JScrollPane scrollPane;
	private JTextArea textAreaSueldo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio03 window = new Ejercicio03();
					window.frmSueldo.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio03() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmSueldo = new JFrame();
		frmSueldo.setTitle("Sueldo");
		frmSueldo.setBounds(100, 100, 450, 300);
		frmSueldo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSueldo.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Horas");
		lblNewLabel.setBounds(10, 11, 70, 14);
		frmSueldo.getContentPane().add(lblNewLabel);
		
		txtSueldo = new JTextField();
		txtSueldo.setBounds(71, 8, 127, 20);
		frmSueldo.getContentPane().add(txtSueldo);
		txtSueldo.setColumns(10);
		
		btnProcesarSueldo = new JButton("Procesar");
		btnProcesarSueldo.addActionListener(this);
		btnProcesarSueldo.setBounds(335, 7, 89, 23);
		frmSueldo.getContentPane().add(btnProcesarSueldo);
		
		btnBorrarSueldo = new JButton("Borrar");
		btnBorrarSueldo.addActionListener(this);
		btnBorrarSueldo.setBounds(335, 41, 89, 23);
		frmSueldo.getContentPane().add(btnBorrarSueldo);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 74, 414, 176);
		frmSueldo.getContentPane().add(scrollPane);
		
		textAreaSueldo = new JTextArea();
		scrollPane.setViewportView(textAreaSueldo);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrarSueldo) {
			do_btnBorrarSueldo_actionPerformed(e);
		}
		if (e.getSource() == btnProcesarSueldo) {
			do_btnProcesarSueldo_actionPerformed(e);
		}
	}
	protected  void do_btnProcesarSueldo_actionPerformed(ActionEvent e) {
		//Declaracion de variables
		int horas;
		double sueldo;

		//Entrada de datos
		horas = Integer.parseInt(txtSueldo.getText());

		//Proceso de calculo
		if (horas <= 48) {
			sueldo = horas*15;
		} else {
			sueldo = 48*15 + (horas-48)*20;
		}

		//Salida de resultados
		textAreaSueldo.setText("SU SUELDO ES: \n\n");
		textAreaSueldo.append("" + sueldo);

	}
	protected  void do_btnBorrarSueldo_actionPerformed(ActionEvent e) {
		
		   txtSueldo.setText("");
	       textAreaSueldo.setText("");
	       txtSueldo.requestFocus();
}
		
		
		
	}

