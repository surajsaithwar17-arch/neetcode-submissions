class Solution {
    public boolean isAnagram(String s, String t) {
        int m=s.length();
        int n=t.length();
        HashMap<Character,Integer> hm=new HashMap<>();

        if(m!=n){
            return false;
        }
        for(int i=0;i<m;i++){
            char ch=s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }

        for(int i=0;i<n;i++){
            char ch=t.charAt(i);
            if(!hm.containsKey(ch)){
                return false;
            }
            hm.put(ch,hm.get(ch)-1);
            if(hm.get(ch)<0){
                return false;
            }
        }
        return true;
    }
}
