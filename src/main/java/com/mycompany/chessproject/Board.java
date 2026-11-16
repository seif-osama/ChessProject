package com.mycompany.chessproject;

public class Board {
    private int[][] size;
    public Board(){
        size = new int[8][8];
    }
    
    public void getBoard(){
        for (int i = 0; i < 8; i++){
            for(int j=0; j<8; j++)
                System.out.print(size[i][j]);
            System.out.println("");
        }
        
    }
}
