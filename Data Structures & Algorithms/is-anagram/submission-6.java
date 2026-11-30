class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) 
            return false;

        HashMap sMap = new HashMap<Character, Integer>();
        HashMap tMap = new HashMap<Character, Integer>();

        for (int i = 0; i < s.length(); i++) {
            char sc = s.charAt(i);
            char tc = t.charAt(i);

            sMap.put(sc, (int) sMap.getOrDefault(sc, 0) + 1);
            tMap.put(tc, (int) tMap.getOrDefault(tc, 0) + 1);
        }

        // System.out.println(sMap);
        // System.out.println(tMap);

        return sMap.equals(tMap);
    }
}
