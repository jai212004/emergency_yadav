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

    public static boolean help(int row , int col , int Stringindex , char[][] board , String word){
        if(Stringindex==word.length()){
            return true;
        }
        if(row < 0 || row >= board.length || col < 0 || col >= board[0].length || board[row][col]!=word.charAt(Stringindex)){
            return false;
        }
        char temp = board[row][col];
        board[row][col] = ' ';
        boolean st = help(row , col+1 , Stringindex+1 , board , word) ||
                help(row+1 , col , Stringindex+1 , board , word) ||
                help(row-1 , col , Stringindex+1 , board , word) ||
                help(row , col-1 , Stringindex+1 , board , word);
        board[row][col] = temp;
        return st;
    }
    public static Boolean exist(char[][] board , String word){
        for(int i = 0 ; i < board.length ; i++){
            for(int j = 0 ; j < board[i].length ; j++){
                if(board[i][j]==word.charAt(0)){
                    if(help(i , j , 0 , board , word)){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /*
    we start at first index 0 , for every index we iterate sum + j where j ranges from 1 to index value ,
     if we find that we reached to an index whose value is 0 and we havent reached
      the end we return false, if we find that the index we reached after addition is greater than equal to length of array we return true , the for loop ensures that for each index we reach we go deep traversing the sum , if the boolean value is true we know that loop must end now but if the boolean value has returned false we set that particular value as true meaning if in future we reach that index we dont need to check it as it will lead to a 0 wall in middle , res[index+j]=true will never be out of bound as this condition only shoots when boolean value returns true and it would only happen when index+j is inside array and equal to 0
     */
    public static boolean canJump(int[] arr){
        int maxIndex = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(i>maxIndex){
                return false;
            }
            maxIndex = Math.max(maxIndex , i+arr[i]);
        }
        return true;
    }


}
