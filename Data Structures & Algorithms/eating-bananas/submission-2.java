class Solution {
    public int minEatingSpeed(int[] piles, int h) 
    {
        Arrays.sort(piles);
        int total = 0;

        int left = 1;
        int right = piles[piles.length-1];
        while(left<right)
        {
            int mid = left + (right -left) / 2;
            long hours = 0;
            for(int x: piles)
            {
                hours+= (x+mid-1)/mid;
            }
            if(hours<=h)
            {
                right = mid;
            }
            else
            {
                left = mid + 1;
            }      
        }
        return left;
    }
}
