public class Exercicio1 {
    public static void main(String[] args) {
        long value = 1;
        for (int row = 0; row < 4; row++) {
            for (int column = 0; column < 4; column++) {
                value *= 2;
                System.out.printf("%6d", value);
            }
            System.out.println();
        }
    }
}