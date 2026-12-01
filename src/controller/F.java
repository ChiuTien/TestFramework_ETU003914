package controller;

import annotation.Controller;
import annotation.UrlMap;
import utils.Mapfiles;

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

    @UrlMap(value = "/upload", method = "POST")
    public String handleUpload(Mapfiles fichier) {
        if (fichier == null) {
            return "Aucun fichier reçu (vérifiez l'injection Mapfiles dans ServletUtil)";
        }
        return "Fichier reçu : " + fichier.getNom()
                + " | Extension : " + fichier.getExtension()
                + " | Taille : " + (fichier.getFile() != null ? fichier.getFile().length : 0) + " octets";
    }
}
