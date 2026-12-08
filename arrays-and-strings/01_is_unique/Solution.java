import java.io.*;
import java.util.*;

/*
 * Determine if a string has all unique characters
 * (OPTIONAL) DO NOT USE ADDITIONAL DATA STRUCTURES (SPACE COMPLEXITY -> O(1))
 */

class Solution {

  public static boolean isUnique(String str) {
    
    // brute force approach; TC = O(n^2)
    /*
    for (int i = 0; i < str.length(); i++) {
      for (int j = i + 1; j < str.length(); j++) {
        if (str.charAt(i) == str.charAt(j)) 
          return false;
      }
    }

    return true;
    */ 
    

    //  sorting : better approach, but SC is not O(n); TC = O(nlogn)
    /*
    char[] letters = str.toCharArray();

    Arrays.sort(letters);

    for (int i = 1; i < letters.length; i++) {
      if (letters[i - 1] == letters[i])
        return false;
    }

    return true;
    */ 
    
    // 
  }



  public static void testCase(String str) {
    System.out.print(str + "\t" + isUnique(str) + "\n");
  }

  public static void main(String[] arg) {
   
    testCase("Malayalam");
    testCase("Scala");
    testCase("Idempotency");
    testCase("Pitch");
    testCase("Fox");
  }

  
}
