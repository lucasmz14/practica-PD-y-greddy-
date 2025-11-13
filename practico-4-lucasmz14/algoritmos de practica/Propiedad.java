public class Propiedad {
    
    public static int propiedad(int[] propiedades){
        return propiedad2(propiedades,0 , propiedades.length - 1);
    }

    public static int propiedad2(int[] propiedades,int i , int j){
        if(i > j){
            return  0;
        }

        int max = 0;
        int maximo = 0;
        for(int k = i ; k < j; k++){
            if(propiedades[k + 1] > maximo){
                maximo = propiedades[k + 1];
            }
        }
        max = Math.max(maximo - propiedades[i],propiedad2(propiedades, i + 1, j));

        return max;
    }

    public static int propiedadPD(int[] precios){
        int[] a = new int[precios.length];

        a[precios.length - 1] = 0;

        for(int i = precios.length - 2; i >= 0; i--){
            a[i] = Math.max(a[i + 1], a[i - 1] - precios[i]);
        }

        return a[0];
    }


    public static void main(String[] args) {
        int[] precio = new int[4];

        precio[0] = 100;
        precio[1] = 80;
        precio[2] = 500;
        precio[3] = 200;
        System.out.println(propiedadPD(precio));
    }
}
