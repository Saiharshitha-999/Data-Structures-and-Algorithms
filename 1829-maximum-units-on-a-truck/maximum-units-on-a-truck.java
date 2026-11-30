class Solution {
    public int maximumUnits(int[][] B, int T) {
        Arrays.sort(B, (a,b) -> b[1] - a[1]);
        int maxunits = 0;
        int truck = 0;
        for(int[] i : B)
        {
            if(truck + i[0] > T)
            {
                 maxunits = maxunits + (T - truck) * i[1];
                truck = truck + (T - truck);
               
            }
            else
            {
                truck = truck + i[0];
                maxunits = maxunits + i[0] * i[1];
            }
        }
        return maxunits;
    }
}