import java.util.Arrays;

public class Setmismatch {
    public static void main(String[] args) {
        int[] nums={1,1};
        System.out.println(Arrays.toString(mismatch(nums)));
    }

    static int[] mismatch(int[] nums){
        int start=0;
        while (start< nums.length){
            int correct=nums[start]-1;
            if(nums[start]!= nums[correct]){
                int temp=nums[correct];
                nums[correct]=nums[start];
                nums[start]=temp;
            }
            else {
                start++;
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if(nums[i]!=i+1){
                return new int[]{nums[i],i+1};
            }
            //return new int[]{nums.length,nums[nums.length]};


        }
        return new int[]{nums.length,nums[nums.length-1]};
        //return new int[]{-1,-1};

    }
}
