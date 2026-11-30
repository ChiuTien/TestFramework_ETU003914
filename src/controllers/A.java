package controllers;

import annotation.Controller;
import annotation.UrlMap;

@Controller
public class A {
    @UrlMap("/bonjour")
    public String Test() {
        return  "Bonjour";
    }
}
