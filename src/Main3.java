import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Main3 {
    public static void main(String[] args) {
        List<String> ls = generateParenthesis(5);
        for(int i = 0 ; i < ls.size() ; i++){
            System.out.println(ls.get(i));
        }
    }

    public static double median(int[] arr1 , int[] arr2){
        if(arr2.length<arr1.length){
            return median(arr2 , arr1);
        }
        int low = 0;
        int high = arr1.length;
        int mid = (arr1.length+arr2.length+1)/2;
        while (low<=high){
            int mid1 = (low+high)/2;
            int mid2 = mid-mid1;
            int l1 = Integer.MIN_VALUE;
            int l2 = Integer.MIN_VALUE;
            int r1 = Integer.MAX_VALUE;
            int r2 = Integer.MAX_VALUE;
            if(mid1>0){
                l1=arr1[mid1-1];
            }
            if(mid1<arr1.length){
                r1=arr1[mid1];
            }
            if(mid2>0){
                l2=arr2[mid2-1];
            }
            if(mid2<arr2.length){
                r2=arr2[mid2];
            }
            if(l1<=r2 && l2<=r1){
                if((arr1.length+arr2.length)%2 == 1){
                    return Math.max(l1 , l2);
                }else{
                    return ((double)(Math.max(l1,l2) + Math.min(r1,r2))/2);
                }
            }
            if(l1>r2){
                high=mid1-1;
            }else{
                low=mid1+1;
            }
        }
        throw new IllegalArgumentException("error");
    }

    /*
    Minimize Max Distance to Gas Station

Pro
Given a sorted array arr of size n,
 containing integer positions of n gas
stations on the X-axis, and an integer k,
 place k new gas stations on the X-axis.

The new gas stations can be placed anywhere
 on the non-negative side of the X-axis,
  including non-integer positions.

Let dist be the maximum distance between
 adjacent gas stations after adding the
  k new gas stations.

Find the minimum value of dist.
     */

    public double minimiseMaxDistance(int[] arr, int k) {
        double low = 0;
        double high = 0;
        for(int i = 1 ; i < arr.length ; i++){
            int dist = arr[i]-arr[i-1];
            if(dist>high){
                high=dist;
            }
        }
        while (high-low>=1e-7){
            double mid = (low+high)/2;
            long stat = noOfstat(arr , mid);
            if(stat>k){
                low=mid;
            }else{
                high=mid;
            }
        }
        return high;
    }

    public long noOfstat(int[] arr , double k){
        long count = 0;
        for(int i = 1 ; i < arr.length ; i++){
            double gap = arr[i] - arr[i-1];
            count = (long) (count + (Math.ceil(gap/k)-1));
        }
        return count;
    }

    public int[] findPeakGrid1(int[][] mat) {
        int rows = mat.length;
        int column = mat[0].length;
        for(int i = 0 ; i < mat.length ; i++){
            for(int j = 0 ; j < mat[i].length ; j++){
                int element = mat[i][j];
                int up = Integer.MIN_VALUE;
                if(i>0){
                    up=mat[i-1][j];
                }
                int down = Integer.MIN_VALUE;
                if(i<rows-1){
                    down=mat[i+1][j];
                }
                int left = Integer.MIN_VALUE;
                if(j>0){
                    left=mat[i][j-1];
                }
                int right = Integer.MIN_VALUE;
                if(j<column-1){
                    right=mat[i][j+1];
                }
                if(element>right && element>up && element>left && element>down){
                    return new int[]{i , j};
                }
            }
        }
        return new int[]{-1 , -1};
    }

    public int[] findPeakGrid(int[][] mat){
        int low = 0;
        int high = mat[0].length-1;
        while (low<=high){
            int midCol = (low+high)/2;
            int maxRow = 0;
            for(int i = 0 ; i < mat.length ; i++){
                if(mat[i][midCol]>mat[maxRow][midCol]){
                    maxRow=i;
                }
            }
            int left = Integer.MIN_VALUE;
            if(midCol>0){
                left=mat[maxRow][midCol-1];
            }
            int right = Integer.MIN_VALUE;
            if(midCol<mat[0].length-1){
                right=mat[maxRow][midCol+1];
            }

            int element = mat[maxRow][midCol];
            if(element>right && element>left){
                return new int[]{maxRow , midCol};
            }else if(element>right){
                high=midCol-1;
            }else{
                low=midCol+1;
            }
        }
        return new int[]{-1,-1};
    }
    /*
A valid parentheses string is
 defined by the following rules:
It is the empty string "".
If A is a valid parentheses string,
 then so is "(" + A + ")".
If A and B are valid parentheses strings,
 then A + B is also valid.
A primitive valid parentheses string is a
 non-empty valid string
 that cannot be split into two or more
 non-empty valid parentheses strings.
     */
    public String removeOuterParentheses(String s) {
        String cpy = "";
        int counter = 0;
        for(int i = 0 ; i < s.length() ; i++){
            if(s.charAt(i)=='('){
                if(counter==0) {
                    counter++;
                }else{
                    counter++;
                    cpy = cpy + s.charAt(i);
                }
            }
            if(s.charAt(i)==')'){
                if(counter==1) {
                    counter--;
                }else{
                    counter--;
                    cpy = cpy + s.charAt(i);
                }
            }
        }
        return cpy;
    }
    public static int maxDepth(String s) {
        int counter = 0;
        int maxdepth = 0;
        for(int i = 0 ; i < s.length() ; i++){
            if(s.charAt(i)=='('){
                counter++;
                if(counter>maxdepth){
                    maxdepth=counter;
                }
            }
            if(s.charAt(i)==')'){
                counter--;
            }
        }
        return maxdepth;
    }
    /*
    Roman numerals
     are represented by seven different symbols:
I = 1
V = 5
X = 10
L = 50
C = 100
D = 500
M = 1000
Roman numerals are typically written
from largest to smallest, left to right.
 However, in specific cases, a smaller numeral
placed before a larger one indicates subtraction.
     */
    public static int romanToInt(String s) {
        HashMap<Character, Integer> hs = new HashMap<>(7);
        hs.put('I', 1);
        hs.put('V', 5);
        hs.put('X', 10);
        hs.put('L', 50);
        hs.put('C', 100);
        hs.put('D', 500);
        hs.put('M', 1000);
        int count = hs.get(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            System.out.println(count);
            if (hs.get(s.charAt(i)) > hs.get(s.charAt(i - 1))) {
                count = count + hs.get(s.charAt(i)) - 2 * hs.get(s.charAt(i - 1));
            }
            if (hs.get(s.charAt(i)) <= hs.get(s.charAt(i - 1))) {
                count = count + hs.get(s.charAt(i));
            }
        }
        return count;
    }
    public static void helper(int index , int sum , int[] arr , int k , List<Integer> current , List<List<Integer>> res){
        if(index==arr.length){
            if(sum==k){
                res.add(new ArrayList<>(current));
            }
            return;
        }
        current.add(arr[index]);
        helper(index+1 , sum + arr[index] , arr , k , current , res);
        current.remove(current.size()-1);
        helper(index+1 , sum , arr , k , current , res);
    }
    public static List<List<Integer>> resUlt(int[] nums , int k){
        List<Integer> ls = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        helper(0 , 0 , nums , k , ls , res);
        return res;
    }

    public static void helping(int index , int[] nums , int remaining , List<Integer> current , List<List<Integer>> res){
        if(remaining==0){
            res.add(new ArrayList<>(current));
            return;
        }
        if(index==nums.length || remaining<0){
            return;
        }
        current.add(nums[index]);
        helping(index , nums , remaining-nums[index] , current , res);
        current.remove(current.size()-1);
        helping(index+1 , nums , remaining , current , res);
    }
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> current = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        helping(0 , candidates , target , current , res);
        return res;
    }
    public List<List<Integer>> combinationSum23(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> current = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        helper22(0 , candidates , target , current , res);
        return res;
    }
    public static void helper22(int index , int[] arr , int remaining , List<Integer> current , List<List<Integer>> res){
        if(remaining==0){
            res.add(new ArrayList<>(current));
            return;
        }
        if(index==arr.length || remaining<0){
            return;
        }
        current.add(arr[index]);
        helper22(index+1 , arr , remaining-arr[index] , current , res);
        current.remove(current.size()-1);
        int next = index+1;
        while(next!=arr.length && arr[next]==arr[index]){
            next++;
        }
        helper22(next , arr , remaining , current , res);
    }
    /*
    Generate Binary Strings Without Consecutive 1s
Companies
Given an integer n, return all binary strings of
 length n that do not contain consecutive 1s.
 Return the result in lexicographically increasing
  order.
A binary string is a string consisting only of
 characters '0' and '1'.
     */
    public List<String> generateBinaryStrings(int n) {
        String res = "";
        List<String> ls = new ArrayList<>();
        addhelp(n , '0' , res , ls);
        return ls;
    }

    public static void addhelp(int n , char prev , String s , List<String> res){
        if(s.length()==n){
            res.add(s);
            return;
        }
        addhelp(n , '0' , s+'0' , res);
        if(prev!='1'){
            addhelp(n , '1' , s+'1' , res);
        }
    }

    public static void hellp(int index , int[] arr , List<Integer> current , List<List<Integer>> res){
        if(index==arr.length){
            res.add(new ArrayList<>(current));
            return;
        }
        current.add(arr[index]);
        hellp(index+1 , arr , current , res);
        current.remove(current.size()-1);
        hellp(index+1 , arr , current , res);
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<Integer> current = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        hell(0 , nums , current , res);
        return res;
    }

    public static void hell(int index , int[] arr , List<Integer> current , List<List<Integer>> res){
        if(index==arr.length){
            if(!res.contains(current)) {
                res.add(new ArrayList<>(current));
            }
            return;
        }
        current.add(arr[index]);
        hell(index+1 , arr , current , res);
        current.remove(current.size()-1);
        int next = index+1;
        while (next<arr.length && arr[index]==arr[next]){
            next++;
        }
        hell(index+1 , arr , current , res);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> current = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        hel(0 , target , candidates , current , res);
        return res;
    }

    public static void hel(int index , int remaining , int[] arr , List<Integer> current , List<List<Integer>> res){
        if(remaining==0){
            res.add(new ArrayList<>(current));
            return;
        }
        if(remaining<0 || index==arr.length){
            return;
        }
        current.add(arr[index]);
        hel(index+1 , remaining-arr[index] , arr , current , res);
        current.remove(current.size()-1);
        int next = index+1;
        while(next<arr.length && arr[next]==arr[index]){
            next++;
        }
        hel(next , remaining , arr , current , res);
    }

    public static List<String> generateParenthesis(int n) {
        List<StringBuilder> res = new ArrayList<>();
        StringBuilder s = new StringBuilder();
        hitler(n , 0 , 0 , s , res);
        List<String> res1 = new ArrayList<>();
        for(int i = 0 ; i < res.size() ; i++){
            res1.add(res.get(i).toString());
        }
        return res1;
    }

    public static void hitler(int n , int open , int close , StringBuilder s , List<StringBuilder> res){
        if(open==n && close==n){
            res.add(new StringBuilder(s));
            return;
        }
        if(open<n){
            s.append("(");
            hitler(n , open+1 , close , s , res);
            s.deleteCharAt(s.length()-1);
        }
        if(close<open){
            s.append(")");
            hitler(n , open , close+1 , s , res);
            s.deleteCharAt(s.length()-1);
        }
    }

    public void jaihind(int n , int open , int close , StringBuilder s , List<StringBuilder> res){
        if(open==n && close==n){
            res.add(new StringBuilder(s));
            return;
        }
        if(open<n){
            s.append("(");
            jaihind(n , open+1 , close , s , res);
            return;
        }
        if(close<open){
            s.append(")");
            jaihind(n , open , close+1 , s , res);
            return;
        }
    }

    public static void generatepho(int index , int charindex , String digits , String[] map , StringBuilder s , List<StringBuilder> res){
        if(index==digits.length()){
            res.add(new StringBuilder(s));
            return;
        }
        if(charindex==map[digits.charAt(index)-'0'].length()){
            return;
        }
        s.append(map[digits.charAt(index)-'0'].charAt(charindex));
        generatepho(index+1 , 0 , digits , map , s , res);
        s.deleteCharAt(s.length()-1);
        generatepho(index , charindex+1 , digits , map , s , res);
    }

    public static List<String> letterCombinations(String digits){
        String[] map = {"" , "" , "abc" , "def" , "ghi" , "jkl" , "mno" , "pqrs" , "tuv" , "wxyz"};
        StringBuilder s = new StringBuilder();
        List<StringBuilder> res = new ArrayList<>();
        List<String> res2 = new ArrayList<>();
        generatepho(0 , 0 , digits , map , s , res);
        for(int i = 0 ; i < res.size() ; i++){
            res2.add(res.get(i).toString());
        }
        return res2;
    }

    public static void generateParenthesis(int n , int open , int close , StringBuilder s , List<StringBuilder> res){
        if(open==n && close==n){
            res.add(new StringBuilder(s));
            return;
        }
        if(open<n){
            s.append("(");
            generateParenthesis(n , open+1 , close , s , res);
            s.deleteCharAt(s.length()-1);
        }
        if(close<open){
            s.append(")");
            generateParenthesis(n , open , close+1 , s , res);
            s.deleteCharAt(s.length()-1);
        }
    }

    public List<String> findPath(int[][] grid) {
        List<String> ls2 = new ArrayList<>();
        if(grid[0][0]==0){
            return ls2;
        }
        StringBuilder s = new StringBuilder();
        List<StringBuilder> ls = new ArrayList<>();
        helli(0 , 0 , s , ls , grid);
        for(int i = 0 ; i < ls.size() ; i++){
            ls2.add(ls.get(i).toString());
        }
        return ls2;
    }

    public static void helli(int row , int col , StringBuilder current , List<StringBuilder> res , int[][] maze){
        if(row==maze.length-1 && col==maze[0].length-1){
            res.add(new StringBuilder(current));
            return;
        }
            int temp = maze[row][col];
            maze[row][col]=-1;
            if(row<maze.length-1 && maze[row+1][col]==1){
                current.append("D");
                helli(row+1 , col , current , res , maze);
                current.deleteCharAt(current.length()-1);
            }
            if(col>0 && maze[row][col-1]==1){
                current.append("L");
                helli(row , col-1 , current , res , maze);
                current.deleteCharAt(current.length()-1);
            }
            if(col<maze[0].length-1 && maze[row][col+1]==1){
                current.append("R");
                helli(row , col+1 , current , res , maze);
                current.deleteCharAt(current.length()-1);
            }
            if(row>0 && maze[row-1][col]==1){
                current.append("U");
                helli(row-1 , col , current , res , maze);
                current.deleteCharAt(current.length()-1);
        }
            maze[row][col]=temp;
        }
        public static boolean canJump(int[] arr){
                int maxIndex = 0;
                for(int i = 0 ; i < arr.length ; i++){
                    if(i > maxIndex){
                        return false;
                    }
                    maxIndex = Math.max(maxIndex , i+arr[i]);
                }
                return true;
        }
}
