/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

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
    private final int CELL_SIZE = 20;
    Snake snake = new Snake();
    Apple apple = new Apple();

    public MyPanel() {
        setBorder(BorderFactory.createLineBorder(Color.black));
        setBackground(Color.decode("#95c799"));
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int cod_tecla = e.getKeyCode();
                if (cod_tecla == KeyEvent.VK_A && snake.getxPos() >= 4) {
                    //moveSnake()
                    moveSnake(snake.getxPos() - 20, snake.getyPos());
                }
                if (cod_tecla == KeyEvent.VK_D && snake.getxPos() <= getWidth() - snake.getWidth() - 7) {
                    //moveSnake()
                    moveSnake(snake.getxPos() + 20, snake.getyPos());
                }
                if (cod_tecla == KeyEvent.VK_W && snake.getyPos() >= 7) {
                    //moveSnake()
                    moveSnake(snake.getxPos(), snake.getyPos() - 20);
                }
                if (cod_tecla == KeyEvent.VK_S && snake.getyPos() <= getHeight() - snake.getHeight() - 4) {
                    //moveSnake()
                    moveSnake(snake.getxPos(), snake.getyPos() + 20);
                }
            }

        });
    }

    private void moveSnake(int x, int y) {

        if ((snake.getxPos() != x) || (snake.getyPos() != y)) {

            // The snake is moving, repaint background 
            // over the old snake location. 
            repaint(snake.getxPos(), snake.getyPos(), snake.getWidth(), snake.getHeight());

            // Update coordinates.
            snake.setxPos(x);
            snake.setyPos(y);

            // Repaint the snake at the new location.
            repaint(snake.getxPos(), snake.getyPos(),
                    snake.getWidth(),
                    snake.getHeight());
            eat();
        }
    }

    private void eat() {
        if (snake.getxPos() == apple.getxPos() && snake.getyPos() == apple.getyPos()) {
            System.out.println("eateando");
        }
    }

    public Dimension getPreferredSize() {
        return new Dimension(250, 200);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int y = 0; y < getHeight(); y += CELL_SIZE) {
            for (int x = 0; x < getWidth(); x += CELL_SIZE) {
                if ((x / CELL_SIZE + y / CELL_SIZE) % 2 == 0) {
                    g.setColor(Color.decode("#95c799")); // Verde claro
                } else {
                    g.setColor(Color.decode("#86bc8a")); // Verde un poco más oscuro
                }
                g.fillRect(x, y, CELL_SIZE, CELL_SIZE);
            }
        }

        snake.paintSquare(g);
        apple.paintSquare(g);
    }

}
