class Solution {
    public int solution(int[] sides) {
        int answer = 0;
        int max = 0;
        int total = 0;
        for(int i=0; i<sides.length; i++){
            if(max<sides[i]) max = sides[i];
            total+=sides[i];
        }
        if((total-max)>max) return 1;
        
        return 2;
    }
}