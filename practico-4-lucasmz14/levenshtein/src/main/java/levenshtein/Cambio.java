package levenshtein;

public class Cambio {
    

    public static int cambio(int[] monedas, int cambio){
       if(cambio == 0){
         return 0;
       }
       if(cambio < 0){
         return Integer.MAX_VALUE;
       }
       int res = Integer.MAX_VALUE;    
        for(int m : monedas){
            if( m <= cambio){
                int aux = 1 +cambio(monedas,cambio - m);
                res = Math.min(res, aux);
            }
        }

        return res;
    }

    public static int cambioPD(int[] monedas , int cambio){
        int[][] matrix = new int[monedas.length + 1][cambio + 1];

        for(int i = 0; i <= monedas.length ;  i++){
            matrix[i][0] = 0;
        }

       for(int i = 0; i <= cambio ;  i++){
            matrix[0][i] = Integer.MAX_VALUE - 1;
        }

        for(int i = 1 ; i <=  monedas.length ; i++){
            for(int j = 1 ; j <= cambio ; j++){
                if(monedas[i - 1] > j){
                    matrix[i][j] = matrix[i-1][j];
                }else{
                    matrix[i][j] = Math.min(matrix[i - 1][j],matrix[i][j-monedas[i - 1]]+1);
                }
            }
        }

        return matrix[monedas.length][cambio];
    }

    public static void main(String[] args) {
        int[] monedas = new int[3];

        monedas[0] = 1;
        monedas[1] = 2;
        monedas[2] = 5;

        System.out.println(cambioPD(monedas, 10));
    }
}
