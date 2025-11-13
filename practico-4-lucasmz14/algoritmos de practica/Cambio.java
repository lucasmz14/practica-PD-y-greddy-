public class Cambio{
    

    public static int cambio(int[] monedas,int cambio){
        int[][] matrix = new int[monedas.length + 1][cambio + 1];


        for(int i = 0; i <= cambio; i++){
            matrix[0][i] = 0;
        }

        for(int i = 0; i <= monedas.length; i++){
            matrix[i][0] = 1;
        }

        for(int i = 1; i <= monedas.length; i++){
            for(int j = 1; j <= cambio ; j++){
                if(monedas[i-1] > j){
                    matrix[i][j] = matrix[i-1][j];
                }else{
                    matrix[i][j] = matrix[i - 1][j] + matrix[i][j-monedas[i-1]];
                }
            }
        }

        return matrix[monedas.length][cambio];
    }

    public static void main(String[] args) {
        int[] monedas = new int[3];

        monedas[0] = 1;
        monedas[2] = 2;
        monedas[1] = 5;
        System.out.println(cambio(monedas, 10));
    }
}