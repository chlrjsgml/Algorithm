class Solution {
    public int solution(int num, int k) {
        int answer = 0;
        String sb = Integer.toString(num);
        return sb.contains(Integer.toString(k))?sb.indexOf(Integer.toString(k))+1:-1;
    }
}