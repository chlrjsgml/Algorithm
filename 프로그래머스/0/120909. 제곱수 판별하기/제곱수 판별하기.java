class Solution {
    public int solution(int n) {
        int root =0;
        root = (int)Math.sqrt(n);
        if(root*root == n) return 1;
        return 2;
    }
}