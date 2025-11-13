public class Interleving{

    public static boolean interleving(String s1,String s2,String s3){
        if(s1.length() + s2.length() != s3.length()){
            return false;
        }

        if(s1.isEmpty() && s2.isEmpty() && s3.isEmpty()){
            return true;
        }
        if(!s1.isEmpty()){
            if(s1.charAt(0) == s3.charAt(0)){
                return interleving(s1.substring(1), s2, s3.substring(1));
            }
        }
        
        if(!s2.isEmpty()){
            if(s2.charAt(0) == s3.charAt(0)){
                return interleving(s1, s2.substring(1), s3.substring(1));
            }
        }

        return false;
    }

    public static boolean interlevingPD(String s1,String s2,String s3){
        if(s1.length() + s2.length() != s3.length()){
            return false;
        }
        boolean[][] dp = new boolean[s1.length() + 1][s2.length() + 1];

        dp[0][0] = true;

        for(int i = 1 ; i <= s1.length() ; i++){
            char c = s3.charAt(i - 1);
            if(c == s1.charAt(i - 1) && dp[i - 1][0]){
                dp[i][0] = true;
            }else{
                dp[i][0] = false;
            }
        }

        for(int j = 1 ; j <= s2.length() ; j++){
            char c = s3.charAt(j - 1);
            if(c == s2.charAt(j - 1) && dp[0][j - 1]){
                dp[0][j] = true;
            }else{
                dp[0][j] = false;
            }
        }

        for(int i = 1 ; i <= s1.length() ; i++){
            for(int j = 1 ; j <= s2.length() ; j++){
                char c = s3.charAt(i + j - 1);
                if((c == s1.charAt(i - 1) && dp[i - 1][j]) || (c == s2.charAt(j - 1) && dp[i][j - 1])){
                    dp[i][j] = true;
                }else{
                    dp[i][j] = false;
                }
            }
        }
        return dp[s1.length()][s2.length()];
    }

    public static void main(String[] args) {
        String s1 = "abc";
        String s2 = "def";
        String s3 = "adbcef";
        System.out.println(interlevingPD(s1, s2, s3));
    }
}