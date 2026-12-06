class Solution {
    public int findContentChildren(int[] Student,int[] Cookie) 
    {
        Arrays.sort(Student);
        Arrays.sort(Cookie);
        int n1 = Cookie.length;
        int n2 = Student.length;
        int i = 0;
        int j = 0;
        int count = 0;
        while(i < n1 && j < n2)
        {
            if(Cookie[i] >= Student[j])
            {
                i++;
                j++;
                count++;
            }
            else
            {
                i++;
            }
        }
        return count;
    }
}