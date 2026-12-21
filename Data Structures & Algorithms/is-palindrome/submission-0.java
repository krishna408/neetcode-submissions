class Solution {
    private boolean isAlphaNumeric(char c){
        if((c>='a' && c<='z') || (c>='A' && c<='Z')|| (c>='0' && c<='9'))
            return true;
        return false;    
    }

    public boolean isPalindrome(String s) {
        int n=s.length();
        int l=0, r=n-1;
        
        while(l<r){
            while(l<r && !isAlphaNumeric(s.charAt(l))) l++;
            while(l<r && !isAlphaNumeric(s.charAt(r))) r--;
            
            if(Character.toLowerCase(s.charAt(l))!=Character.toLowerCase(s.charAt(r)))
                return false;

                l++; r--;
        }
        return true;
    }
}
