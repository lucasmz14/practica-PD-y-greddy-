import java.util.Arrays;

public class Esquis {
    

    public static int esquis(int[] personas, int[] pares){
        Arrays.sort(pares);
        Arrays.sort(personas);
        int promedio = 0;
        for(int i = 0 ; i < personas.length ; i ++ ){
            promedio += Math.abs(personas[i] - pares[i]);
        }


        return promedio/personas.length;
    }

    public static void main(String[] args) {
        int[] alturas = {150, 170, 160};
        int[] esquies = {175, 155, 165};

        System.out.println(esquis(alturas, esquies));
    }
}
