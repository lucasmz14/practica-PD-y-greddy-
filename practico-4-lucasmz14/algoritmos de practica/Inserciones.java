
public class Inserciones {

    public static boolean inserciones(String s1,String s2,int k){
        if(k >= 0 && s1.equals("") && s2.equals("")){
            return true;
        }
        if(k > 0 && !s2.isEmpty() && s1.isEmpty()){
            return false;
        }
        if(k < 0){
            return false;
        }
        boolean res;
        if(s1.charAt(0) == s2.charAt(0)){
            res = inserciones(s1.substring(1),s2.substring(1),k);
        }else{
            res = inserciones(s1.substring(1), s2, k - 1);
        }

        return res;
    }

     public static boolean insercionesPD(String s1,String s2,int k){
        int[][] matrix = new int[s2.length() + 1][s1.length() + 1];

        for(int i = 0 ; i <= s2.length() ; i++){
            matrix[i][0] = 20000000;
        }

        for(int i = 0 ; i <= s1.length() ; i++){
            matrix[0][i] = i;
        }

        for(int i = 1; i <= s2.length() ; i++){
            for(int j = 1 ; j <= s1.length() ; j++){
                if( s2.charAt(i - 1) == s1.charAt(j - 1)){
                    matrix[i][j] = matrix[i-1][j-1];
                }else{
                    matrix[i][j] =  1 + matrix[i][j - 1];
                }
            }
        }

        if(matrix[s2.length()][s1.length()] <= k){
            return true;
        }
        return false;
    }


    public static void main(String[] args) {
        String s1 = "acdb";
        String s2 = "bb";

        System.out.println(insercionesPD(s1, s2, 10));
    }
}