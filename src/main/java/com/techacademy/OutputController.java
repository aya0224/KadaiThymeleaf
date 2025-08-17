package com.techacademy;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OutputController {


    @PostMapping("/output")
    public String postOutput(@RequestParam("val")String val, Model model) {
        model.addAttribute("val",val); //意味を知る　1個目と2個目の違い
        return "output";
    }




}
