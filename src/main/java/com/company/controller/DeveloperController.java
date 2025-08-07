package com.company.controller;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.company.entity.Developer;
import com.company.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController@RequestMapping("/developer")
public class DeveloperController {

    @Autowired
    private DeveloperService developerService;

    @PostMapping("/add")
    public ResponseEntity<String> addDeveloper(@RequestBody Developer developer) {
        System.out.println(developer);
        developerService.saveDeveloper(developer);
        return new ResponseEntity<>("Developer saved ", HttpStatus.OK);
    }

    @GetMapping("/getAllData")
    public ResponseEntity<List<Developer>> getAllDevelopers() {
        List<Developer> developerList = developerService.getAllDeveloper();
        return new ResponseEntity<>(developerList, HttpStatus.OK);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<Developer> getDeveloperById(@PathVariable int id) {
        Developer developer = developerService.getDeveloperById(id);
        return new ResponseEntity<>(developer, HttpStatus.OK);
    }

    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<String> deleteDeveloperById(@PathVariable("id") int id) {
        String msg = developerService.deleteDeveloperById(id);
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Developer> updateDeveloper(@PathVariable int id, @RequestBody Developer developer) {
        Developer updateDeveloper = developerService.updateDeveloper(id, developer);
        return new ResponseEntity<>(updateDeveloper, HttpStatus.OK);
    }


//    public ResponseEntity<Developer> fiterByCityAndGender(@RequestParam String city, @RequestParam String gender) {
//        List<Developer> sortedList = new ArrayList<>();
//        if(gender != null) {
//            developerService.fiterByGender(gender);
//        } else {
//
//        }
//
//
//    }


}