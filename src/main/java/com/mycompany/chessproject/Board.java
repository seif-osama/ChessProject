package com.mycompany.chessproject;

public class Board {
    private Object[][] board;
    Piece[] whitePieces;
    Piece[] blackPieces;
    public Board(){
        board = new Object[8][8];
        whitePieces = new Piece[16];
        blackPieces = new Piece[16];
        setInitialPieces('w');
        setInitialPieces('b');
        setInitialPos();
    }
    
    public void getBoard(){
        for (int i = 0; i < 8; i++){
            for(int j=0; j<8; j++){ 
                if(board[i][j] instanceof Piece)
                    System.out.print(((Piece)board[i][j]).getNotation() + " ");
                else
                    System.out.print(". ");
                    
            }
            System.out.println("");
            
        }
        
    }
    public void setInitialPieces(char c){
        if(c == 'w'){
            
            whitePieces[0]= new Rook('w','a','8');
            whitePieces[1]= new Rook('w','h','8');
            whitePieces[2]= new Knight('w','b','8');
            whitePieces[3]= new Knight('w','g','8');
            whitePieces[4]= new Bishop('w','c','8');
            whitePieces[5]= new Bishop('w','f','8');
            whitePieces[6]= new Queen('w','d','8');
            whitePieces[7]= new King('w','e','8');
            for (int i = 8; i<16;i++){
                char index = 'a';
                index+=(i-8);
                whitePieces[i]= new Pawn('w',index,'7');
            } 
        }
        if(c == 'b'){
            
            blackPieces[0]= new Rook('b','a','1');
            blackPieces[1]= new Rook('b','h','1');
            blackPieces[2]= new Knight('b','b','1');
            blackPieces[3]= new Knight('b','g','1');
            blackPieces[4]= new Bishop('b','c','1');
            blackPieces[5]= new Bishop('b','f','1');
            blackPieces[6]= new Queen('b','d','1');
            blackPieces[7]= new King('b','e','1');
            for (int i = 8; i<16;i++){
                char index = 'a';
                index+=(i-8);
                blackPieces[i]= new Pawn('b',index,'2');
            }
        }
    }
    public void setInitialPos(){
            for(int i = 0; i < 16; i++){
                int xPos = whitePieces[i].getX() -'a';
                int yPos = whitePieces[i].getY() - '0';
                // y is the rows and x is the columns
                
                board[yPos -1][xPos] = whitePieces[i];
                
            }
            
            for(int i = 0; i < 16; i++){
                int xPos = blackPieces[i].getX() -'a';
                int yPos = blackPieces[i].getY() - '0';
                
                
                board[yPos-1][xPos] = blackPieces[i];
            }
                
    }
}
