package rushhour;

import java.io.FileNotFoundException;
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
		private Queue<RushHour> stateQueue = new LinkedList<>();
		//private Map<String, Node> visited = new HashMap<>();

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
		stateHistory.add(hash);
		return true;
	}

	private void solve(RushHour game) { //by Alan

		// Add initial starting board, idk what the file should be 
		// this could be something you do, it's probably just reading the assignment
		// I'm lazy tho

		this.stateQueue.add(game);
		//make sure to mark it as visited


		while(!stateQueue.isEmpty()) {
			
			RushHour current = stateQueue.remove(); //remove the board and enqeue all boards attainable from 1 move that havent been added yet

			if(current.isSolved()){
				//rebuild path and write the moves and return it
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
							stateQueue.add(next);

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
	}


	

	public static void main(String[] args) throws FileNotFoundException {
		//Board board = new Board(args[0]); my thingy

		RushHour game = new RushHour(args[0]);
		//solve(game);
	}

	}

