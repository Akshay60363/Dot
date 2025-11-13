
import java.util.*;


class dsa1{
    private  boolean f(String txt , String pat , int i , int j , int [][] dp){
        if(txt.length() == i && pat.length() == j)return true;
        if(pat.length() == j)return false;
        if(dp[i][j] != -1)return dp[i][j] == 1 ? true :false;
        if(i == txt.length()){
            for(int k = j ; k < pat.length() ; k++){
                if(pat.charAt(k) != '*')return false;
            }
            return true;
        }
        boolean result;
        if(pat.charAt(j) == txt.charAt(i)||pat.charAt(j) == '?'){result = f(txt, pat, i+1, j+1 ,dp);}
        else if(pat.charAt(j) == '*'){
            boolean case1 = f(txt, pat, i, j+1 , dp);
            boolean case2 = f(txt, pat, i+1, j , dp);
            result = case1|| case2;
        }else result = false;
        if(result == true){
            dp[i][j] = 1;
        }
        else{
            dp[i][j] = 0;
        }
        return  result;
    }

    public boolean wildCard(String txt , String pat){
        int [][]dp = new int[txt.length()][pat.length()];
        for(int [] it : dp)Arrays.fill(it , -1);
        return f(txt , pat , 0 ,0 , dp);
    }
}