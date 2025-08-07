package com.company.service;

import com.company.entity.Developer;

import java.util.List;

public interface DeveloperService {

    public String saveDeveloper(Developer developer);

    public List<Developer> getAllDeveloper();

    public Developer getDeveloperById(int id);

    public String deleteDeveloperById(int id);

    public Developer updateDeveloper(int id, Developer newData);

    public List<Developer> filterByCity(String city);

    public List<Developer> fiterByGender(String gender);

    public List<Developer> filterByCityAndGender(String city, String gender);

}
