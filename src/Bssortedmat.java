import java.util.Arrays;

public class Bssortedmat {
    public static void main(String[] args) {
        int[][] nums={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };
        int target=11;
        System.out.println(Arrays.toString(search(nums,target)));
    }
    static int[] search(int[][]nums,int target){
        int row=0;
        int col= nums.length-1;
        while (row< nums.length&&col>=0){
            int mid=col/2;
            if(nums[row][mid]==target){
                return new int[]{row,mid};
            } else if (nums[row][col]<target) {
                row++;

            }
            else col--;
        }

        return new int[]{-1,-1};
    }
}
