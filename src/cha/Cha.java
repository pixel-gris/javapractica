package cha;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class Cha extends JFrame {

    private final JLabel comentario = new JLabel("bienvenidos a formulario:");
    private final JLabel comentario1 = new JLabel("que hacen vagos");
    private final JLabel comentario2 = new JLabel("oeeeeee");
    private final JButton boton1 = new JButton("aceptar");

    public Cha() {
        setTitle("Formulario");
        setSize(400, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        // Sin esto el programa sigue corriendo aunque se cierre la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        comentario.setBounds(10, 20, 300, 30);
        comentario1.setBounds(10, 60, 300, 30);
        comentario2.setBounds(10, 80, 300, 30);
        boton1.setBounds(10, 110, 300, 30);   // en 100 quedaba encima del texto

        add(comentario);
        add(comentario1);
        add(comentario2);
        add(boton1);

        // Para que el botón haga algo, agregar aquí:
        // boton1.addActionListener(e -> ...);
    }

    public static void main(String[] args) {
        // Las ventanas de Swing se crean en su propio hilo
        SwingUtilities.invokeLater(() -> new Cha().setVisible(true));
    }
}
