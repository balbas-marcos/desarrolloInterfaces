
import java.awt.Color;
import java.awt.Graphics;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Alumno Mañana
 */
public class Apple {

    private int xPos = 80;
    private int yPos = 80;
    private int width = 20;
    private int height = 20;

    public int getxPos() {
        return xPos;
    }

    public void setxPos(int xPos) {
        this.xPos = xPos;
    }

    public int getyPos() {
        return yPos;
    }

    public void setyPos(int yPos) {
        this.yPos = yPos;
    }

    public int getwidth() {
        return width;
    }

    public void setwidth(int widht) {
        this.width = widht;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void paintSquare(Graphics g) {
        g.setColor(Color.decode("#ac0505"));
        g.fillRect(xPos, yPos, width, height);
    }

}
