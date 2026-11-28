import java.util.Random;

public class Exercicio2 {
    public static void main(String[] args) {
        int[][] matrix = new int[3][3];
        Random random = new Random();
        int smallest = Integer.MAX_VALUE, largest = Integer.MIN_VALUE;
        int smallestRow = 0, smallestColumn = 0, largestRow = 0, largestColumn = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                int value = random.nextInt(19) - 9;
                matrix[row][column] = value;
                System.out.printf("%4d", value);
                if (value < smallest) { smallest = value; smallestRow = row; smallestColumn = column; }
                if (value > largest) { largest = value; largestRow = row; largestColumn = column; }
            }
            System.out.println();
        }
        System.out.printf("Maior: %d (linha %d, coluna %d)%n", largest, largestRow + 1, largestColumn + 1);
        System.out.printf("Menor: %d (linha %d, coluna %d)%n", smallest, smallestRow + 1, smallestColumn + 1);
    }
}