#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>

int* solution(int money) {
    // return 값은 malloc 등 동적 할당을 사용해주세요. 할당 길이는 상황에 맞게 변경해주세요.
    int size = money/5500;
    int rest = money%5500;
    int* answer = (int*)malloc(1);
    answer[0] = size;
    answer[1] = rest;
    return answer;
}