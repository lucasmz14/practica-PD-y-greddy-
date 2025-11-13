public class Operando {

    public static int operando(int k){
        if( k == 0){
            return 0;
        }

        int pasos = 0;

        if(k % 2 == 0){
            pasos += 1 + operando(k/2);
        }else{
            pasos += 1 + operando(k - 1);
        }

        return pasos;
    }
    
    public static int operandoPD(int k){
        int[] a = new int[k + 1];

        a[0] = 0;
        for(int i = 1 ; i <= k ; i++){
            if( i % 2 == 0){
                a[i] = 1 + a[i/2];
            }else{
                a[i] = 1 + a[i-1];
            }
        }

        return a[k];
    }

    public static void main(String[] args) {
        System.out.println(operandoPD(10));
    }
}