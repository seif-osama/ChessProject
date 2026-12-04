package com.mycompany.chessproject;

import java.util.ArrayList;

public class Rook extends Piece {
    public Rook(char c,  char x, char y){
        super(c,x,y);
        if (c == 'b')
            notation = 'r';
        else if(c=='w')
            notation = 'R';
    }
    
    @Override
    public ArrayList<String> getLegalMoves(char x, char y){
        ArrayList<String> legalMoves = new ArrayList<>();
        
        int col = x - 'a';
        int row = y - '1';
        
        int colcopy = col;
        int rowcopy = row;
        while(col<7){
            col++;
            String s = "" + (char)(col+'a') + (char)(row+'1');
            if(Board.getPiece(s) instanceof Piece)
                break;
            legalMoves.add(s);
        }
        col = colcopy; row = rowcopy;
        while(row>0){
            row--;
            String s = "" + (char)(col+'a') + (char)(row+'1');
            if(Board.getPiece(s) instanceof Piece)
                break;
            legalMoves.add(s);
        }
        col = colcopy; row = rowcopy;
        while(row<7){
            row++;
            String s = "" + (char)(col+'a') + (char)(row+'1');
            if(Board.getPiece(s) instanceof Piece)
                break;
            legalMoves.add(s);
        }
        col = colcopy; row = rowcopy;
        while(col>0){
            col--;
            String s = "" + (char)(col+'a') + (char)(row+'1');
            if(Board.getPiece(s) instanceof Piece)
                break;
            
            legalMoves.add(s);
        }
        
        return legalMoves;
    }
    
    
}
