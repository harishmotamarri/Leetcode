class Solution {
    public int[] twoSum(int[] nums, int target) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int num : nums){
            list.add(num);
        }
        for(int i =0;i<nums.length;i++){
            int l = target - nums[i];
            if(list.contains(l)){
                int index = list.indexOf(l);
                if(index != i){
                    return new int[]{i, index};
                };
            }
            }
            return new int[]{};
        }
    }
