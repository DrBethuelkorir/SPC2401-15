package org.kiptoo.client;

import org.kiptoo.common.GradeService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class LecturerClient {
    public static void main(String[] args) throws Exception {
        String host = System.getProperty("rmi.host", "localhost");
        int port = Integer.parseInt(System.getProperty("rmi.port", "1099"));
        Registry reg = LocateRegistry.getRegistry(host, port);
        GradeService svc = (GradeService) reg.lookup("GradeService");

        svc.submitMark("KYU001", "SPC2401", 78);
        System.out.println("Lecturer: submitted mark 78.");

        svc.publishMarks("SPC2401");
        System.out.println("Lecturer: published marks for SPC2401.");
    }
}