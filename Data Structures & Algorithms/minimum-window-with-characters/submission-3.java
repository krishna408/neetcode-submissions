class Solution {
    public String minWindow(String s, String t) {
        int[] tmap=new int[128];
        int[] smap=new int[128];
        
        int tLen=0, sLen=0, n=s.length();

        for(Character c: t.toCharArray()){
            if(tmap[c]==0) tLen++;
            tmap[c]+=1;            
        }
        int l=0, r,minLen=100005,minIdx=0;

        for(r=0;r<n;r++){
            char rChar=s.charAt(r);
            smap[rChar]+=1;
            if(tmap[rChar]>0 && tmap[rChar]==smap[rChar] && sLen<tLen){
                    sLen++;
            }
            while(sLen==tLen && l<=r){
                char lChar=s.charAt(l);
                   if(minLen>(r-l+1)){
                minIdx=l;
                minLen=(r-l+1);
                //System.out.println(minIdx+"-"+minLen);
            }
            smap[lChar]-=1;
                if(tmap[lChar]>0 && smap[lChar]<tmap[lChar]){
                    sLen--;
                    }    
                l++;
            }
        }
        if(minLen==100005) return "";
        //System.out.println(minIdx+"-"+minLen);
        return s.substring(minIdx, minIdx+minLen);
    }
}
