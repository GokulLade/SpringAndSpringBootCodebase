package com.gl.sbmvc04_datarendering_diff_ways.controller;

import com.gl.sbmvc04_datarendering_diff_ways.Model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String HomePage(Map<String,Object> map){
        //Simple value
        map.put("FirstName","Gokul");

        // Array value
        map.put("MyFriends" ,new String[]{"Aniket","Mukesh","Ram"});

        //Collection value
        map.put("EvenNumbers",List.of(2,4,6,8,10));

        //Model class
        map.put("Student",new Student(102,"Gokul"));

        //Model class Collection
        map.put("Students",List.of(new Student(101,"Aniket"), new Student(102,"Mukesh")));

        return "index";
    }

}
