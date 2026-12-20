import java.util.*;
class Solution {
    public int[] solution(String my_string) {
        int[] answer = {};
        int count = 0;
        int index = 0;
        char[] ch = my_string.toCharArray();
        for(int i=0; i<ch.length;i++){
            if(Character.isDigit(ch[i])){
                count++;
            }
        }
        answer = new int[count];
        for(int i=0; i<ch.length; i++){
            if(Character.isDigit(ch[i])){
                answer[index] = ch[i]-'0';
                index++;
            }
        }
        Arrays.sort(answer);
        return answer;
    }
}