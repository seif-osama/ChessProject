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
public class Bishop extends Piece{

    public Bishop(char c,  char x, char y){
        super(c,x,y);
        if (c == 'b')
            notation = 'b';
        else if(c=='w')
            notation = 'B';
    }
    
    @Override
    public ArrayList<String> getLegalMoves(char x, char y){
        int col = x - 'a';
        int row = y - '1';
        
        int colcopy = col;
        int rowcopy = row;
        
        ArrayList<String> legalMoves = new ArrayList<>();
        
        while(col<7&&row<7){
            col++; row++;
            String s = "" + (char)(col+'a') + (char)(row+'1');
            if(Board.getPiece(s) instanceof Piece)
                break;
            legalMoves.add(s);
        }
        col = colcopy; row = rowcopy;
        while(col<7&&row>0){
            col++; row--;
            String s = "" + (char)(col+'a') + (char)(row+'1');
            if(Board.getPiece(s) instanceof Piece)
                break;
            legalMoves.add(s);
        }
        col = colcopy; row = rowcopy;
        while(col>0&&row<7){
            col--; row++;
            String s = "" + (char)(col+'a') + (char)(row+'1');
            if(Board.getPiece(s) instanceof Piece)
                break;
            legalMoves.add(s);
        }
        col = colcopy; row = rowcopy;
        while(col>0&&row>0){
            col--; row--;
            String s = "" + (char)(col+'a') + (char)(row+'1');
            if(Board.getPiece(s) instanceof Piece)
                break;
            
            legalMoves.add(s);
        }
        
        return legalMoves;
        
    }
    
    
    
    
}
