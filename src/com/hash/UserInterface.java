package com.hash;



import java.util.HashSet;
import java.util.Scanner;

public class UserInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashProblem  obj = new HashProblem ();

        System.out.println("Enter the number of students");

        int n = sc.nextInt();
        sc.nextLine();

        if (n > 0) {

            System.out.println("Enter the details");

            for (int i = 0; i < n; i++) {

                String details = sc.nextLine();

                obj.addName(details);
            }

            HashSet<String> result = obj.formTeam();

            for (String student : result) {

                System.out.println(student);
            }

        } else {

            System.out.println("Invalid input");
        }

     
    }
}


