package controller; 

import annotation.Authentification;
import annotation.Controller;
import annotation.UrlMap;
import utils.Session;
import view.ViewModel;
import model.Utilisateur;

@Controller
public class RoleAuthController {

    @UrlMap("/role-test")
    public ViewModel page(Session session, String action, String nom, String role) {
        String message = null;

        if ("login".equals(action)) {
            String cleanName = (nom == null || nom.isBlank()) ? "Chiu" : nom.trim();
            String cleanRole = (role == null || role.isBlank()) ? "USER" : role.trim().toUpperCase();
            session.set("principal", new Utilisateur(cleanName, cleanRole));
            message = "Session mise à jour : " + cleanName + " (" + cleanRole + ")";
        } else if ("logout".equals(action)) {
            session.remove("principal");
            message = "Déconnecté.";
        }

        ViewModel mv = new ViewModel("role-test");
        mv.setAttribute("currentUser", session.get("principal"));
        mv.setAttribute("message", message);
        return mv;
    }

    @Authentification (value = Utilisateur.class, attributeRole = "role", attributeRoleValue = "ADMIN")
    @UrlMap("/role-test/admin")
    public String adminOnly(Session session) {
        Utilisateur u = (Utilisateur) session.get("principal");
        return "OK ADMIN : " + u.getNom() + " | rôle = " + u.getRole();
    }

    @Authentification (value = Utilisateur.class, attributeRole = "role", attributeRoleValue = "USER")
    @UrlMap("/role-test/user")
    public String userOnly(Session session) {
        Utilisateur u = (Utilisateur) session.get("principal");
        return "OK USER : " + u.getNom() + " | rôle = " + u.getRole();
    }
}