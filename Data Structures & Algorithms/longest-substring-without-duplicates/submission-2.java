class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashMap<Character,Integer> map=new HashMap<>();

        int maxi=0;

        int left=0;
        int right=0;

        while(left<s.length() && right<s.length()){
             char ch=s.charAt(right);
             
             if(map.containsKey(ch)){
                left=Math.max(left,map.get(ch)+1);
                map.put(ch,right);

             }
             else{
                map.put(ch,right);
             }
             maxi=Math.max(maxi,right-left+1);
             right++;

        }

        return maxi;




   
    }
}
