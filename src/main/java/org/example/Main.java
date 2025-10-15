package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
       /// String name = scan.nextLine() ;
       //// System.out.println("Hello and welcome!" +  name);
        System.out.println(Byte.SIZE);
        System.out.println(Integer.SIZE);
        System.out.println(Short.SIZE);
        System.out.println(Long.SIZE);
        System.out.println(Float.SIZE);
        System.out.println(Double.SIZE);
        System.out.println(Character.SIZE);

        int nabakiMarks = 81 ;
        int ZunayetMarks = 75 ;
        int TanvirMarks = 75 ;

        String nabajit = "Nabajit";
        String zubayer = "Zubayer";
        String tanvir = "tanvir";

        String s1 = "This is a test string";
        String s2 = "We are working on really hard.";


        System.out.println( s1 + " " + s2 );

        /// String operation

        String s11 = "Java";
        String s22 = "Java";

        System.out.println(s11 == s22);

        /// Data type converstion
        double a = 4.5 ;
        int variable1 = (int)a ;

        System.out.println(variable1);

    }
}