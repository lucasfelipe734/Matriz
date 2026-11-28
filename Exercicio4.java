import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Exercicio4 {
    public static void main(String[] args) {
        int[][] card = new int[3][3];
        boolean[][] marked = new boolean[3][3];
        Random random = new Random();
        List<Integer> numbers = new ArrayList<>();
        for (int number = 1; number <= 75; number++) numbers.add(number);
        Collections.shuffle(numbers, random);
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                card[row][column] = numbers.get(row * 3 + column);
                System.out.printf("%4d", card[row][column]);
            }
            System.out.println();
        }
        Collections.shuffle(numbers, random);
        for (int round = 0; round < numbers.size(); round++) {
            int drawn = numbers.get(round);
            for (int row = 0; row < 3; row++) {
                for (int column = 0; column < 3; column++) {
                    if (card[row][column] == drawn) marked[row][column] = true;
                }
            }
            boolean bingo = true;
            for (boolean[] row : marked) for (boolean cell : row) bingo &= cell;
            if (bingo) {
                System.out.printf("Bingo apos %d sorteios!%n", round + 1);
                return;
            }
        }
    }
}
