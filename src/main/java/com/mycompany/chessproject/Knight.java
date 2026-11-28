package com.mycompany.chessproject;

import java.util.ArrayList;

public class Knight extends Piece  {

    public Knight(char c,  char x, char y){
        super(c,x,y);
        if (c == 'b')
            notation = 'n';
        else if(c=='w')
            notation = 'N';
    }
    
    @Override
    public ArrayList<String> getLegalMoves(char x, char y){
        int col = x - 'a';
        int row = y - '1';
        
        
        int colcopy = col;
        int rowcopy = row;
        ArrayList<String> legalMoves = new ArrayList<>();
        //String[] places = new String[8];
        
        row-=2; col--;
        legalMoves.add("" + (char)(col+'a') + (char)(row+'1'));
        col = colcopy; row = rowcopy;
        
        row-=2; col++;
        legalMoves.add("" + (char)(col+'a') + (char)(row+'1'));
        col = colcopy; row = rowcopy;
        
        row+=2; col--;
        legalMoves.add("" + (char)(col+'a') + (char)(row+'1'));
        col = colcopy; row = rowcopy;
        
        row+=2; col++;
        legalMoves.add("" + (char)(col+'a') + (char)(row+'1'));
        col = colcopy; row = rowcopy;
        
        col+=2; row--;
        legalMoves.add("" + (char)(col+'a') + (char)(row+'1'));
        col = colcopy; row = rowcopy;
        
        col+=2; row++;
        legalMoves.add("" + (char)(col+'a') + (char)(row+'1'));
        col = colcopy; row = rowcopy;
        
        col-=2; row--;
        legalMoves.add("" + (char)(col+'a') + (char)(row+'1'));
        col = colcopy; row = rowcopy;
        
        col-=2; row++;
        legalMoves.add("" + (char)(col+'a') + (char)(row+'1'));
        
        
        for(int i = 0; i < legalMoves.size(); i++){
            String s = legalMoves.get(i);
            if(s.charAt(0)>'h'|| s.charAt(0)<'a' || s.charAt(1)>'8' || s.charAt(1) <'1'){
                legalMoves.remove(i);
                i--;
                
                continue;
            }
            
            Object o = Board.getPiece(legalMoves.get(i));
            if(o instanceof Piece){
                if(((Piece)o).color == color){
                    legalMoves.remove(i);
                    i--;
                }
            }
            
            
        }
        
        return legalMoves;
    }
}
