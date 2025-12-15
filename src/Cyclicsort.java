import java.util.Arrays;

public class Cyclicsort {
    public static void main(String[] args) {
        int[] nums={10,8,7,6,5,9,3,1,2,4};
        cyclic(nums);
        System.out.println(Arrays.toString(nums));

    }
    static void cyclic(int[] nums ) {
       // int end = nums.length - 1;
        int start = 0;
       // int correct = nums[start] - 1;

        while (start < nums.length) {
            int correct = nums[start] - 1;
              if (nums[start]!= nums[correct]) {
                int temp = nums[correct];
                nums[correct] = nums[start];
                nums[start] = temp;

            } else {
                start++;
            }
        }
    }

}

