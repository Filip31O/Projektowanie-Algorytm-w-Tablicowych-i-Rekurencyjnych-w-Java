public class Main {

    public static void main(String[] args) {

        int[] dane = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("Tablica przed sortowaniem:");

        for (int x : dane) {
            System.out.print(x + " ");
        }
        
        MergeSortAktualny.sortuj(dane);

        System.out.println("\n\nTablica po sortowaniu:");

        for (int x : dane) {
            System.out.print(x + " ");
        }
    }
}