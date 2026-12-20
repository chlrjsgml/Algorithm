import java.util.*;
class Solution {
    public String solution(String my_string) {
        String answer = "";
        String result = my_string.toLowerCase();
        char[] ch = result.toCharArray();
        Arrays.sort(ch);
        return new String(ch);
    }
}