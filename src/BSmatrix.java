import java.util.Arrays;

public class BSmatrix {
    public static void main(String[] args) {
      int[][] nums={
              {10,20,30,40},
              {15,25,35,45},
              {22,29,37,49},
              {25,30,40,50}
      };
      int target=30;

        System.out.println(Arrays.toString(search(nums, target)));
    }
    static int[] search(int[][] nums,int target){
        int row=0;
        int col= nums.length-1;
        //int a=0;
        while (row< nums.length&&col>=0){


            if(target > nums[row][col]){
                row++;
               // a++;

            } else if (target<nums[row][col]) {
                col--;
                //a++;

            }
            else return new int[]{row,col};


        }


      return new int[]{-1,-1};
    }
}
