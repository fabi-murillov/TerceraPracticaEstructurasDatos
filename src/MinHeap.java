import java.util.ArrayList;
import java.util.Scanner;

public class MinHeap {

    // Atributos
    private ArrayList<Integer> monticulo;

    // Métodos
    // Constructor 
    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    // Operaciones
    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    public int tamano() {
        return monticulo.size();
    }

    private int getIzq(int i) {
        return (2 * i) + 1;
    }

    private int getDer(int i) {
        return (2 * i) + 2;
    }

    private int getPadre(int i) {
        return Math.floorDiv(i - 1, 2);
    }

    private void intercambiar(int i, int j) {
        int temp = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temp);
    }

    public void insertar(int nodo) {
        monticulo.add(nodo);
        upHeapify(monticulo.size() - 1);
    }

    private void upHeapify(int i) {
        if (i <= 0) {
            return;
        }
        int padre = getPadre(i);
        if (monticulo.get(i) < monticulo.get(padre)) {
            intercambiar(i, padre);
            upHeapify(padre);
        }
    }

    public Integer eliminarMin() {
        if (estaVacio()) {
            return null;
        }
        int min = monticulo.get(0);
        int ultimo = monticulo.remove(monticulo.size() - 1);
        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return min;
    }

    private void downHeapify(int i) {
        int izq = getIzq(i);
        int der = getDer(i);
        int menor = i;

        if (izq < monticulo.size() && monticulo.get(izq) < monticulo.get(menor)) {
            menor = izq;
        }
        if (der < monticulo.size() && monticulo.get(der) < monticulo.get(menor)) {
            menor = der;
        }
        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor);
        }
    }

    public Integer peek() {
        if (estaVacio()) {
            return null;
        }
        return monticulo.get(0);
    }

    public void heapify(int[] arreglo) {
        monticulo.clear();
        for (int valor : arreglo) {
            monticulo.add(valor);
        }
        for (int i = getPadre(monticulo.size() - 1); i >= 0; i--) {
            downHeapify(i);
        }
    }

    @Override
    public String toString() {
        return monticulo.toString();
    }

    public static void main(String[] args) {
        MinHeap heap = new MinHeap();
        Scanner scanner = new Scanner(System.in);
        menu(heap, scanner);
        scanner.close();
    }

    private static void menu(MinHeap heap, Scanner scanner) {
        int opcion;
        do {
            mostrarOpciones();
            opcion = leerEntero(scanner, "Seleccione una opción: ");
            System.out.println();

            switch (opcion) {
                case 1:
                    opcionInsertar(heap, scanner);
                    break;
                case 2:
                    opcionEliminarMin(heap);
                    break;
                case 3:
                    opcionPeek(heap);
                    break;
                case 4:
                    opcionHeapify(heap, scanner);
                    break;
                case 5:
                    opcionMostrar(heap);
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
            System.out.println();
        } while (opcion != 0);
    }

    private static void mostrarOpciones() {
        System.out.println("===== MONTÍCULO MÍNIMO (MIN-HEAP) =====");
        System.out.println("1. Insertar un valor");
        System.out.println("2. Eliminar el mínimo");
        System.out.println("3. Ver la cima (peek)");
        System.out.println("4. Construir montículo desde un arreglo (heapify)");
        System.out.println("5. Mostrar el montículo");
        System.out.println("0. Salir");
        System.out.println("=======================================");
    }

    private static void opcionInsertar(MinHeap heap, Scanner scanner) {
        int valor = leerEntero(scanner, "Valor a insertar: ");
        heap.insertar(valor);
        System.out.println("Se insertó el valor " + valor + ".");
        System.out.println("Montículo: " + heap);
    }

    private static void opcionEliminarMin(MinHeap heap) {
        Integer min = heap.eliminarMin();
        if (min == null) {
            System.out.println("El montículo está vacío.");
        } else {
            System.out.println("Se eliminó el mínimo: " + min);
            System.out.println("Montículo: " + heap);
        }
    }

    private static void opcionPeek(MinHeap heap) {
        Integer cima = heap.peek();
        if (cima == null) {
            System.out.println("El montículo está vacío.");
        } else {
            System.out.println("La cima del montículo es: " + cima);
        }
    }

    private static void opcionHeapify(MinHeap heap, Scanner scanner) {
        System.out.print("Ingrese los números separados por espacios o comas: ");
        String linea = scanner.nextLine().trim();
        if (linea.isEmpty()) {
            System.out.println("No se ingresaron valores.");
            return;
        }
        String[] partes = linea.split("[\\s,]+");
        int[] arreglo = new int[partes.length];
        try {
            for (int i = 0; i < partes.length; i++) {
                arreglo[i] = Integer.parseInt(partes[i]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Solo se permiten números enteros.");
            return;
        }
        heap.heapify(arreglo);
        System.out.println("Montículo construido: " + heap);
    }

    private static void opcionMostrar(MinHeap heap) {
        if (heap.estaVacio()) {
            System.out.println("El montículo está vacío.");
        } else {
            System.out.println("Montículo (" + heap.tamano() + " elementos): " + heap);
        }
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }
}
