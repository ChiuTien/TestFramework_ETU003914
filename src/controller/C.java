package controller;

import annotation.Controller;
import annotation.UrlMap;

@Controller 
public class C {
    @UrlMap (value = "/salut")
    public String Salut() {
        return "SALUT A TOUTS";
    }
}
