package rushhour;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

import org.w3c.dom.Node;

import rushhourtesting.IllegalMoveException;
//ALAN these imports are not resolving for some reason.
//my lsp could just be bugging tho
import rushhourtesting.RushHour;
//import rushhourtesting.Car;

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
		//private Map<String, Node> visited = new HashMap<>();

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

	private void solve(RushHour game, String outputPath) { //by Alan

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

			//for car in cars 
			for(RushHour.Car car : current.cars.values()){
				char name = car.name;
				int[] directions;

				if (car.dir == RushHour.HORIZONTAL) {
					directions = new int[] {RushHour.LEFT, RushHour.RIGHT};
				} 
				else {
					directions = new int[] {RushHour.UP, RushHour.DOWN};
				}

				char[] directionNames = {'U','D','L','R'};

				for(int direction : directions){
					int dist = 1;
					while(current.canMove(car, direction, dist)){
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

						dist++;
					}
				}
			}
				//move cars
				//Hello,
				// for each car move in either direction, use checkLegalMove() and checkUniqueState() 
				// if both functions return true add to queue, else return (base case?)
		}
		System.out.println("Queue emptied without solving. Total popped: " + popped);
	}


	

		public static void main(String[] args) throws FileNotFoundException {
			//Board board = new Board(args[0]); my thingy
			Solver solver = new Solver();

			// ACUTAL BOARD
			//RushHour game = new RushHour(args[0]);

			// TESTING ONLY
			RushHour game = new RushHour("src/boards/A01.txt");

			// Use "solution.sol" for testing instead of args[1]
		 	solver.solve(game, args[1]);
		}

	}

