package rushhour;

import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Queue;

//ALAN these imports are not resolving for some reason.
//my lsp could just be bugging tho
import rushhourtesting.RushHour;
import rushhourtesting.Car;

public class Solver
{
		Queue<RushHour> stateQueue;

		// O(1) to add and check
		HashSet<String> stateHistory;

	/*
	 * Made by Tavin
	 * @returns true if the board state passed in has not yet been visited, otherwise false
	 */
	private boolean checkUniqueState(RushHour board) {
		String hash = board.getBoardStateHash();
		if(stateHistory.contains(hash)) {
			return false;
		}
		return true;
	}

	private void solve() {

		// Add initial starting board, idk what the file should be 
		// ALAN this could be something you do, it's probably just reading the assignment
		// I'm lazy tho
		this.stateQueue.add(new RushHour(""));


		boolean solved = false;
		while(!solved) {
			//for car in cars 
			RushHour checkingState = stateQueue.remove();
			for(RushHour.Car cars : checkingState.cars.values()) {
				//move cars
			}
		}
	}


	//Hello Alan,
	// for each car move in either direction, use checkLegalMove() and checkUniqueState() 
	// if both functions return true add to queue, else return (base case?);

	public static void main(String[] args) throws FileNotFoundException {
		//Board board = new Board(args[0]);
	}

}
