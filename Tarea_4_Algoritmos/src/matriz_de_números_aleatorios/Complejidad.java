package matriz_de_números_aleatorios;
import java.util.Arrays;
import java.util.Random;

// =====================================================================
// TAREA UNIDAD 4 - TEORÍA DE LA COMPLEJIDAD (VERSIÓN COMPLETA)
// AUTOR: [TU NOMBRE]
// ASIGNATURA: [NOMBRE ASIGNATURA]
// FECHA: [FECHA]
// =====================================================================

public class Complejidad {
    
    // ==================== CLASES AUXILIARES ====================
    
    static class ResultadoBusqueda {
        boolean encontrado;
        int posicion;
        int comparaciones;
        long tiempoNanosegundos;
        String tipoBusqueda;
        
        public ResultadoBusqueda(boolean encontrado, int posicion, int comparaciones, 
                                long tiempo, String tipo) {
            this.encontrado = encontrado;
            this.posicion = posicion;
            this.comparaciones = comparaciones;
            this.tiempoNanosegundos = tiempo;
            this.tipoBusqueda = tipo;
        }
        
        public void imprimir() {
            System.out.println("\n=== Resultado Búsqueda " + tipoBusqueda + " ===");
            System.out.println("Encontrado: " + (encontrado ? "SÍ" : "NO"));
            if (encontrado) System.out.println("Posición: " + posicion);
            System.out.println("Comparaciones: " + comparaciones);
            System.out.printf("Tiempo: %d ns (%.6f ms)\n", 
                tiempoNanosegundos, tiempoNanosegundos/1000000.0);
            System.out.println("Complejidad teórica: " + obtenerComplejidadTeorica());
        }
        
        private String obtenerComplejidadTeorica() {
            switch(tipoBusqueda) {
                case "Secuencial": return "O(n)";
                case "Binaria": return "O(log n)";
                case "Interpolación": return "O(log log n) promedio";
                default: return "Desconocida";
            }
        }
    }
    
    static class ResultadoOrdenacion {
        String algoritmo;
        int[] arrayOrdenado;
        int comparaciones;
        int intercambios;
        long tiempoNanosegundos;
        
        public ResultadoOrdenacion(String algoritmo, int[] arrayOrdenado, 
                                  int comparaciones, int intercambios, long tiempo) {
            this.algoritmo = algoritmo;
            this.arrayOrdenado = arrayOrdenado;
            this.comparaciones = comparaciones;
            this.intercambios = intercambios;
            this.tiempoNanosegundos = tiempo;
        }
        
        public void imprimir() {
            System.out.println("\n=== " + algoritmo + " ===");
            System.out.printf("Tiempo: %.6f ms\n", tiempoNanosegundos/1000000.0);
            System.out.println("Comparaciones: " + comparaciones);
            System.out.println("Intercambios: " + intercambios);
            System.out.println("Complejidad teórica: " + obtenerComplejidadTeorica());
            
            System.out.print("Primeros 10 elementos: ");
            for (int i = 0; i < Math.min(10, arrayOrdenado.length); i++) {
                System.out.print(arrayOrdenado[i] + " ");
            }
            System.out.println();
        }
        
        private String obtenerComplejidadTeorica() {
            switch(algoritmo) {
                case "Bubble Sort": return "O(n²)";
                case "Insertion Sort": return "O(n²)";
                case "Merge Sort": return "O(n log n)";
                case "Shell Sort": return "O(n log n) a O(n²)";
                case "Counting Sort": return "O(n + k)";
                case "Radix Sort": return "O(nk) donde k es número de dígitos";
                default: return "Desconocida";
            }
        }
    }
    
    static class ResultadoProblema {
        String algoritmo;
        long sumaMaxima;
        int inicio;
        int fin;
        int operaciones;
        long tiempoNanosegundos;
        
        public ResultadoProblema(String algoritmo, long sumaMaxima, int inicio, int fin, 
                                int operaciones, long tiempo) {
            this.algoritmo = algoritmo;
            this.sumaMaxima = sumaMaxima;
            this.inicio = inicio;
            this.fin = fin;
            this.operaciones = operaciones;
            this.tiempoNanosegundos = tiempo;
        }
        
