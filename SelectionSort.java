public class SelectionSort {


    public static void selectionSort(int[] array) {
        int n = array.length;

       
        for (int i = 0; i < n - 1; i++) {
       
            int indiceMenor = i;

            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[indiceMenor]) {
                    indiceMenor = j;
                }
            }

            int temp = array[i];
            array[i] = array[indiceMenor];
            array[indiceMenor] = temp;
        }
    }

    public static void main(String[] args) {
        int[] numeros = {64, 25, 12, 22, 11};

        System.out.println("Array antes ordenação:");
        imprimirArray(numeros);

        selectionSort(numeros);

        System.out.println("\nArray ordenado:");
        imprimirArray(numeros);
    }


    public static void imprimirArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
