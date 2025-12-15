//copied try again very important.
public class SplitarrLargeno {
    public static void main(String[] args) {
        int[] nums={7,2,5,10,8};
        int k=3;
        System.out.println(splitarr(nums,k));

    }

    static int splitarr(int[] nums,int k){
        int start=0;
        int end=0;
        for (int i = 0; i < nums.length; i++) {

            start=Math.max(start,nums[i]);
            end=end+nums[i];
        }

        while (start<end){
            int mid=start+(end-start)/2;

            int sum=0,piece=1;
            for(int num:nums){
                if(sum+num>mid){
                    sum=num;
                    piece++;
                }else {
                    sum+=num;
                }

            }
            if(piece>k){
                start=mid+1;

            }
            else {
                end=mid;
            }

        }

       return end;

    }

}
