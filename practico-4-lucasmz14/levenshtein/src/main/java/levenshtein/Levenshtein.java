package levenshtein;

import java.util.HashMap;
import java.util.Map;



/**
 * This class provides methods to compute the Levenshtein Distance between two strings.
 * 
 * The Levenshtein Distance is the minimum number of single-character edits
 * (insertions, deletions, or substitutions) required to change one string into the other.
 *
 * Three implementations are provided:
 * - Plain recursion
 * - Dynamic programming (bottom-up)
 * - Memoization 
 */
public class Levenshtein {
	
	public static int computeLevenshteinDistance(String str1, String str2) {
	if(str1.equals("")){
          return str2.length();
     }
     if(str2.equals("")){
          return str1.length();
     }
     if(str1.charAt(0) == str2.charAt(0)){
          return computeLevenshteinDistance(str1.substring(1),str2.substring(1));
     }else{
         return 1 + minimum(computeLevenshteinDistance(str1.substring(1), str2), computeLevenshteinDistance(str1, str2.substring(1)), computeLevenshteinDistance(str1.substring(1), str2.substring(1)));
     }

	}
	
	/**
     * Computes the Levenshtein Distance using dynamic programming (bottom-up approach).
     *
     * @param str1 the first string
     * @param str2 the second string
     * @return the Levenshtein distance between str1 and str2
     */
	public static int computeLevenshteinDistancePD(String str1, String str2) {
	if(str1.equals("")){
          return str2.length();
     }
     if(str2.equals("")){
          return str1.length();
     }

     int[][] matrix = new int[str1.length() + 1][str2.length() + 1];

     for(int i = 0 ; i <= str1.length(); i++){
          matrix[i][0] = i;
     }

     for(int j = 0 ; j <= str2.length(); j++){
          matrix[0][j] = j;
     }

     for(int i = 1 ; i <= str1.length() ; i++){
          for(int j = 1 ; j <= str2.length(); j++ ){
               if(str1.charAt(i - 1) == str2.charAt(j - 1)){
                    matrix[i][j] = matrix[i-1][j-1];
               }else{
                   matrix[i][j] =  1 + minimum(matrix[i-1][j], matrix[i-1][j-1], matrix[i][j-1]);
               }
          }
     }

     return matrix[str1.length()][str2.length()];
	}
	

	private static int minimum(int a, int b, int c) {
		int min =0;
		min = (a<b)? a: b;
		
		if (min>c)min = c;
		
		return min;
	}

    /**
     * Computes the Levenshtein Distance using memoization
     * 
     * @param str1 the first string
     * @param str2 the second string
     * @return the Levenshtein distance between str1 and str2
     */
    public static int computeLevenshteinDistanceMemo(String str1, String str2) {
     HashMap<String,Integer> cache = new HashMap<>();
     return distenceMemo(str1,str2, cache);
    }

    public static int distenceMemo(String str1, String str2,HashMap<String,Integer> cache){
     if(str1.equals("")){
          return str2.length();
     }
     if(str2.equals("")){
          return str1.length();
     }
     String key = str1 + "-" + str2;
     if(!cache.containsKey(key)){
          int res;
          if(str1.charAt(0) == str2.charAt(0)){
               res = distenceMemo(str1.substring(1),str2.substring(1),cache);
          }else{
               res =  1 + minimum(distenceMemo(str1.substring(1), str2,cache), distenceMemo(str1, str2.substring(1),cache), distenceMemo(str1.substring(1), str2.substring(1),cache));
          } 
          cache.put(key, res);
     }

     return cache.get(key);
    }


}
