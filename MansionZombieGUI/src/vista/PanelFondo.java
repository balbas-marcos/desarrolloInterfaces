package vista;


import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Alumno Mañana
 */
public class PanelFondo extends JPanel {

    private final Image imagen;

    public PanelFondo() {
        this("/img/fondo_pantalla_inicio.png");
    }

    public PanelFondo(String rutaRecurso) {
        URL url = getClass().getResource(rutaRecurso);
        this.imagen = (url != null) ? new ImageIcon(url).getImage() : null;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagen != null) {
            g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
        }
    }

}
