package util.math;


/**
* This class implements several algorithms to solve the Matrix Chain
* Multiplication problem. The goal is to find the optimal way to parenthesize
* a chain of matrices so that the total number of scalar multiplications is minimized.
* 
* Matrix A[i] has dimensions chain[i-1] x chain[i] for i = 1 to n.
*/
public class MatrixChainMultiplication{
	
	
    /** Array containing the dimensions of the matrices. */
	private Integer[] chain;    
		
    /** Table to store the index of the optimal split point*/
    private int [][] splitPoints; 

   
    
    /**
     * Constructs a new MatrixChainMultiplication object with the given matrix dimensions.
     *
     * @param chain an array where matrix A[i] has dimensions chain[i-1] x chain[i]
     */
    public MatrixChainMultiplication(Integer[] chain){
		this.chain = chain;
		this.splitPoints = new int [chain.length][chain.length];
	}
    
    /**
     * Solves the matrix chain multiplication problem using the specified algorithm.
     *
     * @param algorithm the algorithm to use (Divide & Conquer, Dynamic Programming, Memoization)
     * @return an OptimalParenthesization object containing the minimum cost and the optimal parenthesization as a string
     */
    public OptimalParenthesization matrixChainMultiplication(MatrixChainMultAlgorithm algorithm){
		int cost = 0;
		switch (algorithm) {
			case DIVIDEANDCONQUER:
		    	 cost = divideAndConquerMCM(chain,1,chain.length-1);
		    	 break;
  		    case DYNAMICPROGRAMMING:
  		    	  cost = dynamicProgrammingMCM(chain);
  		    	  break;
  		    case MEMOIZATION:
                // Uncomment when memoized version is implemented
  		    	// return matrixChainMultiplicationMEMO(chain,1,chain.length-1);  
  		    	break;
  		    default:
		        throw new UnsupportedOperationException("");
		}
		
		String parenthesized = buildParenthesized(1,chain.length-1);
		
		return new OptimalParenthesization(cost, parenthesized);
		    
	}
    
    
    /**
     * Recursively constructs the optimal parenthesization using the splitPoints table.
     *
     * @param i start index
     * @param j end index
     * @return a string representing the optimal parenthesization from matrix M_i to M_j
     */
    private String buildParenthesized(int i, int j){

		throw new UnsupportedOperationException("method not yet implemented");
    }
    
    
    
    /**
     * Solves the matrix chain multiplication problem using the Divide & Conquer technique.
     *
     * @param chain the array of matrix dimensions
     * @param i  start index
     * @param j  end index
     * @return the minimum number of scalar multiplications needed
     */
    private int divideAndConquerMCM(Integer[] chain, int i, int j){
		
    	//This method MUST set splitPoints table
		throw new UnsupportedOperationException("method not yet implemented");

	}
    

    /**
     * Solves the matrix chain multiplication problem using Dynamic Programming.
     *
     * @param chain the array of matrix dimensions
     * @return the minimum number of scalar multiplications needed
     */ 
    private int dynamicProgrammingMCM(Integer chain[]){
        
    	//This method MUST set splitPoints table
    	throw new UnsupportedOperationException("method not yet implemented");

    }



}
