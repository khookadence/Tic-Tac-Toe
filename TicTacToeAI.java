package code;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class TicTacToeAI {
	
	public static void populateGrid(char[][]array) {
		int num = 1;
		for(int x = 0; x < array.length; x ++) {
			for(int y = 0; y < array.length; y ++) {
				System.out.print(array[x][y] + num++);
				if(y < 2) {
					System.out.print(" | ");
				}
				else
					System.out.println();				
			}
			if(num-1 != 9)
				System.out.println("---------");
		}
	}
	
	public static int getPosition(char[][]array, char symbol) {
		Scanner input = new Scanner(System.in);
		int choice = 0;		
		do {
			System.out.println("Player " + symbol + ", where would you like to go?");
			System.out.println("Select a position on the grid that is unoccupied: ");
			choice = input.nextInt();
		}while(choice < 1 || choice > 9);
		return choice;	
	}
	
	
	public static void replace(char[][] array, int position, char replacement) {
		int num = 0;
		for(int x = 0; x < array.length; x ++) {
			for(int y = 0; y < array.length; y ++) {
				num ++;
				if(position == num && array[x][y] == 0) {
					array[x][y] = replacement;
//					System.out.print(array[x][y]);
				}				
//				else if(array[x][y] == 0)
//					System.out.print(array[x][y] + num);
//				else
//					System.out.print(array[x][y]);
//				
//				if(y < 2) {
//					System.out.print(" | ");
//				}
//				else
//					System.out.println();
					
			}
//			if(num != 9)
//				System.out.println("---------");
		}
		
	}
	
	public static void displayGrid(char[][]array) {
		int num = 0;
		for(int x = 0; x < array.length; x ++) {
			for(int y = 0; y < array.length; y ++) {
				num ++;
				if(array[x][y] == 0)
					System.out.print(array[x][y] + num);
				else
					System.out.print(array[x][y]);
				if(y < 2) {
					System.out.print(" | ");
				}
				else
					System.out.println();				
			}
			if(num-1 != 9)
				System.out.println("---------");
		}
		
	}
	
	public static boolean checkWin(char[][]array, char symbol) {
		//checking rows and columns
		for(int i = 0; i < 3; i++) {
			if((array[i][0] == symbol && array[i][1] == symbol && array[i][2] == symbol) || 
					(array[0][i] == symbol && array[1][i] == symbol && array[2][i] == symbol))
				return true;
		}
		
		//checking diagonals
		if((array[0][0] == symbol && array[1][1] == symbol && array[2][2] == symbol) || 
				(array[0][2] == symbol && array[1][1] == symbol && array[2][0] == symbol))
			return true;
		
		return false;
	}
	

	public static boolean checkIfOccupied(char[][]array, int number) {
		int x = ((number-1)/3);
		int y = ((number -1)%3);
		if(array[x][y] != 0) {
			return true;
		}			
		else
			return false;
	}
	
	public static boolean isGridFull(char[][] array) {
		for(int x = 0; x < array.length; x ++) {
			for(int y = 0; y < array.length; y ++) {
				if(array[x][y] == 0)
					return false;
			}
		}		
		return true;
	}
	public static int getPosition(int xPos, int yPos) {
		if(xPos == 0 && yPos == 0) {
			return 1;
		}
		else if(xPos == 0 && yPos == 1) {
			return 2;
		}
		else if(xPos == 0 && yPos == 2) {
			return 3;
		}
		else if(xPos == 1 && yPos == 0) {
			return 4;
		}
		else if(xPos == 1 && yPos == 1) {
			return 5;
		}
		else if(xPos == 1 && yPos == 2) {
			return 6;
		}
		else if(xPos == 2 && yPos == 0) {
			return 7;
		}
		else if(xPos == 2 && yPos == 1) {
			return 8;
		}
		else if(xPos == 2 && yPos == 2) {
			return 9;
		}
		return 0;
	}
	
	public static char[][] copyBoard(char[][]array){
		char[][] copy = new char[3][3];
		for(int x = 0; x < 3; x ++) {
			for(int y = 0; y < 3; y ++) {
				copy[x][y] = array[x][y];
			}
		}
		return copy;
	}
	
	public static void aiMove(char[][] array, char playerSymbol, char computerSymbol) {
		//AI check for win
		for(int x = 0; x < 3; x ++) {
			for(int y = 0; y < 3; y ++) {
				if(array[x][y] == 0) {
					char[][] tempBoard = copyBoard(array);
					int position = getPosition(x,y);
					replace(tempBoard, position, computerSymbol);
					//array[x][y] = computerSymbol;
					if(checkWin(tempBoard, computerSymbol)) {
						replace(array, position, computerSymbol);
						return;
					}
					array[x][y] = 0;
					
				}
			}
		}
		
		//AI check for player win
		for(int x = 0; x < 3; x ++) {
			for(int y = 0; y < 3; y++) {
				if(array[x][y] == 0) {
					char[][] tempBoard = copyBoard(array);
					int position = getPosition(x,y);
					replace(tempBoard, position, playerSymbol);
					//array[x][y] = playerSymbol;
					if(checkWin(tempBoard, playerSymbol)) {
						replace(array, position, computerSymbol);
						//array[x][y] = computerSymbol;
						return;
					}
					array[x][y] = 0;
				}
			}
		}
		
		//taking centre if available
		if(array[1][1] == 0) {
			replace(array, 5, computerSymbol);
			return;
		}
		
		//take corners if available
		int[][] corners = {{0,0}, {0,2}, {2,0}, {2,2}};
		Collections.shuffle(Arrays.asList(corners));
		for(int[]corner : corners) {
			int x = corner[0];
			int y = corner[1];
			if(array[x][y] == 0) {
				int position = getPosition(x,y);
				replace(array, position, computerSymbol);
				//array[x][y] = computerSymbol;
				return;
			}
		}
		
		//edges
		int[][] edges = {{0,1}, {1,0}, {1,2}, {2,1}};
		Collections.shuffle(Arrays.asList(edges));
		for(int[]edge : edges) {
			int x = edge[0];
			int y = edge[1];
			if(array[x][y] == 0) {
				int position = getPosition(x,y);
				replace(array, position, computerSymbol);
				//array[x][y] = computerSymbol;
				return;
			}
		}
		
	}
	
	public static void computerTurn(char[][]array, char computerSymbol, char playerSymbol) {
				int position = 0;;
				boolean gameWon = false;
				System.out.println("\nComputer's turn");
				aiMove(array, playerSymbol, computerSymbol);
				displayGrid(array);
	}
	
	public static void main(String[] args) {
String playAgain = "";
		
		do {
			Scanner input = new Scanner(System.in);
			char[][] grid = new char[3][3];
			int menuChoice = 0, choice = 0;
			boolean gameWon = false, fullGrid = false;
			char playerReplacement, computerReplacement, player2Replacement;
			
			do {
				System.out.println("Player 1: Choose your symbol [X/O]: ");
				playerReplacement = input.next().charAt(0);
				if(playerReplacement == 'X') {
					computerReplacement = 'O';
					player2Replacement = 'O';
				}
				else {
					computerReplacement = 'X';
					player2Replacement = 'X';
				}
					
			}while(playerReplacement != 'X' && playerReplacement != 'O');
			
			System.out.println("             Tic Tac Toe");
			System.out.println("========================================");
			System.out.println("     Player: " + playerReplacement + "         Computer: " + computerReplacement);
			System.out.println();
			populateGrid(grid);
			System.out.println();
			
			do {
				fullGrid = isGridFull(grid);
				System.out.println("Full Grid? " + fullGrid);
				
				if(gameWon == false && fullGrid == false) {	//player turn
					do {
						choice = getPosition(grid, playerReplacement);
						if(checkIfOccupied(grid, choice) == true)
							System.out.println("This position is occupied.");
					}while(checkIfOccupied(grid, choice) == true);
					replace(grid, choice, playerReplacement);
					displayGrid(grid);
					
					gameWon = checkWin(grid, playerReplacement);
					if(gameWon == true)
						System.out.println("Player " + playerReplacement + " won!!!");
				}
					
				
				if(gameWon == false && fullGrid == false) { //computer turn
					computerTurn(grid, computerReplacement, playerReplacement);
					gameWon = checkWin(grid, computerReplacement);
					if(gameWon == true)
						System.out.println("Computer won!!!");
				}
				
				fullGrid = isGridFull(grid);
				if(gameWon == false && fullGrid == true) {
					System.out.println("You tied!");
				}
					
			}while(gameWon == false && fullGrid == false);
			
			
			System.out.println("Would you like to play again? [yes/no] ");
			playAgain = input.next();
	
		}while(playAgain.equals("yes"));
	}

}
