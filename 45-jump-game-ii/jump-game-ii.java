class Solution {
    public int jump(int[] nums) 
    {
        int totaljumps = 0;
        int current = 0;
        int f = 0;

        for(int i = 0; i < nums.length - 1; i++)
        {
            f = Math.max(f, i + nums[i]);
            if(current == i)
            {
                totaljumps++;
                current = f;
            }
        }
        return totaljumps;

    }
}