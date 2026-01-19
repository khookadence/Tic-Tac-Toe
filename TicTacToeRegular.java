package code;
import java.util.Scanner;

public class TicTacToeRegular {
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
	/*	
		int x = ((number-1)/3);
		int y = ((number -1)%3);
		
		if(array[x][y] == ' ' && array[x][y] == number && number > 0 && number < 10)
			array[x][y] = replacement;
	*/	
		
		for(int x = 0; x < array.length; x ++) {
			for(int y = 0; y < array.length; y ++) {
				num ++;
				if(position == num && array[x][y] == 0) {
					array[x][y] = replacement;
					System.out.print(array[x][y]);
				}				
				else if(array[x][y] == 0)
					System.out.print(array[x][y] + num);
				else
					System.out.print(array[x][y]);
				
				if(y < 2) {
					System.out.print(" | ");
				}
				else
					System.out.println();
					
			}
			if(num != 9)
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
	
	public static int checkImminentWin(char[][]array, char symbol) {
		int symbolCount = 0;
		int spaceCount = 0;
		
		//checking horizontal row
		for(int x = 0; x < 3; x ++) { 
			symbolCount = 0;
			spaceCount = 0;
			for(int y = 0; y < 3; y ++) {
				if(array[x][y] == symbol)
					symbolCount ++;
				else if(array[x][y] == 0)
					spaceCount ++;
			}
			
			if(symbolCount == 2 && spaceCount == 1) {
				for(int y = 0; y < 3; y ++) {
					if(array[x][y] == 0)
						return 3*x+y+1;
				}
			}
		}
		
		//checking vertical columns
		for(int y = 0; y < 3; y ++) { 
			symbolCount = 0;
			spaceCount = 0;
			for(int x = 0; x < 3; x ++) {
				if(array[x][y] == symbol)
					symbolCount ++;
				else if(array[x][y] == 0)
					spaceCount ++;
			}
			
			if(symbolCount == 2 && spaceCount == 1) {
				for(int x = 0; x < 3; x ++) {
					if(array[x][y] == 0)
						return 3*x+y+1;
				}
			}
		}
		
		//checking diagonally
		symbolCount = 0;
		spaceCount = 0;
		for(int x = 0; x < 3; x ++) {
			if(array[x][x] == symbol)
				symbolCount ++;
			else if(array[x][x] == 0)
				spaceCount ++;
		}
		if(symbolCount == 2 && spaceCount == 1) {
			for(int x = 0; x < 3; x ++) {
				if(array[x][x] == 0)
					return 4*x+1;
			}
		}
		
		symbolCount = 0;
		spaceCount = 0;
		for(int x = 0; x < 3; x ++) {
			if(array[x][2-x] == symbol)
				symbolCount ++;
			else if(array[x][2 - x] == 0)
				spaceCount ++;
		}
		if(symbolCount == 2 && spaceCount == 1) {
			for(int x = 0; x < 3; x ++) {
				if(array[x][2 - x] == 0)
					return 2*x + 3;
			}
		}
		
		return 0;
	}

	
	public static void computerTurn(char[][]array, char computerSymbol, char playerSymbol) {
/*		1. check for imminent win (if there is one, then they fill that remaining spot)
		2. check for imminent loss (if there is one, then they block)
		3. check is there is a full grid
		4. Generate random number
		5. Check to see if position at that number is already taken (if it is, repeat steps 3-4)
		6. Replace that position with computer symbol
*/		int position = 0;;
		boolean gameWon = false;
		System.out.println("\nComputer's turn");
		position = checkImminentWin(array, computerSymbol);
		//System.out.println(position);
		if(position == 0) {
			position = checkImminentWin(array, playerSymbol);
			//System.out.println(position);
		}
		if(position == 0) {
			do {
				position = (int)(Math.random()* 9 + 1);
			}while(checkIfOccupied(array, position) == true);
		}
		replace(array, position, computerSymbol);
			
	}
	
	public static void AIMove(char[][]array, char symbol) {
		int resultForO = checkImminentWin(array, 'O');
		int resultForX = checkImminentWin(array, 'X');
		
		int x = (resultForX - 1)/3;
		int y = (resultForO - 1)%3;
	}
	

//	public static void display(char[][]array) {
//		
//		for(int x = 0; x < array.length; x ++) {
//			for(int y = 0; y < array.length; y ++) {
//				if(array[x][y] == 'O' || array[x][y] == 'X')
//					System.out.println(array[x][y]);
//				else
//					System.out.print(array[x][y] + " ");
//				
//				if(y < 2)
//					System.out.print("| ");
//				else
//					System.out.println();
//			}
//			
//			if(x < 2)
//				System.out.println("---------");
//		}
//	}

	public static void main(String[] args) {
		String playAgain = "";
		
		do {
			Scanner input = new Scanner(System.in);
			char[][] grid = new char[3][3];
			int menuChoice = 0, choice = 0;
			boolean gameWon = false, fullGrid = false;
			char playerReplacement, computerReplacement, player2Replacement;
			
			do {
				System.out.println("1. Single Player        2. Multiplayer ");
				menuChoice = input.nextInt();
			}while(menuChoice < 1 || menuChoice > 2);
			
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
			if(menuChoice == 1)
				System.out.println("     Player: " + playerReplacement + "         Computer: " + computerReplacement);
			else if(menuChoice == 2)
				System.out.println("     Player 1: " + playerReplacement + "        Player 2: " + player2Replacement);
			System.out.println();
			populateGrid(grid);
			System.out.println();
			
			if(menuChoice == 1) { // player v computer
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
			}
			
			if(menuChoice == 2) { // player v player
				do {
					fullGrid = isGridFull(grid);
					System.out.println("Full Grid? " + fullGrid);
					
					if(gameWon == false && fullGrid == false) {
						do{
							System.out.println("Player " + playerReplacement + " where would you like to go?");
							System.out.println("Select a position on the grid that is unoccupied: ");
							choice = input.nextInt();
							
							if(checkIfOccupied(grid, choice) == true) {
								System.out.println("This position is occupied. Please select another");
								choice = 0;
							}
						
						}while(choice < 1 || choice > 9);
						replace(grid, choice, playerReplacement);
						
						gameWon = checkWin(grid, playerReplacement);
						if(gameWon == true)
							System.out.println("Player " + playerReplacement + " won!!!");
					}
						
					if(gameWon == false && fullGrid == false) {
						do{
							System.out.println("Player " + player2Replacement + " where would you like to go?");
							System.out.println("Select a position on the grid that is unoccupied: ");
							choice = input.nextInt();
							
							if(checkIfOccupied(grid, choice) == true) {
								System.out.println("This position is occupied. Please select another");
								choice = 0;
							}
						
						}while(choice < 1 || choice > 9);
						replace(grid, choice, player2Replacement);
						
						gameWon = checkWin(grid, player2Replacement);
						if(gameWon == true)
							System.out.println("Player " + player2Replacement + " won!!!");
					}
					
					fullGrid = isGridFull(grid);
					if(gameWon == false && fullGrid == true) {
						System.out.println("You tied!");
					}
						
				}while(gameWon == false);
			}

			System.out.println("Would you like to play again? [yes/no] ");
			playAgain = input.next();
	
		}while(playAgain.equals("yes"));			

	}

}
