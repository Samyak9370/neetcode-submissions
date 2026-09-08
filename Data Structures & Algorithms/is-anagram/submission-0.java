class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int cha[]=new int[26];
        for(int i=0;i<s.length();i++){
        int idx=s.charAt(i)-'a';
        cha[idx]++;
        }
        for(int j=0;j<t.length();j++){
            int idx=t.charAt(j)-'a';
            cha[idx]--;
        }
        for(int i: cha){
            if(i!=0){
                return false;
            }
        }
        return true;
}
}
