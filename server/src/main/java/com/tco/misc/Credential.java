package com.tco.misc;


public class Credential {
     // shared user with read-only access
     public final static String USER = "cs314-db";
     public final static String PASSWORD = "eiK5liet1uej";
     // connection information when using port forwarding from localhost
     public final static String URL = "jdbc:mariadb://faure.cs.colostate.edu/cs314";

     private Credential() {
        
     }
}
