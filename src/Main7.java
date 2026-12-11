import java.util.ArrayList;
import java.util.Arrays;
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

    public static boolean boolHelp(char[][] board, int row , int col , String word , int Stringindex){
        if(Stringindex==word.length()){
            return true;
        }
        if(row<0 || row>=board.length || col<0 || col>=board[0].length || board[row][col]!=word.charAt(Stringindex)){
            return false;
        }
        char temp = board[row][col];
        board[row][col] = ' ';
        Boolean chr = (boolHelp(board , row+1 , col , word , Stringindex+1) ||
                boolHelp(board , row , col+1 , word , Stringindex+1) ||
                boolHelp(board , row-1 , col , word , Stringindex+1) ||
                boolHelp(board , row , col-1 , word , Stringindex+1)
        );
        board[row][col] = temp;
        return chr;
    }
    public static boolean exist(char[][] board , String word){
        char gt = word.charAt(0);
        for(int i = 0 ; i < board.length ; i++){
            for(int j = 0 ; j < board[i].length ; j++){
                if(word.charAt(0)==gt){
                    if(boolHelp(board , i , j , word , 0)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean canJump(int[] nums) {
        boolean[] bool = new boolean[nums.length];
        return haha(0 , bool , nums);
    }

    public static boolean haha(int index , boolean[] res , int[] nums){
        if(res[index]){
            return false;
        }
        if(index>=nums.length-1){
            return true;
        }
        if(nums[index]==0 && index!=nums.length-1){
            return false;
        }
            for (int j = 1 ; j <= nums[index] ; j++){
                boolean cha = haha(index+j , res , nums);
                if(cha){
                    return true;
                }else{
                    res[index+j]=true;
                }
            }
            return false;
    }
    public int findPlatform(int[] Arrival, int[] Departure) {
        Arrays.sort(Arrival);
        Arrays.sort(Departure);
        int busy = 0;
        int max = Integer.MIN_VALUE;
        int i = 0;
        int j = 0;
        while(i!=Arrival.length){
            if(Arrival[i]<Departure[j]){
                i++;
                busy++;
            }else{
                j++;
                busy--;
            }
            if(busy>max){
                max=busy;
            }
        }
        return max;
    }
    /*
    we sort both arrivals and departures to make our approach time centric
    and not train centric as we dont need to know which train is which
    but we need count of platforms needed so that no train has to wait ,
    then we keep 4 variables i , j , busy , max , initially busy , i , j are 0 then
    we ensure our approach is to find the next event which means the one which is earliest
    we keep on incrementing to that side where the earliest element is found,
    suppose we found an element Arrival[i] which is less than Departure[j]
    we increment i as incrementing j doesnt make any sense as Arrival[i] would still be less
    than equal to Departure[j+1] , so we increment the lesser side to get comparison ,
    we increment busy when arrival is less than departure and decrement when decrement when
    departure[j] is less than arrival[i]. we check whether current busy is greater than max , if not we update
    and return max as answer , our loop condition is i!=Arrival.length as
    the worst case can be when all trains only arrive and none departs ,
    Two arrivals at the same time: each adds one, so order doesn't matter.
An arrival and a departure at the same time: the arrival goes first,
 because the departing train is still there at that moment, and the code does this with <=.
     */
}
