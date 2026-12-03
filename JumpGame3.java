
import java.util.*;

public class JumpGame3 {
    public static void main(String[] args) {
        int[] arr = {4, 2, 3, 0, 3, 1, 2};
        int start = 5;

        boolean[] visited = new boolean[arr.length];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        visited[start] = true;

        boolean canReachZero = false;

        while (!queue.isEmpty()) {
            int curr = queue.poll();

            if (arr[curr] == 0) {
                canReachZero = true;
                break;
            }

            int right = curr + arr[curr];
            int left = curr - arr[curr];

            if (right < arr.length && !visited[right]) {
                visited[right] = true;
                queue.add(right);
            }
            if (left >= 0 && !visited[left]) {
                visited[left] = true;
                queue.add(left);
            }
        }

        System.out.println(canReachZero);
    }
}
