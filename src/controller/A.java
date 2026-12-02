package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

import annotation.Controller;
import annotation.UrlMap;
import utils.PropertiesLoader;
import utils.UtilDb;

@Controller
public class A {
    @UrlMap (value = "/bonjour", method = "GET")
    public String Test() {
        return  "Bonjour";
    }

    @UrlMap (value = "/loader")
    public String loader() throws Exception {
        String sql = "SELECT current_database(), version()";
        try (Connection con = UtilDb.getConnect();
        PreparedStatement ps = con.prepareStatement(sql);ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String dbName = rs.getString(1);
                String pgVersion = rs.getString(2);
                return "OK - Connecté à : " + dbName + " | " + pgVersion;
            }
        } 
        return "Connexion ouverte mais aucune ligne retournée";
    }
}
