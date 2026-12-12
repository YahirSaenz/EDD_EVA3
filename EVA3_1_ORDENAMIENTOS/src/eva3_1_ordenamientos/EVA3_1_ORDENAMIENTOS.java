package eva3_1_ordenamientos;

/**
 *
 * @author Yahir Sáenz
 */
public class EVA3_1_ORDENAMIENTOS {

    public static void main(String[] args) {

        int[] original, selection, insertion, bubble, quick, merge;
        long ini, fin, tiempo;
       
        original = new int[10];
        llenar(original);
        System.out.println("+++++ARREGLO ORIGINAL+++++");
        imprimir(original);
        
        //SELECTION SORT
        System.out.println("\n\n+++++SELECTION SORT+++++");
        selection = copiar(original);
        ini = System.nanoTime();
        selectionSort(selection);
        fin = System.nanoTime();
        tiempo = fin - ini;
        imprimir(selection);
        System.out.println("\nSelection sort: " + tiempo);
        
        //INSERTION SORT
        System.out.println("\n+++++INSERTION SORT+++++");
        insertion = copiar(original);
        ini = System.nanoTime();
        insertionSort(insertion);
        fin = System.nanoTime();
        tiempo = fin - ini;
        imprimir(insertion);
        System.out.println("\nInsertion sort: " + tiempo);   
        
        //BUBBLE SORT
        System.out.println("\n+++++BUBBLE SORT+++++");
        bubble = copiar(original);
        ini = System.nanoTime();
        bubbleSort(bubble);
        fin = System.nanoTime();
        tiempo = fin - ini;
        imprimir(bubble);
        System.out.println("\nBubble sort: " + tiempo);
        
        //QUICK SORT
        System.out.println("\n+++++QUICK SORT+++++");
        quick = copiar(original);
        ini = System.nanoTime();
        quickSort(quick);
        fin = System.nanoTime();
        tiempo = fin - ini;
        imprimir(quick);
        System.out.println("\nQuick sort: " + tiempo);
        
        //QUICK SORT
        System.out.println("\n+++++MERGE SORT+++++");
        merge = copiar(original);
        ini = System.nanoTime();
        mergeSort(merge);
        fin = System.nanoTime();
        tiempo = fin - ini;
        imprimir(merge);
        System.out.println("\nMerge sort: " + tiempo);        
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
    
    //MÉTODOS DE ORDENAMIENTO
    //SELECTION SORT
    //O(N2)
    public static void selectionSort(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) { //CONTROLA LAS PASADAS
            int min = i; //CUANDO EMPIEZO, EL MÁS PEQUEÑO ES EL PRIMER ELEMENTO
            for (int j = i + 1; j < arreglo.length; j++) { //BUSCA EL VALOR MÁS PEQUEÑO
                if(arreglo[min] > arreglo[j]) //NUEVO MÍNIMO
                    min = j;
            }
            //INTERCAMBIO O SWAP
            int temp = arreglo[min];
            arreglo[min] = arreglo[i];
            arreglo[i] = temp;
        }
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
    
    //EL PEOR DE TODOS
    //O(N2)
    //TIENE LOS PEORES ATRIBUTOS DE LOS ALGORITMOS ANTERIORES
    //COMPARA MUCHO
    //INTERCAMBIA MUCHO
    //TENTADOR: ES EL MAS SENCILLO        
    public static void bubbleSort(int[] arreglo){
        for (int i = 0; i < arreglo.length - 1; i++) {
            for (int j = 0; j < arreglo.length - 1 - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
    }    
    
    public static void quickSort(int[] arreglo){
        //CONDICIÓN PARA EVITAR RECURSIVIDAD
        //SELECCIONAR PIVOTE --> CUALQUIERA, NOSOTROS EL 1ER ELEMENTO
        //UN CICLO QUE SE REPITE MIENTRAS LOS INDICES NO SE CRUCEN
            //UN CICLO QUE BUSQUE LOS MAS GRANDES QUE EL PIVOTE
            //UN CICLO QUE BUSQUE LOS MAS PEQUEÑOS
            //SI NO SE HAN CRUZADO, PERO SE DETUVIERON
                //INTERCAMBIAR
            //SI SE CRUZAN:
                //INTERCAMBIAR SMALL CON PIVOTE --> SMALL ES NUEVO PIVOTE
                //TERMINAR CICLO PRINCIPAL
            //LLAMADAS (2 IZQ Y DER DE PIVOTE) RECURSIVAS
    quickSortRec(arreglo, 0, arreglo.length - 1);
    }
    
    private static void quickSortRec(int[] arreglo, int ini, int fin){
        //condicion para evitar recursividad
        if (ini >= fin) {
            return;
        }
        //seleccionar pivote, nosotros el primer elemento
        int pivote = arreglo[ini];
        int izq = ini + 1;
        int der = fin;
        //un ciclo que se repite mientras los indices no se crucen
        while (izq <= der) {
            //un ciclo que busque los mas grandes que el pivote
            while (izq <= der && arreglo[izq] <= pivote) {
                izq++;
            }
            //busca los mas pequenos
            while (izq <= der && arreglo[der] > pivote) {
                der--;
            }
            //si no se han cruzado, pero se detuvieron
            if (izq < der) {
                //INTERCAMBIAR
                int temp = arreglo[izq];
                arreglo[izq] = arreglo[der];
                arreglo[der] = temp;
            }
        }

        //SI SE CRUZAN
        //intercambiar
        int temp = arreglo[ini];
        arreglo[ini] = arreglo[der];
        arreglo[der] = temp;
        //llamadas recursivas a cada lado del pivote
        quickSortRec(arreglo, ini, der - 1);
        quickSortRec(arreglo, der + 1, fin);
    }
    
    //MERGE SORT
    public static void mergeSort(int[] arreglo){
        mergeSortRec(arreglo, 0, arreglo.length - 1);
    }
    private static void mergeSortRec(int[] arreglo, int ini, int fin){
        //condicion para evitar recursividad
        if (ini >= fin) {
            return;
        }
        //dividir el arreglo en dos partes
        int mitad = (ini + fin) / 2;
        //llamadas recursivas para dividir
        mergeSortRec(arreglo, ini, mitad);
        mergeSortRec(arreglo, mitad + 1, fin);
        //unir las dos partes ordenadas
        merge(arreglo, ini, mitad, fin);
    }

    private static void merge(int[] arreglo, int ini, int mitad, int fin){
        int n1 = mitad - ini + 1;
        int n2 = fin - mitad;

        int[] izquierda = new int[n1];
        int[] derecha = new int[n2];

        //copiar elementos en los arreglos temporales
        for (int i = 0; i < n1; i++) {
            izquierda[i] = arreglo[ini + i];
        }
        for (int j = 0; j < n2; j++) {
            derecha[j] = arreglo[mitad + 1 + j];
        }
        //recorrer los arreglos
        int i = 0;
        int j = 0;
        int k = ini;
        //comparar y unir los elementos
        while (i < n1 && j < n2) {
            if (izquierda[i] <= derecha[j]) {
                arreglo[k] = izquierda[i];
                i++;
            } else {
                arreglo[k] = derecha[j];
                j++;
            }
            k++;
        }
        //copiar elementos restantes de izquierda
        while (i < n1) {
            arreglo[k] = izquierda[i];
            i++;
            k++;
        }
        //copiar elementos restantes de derecha
        while (j < n2) {
            arreglo[k] = derecha[j];
            j++;
            k++;
        }
    }
    
}
