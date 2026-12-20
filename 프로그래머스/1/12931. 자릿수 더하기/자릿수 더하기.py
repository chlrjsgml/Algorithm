def solution(n):
    answer=0
    List = list(str(n))
    for i in range(len(List)):
        answer+=int(List[i])
        

    return answer