        public void imprimir() {
            System.out.println("\n=== Algoritmo: " + algoritmo + " ===");
            System.out.println("Suma máxima: " + sumaMaxima);
            System.out.println("Subarreglo: índices [" + inicio + ", " + fin + "]");
            System.out.println("Operaciones: " + operaciones);
            System.out.printf("Tiempo: %.6f ms\n", tiempoNanosegundos/1000000.0);
            System.out.println("Complejidad temporal: " + (algoritmo.equals("Fuerza Bruta") ? "O(n²)" : "O(n)"));
            System.out.println("Complejidad espacial: O(1)");
        }
    }
    
    // ==================== MÉTODOS DE LA MATRIZ ====================
    
    public static int[][] generarMatriz() {
        Random random = new Random();
        int[][] matriz = new int[1000][1000];
        for (int i = 0; i < 1000; i++) {
            for (int j = 0; j < 1000; j++) {
                matriz[i][j] = random.nextInt(2001) - 1000; // -1000 a 1000
            }
        }
        return matriz;
    }
    
    public static int[] matrizToArray(int[][] matriz) {
        int[] array = new int[1000000];
        int index = 0;
        for (int i = 0; i < 1000; i++) {
            for (int j = 0; j < 1000; j++) {
                array[index++] = matriz[i][j];
            }
        }
        return array;
    }
    
    public static void imprimirMatriz(int[][] matriz, int filas, int columnas) {
        System.out.println("Primeros " + filas + "x" + columnas + " elementos:");
        for (int i = 0; i < Math.min(filas, 1000); i++) {
            for (int j = 0; j < Math.min(columnas, 1000); j++) {
                System.out.printf("%6d", matriz[i][j]);
            }
            System.out.println();
        }
    }
    
    // ==================== MÉTODOS DE BÚSQUEDA ====================
    
    public static ResultadoBusqueda busquedaSecuencial(int[] arr, int x) {
        long inicio = System.nanoTime();
        int comparaciones = 0;
        boolean encontrado = false;
        int posicion = -1;
        
        for (int i = 0; i < arr.length; i++) {
            comparaciones++;
            if (arr[i] == x) {
                encontrado = true;
                posicion = i;
                break;
            }
        }
        
        long fin = System.nanoTime();
        return new ResultadoBusqueda(encontrado, posicion, comparaciones, 
                                    fin - inicio, "Secuencial");
    }
    
    public static ResultadoBusqueda busquedaBinaria(int[] arr, int x) {
        long inicio = System.nanoTime();
        int comparaciones = 0;
        boolean encontrado = false;
        int posicion = -1;
        
        int izquierda = 0, derecha = arr.length - 1;
        while (izquierda <= derecha) {
            comparaciones++;
            int medio = izquierda + (derecha - izquierda) / 2;
            
            if (arr[medio] == x) {
                encontrado = true;
                posicion = medio;
                break;
            }
            
            if (arr[medio] < x) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }
        
        long fin = System.nanoTime();
        return new ResultadoBusqueda(encontrado, posicion, comparaciones, 
                                    fin - inicio, "Binaria");
    }
    
    public static ResultadoBusqueda busquedaInterpolacion(int[] arr, int x) {
        long inicio = System.nanoTime();
        int comparaciones = 0;
        boolean encontrado = false;
        int posicion = -1;
        
        int bajo = 0, alto = arr.length - 1;
        while (bajo <= alto && x >= arr[bajo] && x <= arr[alto]) {
            comparaciones++;
            
            if (bajo == alto) {
                if (arr[bajo] == x) {
                    encontrado = true;
                    posicion = bajo;
                }
                break;
            }
            
            int pos = bajo + (((alto - bajo) * (x - arr[bajo])) / (arr[alto] - arr[bajo]));
            
            if (arr[pos] == x) {
                encontrado = true;
                posicion = pos;
                break;
            }
            
            if (arr[pos] < x) {
                bajo = pos + 1;
            } else {
                alto = pos - 1;
            }
        }
        
        long fin = System.nanoTime();
        return new ResultadoBusqueda(encontrado, posicion, comparaciones, 
                                    fin - inicio, "Interpolación");
    }
    
