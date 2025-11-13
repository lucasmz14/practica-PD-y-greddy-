package combinatoria;

import java.util.ArrayList;

public class fibonacci {
    
    public static int fibo(int x){
        ArrayList<Integer> f = new ArrayList<>();
        f.add(0);
        f.add(1);
        for(int i = 2 ; i <= x ; i++){
            f.add(i, f.get(i - 1) + f.get(i - 2)); 
        } 

        return f.get(x);
    }

    public static void main(String[] args) {
        System.out.println(fibo(5));

    }
}
