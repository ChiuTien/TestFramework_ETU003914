package controller; // ou le package scanné par MappingListener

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
}