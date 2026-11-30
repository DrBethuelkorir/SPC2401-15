package org.kiptoo.server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class GradeServer {
    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(System.getProperty("rmi.port", "1099"));
        Registry reg = LocateRegistry.createRegistry(port);
        reg.rebind("GradeService", new GradeServiceImpl());
        System.out.println("GradeService bound on port " + port);
    }
}