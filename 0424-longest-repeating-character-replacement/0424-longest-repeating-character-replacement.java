class Solution {
    private int find(int[] a){
        int maxc = -1;
        for(int i=0; i<a.length; i++){
            maxc = Math.max(maxc, a[i]);
        }
        return maxc;
    }

    public int characterReplacement(String s, int k) {
        int low = 0, res = Integer.MIN_VALUE;
        int[] f = new int[256];

        for(int high=0; high<s.length(); high++){
            f[s.charAt(high)]++;
            int len = high-low+1;
            int diff = len - find(f);

            while(diff > k){
                f[s.charAt(low)]--;
                low++;
                len = high-low+1;
                diff = len - find(f);
            }

            len = high-low+1;
            res = Math.max(res,len);
        }

        return res == Integer.MIN_VALUE?0:res;
    }
}