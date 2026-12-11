/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio8;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 *
 * @author Alumno Mañana
 */
public class MyPanel extends JPanel {

    /**
     * @param args the command line arguments
     */
    Square square = new Square();

    public MyPanel() {
        setBorder(BorderFactory.createLineBorder(Color.black));
        setBackground(Color.pink);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int cod_tecla = e.getKeyCode();
                if (cod_tecla == KeyEvent.VK_A) {
                    //moveSquare()
                    moveSquare(square.getxPos() - 10, square.getyPos());
                }
                if (cod_tecla == KeyEvent.VK_D) {
                    //moveSquare()
                    moveSquare(square.getxPos() + 10, square.getyPos());
                }
                if (cod_tecla == KeyEvent.VK_W) {
                    //moveSquare()
                    moveSquare(square.getxPos(), square.getyPos() - 10);
                }
                if (cod_tecla == KeyEvent.VK_S) {
                    //moveSquare()
                    moveSquare(square.getxPos(), square.getyPos() + 10);
                }
            }

        });
    }

    private void moveSquare(int x, int y) {

       if ((square.getxPos()!=x) || (square.getyPos()!=y)) {

            // The square is moving, repaint background 
            // over the old square location. 
            repaint(square.getxPos() ,square.getyPos(),square.getWidth(),square.getHeight());

            // Update coordinates.
            square.setxPos(x);
            square.setyPos(y);

            // Repaint the square at the new location.
            repaint(square.getxPos(), square.getyPos(), 
                    square.getWidth(), 
                    square.getHeight());
        }
    }

    public Dimension getPreferredSize() {
        return new Dimension(250, 200);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        square.paintSquare(g);
    }

}
