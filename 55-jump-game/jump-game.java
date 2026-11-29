class Solution {
    public boolean canJump(int[] nums) 
    {
        int n = nums.length - 1;
        int farthest = n;
        int i = n - 1 ;
        while(i >= 0)
        {
            int val = i + nums[i];
            if(val >= farthest)
            {
                farthest = i;
            }
            i--;
        }
        if(farthest == 0)
        {
            return true;
        }
        return false;
    }
}