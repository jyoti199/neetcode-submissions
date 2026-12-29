class Solution {
    public int[] twoSum(int[] nums, int target) {
        int ans[]=new int[2];
        for(int i=0;i<nums.length-1;i++){
            int x=target-nums[i];
            int start=i+1;
            int end=nums.length-1;
            while(start<=end){
                if(nums[start]==x){
                    ans[0]=i;
                    ans[1]=start;
                    return ans;
                }
                else{
                    start++;
                }
            }
        }
        return ans;
    }
}
