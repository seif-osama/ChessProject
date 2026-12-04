package com.mycompany.chessproject;

import java.util.ArrayList;

public class King extends Piece  {
    private final int[][] directions = {{0,-1},{0,1},{1,0},{-1,0},{1,1},{1,-1},{-1,1},{-1,-1}};
    public King(char c,  char x, char y){
        super(c,x,y);
        if (c == 'b')
            notation = 'k';
        else if(c=='w')
            notation = 'K';
    }
    
    @Override
    public ArrayList<String> getLegalMoves(char x, char y){
        ArrayList<String> legalMoves = new ArrayList<>();
        
        int col = x - 'a';
        int row = y - '1';
        
        int colcopy = col;
        int rowcopy = row;
        int i = 0;
        
        while(i<directions.length){
            int k = directions[i][0];
            int n = directions[i][1];
            col+=k;
            row+=n;
            addMove((char)(col+'a'), (char)(row+'1'), legalMoves);
            i++;
            col = colcopy;
            row = rowcopy;
        }
        
//        col++; row++;
//        addMove((char)(col+'a'),(char)(row+'1'), legalMoves);
//        
//        col++; row++;
//        addMove((char)(col+'a'),(char)(row+'1'), legalMoves);
//        col++; row++;
//        addMove((char)(col+'a'),(char)(row+'1'), legalMoves);
//        col++; row++;
//        addMove((char)(col+'a'),(char)(row+'1'), legalMoves);
//        col++; row++;
//        addMove((char)(col+'a'),(char)(row+'1'), legalMoves);
//        col++; row++;
//        addMove((char)(col+'a'),(char)(row+'1'), legalMoves);
        
        return legalMoves;
    }
    
    
}
