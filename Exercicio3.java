import java.util.Random;

public class Exercicio3 {
    public static void main(String[] args) {
        int[][] matrix = new int[3][4];
        Random random = new Random();
        for (int row = 0; row < matrix.length; row++) {
            int sum = 0;
            for (int column = 0; column < 3; column++) {
                matrix[row][column] = random.nextInt(19) - 9;
                sum += matrix[row][column];
                System.out.printf("%4d", matrix[row][column]);
            }
            matrix[row][3] = sum;
            System.out.printf(" | soma: %d%n", sum);
        }
    }
}