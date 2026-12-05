import java.util.PriorityQueue;

class Solution {
    public int numRescueBoats(int[] people, int limit) {
        PriorityQueue<Integer> maxPq = new PriorityQueue<>((a, b) -> b - a);
        PriorityQueue<Integer> minPq = new PriorityQueue<>((a, b) -> a - b);

        for (int p : people) {
            maxPq.offer(p);
            minPq.offer(p);
        }

        int boats = 0;
        int rescued = 0;
        int n = people.length;

        while (rescued < n) {
            int heaviest = maxPq.poll();
            rescued++;

            if (rescued < n && heaviest + minPq.peek() <= limit) {
                minPq.poll();
                rescued++;
            }

            boats++;
        }

        return boats;
    }
}
