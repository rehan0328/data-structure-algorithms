import java.util.*;
class Solution
{  
    private void dfs(int sr, int sc , int image[][], int ans[][], int iniColor, int color, int delRow[], int delCol[]){
        int image[sr][sc] = color;
        int n = image.length;
        int m = image[0].length;
        for(int i = 0 ; i < 4 ; i++){
            int nrow = sr + delRow[i];
            int ncol = sc + delCol[i];

            if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && image[nrow][ncol] == iniColor && ans[nrow][ncol] != color){
                dfs(nrow, ncol, image, ans, iniColor, color, delRow, delCol);
            }

        }
    }

    public int[][] floodfills(int[][] image, int sr, int sc , int color){
        int iniColor = image[sr][sc];
        int ans[][] = image;
        int delRow[] = {-1, 0 , 1 , 0};
        int delCol[] = { 0 , 1, 0 , -1};
        dfs(sr , sc , image , ans, iniColor, color , delRow, delCol);
        return ans;
    }

}