    // ==================== MÉTODOS DE ORDENACIÓN ====================
    
    public static ResultadoOrdenacion bubbleSort(int[] arr) {
        int[] copia = Arrays.copyOf(arr, arr.length);
        long inicio = System.nanoTime();
        int comparaciones = 0, intercambios = 0;
        
        int n = copia.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                comparaciones++;
                if (copia[j] > copia[j+1]) {
                    intercambios++;
                    int temp = copia[j];
                    copia[j] = copia[j+1];
                    copia[j+1] = temp;
                }
            }
        }
        
        long fin = System.nanoTime();
        return new ResultadoOrdenacion("Bubble Sort", copia, comparaciones, 
                                      intercambios, fin - inicio);
    }
    
    public static ResultadoOrdenacion insertionSort(int[] arr) {
        int[] copia = Arrays.copyOf(arr, arr.length);
        long inicio = System.nanoTime();
        int comparaciones = 0, intercambios = 0;
        
        for (int i = 1; i < copia.length; i++) {
            int key = copia[i];
            int j = i - 1;
            
            while (j >= 0) {
                comparaciones++;
                if (copia[j] > key) {
                    intercambios++;
                    copia[j + 1] = copia[j];
                    j--;
                } else {
                    break;
                }
            }
            copia[j + 1] = key;
        }
        
        long fin = System.nanoTime();
        return new ResultadoOrdenacion("Insertion Sort", copia, comparaciones, 
                                      intercambios, fin - inicio);
    }
    
    public static ResultadoOrdenacion mergeSort(int[] arr) {
        int[] copia = Arrays.copyOf(arr, arr.length);
        long inicio = System.nanoTime();
        int[] contadores = new int[2]; // [comparaciones, intercambios]
        
        mergeSortRecursivo(copia, 0, copia.length-1, contadores);
        
        long fin = System.nanoTime();
        return new ResultadoOrdenacion("Merge Sort", copia, contadores[0], 
                                      contadores[1], fin - inicio);
    }
    
    private static void mergeSortRecursivo(int[] arr, int l, int r, int[] contadores) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSortRecursivo(arr, l, m, contadores);
            mergeSortRecursivo(arr, m+1, r, contadores);
            merge(arr, l, m, r, contadores);
        }
    }
    
    private static void merge(int[] arr, int l, int m, int r, int[] contadores) {
        int n1 = m - l + 1, n2 = r - m;
        int[] L = new int[n1], R = new int[n2];
        
        for (int i = 0; i < n1; i++) L[i] = arr[l + i];
        for (int i = 0; i < n2; i++) R[i] = arr[m + 1 + i];
        
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            contadores[0]++;
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
                contadores[1]++;
            }
            k++;
        }
        
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
    
    public static ResultadoOrdenacion shellSort(int[] arr) {
        int[] copia = Arrays.copyOf(arr, arr.length);
        long inicio = System.nanoTime();
        int comparaciones = 0, intercambios = 0;
        
        int n = copia.length;
        for (int gap = n/2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = copia[i];
                int j;
                for (j = i; j >= gap; j -= gap) {
                    comparaciones++;
                    if (copia[j - gap] > temp) {
                        intercambios++;
                        copia[j] = copia[j - gap];
                    } else {
                        break;
                    }
                }
                copia[j] = temp;
            }
        }
        
        long fin = System.nanoTime();
        return new ResultadoOrdenacion("Shell Sort", copia, comparaciones, 
                                      intercambios, fin - inicio);
    }
    
    public static ResultadoOrdenacion countingSort(int[] arr) {
        int[] copia = Arrays.copyOf(arr, arr.length);
        long inicio = System.nanoTime();
        
        int max = Arrays.stream(copia).max().getAsInt();
        int min = Arrays.stream(copia).min().getAsInt();
        int range = max - min + 1;
        
        int[] count = new int[range];
        int[] output = new int[copia.length];
        
        for (int num : copia) count[num - min]++;
        for (int i = 1; i < count.length; i++) count[i] += count[i - 1];
        for (int i = copia.length - 1; i >= 0; i--) {
            output[count[copia[i] - min] - 1] = copia[i];
            count[copia[i] - min]--;
        }
        
        long fin = System.nanoTime();
        return new ResultadoOrdenacion("Counting Sort", output, 0, 0, fin - inicio);
    }
    
    public static ResultadoOrdenacion radixSort(int[] arr) {
        int[] copia = Arrays.copyOf(arr, arr.length);
        long inicio = System.nanoTime();
        int comparaciones = 0, intercambios = 0;
        
        // Encontrar el número máximo para saber el número de dígitos
        int max = Arrays.stream(copia).max().getAsInt();
        int min = Arrays.stream(copia).min().getAsInt();
        
        // Ajustar para números negativos
        for (int i = 0; i < copia.length; i++) {
            copia[i] -= min;
        }
        max -= min;
        
        // Hacer counting sort para cada dígito
        for (int exp = 1; max/exp > 0; exp *= 10) {
            int[] output = new int[copia.length];
            int[] count = new int[10];
            
            // Contar ocurrencias
            for (int i = 0; i < copia.length; i++) {
                count[(copia[i]/exp) % 10]++;
            }
            
            // Cambiar count[i] para que contenga posición actual
            for (int i = 1; i < 10; i++) {
                count[i] += count[i - 1];
            }
            
            // Construir output array
            for (int i = copia.length - 1; i >= 0; i--) {
                output[count[(copia[i]/exp) % 10] - 1] = copia[i];
                count[(copia[i]/exp) % 10]--;
                intercambios++;
            }
            
            // Copiar output a arr[]
            System.arraycopy(output, 0, copia, 0, copia.length);
        }
        
        // Volver a valores originales
        for (int i = 0; i < copia.length; i++) {
            copia[i] += min;
        }
        
        long fin = System.nanoTime();
        return new ResultadoOrdenacion("Radix Sort", copia, comparaciones, 
                                      intercambios, fin - inicio);
    }
    
    // ==================== PROBLEMA DE COMPLEJIDAD ====================
    
    public static ResultadoProblema maxSubArraySumBruteForce(int[] arr) {
        long inicio = System.nanoTime();
        long maxSum = Long.MIN_VALUE;
        int inicioIdx = 0, finIdx = 0, operaciones = 0;
        
        for (int i = 0; i < arr.length; i++) {
            long sum = 0;
            for (int j = i; j < arr.length; j++) {
                operaciones++;
                sum += arr[j];
                if (sum > maxSum) {
                    maxSum = sum;
                    inicioIdx = i;
                    finIdx = j;
                }
            }
        }
        
        long fin = System.nanoTime();
        return new ResultadoProblema("Fuerza Bruta", maxSum, inicioIdx, finIdx, 
                                    operaciones, fin - inicio);
    }
    
    public static ResultadoProblema maxSubArraySumKadane(int[] arr) {
        long inicio = System.nanoTime();
        long maxSoFar = Long.MIN_VALUE, maxEndingHere = 0;
        int inicioIdx = 0, finIdx = 0, tempInicio = 0, operaciones = 0;
        
        for (int i = 0; i < arr.length; i++) {
            operaciones++;
            maxEndingHere = maxEndingHere + arr[i];
            
            if (maxSoFar < maxEndingHere) {
                maxSoFar = maxEndingHere;
                inicioIdx = tempInicio;
                finIdx = i;
            }
            
            if (maxEndingHere < 0) {
                maxEndingHere = 0;
                tempInicio = i + 1;
            }
        }
        
        long fin = System.nanoTime();
        return new ResultadoProblema("Kadane", maxSoFar, inicioIdx, finIdx, 
                                    operaciones, fin - inicio);
    }
    
    // ==================== MÉTODO MAIN ====================
    
    public static void main(String[] args) {
        System.out.println("=== TAREA UNIDAD 4 - TEORÍA DE LA COMPLEJIDAD ===\n");
        System.out.println("VERSIÓN COMPLETA - UN SOLO ARCHIVO\n");
        
        // ===== PARTE 1: Matriz 1000x1000 =====
        System.out.println("PARTE 1: MATRIZ 1000x1000 CON NÚMEROS ALEATORIOS");
        System.out.println("=================================================");
        
        int[][] matriz = generarMatriz();
        imprimirMatriz(matriz, 3, 5);
        
        int[] array = matrizToArray(matriz);
        int[] arrayOrdenado = Arrays.copyOf(array, array.length);
        Arrays.sort(arrayOrdenado);
        
        // ===== BÚSQUEDAS =====
        System.out.println("\n--- 1a. BÚSQUEDA DE NÚMERO x y -x ---");
        int x = 42;
        System.out.println("Buscando: " + x + " y " + (-x));
        
        System.out.println("\n1. EN ARRAY DESORDENADO (solo secuencial):");
        ResultadoBusqueda res1 = busquedaSecuencial(array, x);
        res1.imprimir();
        
        ResultadoBusqueda res2 = busquedaSecuencial(array, -x);
        res2.imprimir();
        
        System.out.println("\n2. EN ARRAY ORDENADO (todos los métodos):");
        ResultadoBusqueda res3 = busquedaBinaria(arrayOrdenado, x);
        res3.imprimir();
        
        ResultadoBusqueda res4 = busquedaInterpolacion(arrayOrdenado, x);
        res4.imprimir();
        
        ResultadoBusqueda res5 = busquedaSecuencial(arrayOrdenado, x);
        res5.imprimir();
        
        // ===== DESCRIPCIÓN DE DIFERENCIAS =====
        System.out.println("\n--- DESCRIPCIÓN DE DIFERENCIAS ENTRE ALGORITMOS DE BÚSQUEDA ---");
        System.out.println("1. BÚSQUEDA SECUENCIAL:");
        System.out.println("   - Complejidad: O(n) - lineal");
        System.out.println("   - Ventaja: Funciona en arrays desordenados, implementación simple");
        System.out.println("   - Desventaja: Muy lenta para arrays grandes, recorre todo el array en peor caso");
        System.out.println("   - Uso recomendado: Arrays pequeños o cuando no se puede ordenar");
        
        System.out.println("\n2. BÚSQUEDA BINARIA:");
        System.out.println("   - Complejidad: O(log n) - logarítmica");
        System.out.println("   - Ventaja: Extremadamente rápida para arrays grandes");
        System.out.println("   - Desventaja: Requiere array ORDENADO previamente, más compleja de implementar");
        System.out.println("   - Uso recomendado: Arrays grandes ya ordenados, búsquedas frecuentes");
        
        System.out.println("\n3. BÚSQUEDA POR INTERPOLACIÓN:");
        System.out.println("   - Complejidad: O(log log n) en promedio (mejor que binaria)");
        System.out.println("   - Ventaja: Más rápida que binaria si los datos están uniformemente distribuidos");
        System.out.println("   - Desventaja: Peor caso O(n), requiere datos uniformes y ordenados");
        System.out.println("   - Uso recomendado: Arrays grandes, ordenados, con distribución uniforme");
        
        // ===== ORDENACIONES =====
        System.out.println("\n\n--- 1b. ORDENACIÓN DE ELEMENTOS (primeros 1000 elementos) ---");
        int[] subArray = Arrays.copyOfRange(array, 0, 1000);
        
        bubbleSort(subArray).imprimir();
        insertionSort(subArray).imprimir();
        mergeSort(subArray).imprimir();
        shellSort(subArray).imprimir();
        countingSort(subArray).imprimir();
        radixSort(subArray).imprimir();
        
        // ===== PARTE 2: PROBLEMA DE COMPLEJIDAD =====
        System.out.println("\n\nPARTE 2: PROBLEMA DE PROGRAMACIÓN - COMPLEJIDAD ALGORÍTMICA");
        System.out.println("=============================================================");
        
        System.out.println("PROBLEMA: Encontrar la suma máxima de un subarreglo contiguo");
        System.out.println("EJEMPLO: Dado [-2, 1, -3, 4, -1, 2, 1, -5, 4]");
        System.out.println("         La suma máxima es 6 (subarreglo [4, -1, 2, 1])");
        
        int[] problemaArray = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("\nArray de prueba: " + Arrays.toString(problemaArray));
        
        System.out.println("\n--- SOLUCIÓN 1: GENÉRICA (no optimizada) ---");
        ResultadoProblema solucion1 = maxSubArraySumBruteForce(problemaArray);
        solucion1.imprimir();
        
        System.out.println("\n--- SOLUCIÓN 2: OPTIMIZADA ---");
        ResultadoProblema solucion2 = maxSubArraySumKadane(problemaArray);
        solucion2.imprimir();
        
        System.out.println("\n--- COMPARACIÓN DE EFICIENCIA ---");
        System.out.println("Mejora en operaciones: " + 
            (solucion1.operaciones - solucion2.operaciones) + " operaciones menos");
        System.out.println("Reducción de tiempo: " + 
            String.format("%.2f", (solucion1.tiempoNanosegundos/(double)solucion2.tiempoNanosegundos)) + " veces más rápido");
        System.out.println("Para n=9 elementos: Fuerza Bruta hace " + solucion1.operaciones + 
            " operaciones, Kadane hace " + solucion2.operaciones);
        System.out.println("Para n=1000 elementos: Fuerza Bruta haría ~500,000 operaciones, Kadane haría ~1000");
        
        // ===== ESPECIFICACIONES DEL EQUIPO =====
        System.out.println("\n=== CARACTERÍSTICAS DEL ORDENADOR ===");
        System.out.println("Sistema operativo: " + System.getProperty("os.name"));
        System.out.println("Versión Java: " + System.getProperty("java.version"));
        System.out.println("Arquitectura: " + System.getProperty("os.arch"));
        System.out.println("Número de procesadores: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Memoria total JVM: " + Runtime.getRuntime().totalMemory() / (1024*1024) + " MB");
        System.out.println("Memoria libre JVM: " + Runtime.getRuntime().freeMemory() / (1024*1024) + " MB");
        System.out.println("Memoria máxima JVM: " + Runtime.getRuntime().maxMemory() / (1024*1024) + " MB");
        
        // ===== RESUMEN DE COMPLEJIDADES =====
        System.out.println("\n=== RESUMEN DE COMPLEJIDADES ALGORÍTMICAS ===");
        
        System.out.println("\nBÚSQUEDAS:");
        System.out.println("• Secuencial: O(n) tiempo, O(1) espacio");
        System.out.println("• Binaria: O(log n) tiempo, O(1) espacio");
        System.out.println("• Interpolación: O(log log n) tiempo promedio, O(1) espacio");
        
        System.out.println("\nORDENACIÓN:");
        System.out.println("• Bubble Sort: O(n²) tiempo, O(1) espacio");
        System.out.println("• Insertion Sort: O(n²) tiempo, O(1) espacio");
        System.out.println("• Merge Sort: O(n log n) tiempo, O(n) espacio");
        System.out.println("• Shell Sort: O(n log n) a O(n²) tiempo, O(1) espacio");
        System.out.println("• Counting Sort: O(n + k) tiempo, O(n + k) espacio");
        System.out.println("• Radix Sort: O(nk) tiempo, O(n + k) espacio");
        
        System.out.println("\nPROBLEMA DE SUMA MÁXIMA:");
        System.out.println("• Fuerza Bruta: O(n²) tiempo, O(1) espacio");
        System.out.println("• Algoritmo de Kadane: O(n) tiempo, O(1) espacio");
        
        System.out.println("\n=== TAREA COMPLETADA CORRECTAMENTE ===");
        System.out.println("Fecha y hora de ejecución: " + new java.util.Date());
    }
}