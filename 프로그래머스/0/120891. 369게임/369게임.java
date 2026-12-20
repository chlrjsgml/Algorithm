class Solution {
    public int solution(int order) {
        String str = String.valueOf(order);
        int count = 0;
        int[] arr = new int[str.length()];
        for(int i=0; i<arr.length; i++){
            arr[i] = str.charAt(i)-'0';
            if(arr[i]==3||arr[i]==6||arr[i]==9) count++;
        }
        return count;
        
        
    }
}