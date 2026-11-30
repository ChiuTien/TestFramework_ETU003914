package controller;

import annotation.Controller;
import annotation.UrlMap;

@Controller
public class A {
    @UrlMap (value = "/bonjour", method = "GET")
    public String Test() {
        return  "Bonjour";
    }
}
