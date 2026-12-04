/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chessproject;

import java.util.ArrayList;

/**
 *
 * @author seifg
 */
public class Pawn extends Piece  {
    
    boolean moved;
    
    public Pawn(char c,  char x, char y){
        super(c,x,y);
        if (c == 'b')
            notation = 'p';
        else if(c=='w')
            notation = 'P';
    }
    
    @Override
    public ArrayList<String> getLegalMoves(char x, char y){
        int col = x - 'a';
        int row = y - '1';
        
        
        
        ArrayList<String> legalMoves = new ArrayList<>();
        
        if(moved==true){
            if(color=='w')
                row--;
            else if (color=='b')
                row++;
            
            
            String s = "" + (char)(col+'a') + (char)(row+'1');
            if(!(Board.getPiece(s) instanceof Piece))
                legalMoves.add(s);
        }
        else{
            if(color=='w'){
                row--;
                String s = "" + (char)(col+'a') + (char)(row+'1');
                if(!(Board.getPiece(s) instanceof Piece))
                    legalMoves.add(s);
                row--;
                s = "" + (char)(col+'a') + (char)(row+'1');
                if(!(Board.getPiece(s) instanceof Piece))
                    legalMoves.add(s);
            }
            else if(color == 'b'){
                row++;
                String s = "" + (char)(col+'a') + (char)(row+'1');
                if(!(Board.getPiece(s) instanceof Piece))
                    legalMoves.add(s);
                row++;
                s = "" + (char)(col+'a') + (char)(row+'1');
                if(!(Board.getPiece(s) instanceof Piece))
                    legalMoves.add(s);
            }
            
            
        }
        return legalMoves;
    }
}
