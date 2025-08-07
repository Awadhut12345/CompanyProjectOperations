package com.company.helper;
import com.company.entity.Developer;

public class DeveloperIdGenerator {

    public static String generateDeveloperId(Developer developer) {
        String firstname = developer.getFirstname();
        String lastname = developer.getLastname();
        int yearofbirth = developer.getYearOfBirth();

        Character fs = firstname.charAt(0);
        int yr = yearofbirth % 100;

        String developerId = fs + lastname + yr;

        System.out.println(developerId);

        return developerId;
    }
}
