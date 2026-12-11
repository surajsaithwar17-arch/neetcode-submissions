class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> hm1=new HashMap<>();
        HashMap<Character,Integer> hm2=new HashMap<>();
        int n=s.length();
        int m=t.length();

        if(n!=m){
            return false;
        }

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            hm1.put(ch,hm1.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<m;i++){
            char ch=t.charAt(i);
            hm2.put(ch,hm2.getOrDefault(ch,0)+1);
        }

        return hm1.equals(hm2);

    }
}
