import java.util.Arrays;

public class ivaan {
    public static void SelectionSort(int nums[]) {
        for (int i = 0; i < nums.length; i++) {
            int idx = i;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[idx]) {
                    idx = j;
                }
            }
            //SWAP
            int temp = nums[i];
            nums[i] = nums[idx];
            nums[idx] = temp;
        }
    }

    public static void main(String args[]) {
        int nums[] = {5, 4, 1, 3, 2};
        SelectionSort(nums);
        System.out.println(Arrays.toString(nums));
    }
}
