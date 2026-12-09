class Solution {
    public List<Integer> partitionLabels(String s) 
    {
        int[] lastindex = new int[26];
        int n = s.length();
        for(int i = 0; i < n; i++)
        {
            lastindex[s.charAt(i) - 'a'] = i; 
        }
        int start = 0;
        int end = 0;
        List<Integer> l = new ArrayList<>();
        for(int i = 0; i < n; i++)
        {
            int index = lastindex[s.charAt(i) - 'a'];
            end = Math.max(end,index);
            if(i == end)
            {
                l.add(end - start + 1);
                start = i + 1;
            }
        }
        return l;

    }
}