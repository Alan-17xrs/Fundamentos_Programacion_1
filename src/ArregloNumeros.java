public static void mostrarArreglo(int[] numeros) {
    for (int i = 0; i < numeros.length; i++) {
        System.out.print(numeros[i]);
        if (i < numeros.length - 1) {
            System.out.print(", ");
        }
    }
    System.out.println();
}
public static void invertirArreglo(int[] numeros) {
    int inicio = 0;
    int fin = numeros.length - 1;
    while (inicio < fin) {
        int temp = numeros[inicio];
        numeros[inicio] = numeros[fin];
        numeros[fin] = temp;
        inicio++;
        fin--;
    }
}
public static int buscarNumero(int[] numeros, int numeroBuscado) {
    for (int i = 0; i < numeros.length; i++) {
        if (numeros[i] == numeroBuscado) {
            return i + 1;
        }
    }
    return -1;
}
void main() {
    int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};
    System.out.println("Arreglo original: ");
    mostrarArreglo(numeros);
    invertirArreglo(numeros);
    System.out.println("Arreglo invertido: ");
    mostrarArreglo(numeros);
    int posicion20 = buscarNumero(numeros, 20);
    if (posicion20 != -1) {
        System.out.println("El 20 quedó en la posición " + posicion20);
    } else {
        System.out.println("El 20 no está en el arreglo (-1)");
    }
    int posicion99 = buscarNumero(numeros, 99);
    if (posicion99 != -1) {
        System.out.println("El 99 quedó en la posición " + posicion99);
    } else {
        System.out.println("El 99 no está en el arreglo (-1)");
    }
}