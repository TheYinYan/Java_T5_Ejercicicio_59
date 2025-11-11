public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(System.console().readLine("Por favor, introduzca la altura del árbol: "));
        System.out.printf("%" + ((altura*2-1) / 2.0) + "s*%n", " ");
        for (int i = 1; i <= altura-2; i++) {
            for (int j = altura; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                if (i == altura-2)
                    System.out.print("^");
                else if (j == 1 || j == (2 * i - 1))
                    System.out.print("^");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
        System.out.printf("%" + ((altura*2-1) / 2.0) + "sY", " ");

    }
}
