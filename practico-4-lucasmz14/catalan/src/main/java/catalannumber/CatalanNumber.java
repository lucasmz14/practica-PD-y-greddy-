package catalannumber;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;




/**
 * The {@code CatalanNumber} class provides different methods to compute
 * the n-th Catalan number, a sequence of natural numbers that have many applications
 * in combinatorial mathematics.
 * 
 * This class includes implementations using plain recursion, dynamic programming (DP),
 * and memoization.
 * 
 * Catalan numbers follow the recurrence relation:
 * Cₙ = Σ (Cₖ₋₁ * Cₙ₋ₖ) for k = 1 to n, with C₀ = 1
 * 
 * Example of Catalan numbers: 1, 1, 2, 5, 14, 42, 132, ...
 */
public class CatalanNumber {
	
	
	/**
     * Computes the n-th Catalan number using a plain recursive approach.
     * 
     * This implementation has exponential time complexity due to redundant subproblem computation.
     * 
     * @param n the index of the Catalan number to compute (n ≥ 0)
     * @return the n-th Catalan number
     */

	public static long computeCatalanNumber(int n){
     if(n == 0){
          return 1;
     }

	long resultado = 0;
     for(int k = 1 ; k <= n ; k++){
          resultado += computeCatalanNumber(k - 1) * computeCatalanNumber(n - k);
     }

        return resultado;
    }
	
	 /**
     * Computes the n-th Catalan number using dynamic programming (DP).
     * 
     * This implementation avoids redundant computation by storing intermediate results
     * in a bottom-up manner. 
     * 
     * @param n the index of the Catalan number to compute (n ≥ 0)
     * @return the n-th Catalan number
     */
	public static long computeCatalanNumberPD(int n){
     if(n == 0){
          return 1;
     }

     long[] a = new long[n + 1];
          a[0] = 1;
          for(int k = 1 ; k <= n ; k++){
               for(int i = 0 ; i < k; i++){
                    a[k] += a[i] * a[k - 1 - i];
               }
          }

          return a[n];
     }
	
	/**
     * Computes the n-th Catalan number using memoization (top-down dynamic programming).
     * 
     * This implementation improves the basic recursive version by caching results
     * of subproblems to avoid redundant calculations. 
     * 
     * @param n the index of the Catalan number to compute (n ≥ 0)
     * @return the n-th Catalan number
     */
	public static long computeCatalanNumberMemo(int n){
          HashMap<Integer,Long> cache = new HashMap<>();
          return computeCatalanNumberMemo2(n,cache);
    }

    public static long computeCatalanNumberMemo2(int n,HashMap<Integer,Long> cache){
     if(n == 0){
               return 1;
     }

     if(!cache.containsKey(n)){
          long resultado = 0;
          for(int k = 1 ; k <= n ; k++){
          resultado += computeCatalanNumberMemo2(k - 1,cache) * computeCatalanNumberMemo2(n - k,cache);
          }
          cache.put(n, resultado);
     }
     return cache.get(n);
	}
	
}
