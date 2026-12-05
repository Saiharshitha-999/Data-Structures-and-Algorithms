import java.util.Arrays;

class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people); // Sort in ascending order: [3, 3, 4, 5]
        
        int left = 0;                  // Lightest person
        int right = people.length - 1; // Heaviest person
        int boats = 0;

        while (left <= right) {
            // If lightest and heaviest can share a boat, pair them
            if (people[left] + people[right] <= limit) {
                left++;
            }
            // Heaviest person always takes the boat
            right--;
            boats++;
        }

        return boats;
    }
}
