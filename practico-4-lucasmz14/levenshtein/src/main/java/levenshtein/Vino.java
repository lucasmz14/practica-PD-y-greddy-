package levenshtein;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Vino {
    

    public static int vinos(int[] precios){
        return vinos2(precios,0 , precios.length -1);
    }


    public static int vinos2(int[] precios,int i,int j){
        if(i > j){
            return 0;
        }

        if(i == j){
            return (precios.length - (i - j))* precios[i];
        }
        int res = 0;
        int izquierda = ((precios.length - (j - i))* precios[i]) + vinos2(precios, i + 1, j);
        int derecha = ((precios.length - (j - i))* precios[j]) + vinos2(precios, i, j - 1);
        res = Math.max(izquierda, derecha);

        return res;
    }

    public static int vinoMemo(int[] precio){
        HashMap<String,Integer> cache = new HashMap<>();
        return vinoMemo2(precio,cache,0,precio.length - 1);
    }
    public static int vinoMemo2(int[] precio,HashMap<String,Integer> cache,int i,int j){
        if(i > j){
            return 0;
        }

        if(i == j){
            return (precio.length - (i - j))* precio[i];
        }
        String key = i + "-" + j;
        if(!cache.containsKey( key)){
            int res = 0;
            int izquierda = ((precio.length - (j - i))* precio[i]) + vinoMemo2(precio,cache, i + 1, j);
            int derecha = ((precio.length - (j - i))* precio[j]) + vinoMemo2(precio,cache, i, j - 1);
            cache.put(key, res = Math.max(izquierda, derecha));
        }

        return cache.get(key);
    }
    public static void main(String[] args) {
    int[] precios = new int[4];

    precios[0] = 1;
    precios[1] = 3;
    precios[2] = 5;
    precios[3] = 2;
        System.err.println(vinos(precios));
    }
    
}
