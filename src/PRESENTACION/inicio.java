package PRESENTACION;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class inicio extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textUsuarioField;
	private JTextField textContraseñaField_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					inicio frame = new inicio();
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
	public inicio() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(500, 500, 527, 346);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		//Imagen
		ImageIcon fondo = new ImageIcon(
			    getClass().getResource("fondo_sis.jpeg")
			);
		//Jpanel
		JPanel panel = new JPanel() {

		    @Override
		    protected void paintComponent(Graphics g) {

		        super.paintComponent(g);

		        g.drawImage(fondo.getImage(),
		                    0, 0, getWidth(), getHeight(), this);
		    }
		};
		panel.setBounds(0, 0, 513, 309);
		contentPane.add(panel);
		panel.setLayout(null);
		//Jlabel
		JLabel lblTituloLabel = new JLabel("QUERTY");
		lblTituloLabel.setFont(new Font("Stencil", Font.PLAIN, 22));
		lblTituloLabel.setBounds(199, 14, 103, 37);
		panel.add(lblTituloLabel);
		
		textUsuarioField = new JTextField();
		textUsuarioField.setBounds(176, 123, 141, 23);
		panel.add(textUsuarioField);
		textUsuarioField.setColumns(10);
		
		textContraseñaField_1 = new JTextField();
		textContraseñaField_1.setBounds(176, 178, 141, 23);
		panel.add(textContraseñaField_1);
		textContraseñaField_1.setColumns(10);
		// BOTONES
		JButton btnIngresarButton = new JButton("Ingresar al sistema");
		btnIngresarButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Menu Menu = new Menu();
	            Menu.setVisible(true);//en false la ventana sigue abierta pero no se ve
	            dispose();//cierra la ventana actual
			}
		});
		btnIngresarButton.setBounds(80, 226, 350, 37);
		panel.add(btnIngresarButton);

	}
}
