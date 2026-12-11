/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio8;

import java.awt.Color;
import java.awt.Graphics;

/**
 *
 * @author Alumno Mañana
 */
public class Square {
    private int xPos = 50;
    private int yPos = 50;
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

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
    
    
    public void paintSquare (Graphics g){
        g.setColor(Color.blue);
        g.fillRect(xPos, yPos, width, height);
    }
}
