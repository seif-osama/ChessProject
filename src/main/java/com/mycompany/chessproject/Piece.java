/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 *Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chessproject;

import java.util.ArrayList;

/**
 *
 * @author seifg
 */
abstract public class Piece {
    protected char color;
    protected char x;
    protected char y;
    char notation;
    
    public Piece(char c, char x, char y){
        this.color = c;
        this.x = x;
        this.y =y;
    }
    
    public char getColumn(){
        return x;
    }
    public char getRow(){
        return y;
    }
    public char getNotation(){
        return notation;
    }
    
    public abstract ArrayList<String> getLegalMoves(char x, char y);
}
