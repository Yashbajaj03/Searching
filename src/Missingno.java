public class Missingno {
    public static void main(String[] args) {
       int[] nums={0,1};
       int a=missno(nums);
        System.out.println(a);
    }

    static int missno(int[] nums){
        int n=0;
            while (n <nums.length) {
               int correct= nums[n];
               if(nums[n]!=nums[correct] && nums[n]< nums.length ){
                   int temp=nums[correct];
                   nums[correct]=nums[n];
                   nums[n]=temp;
               }
               else {
                   n++;
               }

            }
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]!=i){
                return i;
            }
            // return nums.length;

        }
          return nums.length;


    }
}
