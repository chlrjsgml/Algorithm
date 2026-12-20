class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        int[] result = new int[numbers.length];
        for(int i=0;i<numbers.length;i++){
            for(int j=i+1; j<numbers.length;j++){
                result[i] = numbers[i]*numbers[j];
                if(answer<result[i]) answer = result[i];
            }
        }
        return answer;
    }
}