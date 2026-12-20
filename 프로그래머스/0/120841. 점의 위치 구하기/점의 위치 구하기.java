class Solution {
    public int solution(int[] dot) {
        int answer = 0;
        int x =0;
        int y=0;
        if(dot[0]>0) x=1;
        if(dot[1]>0) y=1;
        if(x==1&&y==1) answer =1;
        else if(x==1&&y==0) answer = 4;
        else if(x==0&&y==1) answer = 2;
        else answer = 3;
        return answer;
    }
}