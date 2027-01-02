class Solution {
    public void sortColors(int[] nums) {
        int left = 0, right = nums.length - 1 , middle = 0;
        while(middle<=right){
            if(nums[middle] == 0){
                int temo = nums[left];
                nums[left] = nums[middle];
                nums[middle] = temo;
                left++;
                middle++;
            }
            else if(nums[middle]==1){
                middle++;
            }
            else{
                int temo = nums[middle];
                nums[middle] = nums[right];
                nums[right] = temo;
                right--;
            }
        }                                
    }
}