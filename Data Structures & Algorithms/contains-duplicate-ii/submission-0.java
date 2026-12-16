class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int r=0;r<n;r++){
            if(map.containsKey(nums[r])){
                if(r-map.get(nums[r])<=k){
                    return true;
                } 
            }
              map.put(nums[r], r);
        }
        return false;
        }    
    }
