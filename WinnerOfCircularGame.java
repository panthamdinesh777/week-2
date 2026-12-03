
import java.util.ArrayList;

public class WinnerOfCircularGame {
    public static void main(String[] args) {
        // Example 1: n = 5, k = 2 -> Expected Output: 3
        int n = 5;
        int k = 2;

        ArrayList<Integer> friends = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            friends.add(i);
        }

        int index = 0;
        while (friends.size() > 1) {
            index = (index + k - 1) % friends.size();
            friends.remove(index);
        }

        System.out.println("Winner: " + friends.get(0));
    }
}