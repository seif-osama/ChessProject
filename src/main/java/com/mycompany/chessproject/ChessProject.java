package com.mycompany.chessproject;

import java.util.ArrayList;

public class ChessProject {

    public static void main(String[] args) {
        Board board = new Board();
        //board.getBoard();
        ArrayList<String> legalMoves = new ArrayList<>();
        legalMoves = board.getLegalMoves("e1");
        for(int i = 0; i < legalMoves.size(); i++)
            System.out.println(legalMoves.get(i));
    }
}
