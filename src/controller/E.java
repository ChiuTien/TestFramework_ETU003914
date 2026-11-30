package controller;

import java.util.List;
import java.util.Map;
import annotation.Controller;
import annotation.Json;
import annotation.UrlMap;
import view.JsonModel;

@Controller
public class E {

    @Json
    @UrlMap("/api/users")
    public JsonModel getUsers() {
        List<?> users = List.of(
            Map.of("id", 1, "nom", "Rabe"),
            Map.of("id", 2, "nom", "Soa")
        );
        return new JsonModel("200", users);
    }

    @Json
    @UrlMap("/api/status")
    public Map<String, Object> getStatus() {
        return Map.of("ok", true, "service", "framework-test");
    }
}