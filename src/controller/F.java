package controller;

import annotation.Controller;
import annotation.UrlMap;

@Controller 
public class F {
    @UrlMap(value = "/parametre")
    public String testParam(int a, int b) {
        return a+";"+b;
    }

    @UrlMap(value = "/parametre", method = "POST")
    public String addition(int a, int b) {
        return String.valueOf(a+b);
    }
}
