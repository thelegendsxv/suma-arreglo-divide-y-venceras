public class sumaN {
    public static void main(String[]args){
        int[] n = {1, 4, 8, 6, 3};
        System.out.println("La suma de los numeros del arreglo por divide y venceras es: " + suma(n, 0, n.length -1));

    }

    private static int suma(int[] n, int inicio, int fin){
        if (inicio == fin) {
            return n[inicio];
        }
        int medio = (inicio + fin) / 2;
        int izq = suma(n, inicio, medio);
        int der = suma(n, medio +1, fin);
        return izq + der;
    }  
}
