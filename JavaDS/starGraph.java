import java.util.*;
class Solution {
    public int findCenter(int[][] edges) {
        //using hashing 
        int n = edges.length+1;
        
        int hash[] = new int[n+1];
        for(int i = 0 ; i < edges.length; i ++){
           hash[edges[i][0]]++;
           hash[edges[i][1]]++;
        }
        int max = hash[0];
        for(int i = 1; i <=n ; i++){
        if(hash[i] ==  edges.length )
        return i;
        }
        
        return -1;
    }
}


