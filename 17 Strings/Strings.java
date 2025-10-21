import java.util.*;

public class Strings {

// 6-7-2023 L-155
    public static void basicsOfStrings(){
        char arr[] = {'a', 'b', 'c', 'd'};
        String str = "abcd";
        String str2 = new String("xyz");

        // Strings are IMMUTABLE
    }
// L-156
    public static void Input_Output_String(String str){
        Scanner sc = new Scanner(System.in);
        String name; /* 
        * NOTE :- pehle string ko define kerte hain uske baad hi usko input lete hain agli line me */ 
        name = sc.nextLine();
        System.out.println(name);
        /* Another method for taking a String as an input
         * String STR= new Scanner(System.in).next();
         */
    }

// L-157
    public static void String_Length(String str){
        String fullname = "Tony Stark";
        System.out.println(fullname.length());
    }

// L-158
    public static void concatenation(){
        String firstname = "Shyam";
        String lastname = "Khatri";
        String fullname = firstname + " " + lastname;
        System.out.println(fullname);
    }

// 7-7-2023 L-159
    public static void printLetters(String str){
        for(int i = 0; i < str.length(); i++){
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
    }

// L-160
    public static boolean isPalindrome(String str){
        for(int i = 0; i < str.length()/2; i++){
            int n = str.length();
            if( str.charAt(i) != str.charAt(n-1-i)){
                // not a palindrome
                return false;
            }
        }
        return true;
    }

// 11-7-2023 L-161
    public static float getShortestPath(String path){
        int x = 0, y = 0;

        for(int i = 0; i < path.length(); i++){
            char dir = path.charAt(i);
            // South
            if(dir == 'S'){
                y--;
            }
            // North
            else if(dir == 'N'){
                y++;
            }
            // West
            else if(dir == 'W'){
                x--;
            }
            // East
            else {
                x++;
            }
        }

        int X2 = x*x;
        int Y2 = y*y;
        return (float)Math.sqrt(X2 + Y2);
    }

// L-162
    public static void stringEquality(String str1, String str2){
        if(str1.equals(str2)){
            System.out.println("Strings are equal");
        }
        else{
            System.out.println("Strings are not equal");
        }
    }

// 12-7-2023 L-163
    public static String substring(String str, int si, int ei){
        String substr = "";
        for(int i = si; i < ei; i++){
            substr += str.charAt(i);
        }
        return substr;
    }

// 13-7-2023 L-164
    public static void largestString(String str[]){
        String largest = str[0];
        for(int i = 1; i<str.length; i++){
            if(largest.compareTo(str[i]) < 0){
                largest = str[i];
            }
        }
        System.out.println(largest);
    }

// 21-7-2023 L-166
    public static void StringBuild(){
        StringBuilder sb = new StringBuilder("");
        for(char ch='a'; ch<='z'; ch++){
            sb.append(ch);
        }
        System.out.println(sb);
    }

// 23-7-2023 L-167
    public static String toUpperCase(String str){
        StringBuilder sb = new StringBuilder("");
        
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);
        
        for(int i=1; i<str.length(); i++){
            if(str.charAt(i) == ' ' && i<str.length()-1) {
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }

// L-168
    public static String compress(String str){
        String newStr = "";
        for(int i=0; i<str.length(); i++){
            Integer count = 1;
            while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
                count ++;
                i++;
            }
            newStr += str.charAt(i);
            if(count > 1){
                newStr += count.toString();
            }
        }
        return newStr;
    }

// ------------------------------- Assignment Questions -------------------------------------

// QUES 1:-
// 24-7-2023
    public static int lowercaseVowelCountM1(String str){
        int count = 0;
        String STR = str.toLowerCase();
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) != ' '){
                if(str.charAt(i) == STR.charAt(i) && (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u')){
                count++;
                }
            }
        }
        return count;
    }

    public static int lowercaseVowelCountM2(String str){
        String STR= new Scanner(System.in).next();
        int count = 0;
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count ++;
            }
        }
        return count;
    }

// QUES 4 :-
    public static void Anagrams(String str1, String str2){
        //Convert Strings to lowercase. Why? so that we don't have to check separately for lower & uppercase.
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        // First check - if the lengths are the same
        if(str1.length() == str2.length()) {
            // convert strings into char array
            char[] str1charArray = str1.toCharArray();
            char[] str2charArray = str2.toCharArray();
            // sort the char array
            Arrays.sort(str1charArray);
            Arrays.sort(str2charArray);
            // if the sorted char arrays are same or identical then the strings are anagram
            boolean result = Arrays.equals(str1charArray, str2charArray);
            if(result) {
                System.out.println(str1 + " and " + str2 + " are anagrams of each other.");
                
            } else {
                System.out.println(str1 + " and " + str2 + " are not anagrams of each other.");
                
            }
        } else {
            // case when lengths are not equal
            System.out.println(str1 + " and " + str2 + " are not anagrams of each other.");
            
            }
    }

    
    public static void main(String args[]){
         String str1 = "Shyam kumar ";
         String str2 = "Shyam kumar ";
         Anagrams(str1, str2);
    }
}
