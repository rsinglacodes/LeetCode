class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        String words[] = s.split(" ");
        for(String ab:words){
            for(char ch:ab.toCharArray()){
                if(Character.isLetterOrDigit(ch)){
                    ch = Character.toLowerCase(ch);
                    sb.append(ch);
                }
            }
            
        }
        String org = sb.toString();
        String rev=sb.reverse().toString();
        if(org.equals(rev)){
            return true;
        }
        else{
            return false;
        }
    }
}