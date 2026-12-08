class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int best = 0;
        int maxfreq = 0;
        int l = 0;
        for(int i=0;i<s.length();i++)
        {
            count[s.charAt(i)-'A']++;
            maxfreq = Math.max(maxfreq, count[s.charAt(i)-'A']);
            if((i-l+1)-maxfreq>k)
            {
                count[s.charAt(l)-'A']--;
                l++;
            }
            best = Math.max(best, i-l+1);
        }
        return best;
        
    }
}
