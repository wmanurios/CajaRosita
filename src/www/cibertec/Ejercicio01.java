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

public class Ejercicio01 implements ActionListener {

	private JFrame frmTienda;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField txtPrecio;
	private JTextField txtCantidad;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio01 window = new Ejercicio01();
					window.frmTienda.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTienda = new JFrame();
		frmTienda.setTitle("Tienda");
		frmTienda.setBounds(100, 100, 450, 300);
		frmTienda.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTienda.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Precio");
		lblNewLabel.setBounds(10, 11, 64, 14);
		frmTienda.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 36, 64, 14);
		frmTienda.getContentPane().add(lblNewLabel_1);
		
		txtPrecio = new JTextField();
		txtPrecio.setBounds(59, 8, 86, 20);
		frmTienda.getContentPane().add(txtPrecio);
		txtPrecio.setColumns(10);
		
		txtCantidad = new JTextField();
		txtCantidad.setColumns(10);
		txtCantidad.setBounds(59, 36, 86, 20);
		frmTienda.getContentPane().add(txtCantidad);
		
		btnProcesar = new JButton("Gestionar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(335, 7, 89, 23);
		frmTienda.getContentPane().add(btnProcesar);
		
		btnBorrar = new JButton("Eliminar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(335, 32, 89, 23);
		frmTienda.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 61, 414, 189);
		frmTienda.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			do_btnBorrar_actionPerformed(e);
		}
		if (e.getSource() == btnProcesar) {
			do_btnProcesar_actionPerformed(e);
		}
	}
	protected void do_btnProcesar_actionPerformed(ActionEvent e) {
		
		// Declaracion de variables
		double precio, importeCompra, importeDescuento, importePagar;
        int cantidad;
		
		// Entrada de datos
		precio = Double.parseDouble(txtPrecio.getText());
		cantidad = Integer.parseInt(txtCantidad.getText());
		
		// Proceso de calculo 
		importeCompra = precio * cantidad;
		
		if(cantidad > 12) {
		    importeDescuento = importeCompra * 0.10;
		} else {
		importeDescuento = 0;
			
		}
		
		importePagar = importeCompra - importeDescuento;
		
		textArea.setText("SALIDA DE RESULTADO\n\n");
		textArea.append("Importe de compra : " + importeCompra + "\n");
		textArea.append("Importe de descuento : " + importeDescuento + "\n");
		textArea.append("Importe a pagar : " + importePagar);		
		// Salida de resultados
	}
	
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {
	
		txtPrecio.setText("");
		txtCantidad.setText("");
	    textArea.setText("");
		txtPrecio.requestFocus();
		
	}
}
