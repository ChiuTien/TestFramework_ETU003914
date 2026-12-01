package controller;

import annotation.Controller;
import annotation.UrlMap;
import utils.Session;
import view.ViewModel;

@Controller
public class SessionDemoController {

    @UrlMap("/session")
    public ViewModel page(Session session, String action, String cle, String valeur) {
        String message = null;

        if ("set".equals(action) && cle != null && !cle.isBlank()) {
            session.set(cle.trim(), valeur != null ? valeur : "");
            message = "Enregistré : " + cle.trim() + " = " + (valeur != null ? valeur : "");
        } else if ("remove".equals(action) && cle != null && !cle.isBlank()) {
            Object removed = session.remove(cle.trim());
            message = removed != null
                    ? "Supprimé : " + cle.trim()
                    : "Clé introuvable : " + cle.trim();
        } else if ("clear".equals(action)) {
            session.clear();
            message = "Session vidée.";
        }

        ViewModel vm = new ViewModel("session");
        vm.setAttribute("sessionData", session);
        vm.setAttribute("message", message);
        return vm;
    }
}