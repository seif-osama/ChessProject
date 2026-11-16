/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chessproject;

/**
 *
 * @author seifg
 */
public class Rook extends Piece {
    public Rook(char c,  char x, char y){
        super(c,x,y);
        if (c == 'b')
            notation = 'r';
        else if(c=='w')
            notation = 'R';
    }
}
