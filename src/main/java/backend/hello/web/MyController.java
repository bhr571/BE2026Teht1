package backend.hello.web;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
@Controller

public class MyController {
@RequestMapping("/index")
@ResponseBody
public String index() {
return "This is my start page";
}
@RequestMapping("/hello")
@ResponseBody
public String returnGreeting(@RequestParam (name="location") String sijainti, 
@RequestParam(name="name") String nimi){
    return "Welcome to the " + sijainti + " " + nimi +"!";
}
}
