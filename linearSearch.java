public class linearSearch {
    public static int linear_Search(int[]nums, int target){
        for(int i=0; i<nums.length; i++){
            if(target == nums[i]){
                return i;
            }
        }
        return -1;

    }
    
    public static void main(String[] args){
        int[] nums = {5, 1, 8, 2, 9};
        int target = 2;
        System.out.println(linear_Search(nums, target));
    }
}
