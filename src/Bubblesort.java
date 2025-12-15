import java.util.Arrays;

public class Bubblesort {
    public static void main(String[] args) {
        int[] nums={10,3,5,9,2};

        sort(nums);
        //System.out.println(sort(nums));
    }
    static void sort(int[] nums){
        //int start=0;
        //int end= nums.length-1;
        int temp=0;
        for (int i = 0; i < nums.length; i++) {
            for(int j=1;j< nums.length-i;j++) {
                if (nums[j-1] > nums[j]) {
                    temp = nums[j-1];
                    nums[j-1] = nums[j];
                    nums[j] = temp;
                    //start++;

                }
            }


        }


        System.out.println(Arrays.toString(nums));

    }
}
