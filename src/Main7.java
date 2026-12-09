import java.util.ArrayList;
import java.util.List;

public class Main7 {
    public static void main(String[] args) {

    }

    public List<String> generateParenthesis(int n) {
        List<StringBuilder> ls = new ArrayList<>();
        StringBuilder s = new StringBuilder();
        help(n , 0 , 0 , s ,ls);
        List<String> ls2 = new ArrayList<>();
        for(int i = 0 ; i < ls.size() ; i++){
            ls2.add(ls.get(i).toString());
        }
        return ls2;
    }

    public static void help(int n , int open , int close , StringBuilder s , List<StringBuilder> res){
        if(n==open && n==close){
            res.add(new StringBuilder(s));
            return;
        }
        if(open<n){
            s.append("(");
            help(n , open+1 , close , s , res);
            s.deleteCharAt(s.length()-1);
        }
        if(close<open){
            s.append(")");
            help(n , open , close+1 , s , res);
            s.deleteCharAt(s.length()-1);
        }
    }

    public List<String> letterCombinations(String digits) {
        String[] map = {"" , "" , "abc" , "def" , "ghi" , "jkl" , "mno" , "pqrs" , "tuv" , "wxyz"};
        StringBuilder s = new StringBuilder();
        List<StringBuilder> ls = new ArrayList<>();
        hell(0 , 0 , digits , map , s , ls);
        List<String> ls2 = new ArrayList<>();
        for(int i = 0 ; i < ls.size() ; i++){
            ls2.add(ls.get(i).toString());
        }
        return ls2;
    }

    /////
    //
    //
    ///
    /////
    /////
    public static void hell(int index , int charindex , String digits , String[] map , StringBuilder s , List<StringBuilder> ls){
        if(index==digits.length()){
            ls.add(new StringBuilder(s));
            return;
        }
        if(charindex==map[digits.charAt(index)-'0'].length()){
            return;
        }
        s.append(map[digits.charAt(index)-'0'].charAt(charindex));
        hell(index+1 , 0 , digits , map , s , ls);
        s.deleteCharAt(s.length()-1);
        hell(index , charindex+1 , digits , map , s , ls);
    }

    public boolean exist(char[][] board, String word) {
        //your code goes here
    }

    public static void boolHelp(char[][] board , StringBuilder test , int row , int col , int top , int bottom , int left , int right , String word , int Stringindex){
        if(Stringindex==word.length()){
            return;
        }
        if(row > 0 && row < board.length && col > 0 && col < board[row].length){
            top = board[row-1][col];
            bottom = board[row+1][col];
            left = board[row][col-1];
            right = board[row][col+1];
            if(top==word.charAt(Stringindex)){
                test.append(top);
                boolHelp(board , test ,row-1 , col , top , bottom , left , right , word , Stringindex+1);
            }
        }
    }
}
