class Solution {
    public int countValidPrefixes(String s) {
        int validCount=0;
        int zeros=0;
        int ones=0;

        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='0'){
                zeros++;
            }else{
                ones++;
            }

            if (Math.abs(zeros-ones)<=1){
                validCount++;
            }
        }
        return validCount;
    }
}