import java.util.Arrays;
import java.util.HashMap;

public class flores {
    
    public static int flores(int k,int n,int[] precios){
        Arrays.sort(precios);
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 1 ; i <= k ; i++){
            map.put(i, 0);
        }
        int menorCosto = 0;
        for(int i = precios.length - 1; i >= 0 ; i--){
            menorCosto += precios[i] * (map.get(i % k + 1) + 1);
            int aux = map.get(i % k + 1) + 1;
            map.put(i % k + 1, aux);
            
        }


        return menorCosto;
    }

    public static void main(String[] args) {
        int[] a = {5,1,3,7};

        System.out.println(flores(3, a.length, a));
    }
}
