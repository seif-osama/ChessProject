/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 *Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chessproject;

import java.util.ArrayList;

abstract public class Piece {
    protected char color;
    protected char x;
    protected char y;
    char notation;
    ArrayList<String> legalMoves;
    
    public Piece(char c, char x, char y){
        this.color = c;
        this.x = x;
        this.y =y;
        legalMoves = new ArrayList<String>();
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
    
    public char getColor(){ return color;}
    
    public abstract ArrayList<String> getLegalMoves();
    
    public void addMove(char x, char y){
        if (x >= 'a' && x <= 'h' && y >= '1' && y <= '8') {
            String s = "" + x + y;
            Piece p = (Piece)Board.getPiece(s);
            if(p == null || p.color != color)
                legalMoves.add(s);
        }
    }
    
    
}
