package com.mycompany.chessproject;

import java.util.ArrayList;

public class ChessProject {

    public static void main(String[] args) {
        Board board = new Board();
        //board.getBoard();
        ArrayList<String> legalMoves = new ArrayList<>(); 
        
        board.Move("b1","c3");

        board.getBoard();
        
    }
}
