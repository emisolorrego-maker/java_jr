package dia7_GUI;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JButton;

public class LoginFrom {
	public LoginFrom(){
		JFrame ventana = new JFrame();
		ventana.setTitle("Formulario de Login");
		ventana.setSize(400,300);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setResizable(false);
		ventana.setLayout(new GridLayout(3,1));
		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(0,1));
		JLabel usuario = new JLabel();
		usuario.setText("Usuario: ");
		JTextField tUsuario = new JTextField();
		JLabel contrasenha = new JLabel();
		contrasenha.setText("contraseña: ");
		JTextField tcontrasenha = new JTextField();
		JButton bIngresar = new JButton("Acceder");
		Color bg = new Color(0,209,217);
		bIngresar.setBackground(bg);
		
		bIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = tUsuario.getText();
                String password = tcontrasenha.getText();
                String mensaje = "";
                int tipo;

                if (usuario.equals("admin") && password.equals("12345")) {
                    mensaje = "Acceso correcto";
                    tipo = 1;
                } else {
                    mensaje = "Acceso incorrecto";
                    tipo = 0;
                }
                JOptionPane.showMessageDialog(ventana, mensaje, "Mensaje: ", tipo);
            }
		});
	

		panel.add(usuario);
		panel.add(tUsuario);
		panel.add(contrasenha);
		panel.add(tcontrasenha);
		panel.add(bIngresar);
		ventana.add(panel);
		ventana.setVisible(true);
		
	}
public static void main(String[] args) {
	new LoginFrom();
	
}
}
