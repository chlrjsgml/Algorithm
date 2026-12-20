class Solution {
    public long solution(long n, int t) {
        long answer = n;
        for(int i=0; i<t; i++){
            answer *=2;
        }
        return answer;
    }
}