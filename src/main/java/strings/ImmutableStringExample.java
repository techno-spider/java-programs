package strings;

public class ImmutableStringExample {
    public static void main(String[] args) {

        String str1 = "java";

        //Attempt to modify str1
        str1.concat(" Selenium");

        System.out.println("Original String after concat(): " + str1); // Output: Java (It didn't change!)

        // To actually get the result, you must assign it to a new reference
        String str2 = str1.concat(" Rules");
        System.out.println("New String reference: " + str2); // Output: Java Rules

        System.out.println(str1 == str2); // ❌ false


        String s1 = "Hello";
        String s2 = new String("Hello");
        String s3 = s1;

        System.out.println(s1 == s2);       // ❌ false (different references: pool vs heap)
        System.out.println(s1.equals(s2));  // ✅ true  (same content)
        System.out.println(s1 == s3);       // ✅ true  (same reference)

    }
}

/*
* Original String after concat(): java
New String reference: java Rules
false
false
true
true
* */