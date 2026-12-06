import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main4 {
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
}
