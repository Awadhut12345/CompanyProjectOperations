package com.company.helper;

public class DeveloperIDGen {

    public static void main(String args[]) {
        DeveloperIDGen d = new DeveloperIDGen();
        d.developerIdGen();
    }

    public static void developerIdGen() {
        String firstname = "Awadhut";
        String lastname = "Yenkar";
        int yearOfBirth = 1995;

        Character fs = firstname.charAt(0);
         int yr = yearOfBirth % 100;

         String developerId = fs+lastname+yr;

         System.out.println(developerId);
    }
}
