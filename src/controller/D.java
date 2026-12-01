package controller; 

import annotation.Controller;
import annotation.UrlMap;
import view.ViewModel;

@Controller
public class D {

    public D() {
    }

    @UrlMap("/page/bonjour")
    public ViewModel afficherPage() {
        ViewModel mv = new ViewModel("welcome");
        return mv;
    }

    @UrlMap("/page/texte")
    public String afficherTexte() {
        return "Réponse directe en texte brut";
    }

    @UrlMap ("/page/parametre")
    public ViewModel afficherParametre() {
        ViewModel mv = new ViewModel("parametre");
        return mv;
    }

    @UrlMap ("/page/upload")
    public ViewModel upload() {
        ViewModel mv = new ViewModel("upload");
        return mv;
    }
}