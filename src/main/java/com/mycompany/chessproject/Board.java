package com.mycompany.chessproject;
import java.util.ArrayList;

public class Board{
    static Object[][] board;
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
        char col = 'a';
        System.out.print("  ");
        for(int k = 0; k<8; k++){
            System.out.print(col + " ");
            col++;
        }
        System.out.println("");
            
        for (int i = 0; i <8; i++){
            
            char row = (char)(i+'1');
            System.out.print(row + " ");
            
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
            
            whitePieces[0]= new Rook('w','a','1');
            whitePieces[1]= new Rook('w','h','1');
            whitePieces[2]= new Knight('w','b','1');
            whitePieces[3]= new Knight('w','g','1');
            whitePieces[4]= new Bishop('w','c','1');
            whitePieces[5]= new Bishop('w','f','1');
            whitePieces[6]= new Queen('w','d','1');
            whitePieces[7]= new King('w','e','1');
            for (int i = 8; i<16;i++){
                char index = 'a';
                index+=(i-8);
                whitePieces[i]= new Pawn('w',index,'2');
            } 
        }
        if(c == 'b'){
            
            blackPieces[0]= new Rook('b','a','8');
            blackPieces[1]= new Rook('b','h','8');
            blackPieces[2]= new Knight('b','b','8');
            blackPieces[3]= new Knight('b','g','8');
            blackPieces[4]= new Bishop('b','c','8');
            blackPieces[5]= new Bishop('b','f','8');
            blackPieces[6]= new Queen('b','d','8');
            blackPieces[7]= new King('b','e','8');
            for (int i = 8; i<16;i++){
                char index = 'a';
                index+=(i-8);
                blackPieces[i]= new Pawn('b',index,'7');
            }
        }
    }
    public void setInitialPos(){
            for(int i = 0; i < 16; i++){
                int col = whitePieces[i].getColumn() -'a';
                int row = whitePieces[i].getRow() - '1';
                // y is the rows and x is the columns
                
                board[row][col] = whitePieces[i];
                
            }
            
            for(int i = 0; i < 16; i++){
                int col = blackPieces[i].getColumn() -'a';
                int row = blackPieces[i].getRow() - '1';
                
                
                board[row][col] = blackPieces[i];
            }
                
    }
    public static Object getPiece(String location){
        //suppose location is a2
        int col = location.charAt(0) - 'a';
        int row = location.charAt(1) - '1';
        if(board[row][col] instanceof Piece)
            return (Piece)board[row][col];
        else
            return null;
    }
    
    
    public ArrayList<String> getLegalMoves(String location) throws NullPointerException{
        ArrayList<String> legalMoves = new ArrayList<>();
        try{
            
            Piece p = (Piece)getPiece(location);
            if (getPiece(location)!=null){

                 legalMoves = p.getLegalMoves();
            }
            return legalMoves;
        }
        catch(NullPointerException e){
            System.out.println("There is no piece in that square!");
        }
        return legalMoves;
    }
    
    public void Move(String location, String location2){
        Piece p = (Piece)getPiece(location);
            if(getPiece(location)!=null){
                ArrayList<String> legalMoves = getLegalMoves(location);

                if(legalMoves.contains(location2)){
                    board[p.y-'1'][p.x-'a'] = null;
                    p.x = location2.charAt(0);
                    p.y = location2.charAt(1);
                    board[p.y-'1'][p.x-'a'] = p;
                    legalMoves.clear();
                }
                else{
                    System.out.println("This isn't a legal move!\n");
                }
        }
    }
    
    
}
