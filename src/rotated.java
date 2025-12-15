import java.util.Arrays;

public class rotated {
    public static void main(String[] args) {
       int[] nums={0,1,2,4,5,6,7};
       int target=0;
       search(nums,target);

    }
    static void search(int[] nums,int target){
        int k=3;
        int start=0;
        int end= nums.length-1;
        while(k>0){
            for (int i = 0; i < nums.length; i++) {
                nums[0]=nums[end];
                nums[i++]=nums[i];
                System.out.println(Arrays.toString(nums));
            }
            k--;

        }


    }
}
