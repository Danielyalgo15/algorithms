public class Main {
    public static void main(String[] args) {

        int[] arr1 = {5, 3, 8, 2};
        int[] arr2 = {1, 2, 3, 4, 5};
        int[] arr3 = {5, 4, 3, 2, 1};

        System.out.println("=== CASO 1 ===");
        BubbleSortMejorado.ordenar(arr1);

        System.out.println("\n=== CASO 2 ===");
        BubbleSortMejorado.ordenar(arr2);

        System.out.println("\n=== CASO 3 ===");
        BubbleSortMejorado.ordenar(arr3);
    }
}
