package controller;

import annotation.Authentification;
import annotation.Controller;
import annotation.UrlMap;
import model.AdminSession;
import model.UserSession;
import utils.Session;
import view.ViewModel;

@Controller
public class AuthTestController {

    @UrlMap("/auth")
    public ViewModel page(Session session, String action, String nom, String role) {
        String message = null;

        if ("login".equals(action)) {
            String cleanName = (nom == null || nom.isBlank()) ? "Chiu" : nom.trim();
            if ("admin".equalsIgnoreCase(role)) {
                session.set("authUser", new AdminSession(cleanName));
                message = "Connecté en tant qu'Admin : " + cleanName;
            } else {
                session.set("authUser", new UserSession(cleanName));
                message = "Connecté en tant qu'Utilisateur : " + cleanName;
            }
        } else if ("logout".equals(action)) {
            session.remove("authUser");
            message = "Déconnecté (attribut 'authUser' supprimé).";
        }

        ViewModel vm = new ViewModel("auth");
        vm.setAttribute("currentUser", session.get("authUser"));
        vm.setAttribute("message", message);
        return vm;
    }

    @Authentification
    @UrlMap("/auth/profil")
    public String profil(Session session) {
        Object user = session.get("authUser");
        return "Accès autorisé au profil (" + user.getClass().getSimpleName() + ")";
    }

    @Authentification(AdminSession.class)
    @UrlMap("/auth/admin")
    public String admin(Session session) {
        AdminSession admin = (AdminSession) session.get("authUser");
        return "Accès autorisé à l'espace Admin pour " + admin.getUsername();
    }
}