package rushhour;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import rushhourtesting.IllegalMoveException;
import rushhourtesting.RushHour;


public class Solver
{

		private static class State {
    	RushHour board;
    	ArrayList<String> moves;

    	State(RushHour board, ArrayList<String> moves) {
        	this.board = board;
        	this.moves = moves;
    	}
	}
		private Queue<State> stateQueue = new LinkedList<>();

		// O(1) to add and check
		HashSet<String> stateHistory = new HashSet<>();


	/*
	 * Made by Tavin
	 * @returns true if the board state passed in has not yet been visited, otherwise false
	 */
	private boolean checkUniqueState(RushHour board) {
		String hash = board.getBoardStateHash();
		if(stateHistory.contains(hash)) {
			return false;
		}
		stateHistory.add(hash);
		return true;
	}

	/*
	* Algorithm made by Alan returns the moves needed to solve the given puzzle
	* File writing by Tavin
	*/

	private void solve(RushHour game, String outputPath) { 

		this.stateQueue.add(new State(game, new ArrayList<>()));
		int popped = 0;

		//Forgeting this part was very frustrating
		String startHash = game.getBoardStateHash();
		stateHistory.add(startHash);

		while(!stateQueue.isEmpty()) {			
			State currentState = stateQueue.remove(); //remove the board and enqeue all boards attainable from 1 move that havent been added yet
			RushHour current = currentState.board;

			popped++;

			if(current.isSolved()){
				Path path = Path.of(outputPath);

				try {
					//Clear file
					Files.writeString(path,	"");

					// Creates the file if it doesn't exist, or overwrites it if it does
					for(String str : currentState.moves) {
						Files.writeString(
							path,
							str + System.lineSeparator(),
							StandardOpenOption.CREATE,
							// Don't overite the file
							StandardOpenOption.APPEND
						);
					}
        } catch (IOException e) {
            e.printStackTrace();
        }

				return;
			}

			
			for(RushHour.Car car : current.cars.values()){ //for car in cars 
				char name = car.name;
				int[] directions;

				if (car.dir == RushHour.HORIZONTAL) {
					directions = new int[] {RushHour.LEFT, RushHour.RIGHT};
				} 
				else {
					directions = new int[] {RushHour.UP, RushHour.DOWN};
				}

				char[] directionNames = {'U','D','L','R'};

				for(int direction : directions){  //check both directions
					int dist = 1;
					while(current.canMove(car, direction, dist)){ //go as far as possible in each direction
						RushHour next = new RushHour(current);
						try {
								next.makeMove(name, direction, dist);
						} catch (IllegalMoveException e) {
								throw new RuntimeException(e); 
						}

						if(checkUniqueState(next)){
							ArrayList<String> nextMoves = new ArrayList<>(currentState.moves); //if the board is unique then make a new state object
							nextMoves.add("" + car.name + directionNames[direction] + dist); //add the move that was made

							State nextState = new State(next, nextMoves);

							stateQueue.add(nextState);
							System.out.println("Added new state");
						}

						dist++; //will keep increasing the distance each time until the car is blocked in that direction. 
					}
				}
			}
		}
		System.out.println("Queue emptied without solving. Total popped: " + popped);
	}


	
		public static void main(String[] args) throws FileNotFoundException {
			Solver solver = new Solver();

			// ACUTAL BOARD
			RushHour game = new RushHour(args[0]);

			// TESTING ONLY
			//RushHour game = new RushHour("CMPT-225/src/boards/A05.txt");
			
			// Use "solution.sol" for testing instead of args[1]
		 	solver.solve(game, args[1]);
		}

	}

