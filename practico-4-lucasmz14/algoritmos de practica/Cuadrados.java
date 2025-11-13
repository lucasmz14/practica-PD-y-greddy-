public class Cuadrados {
    

    public static int cuadrados(int n){
        if(n == 0){
            return 0;
        }

        int minimo = Integer.MAX_VALUE;
        for(int i = 1 ; i * i<= n ; i++){
            minimo = Math.min(minimo, 1 + cuadrados(n- i * i)); 
        }

        return minimo;
    }


    public static int cuadradosPD(int n){
        int[] a = new int[ n + 1];

        a[0] = 0;

        for(int i = 1 ; i <= n ; i++){
            a[i] = Integer.MAX_VALUE;
        }

        for(int i = 1 ; i <= n ; i++){
            for (int j = 1; j * j <= i; j++) {
                a[i] = Math.min(a[i], 1 + a[i - j * j]);
            }
        }

        return a[n];
    }


    public static void main(String[] args) {
        System.out.println(cuadradosPD(100));
    }
}
