package com.mycompany.chessproject;

import java.util.ArrayList;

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
    public ArrayList<String> getLegalMoves(){
        int col = x - 'a';
        int row = y - '1';
       
        if(moved==true){
            if(color=='w')
                row++;
            else if (color=='b')
                row--;
            
            
            addMove((char)(col+'a'), (char)(row+'1'));
        }
        else{
            if(color=='w'){
                row++;
                addMove((char)(col+'a'), (char)(row+'1'));
                row++;
                addMove((char)(col+'a'), (char)(row+'1'));
            }
            else if(color == 'b'){
                row--;
                addMove((char)(col+'a'), (char)(row+'1'));
                row--;
                addMove((char)(col+'a'), (char)(row+'1'));
            }
            
            
        }
        return legalMoves;
    }
    
    
    
}
