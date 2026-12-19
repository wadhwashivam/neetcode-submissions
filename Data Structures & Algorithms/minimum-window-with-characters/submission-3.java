class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty()){
            return "";
        }

        HashMap<Character, Integer> count = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();

        for(char c: t.toCharArray()){
            count.put(c, count.getOrDefault(c, 0) +1);
        }

        int l = 0;
        int resLen = Integer.MAX_VALUE;
        int[] res = {-1,-1};

        int have = 0;
        int need = count.size();

        for(int r = 0;r<s.length();r++){
            char index = s.charAt(r);

            window.put(index, window.getOrDefault(index, 0) +1);

            if(count.containsKey(index) && window.get(index).equals(count.get(index))){
                have++;
            }

            while(have == need){
                if((r-l+1) < resLen){
                    resLen = r-l+1;
                    res[0] = l;
                    res[1] = r;
                }
            }
            char leftChar = s.charAt(l);
            window.put(leftChar, window.get(leftChar)-1);
            if(count.containsKey(leftChar) && window.get(leftChar) < count.get(leftChar)){
                have--;
            }
            l++;
        }

        return resLen == Integer.MAX_VALUE? "": s.substring(res[0],res[1]+1);
    }
}
