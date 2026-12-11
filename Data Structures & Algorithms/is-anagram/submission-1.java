class Solution {
    public boolean isAnagram(String s, String t) {
        int m=s.length();
        int n=t.length();
        HashMap<Character,Integer> hm1=new HashMap<>();
        HashMap<Character,Integer> hm2=new HashMap<>();

        if(m!=n){
            return false;
        }
        for(int i=0;i<n;i++){
            char ch1=s.charAt(i);
            char ch2=t.charAt(i);
            hm1.put(ch1,hm1.getOrDefault(ch1,0)+1);
            hm2.put(ch2,hm2.getOrDefault(ch2,0)+1);
        }
        return hm1.equals(hm2);
    }
}
