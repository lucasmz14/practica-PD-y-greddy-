package knapSack;

import java.util.HashMap;
import java.util.Map;



/**
 * This class implements different versions of the Knapsack problem.
 * 
 * Methods included:
 * - Pure recursive solution
 * - Dynamic Programming (bottom-up tabulation)
 * - Memoization 
 */
public class Knapsack {
	
	
	
	/**
     * Solves the Knapsack problem using plain recursion.
     *
     * @param W the maximum capacity of the knapsack
     * @param itemsWeight array of item weights
     * @param itemsValue array of item values
     * @return the maximum value that can be obtained without exceeding capacity
     */
	public static int knapSack(int W, int [] itemsWeight, int [] itemsValue) {
		return knapSack(W, itemsWeight, itemsValue, itemsWeight.length);
	}
	
	
	/**
     * Recursive helper function for the knapsack problem.
     *
     * @param w remaining capacity
     * @param itemsWeight array of item weights
     * @param itemsValue array of item values
     * @param i number of items to consider
     * @return the maximum value possible
     */
	private static int knapSack(int w, int [] itemsWeight, int [] itemsValue, int i) {
		 if (i == 0 || w == 0)
		       return 0;
		 if (itemsWeight[i-1] > w)
		       return knapSack(w, itemsWeight, itemsValue, i-1);
		 else
		       return Math.max(itemsValue[i-1] + knapSack(w-itemsWeight[i-1], itemsWeight, itemsValue, i-1),
		          knapSack(w, itemsWeight, itemsValue, i-1));
		 
	}
	
	 /**
     * Solves the Knapsack problem using Dynamic Programming (bottom-up).
     *
     * @param W maximum capacity of the knapsack
     * @param itemsWeight array of item weights
     * @param itemsValue array of item values
     * @return the maximum value that can be obtained
     */
	public static int knapSackPD(int W, int [] itemsWeight, int [] itemsValue) {
		int[][] dp = new int[itemsWeight.length + 1][W + 1];

          for(int i = 0 ; i <= itemsWeight.length; i++){
               dp[i][0] = 0; 
          }



          for(int i = 1 ; i <= itemsWeight.length ; i++){
               for(int j = 1 ; j <= W ; j++){
                    if(itemsWeight[i - 1] > j){
                         dp[i][j] = dp[i - 1][j];
                    }else{
                         dp[i][j] = Math.max(dp[i - 1][j], itemsValue[i - 1 ] + dp[i - 1][j - itemsWeight[i - 1]]);
                    }
               }
          }

          return dp[itemsWeight.length][W];
		 
	}
	
	
	/**
     * Solves the Knapsack problem using memoization.
     *
     * @param W maximum capacity
     * @param itemsWeight array of item weights
     * @param itemsValue array of item values
     * @return the maximum achievable value
     */
	public static int knapSackMEMO(int W, int [] itemsWeight, int [] itemsValue) {
		
    	throw new UnsupportedOperationException("You MUST implement this method");

	}

}

	
	
	
	
	
