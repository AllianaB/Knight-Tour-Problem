
public class knightTour {


	private int[][] Matrix;
	private int[] xMoves = {2,1,-1,-2,-2,-1,1,2};
	private int[] yMoves = {1,2,2,1,-1,-2,-2,-1};
	
	public knightTour() {
		//board size
		this.Matrix = new int[8][8];
		initializeBoard();
	}
	public void print (int num){
		System.out.println("Click on the next to proceed:");
		System.out.println("Possible Knight Movements: " + num);

	}

	public void print (double num){
		System.out.println("You are out of moves.");
		System.out.println("Possible Knight Movement: "+ num);
	}
	

	public int[][] solveTour(int x, int y) {

		Matrix[x][y] = 1;
		if(solve(2,x,y)) {
			printSolution();
		}
		else {
			System.out.println("No solution.");
		}
		
		return Matrix;
	}
	private void initializeBoard() {
		for(int i=0; i<8; i++) {
			for(int j=0; j<8; j++) {

				Matrix[i][j] = Integer.MIN_VALUE;
			}
		}
	}

	private boolean isStepValid(int x, int y) {

		if(x<0 || x>=8) {
			return false;
		}

		if(y<0 || y>=8) {
			return false;
		}

		if(Matrix[x][y]!=Integer.MIN_VALUE) {
			return false;
		}

		return true;

	}
	private boolean solve(int stepCount, int x, int y) {
		if(stepCount == 8*8+1) {
			return true;
		}
		for(int i=0; i<8; i++) {
			int nextX = x + xMoves[i];
			int nextY = y + yMoves[i];

			if(isStepValid(nextX, nextY)) {
				Matrix[nextX][nextY] = stepCount;
				if(solve(stepCount+1, nextX, nextY)) {
					return true;
				}
				

				Matrix[nextX][nextY] = Integer.MIN_VALUE;
			}
		}
		return false;
	}
	
	
	private void printSolution() {
		System.out.println("Path draft: ");
		for(int i=0; i<8; i++) {
			for(int j=0; j<8; j++) {
				System.out.print(Matrix[i][j] + " ");
			}
			System.out.println();
		}
	}


	
}
