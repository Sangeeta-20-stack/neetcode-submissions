class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for(char ch : s1.toCharArray()){
            freq1[ch - 'a']++;
        }

        int low = 0;

        for(int high = 0; high < s2.length(); high++){
            char ch = s2.charAt(high);
            freq2[ch - 'a']++;

            // Maintain fixed window size
            if(high - low + 1 > s1.length()){
                char leftChar = s2.charAt(low);
                freq2[leftChar - 'a']--;
                low++;
            }

            // Compare frequency arrays
            if(Arrays.equals(freq1, freq2)){
                return true;
            }
        }

        return false;
    }
}