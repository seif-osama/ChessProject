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
        ArrayList<String> legalMoves = new ArrayList<>();
        return legalMoves;
    }
}
