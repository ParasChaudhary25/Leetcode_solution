class Solution {
    public String reverseWords(String s) {
        int i=0;
        StringBuilder se=new StringBuilder();
        while(i<=s.length()){
            int j=i;
            while(j<s.length() && s.charAt(j)!=' '){
                j++;
            }
            
            StringBuilder ne=new StringBuilder();
            for(int k=j-1;k>=i;k--){
                ne.append(s.charAt(k));
            }
            if(j!=s.length()){
            ne.append(' ');}
            i=j+1;
            se.append(ne);
        }
        return se.toString();
    }
}