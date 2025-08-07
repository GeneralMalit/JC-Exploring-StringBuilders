package org.example;

public class ExploringStringBuilder {

    public static void main(String[] args) {

        System.out.println("--- Exercise 1: append() ---");
        StringBuilder sb1 = new StringBuilder("Hello");
        sb1.append(", Cadets!");
        System.out.println(sb1);

        // Additional Instructions for Exercise 1
        sb1.append("\nWelcome to");
        sb1.append(" ");
        sb1.append(2025);
        sb1.append(".");
        System.out.println(sb1);
        System.out.println("----------------------------\n");


        System.out.println("--- Exercise 2: insert() ---");
        StringBuilder sb2 = new StringBuilder("Java is great!");
        sb2.insert(8, "really ");
        System.out.println(sb2);
        System.out.println("----------------------------\n");


        System.out.println("--- Exercise 3: delete() ---");
        StringBuilder sb3 = new StringBuilder("This is a test sentence.");
        sb3.delete(8, 16);
        /*
        thing to note here is that the 2nd number here is not inclusive, meaning it deletes only from index 8 to 16.
        which produces rather a weird output, makes it This is entence., i believe that it should be delete(8, 15) instead.
         */
        System.out.println("After delete(8, 16): " + sb3);

        sb3.deleteCharAt(4);
        System.out.println("After deleteCharAt(4): " + sb3);
        System.out.println("----------------------------\n");


        System.out.println("--- Exercise 4: replace() ---");
        StringBuilder sb4 = new StringBuilder("I like programming in Python.");
        sb4.replace(24, 30, "Java"); //i thought that this would raise an error since sb4 is 29 characters long, but it didnt.
        System.out.println(sb4);
        System.out.println("----------------------------\n");


        System.out.println("--- Exercise 5: Method Chaining ---");
        StringBuilder sb5 = new StringBuilder("Start");
        sb5.append("...").insert(0, "Ready, Set, ").delete(12, 15);//the explanation for this one is wrong because index 12 to 15 actually removes "St"
        System.out.println(sb5);
        System.out.println("----------------------------\n");


        System.out.println("--- Exercise 6: substring(), indexOf() ---");
        StringBuilder sb6 = new StringBuilder("The quick brown fox jumps over the lazy dog.");

        // Substring returns a String, it does not modify the StringBuilder
        String sub = sb6.substring(16, 19);
        System.out.println("Substring: " + sub);

        // indexOf works just like in String
        int indexOfFox = sb6.indexOf("fox");
        System.out.println("Index of 'fox': " + indexOfFox);

        // Searching for a word that doesn't exist
        int indexOfCat = sb6.indexOf("cat");
        System.out.println("Index of 'cat': " + indexOfCat);
        System.out.println("----------------------------\n");


        System.out.println("--- Exercise 7: toString() ---");
        StringBuilder sb7 = new StringBuilder("Status: ");
        sb7.append("Pending");

        // Now, we need a final, unchangeable String
        String finalStatus = sb7.toString();

        // Let's try to change the StringBuilder again
        sb7.append(" - Approved");

        System.out.println("StringBuilder: " + sb7);
        System.out.println("Final String: " + finalStatus);
        System.out.println("----------------------------\n");
    }
}