import java.util.ArrayList;
import java.util.List;

public class Main6 {
    public static void main(String[] args) {

    }
    //generate parenthesis
    //letter combinations
    public static void high(int index , int charindex , String[] map , String digits , StringBuilder s , List<StringBuilder> res){
        if(index==digits.length()){
            res.add(new StringBuilder(s));
            return;
        }
        if(charindex==map[digits.charAt(index)-'0'].length()){
            return;
        }
        s.append(map[digits.charAt(index)-'0'].charAt(charindex));
        high(index+1 , 0 , map , digits , s , res);
        s.deleteCharAt(s.length()-1);
        high(index , charindex+1 , map , digits , s , res);
    }

    public static void low(int n , int open , int close , StringBuilder s , List<StringBuilder> res) {
        if (open == n && close == n) {
            res.add(new StringBuilder(s));
            return;
        }
        if (open < n) {
            s.append("(");
            low(n, open + 1, close, s, res);
            s.deleteCharAt(s.length() - 1);
        }
        if (close < open) {
            s.append(")");
            low(n, open, close + 1, s, res);
            s.deleteCharAt(s.length() - 1);
        }
    }
    public static void high(int index , int[] arr , List<Integer> current , List<List<Integer>> res){
        if(index==arr.length){
            res.add(new ArrayList<>(current));
            return;
        }
        current.add(arr[index]);
        high(index+1 , arr , current , res);
        current.remove(current.size()-1);
        high(index+1 , arr , current , res);
    }

    public static void high2(int index , int[] arr , List<Integer> current , List<List<Integer>> res){
        if(index==arr.length){
            res.add(new ArrayList<>(current));
            return;
        }
        current.add(arr[index]);
        high2(index+1 , arr , current , res);
        current.remove(current.size()-1);
        int next = index+1;
        while(next<arr.length && arr[next]==arr[index]){
            next++;
        }
        high2(next , arr , current , res);
    }
}
