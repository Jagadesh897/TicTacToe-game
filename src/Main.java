
import java.util.*;
import  java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static char[][] board;
    private static  int n;
    private static char currentPlayer;
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter your a size of the Grid n X n matrix:");
        n = scan.nextInt();

        board = new char[n][n];
        currentPlayer = 'x';
        int moves = 0 ;
        boolean gamewon = false;
        intializeboard();
        while(moves < n * n && !gamewon){
            printBoard();
            System.out.print("Please enter your move in row and column:");
            int x = scan.nextInt();
            int y = scan.nextInt();
            if(isvalidmove(x,y)){
                board[x][y] = currentPlayer;
                moves++;
                if(Checkwin(x,y)){
                    gamewon = true;
                    printBoard();
                    System.out.print("The " + currentPlayer + " is won the match congrats");

                }else{
                    currentPlayer = (currentPlayer == 'x') ? 'o' : 'x';
                }

            }else{
                System.out.print("Please Enter a Correct Value");
                System.out.println();
            }
        }
        if(!gamewon){
            printBoard();
            System.out.print("The game is draw");
        }


    }

    private static  void intializeboard(){
        for(int i= 0 ; i < n;i++){
            for(int j = 0; j < n; j ++){
                board[i][j] = '-';
            }
        }
    }
    private static void printBoard(){
        System.out.print("The current board is");
        System.out.println(" ");
        for(int i= 0 ; i < n;i++){
            for(int j = 0; j < n; j ++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println("");
        }
    }
    private static boolean isvalidmove(int row,int col){
        return row >= 0 && row < n && col >= 0 && col < n && board[row][col] != 'x' && board[row][col] != 'o';
    }
    private static boolean Checkwin(int row , int col){
        return checkrow(row,col) || checkcol(row,col) || checkdiagonal(row,col);
    }
    private static boolean checkrow(int row,int col){
        for(int i = 0 ; i < n ; i++){
            if (board[i][col] != currentPlayer){
                return false;
            }
        }
        return true;
    }
    private static boolean checkcol(int row,int col){
        for(int i = 0 ; i < n ; i++){
            if (board[row][i] != currentPlayer){
                return false;
            }
        }
        return true;
    }

    private static boolean checkdiagonal(int row ,int col){
        boolean dia1 = true,dia2 = true;
        for(int i = 0 ; i < n ; i++){
            if (board[i][i] != currentPlayer){
                dia1 = false;
            }
            if (board[i][n - i -1] != currentPlayer){
                dia2 = false;
            }

        }
        return dia1 || dia2;
    }

}