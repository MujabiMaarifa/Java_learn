package two_pointers;

import java.util.Arrays;

public class Two_sum {

    public int[] two_sum(int[] nums, int target) {
        int front = 0;
        int back = nums.length - 1;

        while (front < back) {
            int sum = nums[front] + nums[back];
            if (sum == target) {
                return new int[]{front + 1, back + 1}; // 1-based indexing
            } else if (sum < target) {
                front++;
            } else {
                back--;
            }
        }

        return new int[0]; // No result found
    }

    public static void main(String[] args) {
        int[] input = {1, 2, 3, 4, 5, 6, 10};
        int target = 15;

        Two_sum solver = new Two_sum();
        int[] result = solver.two_sum(input, target);

        System.out.println(Arrays.toString(result));
    }
}
