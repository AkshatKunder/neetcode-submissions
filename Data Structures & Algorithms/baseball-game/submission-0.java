class Solution {
    public int calPoints(String[] operations) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<operations.length;i++)
        {
            String c = operations[i];
            if(c.equals("+"))
            {
                int m = list.get(list.size()-1);
                int n = list.get(list.size()-2);
                list.add(m+n);
            }
            else if(c.equals("C"))
            {
                list.remove(list.size()-1);
            }
            else if(c.equals("D"))
            {
                int k = list.get(list.size()-1);
                list.add(k*2);
            }
            else
            {
                int f = Integer.parseInt(c); 
                list.add(f);
            }

        }
        int sum = 0;
        for(int x : list)
        {
            sum += x;
        }
        return sum;
        
    }
}