package server;

import java.util.HashMap;

public class UserDatabase {

    private static HashMap<String, String> users = new HashMap<>();

    static {
        users.put("admin", "admin");
        users.put("marco", "1234") ;
        users.put("daniele", "1234");
        users.put("leonardo", "1234");
        users.put("antonio", "1234");
    }

    public static boolean checkLogin(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
}