/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chessproject;

/**
 *
 * @author seifg
 */
public class Pawn extends Piece  {

    public Pawn(char c,  char x, char y){
        super(c,x,y);
        if (c == 'b')
            notation = 'p';
        else if(c=='w')
            notation = 'P';
    }
}
