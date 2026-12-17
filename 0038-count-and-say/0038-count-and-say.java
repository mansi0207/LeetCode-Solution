class Solution {
    static String find(String s, int i, int count, String ans){
        if(i == s.length() - 1){
            ans += count;
            ans += s.charAt(i);
            return ans;
        }
        if(s.charAt(i) == s.charAt(i + 1)){
            return find(s, i + 1, count + 1, ans);
        }
        else{
            ans += count;
            ans += s.charAt(i);
            return find(s, i + 1, 1, ans);
        }
    }
    public String countAndSay(int n) {
        if(n == 1){
            return "1";
        }
        String s = countAndSay(n - 1);
        return find(s, 0, 1, "");
    }
}
