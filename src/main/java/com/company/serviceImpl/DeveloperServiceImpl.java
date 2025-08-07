package com.company.serviceImpl;

import com.company.entity.Developer;
import com.company.helper.DeveloperIdGenerator;
import com.company.repository.DeveloperRepo;
import com.company.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    @Autowired
    private DeveloperRepo developerRepo;

    @Override
    public String saveDeveloper(Developer developer) {

       String developerId = DeveloperIdGenerator.generateDeveloperId(developer);
        developer.setDeveloperId(developerId);



        Developer savedDeveloper = developerRepo.save(developer);
        return "savedDeveloper";
    }

    public List<Developer> getAllDeveloper() {
        List<Developer> developerList =  developerRepo.findAll();
        return developerList;
    }

    @Override
    public Developer getDeveloperById(int id) {
        Developer developer =  developerRepo.getById(id);
        return developer;
    }

    @Override
    public String deleteDeveloperById(int id) {
        developerRepo.deleteById(id);
        return "Developer deleted.";
    }

    public Developer updateDeveloper(int id, Developer newData) {
        Developer developer = developerRepo.findById(id).orElseThrow(() -> new RuntimeException("Developer not found"));
                System.out.println("Old developer from db " + developer);
                System.err.println("Old developer from db " + newData);
        developer.setFirstname(newData.getFirstname());
        developer.setLastname(newData.getLastname());
        developer.setCity(newData.getCity());
        developer.setAge(newData.getAge());
        developer.setEmail(newData.getEmail());
        developer.setSalary(newData.getSalary());


        Developer updateDeveloper = developerRepo.save(developer);
        System.out.println("Update developer" + updateDeveloper);

        return updateDeveloper;
    }

    @Override
    public List<Developer> filterByCity(String city) {
        return null;
    }

    @Override
    public List<Developer> fiterByGender(String gender) {
        return null;
    }

    @Override
    public List<Developer> filterByCityAndGender(String city, String gender) {
        return null;
    }


}
