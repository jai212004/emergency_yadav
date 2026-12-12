import java.util.*;

public class Main4 {
    public static void main(String[] args) {
        List<List<Integer>> ls = combinationSum3(3 , 7);
        System.out.println(ls.toString());
    }
    public static void help(int n , int open , int close , StringBuilder s , List<StringBuilder> res){
        if(open==n && close==n){
            res.add(new StringBuilder(s));
            return;
        }
        if(open<n){
            s.append("(");
            help(n , open+1 , close , s , res);
            s.deleteCharAt(s.length()-1);
        }
        if(close<open){
            s.append("(");
            help(n , open , close+1 , s , res);
            s.deleteCharAt(s.length()-1);
        }
    }

    public static List<String> generateParenthesis(int n) {
        List<StringBuilder> res = new ArrayList<>();
        StringBuilder s = new StringBuilder();
        help(n , 0 , 0 , s , res);
        List<String> res1 = new ArrayList<>();
        for(int i = 0 ; i < res.size() ; i++){
            res1.add(res.get(i).toString());
        }
        return res1;
    }

    public List<String> letterCombinations(String digits) {
        String[] map = {"" , "" , "abc" , "def" , "ghi" , "jkl" , "mno" , "pqrs" , "tuv" , "wxyz"};
        StringBuilder s = new StringBuilder();
        List<StringBuilder> ls = new ArrayList<>();
        List<String> ls2 = new ArrayList<>();
        helll(0 , 0 , digits , map , s , ls);
        for(int i = 0 ; i < ls.size() ; i++){
            ls2.add(ls.get(i).toString());
        }
        return ls2;
    }

    public void helll(int index , int charindex ,  String digits , String[] map , StringBuilder s , List<StringBuilder> res){
        if(index==digits.length()){
            res.add(new StringBuilder(s));
            return;
        }
        if(charindex==map[digits.charAt(index)-'0'].length()){
            return;
        }
        s.append(map[digits.charAt(index)-'0'].charAt(charindex));
        helll(index+1 , 0 , digits , map , s , res);
        s.deleteCharAt(s.length()-1);
        helll(index , charindex+1 , digits , map , s , res);
    }

    public static void hiel(int row , int col , StringBuilder current , List<StringBuilder> res , int[][] grid){
        if(row==grid.length-1 && col==grid[0].length-1){
            res.add(new StringBuilder(current));
            return;
        }
        int temp = grid[row][col];
        grid[row][col] = -1;
        //down
        if(row<grid.length-1 && grid[row+1][col]==1){
            current.append("D");
            hiel(row+1 , col , current , res , grid);
            current.deleteCharAt(current.length()-1);
        }
        if(col>0 && grid[row][col-1]==1){
            current.append("L");
            hiel(row , col-1 , current , res , grid);
            current.deleteCharAt(current.length()-1);
        }
        if(col<grid[0].length-1 && grid[row][col+1]==1){
            current.append("R");
            hiel(row+1 , col , current , res , grid);
            current.deleteCharAt(current.length()-1);
        }
        if(row>0 && grid[row-1][col]==1){
            current.append("u");
            hiel(row-1 , col , current , res , grid);
            current.deleteCharAt(current.length()-1);
        }
        grid[row][col] = temp;
    }
    public List<String> findPath(int[][] grid) {
        List<StringBuilder> ls = new ArrayList<>();
        List<String> ls2 = new ArrayList<>();
        if(grid[0][0]==0){
            return ls2;
        }
        StringBuilder s = new StringBuilder();
        hiel(0 , 0 , s , ls , grid);
        for(int i = 0 ; i < ls.size() ; i++){
            ls2.add(ls.get(i).toString());
        }
        return ls2;
    }
    public static void exists(int row , int col , StringBuilder current , List<StringBuilder> res , int[][] grid){
        if(row==grid.length-1 && col==grid[0].length-1){
            res.add(new StringBuilder(current));
            return;
        }
        int temp = grid[row][col];
        grid[row][col] = -1;
        if (row<grid.length-1 && grid[row+1][col]==1){
            current.append("D");
            exists(row+1 , col , current , res , grid);
            current.deleteCharAt(current.length()-1);
        }
        if (col<grid[0].length-1 && grid[row][col+1]==1){
            current.append("R");
            exists(row , col+1 , current , res , grid);
            current.deleteCharAt(current.length()-1);
        }
        if (col>0 && grid[row][col-1]==1){
            current.append("L");
            exists(row , col-1 , current , res , grid);
            current.deleteCharAt(current.length()-1);
        }
        if (row>0 && grid[row-1][col]==1){
            current.append("U");
            exists(row-1 , col , current , res , grid);
            current.deleteCharAt(current.length()-1);
        }
        grid[row][col] = temp;
    }
    public List<String> findPath1(int[][] grid) {
        StringBuilder s = new StringBuilder();
        List<StringBuilder> ls = new ArrayList<>();
        List<String> ls2 = new ArrayList<>();
        if(grid[0][0]==0){
            return ls2;
        }
        exists(0 , 0 , s , ls , grid);
        for(int i = 0 ; i < ls.size() ; i++){
            ls2.add(ls.get(i).toString());
        }
        return ls2;
    }
    public int findPlatform(int[] Arrival, int[] Departure) {
        Arrays.sort(Arrival);
        Arrays.sort(Departure);
        int i = 0;
        int j = 0;
        int busy = 0;
        int max = 0;
        while (i!=Arrival.length){
            if(Arrival[i]<=Departure[j]){
                busy++;
                i++;
            }else{
                busy--;
                j++;
            }
            if(busy>max){
                max=busy;
            }
        }
        return max;
    }
    public static List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> ls = new ArrayList<>();
        List<List<Integer>> ls2 = new ArrayList<>();
        helpkarMC(n , 1 , 0 , k , ls , ls2);
        return ls2;
    }

    public static void helpkarMC(int remainingSum , int inputs , int noofselected , int shouldBeselected , List<Integer> current , List<List<Integer>> res){
        if(noofselected==shouldBeselected){
            if(remainingSum==0){
                res.add(new ArrayList<>(current));
            }
            return;
        }
        if(remainingSum<0 || inputs>9){
            return;
        }
        current.add(inputs);
        helpkarMC(remainingSum-inputs , inputs+1 , noofselected+1 , shouldBeselected , current , res);
        current.remove(current.size()-1);
        helpkarMC(remainingSum , inputs+1 , noofselected , shouldBeselected , current , res);
    }
    public List<List<String>> partition(String s) {
        ///
    }
    public static void helpKroNa(int start , int end , String s , List<String> ls , List<List<String>> ls2){
        if(start==s.length()){
            ls2.add(new ArrayList<>(ls));
            return;
        }
        for(int i = start ; i < end ; i++){

        }
    }

    public static boolean palinCheck(String j , int start , int end){
        String s = j.substring(start , end-1);
        if(s.isEmpty()){
            return true;
        }
        int breakPoint = -1;
        if(s.length()%2==0){
            breakPoint=s.length()/2;
        }else{
            breakPoint=(s.length()+1)/2;
        }
        boolean res = true;
        for(int i = 0 ; i < breakPoint ; i++){
            if(s.charAt(i)!=s.charAt(s.length()-i+1)){
                res=false;
            }
        }
        return res;
    }
}
