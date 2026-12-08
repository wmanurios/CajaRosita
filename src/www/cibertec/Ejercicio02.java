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

public class Ejercicio02 implements ActionListener {

	private JFrame frmTramos;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField txtPrecioTramo;
	private JTextField txtCantidadTramo;
	private JButton btnProcesarTramo;
	private JButton btnBorrarTramo;
	private JScrollPane scrollPane;
	private JTextArea textAreaTramo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio02 window = new Ejercicio02();
					window.frmTramos.setVisible(true);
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
		frmTramos = new JFrame();
		frmTramos.setTitle("Tramos");
		frmTramos.setBounds(100, 100, 450, 300);
		frmTramos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTramos.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Precio");
		lblNewLabel.setBounds(10, 11, 62, 14);
		frmTramos.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 42, 62, 14);
		frmTramos.getContentPane().add(lblNewLabel_1);
		
		txtPrecioTramo = new JTextField();
		txtPrecioTramo.setBounds(78, 8, 86, 20);
		frmTramos.getContentPane().add(txtPrecioTramo);
		txtPrecioTramo.setColumns(10);
		
		txtCantidadTramo = new JTextField();
		txtCantidadTramo.setBounds(78, 39, 86, 20);
		frmTramos.getContentPane().add(txtCantidadTramo);
		txtCantidadTramo.setColumns(10);
		
		btnProcesarTramo = new JButton("Procesar");
		btnProcesarTramo.addActionListener(this);
		btnProcesarTramo.setBounds(335, 7, 89, 23);
		frmTramos.getContentPane().add(btnProcesarTramo);
		
		btnBorrarTramo = new JButton("Borrar");
		btnBorrarTramo.addActionListener(this);
		btnBorrarTramo.setBounds(335, 38, 89, 23);
		frmTramos.getContentPane().add(btnBorrarTramo);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 67, 414, 194);
		frmTramos.getContentPane().add(scrollPane);
		
		textAreaTramo = new JTextArea();
		scrollPane.setViewportView(textAreaTramo);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrarTramo) {
			do_btnBorrarTramo_actionPerformed(e);
		}
		if (e.getSource() == btnProcesarTramo) {
			do_btnProcesarTramo_actionPerformed(e);
		}
	}
	protected  void do_btnProcesarTramo_actionPerformed(ActionEvent e) {
		
		// Declaración de variables
				double precio, importeCompra, importeDescuento, importePagar;
				int cantidad;

				// Entrada de datos
				precio = Double.parseDouble(txtPrecioTramo.getText());
				cantidad = Integer.parseInt(txtCantidadTramo.getText());

				// Proceso de calculo
				importeCompra = precio * cantidad;
				
				if(importeCompra >= 500) {
					importeDescuento = importeCompra * 0.12;
				} else if(importeCompra >= 100 && importeCompra < 500) {
					importeDescuento = importeCompra * 0.05;
				} else {
					importeDescuento = 0;
				}
				
				importePagar = importeCompra - importeDescuento;

				// Salida de resultados
				textAreaTramo.setText("SALIDA DE RESULTADOS \n\n");
				textAreaTramo.append("El importe de compra es " + importeCompra + "\n");
				textAreaTramo.append("El importe de descuento es " + importeDescuento + "\n");
				textAreaTramo.append("El importe a pagar es " + importePagar);
		
		
	}
	protected void do_btnBorrarTramo_actionPerformed(ActionEvent e) {
		       txtPrecioTramo.setText("");
		       txtCantidadTramo.setText("");
		       textAreaTramo.setText("");
		       txtPrecioTramo.requestFocus();
	}
}
