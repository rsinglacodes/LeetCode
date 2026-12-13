class Solution {
    public int maxArea(int[] height) {
       int ans =0;
       int n= height.length;
       int l=0;
       int r=n-1;
       int lmax=height[0];
       int rmax=height[n-1];

        while(l<r){
            lmax = Math.max(lmax,height[l]);
            rmax = Math.max(rmax,height[r]);

            if(lmax<rmax){
                ans=Math.max(ans,lmax*(r-l));
                l++;
            }
            else{
                ans=Math.max(ans,rmax*(r-l));
                r--;
            }
        }
        return ans;
    }
}