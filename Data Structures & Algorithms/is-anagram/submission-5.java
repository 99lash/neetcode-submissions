class Solution {
    public boolean isAnagram(String s, String t) {

        char[] sc = s.toCharArray();
        char[] tc = t.toCharArray();

        Arrays.sort(sc);
        Arrays.sort(tc);

        return String.valueOf(sc).equalsIgnoreCase(String.valueOf(tc)) ? true : false;

    }
}
