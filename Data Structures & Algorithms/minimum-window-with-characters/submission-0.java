class Solution {
    public String minWindow(String s, String t) 
    {
        int[] need = new int[128];
        int[] have = new int[128];
        for(char c: t.toCharArray())
        {
            need[c]++;
        }    
        int matched = 0;
        int l=0;
        int start = 0;
        int minlen = Integer.MAX_VALUE;
        for(int r=0;r<s.length();r++)
        {
            char c =  s.charAt(r);
            have[c]++;
            if(have[c]<=need[c])
            {
                matched++;
            }

            while(matched==t.length())
            {
                if(r-l+1<minlen)
                {
                    minlen = r - l+1;
                    start = l;
                }
                char d = s.charAt(l);
                have[d]--;
                if(have[d]<need[d])
                {
                    matched--;
                }
                l++;
            

            }
        }
        if(minlen==Integer.MAX_VALUE)return "";
        return s.substring(start, start+minlen);

    }
}
