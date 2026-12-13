class Solution {
    public int trap(int[] height) {
        int ans =0;
        int n = height.length;
        int lmax=height[0];
        int rmax=height[n-1];
        int l=0;
        int r=n-1;

        while(l<r){
            lmax=Math.max(lmax,height[l]);
            rmax = Math.max(rmax,height[r]);

            if(lmax<rmax){
                ans+=lmax-height[l];
                l++;
            }
            else{
                ans+=rmax-height[r];
                r--;
            }

            if(l==r){
                break;
            }
        }
        return ans;
        
    }
}