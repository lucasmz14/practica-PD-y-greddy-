public class Permutaciones {
    
    public static int permutaciones(int n,int k){
        int[][] dp = new int[n + 1][k + 1];

        for(int i = 0 ; i <= n ; i++){
            dp[i][0] = 1;
        }

        for(int i = 0 ; i <= n; i++){
            dp[i][1] = i; 
        }


        for(int i = 1 ; i <= n; i++){
            for(int j = 2 ; j <= k ; j++){
                if( i < j){
                    dp[i][j] = 0;
                }else{
                    dp[i][j] = dp[i - 1][j] +(j * dp[i-1][j - 1]);
                }
            }
        }

        return dp[n][k];
    }

    public static void main(String[] args) {
        System.out.println(permutaciones(3, 3));
    }
}
