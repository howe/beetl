package org.beetl.spring.test;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class TestController {
    @GetMapping("/test1")
    public String test1(HttpServletRequest req) {
        req.setAttribute("name","xdf");
        return "hello.btl";
    }
}