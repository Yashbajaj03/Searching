//try agrin..
import java.util.Arrays;

public class Selesort {
    public static void main(String[] args) {
        int[] nums={5,9,10,-2};
        //selesort(nums);
        insertion(nums);
        System.out.println(Arrays.toString(nums));
    }

    static void insertion(int[] nums){
        for (int i = 0; i < nums.length-1; i++) {
            for (int j = i+1; j >0 ; j--) {
                if(nums[j]<nums[j-1]){
                    swap(nums,j,j-1);
                }
                else {
                    break;
                }

            }

        }

    }

     static void selesort(int[] nums) {
         for (int i = 0; i < nums.length ; i++) {
             int end= nums.length-i-1;
             int maxin=greatno(nums,0,end);
             swap(nums,maxin,end);


         }

    }

    static void swap(int[] nums,int first,int second){
        int temp=nums[first];
        nums[first]=nums[second];
        nums[second]=temp;

    }

     static int greatno(int[] nums, int start, int end) {
        int max=start;
         for (int i = start; i <=end; i++) {
             if(nums[max]<nums[i]){
                 max=i;
             }
         }

        return max;

    }

}
