package com.springBoot.prashant;
import com.springBoot.prashant.entity.LoginPage;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.naming.Binding;
import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Controller
public class MyController {

    @RequestMapping(method= RequestMethod.GET, value = "/abouts")
    public String abouts(Model model){
        System.out.println(" Inside About handler .... ");

        model.addAttribute("name","Prashant");
        model.addAttribute("currentDate",new Date());
        model.addAttribute("Designation","SDET 1");

        return "abouts";
//        abouts.html

    }

    @GetMapping("/example-loop")
    public String iterationHandler(Model m){
        System.out.println(" Inside Example-loop Handler ");
        List<String> name = List.of("Prashant","Suraj","Nitish","Ankita");
        m.addAttribute("names",name);
        return "iterate";
    }

    // Handler for Conditional Statement
    @GetMapping("/conditional")
    public String conditionalHandler(Model m){
        System.out.println(" Inside conditionalHandler ");
        m.addAttribute("isCondition",false);
        m.addAttribute("gender","F");
        List<Integer> l1= List.of(1,2,34,54,56,76);
        m.addAttribute("list1",l1);
        return"conditional";
    }

    // for learning Fragments
    @GetMapping("/services")
    public String services(Model m){

        m.addAttribute("item","Hello world. this is for value sent from Controller file");
        m.addAttribute("subitem", LocalDateTime.now().toString());

        return "services";
    }

    // use this for inheriting templates in thymeleaf. about.html template inherit base.html template
    @GetMapping("/aboutnew")
    public String aboutnew(){

        return "aboutnew";

    }
    @GetMapping("/contact")
    public String contact(){
        return "contact";
    }

    @GetMapping("/loginPage")
    public String loginPage(Model model){
        model.addAttribute("loginData",new LoginPage());
        return "/loginPage";
    }
    // handler for Submit form
    // @valid annotation is needed if you check valid on entity page

    @PostMapping("/login/submit")
    public  String loginSubmit(@Valid @ModelAttribute("loginData") LoginPage loginPage, BindingResult result){
        if(result.hasErrors()){
            System.out.println(result);
            return "/loginPage";
        }
        System.out.println(loginPage);
        return "/successLogin";
    }


    @GetMapping("/example")
    public String example()
    {
        return "/example";
    }




}







