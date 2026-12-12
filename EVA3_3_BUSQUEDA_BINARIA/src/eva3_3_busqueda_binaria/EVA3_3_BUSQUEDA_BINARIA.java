package eva3_3_busqueda_binaria;

import java.util.Scanner;

/**
 *
 * @author Yahir Sáenz
 */
public class EVA3_3_BUSQUEDA_BINARIA {

    public static void main(String[] args) {

        int[] original;
        original = new int[10];
        llenar(original);
        System.out.println("+++++ARREGLO ORIGINAL+++++");
        imprimir(original);
        
        insertionSort(original);
        System.out.println("\nARREGLO ORDENADO: ");
        imprimir(original);
        
        Scanner captu = new Scanner(System.in);
        System.out.println("\nValor a buscar: ");
        int valor = captu.nextInt();
        System.out.println("Valor en posicion: " + busquedaBinaria(original, valor));
        
    }
    
    public static void llenar(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = (int)(Math.random() * 100);
        }
    }
    
    public static void imprimir(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print("[" + arreglo[i] + "]");
        }
    }
    
    public static int[] copiar(int[] arreglo){
        int resu[] = new int[arreglo.length];
        for (int i = 0; i < arreglo.length; i++) {
            resu[i] = arreglo[i];
        }
        return resu;
    }
    
    public static void insertionSort(int [] arreglo){
        for (int i = 1; i < arreglo.length; i++) {
            int temp = arreglo[i];  
            int j = i - 1;
                
            while (j >= 0 && arreglo[j] > temp){
                arreglo[j + 1] = arreglo[j];
                j--;
            }
            arreglo[j + 1] = temp;
        }
    }
    
    public static int busquedaBinaria(int[] arreglo, int valor){
        return busquedaBinariaRecu(arreglo, valor, 0, arreglo.length - 1);
    }
    
    private static int busquedaBinariaRecu(int[] arreglo, int valor, int ini, int fin){
        int mitad = ini + ((fin - ini) / 2); //DETERMINA LA POSICION INTERMEDIA
        int posicion = -1; //POR DEFAULT --> NO ENCONTRADO (-1 NO ES POSICION VALIDA)
        if(ini <= fin){
            if(valor > arreglo[mitad]) //MO ESTA --> BUSCAR EN LADO DERECHO
                posicion = busquedaBinariaRecu(arreglo, valor, mitad + 1, fin);
            else if(valor < arreglo[mitad])
                posicion = busquedaBinariaRecu(arreglo, valor, mitad - 1, ini);
            else
                posicion = mitad;
        }
        return posicion; //REGRESO LA POSICION DEL ELEMENTO
    }
}
