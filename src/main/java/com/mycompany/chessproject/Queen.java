package com.mycompany.chessproject;

import java.util.ArrayList;

public class Queen extends Piece  {
    public Queen(char c,  char x, char y){
        super(c,x,y);
        if (c == 'b')
            notation = 'q';
        else if(c=='w')
            notation = 'Q';
            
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
        
        
        
        // ========================= Bishop Copy =======================
        
        
        col = colcopy; row = rowcopy;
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
