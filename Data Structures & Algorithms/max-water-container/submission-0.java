class Solution {
    public int maxArea(int[] heights) {
        
        int n=heights.length;
        int max_area=Integer.MIN_VALUE;
        // Bruteforce Approach....
        // for(int i=0;i<n-1;i++){
        //     for(int j=i+1;j<n;j++){
        //         int h=Math.min(heights[i],heights[j]);
        //         int w=j-i;
        //         int area=h*w;
        //         max_area=Math.max(max_area,area);
        //     }
        // }
        int l=0;
        int r=n-1;
        while(l<=r){
            int h = Math.min(heights[l],heights[r]);
            int w=r-l;
            int area=h*w;
            max_area=Math.max(max_area,area);

            if(heights[l]>heights[r]){
                r--;
            }
            else{
                l++;
            }
        }
        return max_area;
    }
}
