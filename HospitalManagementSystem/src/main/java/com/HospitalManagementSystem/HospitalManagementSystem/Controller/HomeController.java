package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(){
        return "home";
    }

    @GetMapping("/patient")
    public String patient(){
        return "patient";
    }

    @GetMapping("/doctor")
    public String doctor(){
        return "doctor";
    }

    @GetMapping("/appointment")
    public String appointment(){
        return "appointment";
    }

    @GetMapping("/bill")
    public String bill(){
        return "bill";
    }

    @GetMapping("/medical_record")
    public String medicalRecord(){
        return "medical_record";
    }

    @GetMapping("/admin")
    public String admin(){
        return "admin";
    }

    @GetMapping("/room")
    public String room(){
        return "room";
    }

}
