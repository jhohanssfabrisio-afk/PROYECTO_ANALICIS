package PRESENTACION;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;
import java.awt.Dimension;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.SwingConstants;
import java.awt.Color;

public class Index extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Index frame = new Index();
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
	public Index() {
		//IMAGEN
		ImageIcon fondo_sis = new ImageIcon(Index.class.getResource("fondo_sis.jpeg"));/*LEE MAS INGLESS!!! SE LEE SOLO aunque en resumen es que
		usamos el index ocmo punto de referencia en dodne buscaremos nuestro archivo y de alli usaremos getresourse para obtenerlo y usarlo con el nombre que le dimos*/
		//Salida de el programa o el frame
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//Toolkit no sayuda a saber datos de un grafico
		Toolkit herramienta = Toolkit.getDefaultToolkit();
		Dimension pantalla_general = herramienta.getScreenSize();
		int ancho = pantalla_general.width;
		int alto = pantalla_general.height;
	    // Variables de posición y tamaño
	    int x = (int)(ancho * 0.33);
	    int y = (int)(alto * 0.31);
	    
		setBounds((int)(ancho*0.35),(int)(alto*0.35),740,490);//Funciona ocmo un metodo estatico, este moto es para usarse en la propia clase
		
		contentPane = new JPanel();//creamos como si fuera un int pero aplicado a el index un jpanel que pertenece a este con el nombre de content pane
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));//bordes de el jpanel
		
		setContentPane(contentPane);//fase final de la creacion de un punto principal de edicion 
		contentPane.setLayout(null);//habilitacion a donde poner en especifico las coas de el programa en pantalla ,si fuera a ser por java ponemos new FlowLayaout
		
		JPanel contenido = new JPanel() {//Creacion del jpanel-contenido
			//VAMOS A SOBRESCRIBIR el como se presenta el jpanel en si para que cargue un diferente tipo de estructura ya con nuestra imagen

		    @Override
		    protected void paintComponent(Graphics g) {

		        super.paintComponent(g);

		        g.drawImage(fondo_sis.getImage(),
		                    0, 0, 726, 453, this);
		    }
		};//jpanel para el contenido general botones etc
		
		contenido.setBounds(0, 0, 726, 453);
		contentPane.add(contenido);
		contenido.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("DVEAR");
		lblNewLabel.setForeground(new Color(128, 128, 192));
		lblNewLabel.setFont(new Font("MS UI Gothic", Font.BOLD | Font.ITALIC, 36));
		lblNewLabel.setBounds(241, 14, 136, 44);
		contenido.add(lblNewLabel);

	}
}
