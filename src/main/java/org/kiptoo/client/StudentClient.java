package org.kiptoo.client;


import org.kiptoo.common.GradeService;
import org.kiptoo.common.StudentListener;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class StudentClient extends UnicastRemoteObject implements StudentListener {

    private final String studentId;

    public StudentClient(String studentId) throws RemoteException {
        this.studentId = studentId;
    }

    @Override
    public void markPublished(String unit) {
        System.out.println("[" + studentId + "] NOTIFIED: marks published for " + unit);
    }

    public static void main(String[] args) throws Exception {
        String host = System.getProperty("rmi.host", "localhost");
        int port = Integer.parseInt(System.getProperty("rmi.port", "1099"));
        Registry reg = LocateRegistry.getRegistry(host, port);
        GradeService svc = (GradeService) reg.lookup("GradeService");

        StudentClient me = new StudentClient("KYU001");
        svc.subscribe("KYU001", me);

        System.out.println("Student subscribed. Waiting for notifications...");

        // We will handle the "no mark found" error smoothly if it runs before the lecturer
        try {
            System.out.println("Current mark: " + svc.getMark("KYU001", "SPC2401"));
        } catch (Exception e) {
            System.out.println("Current mark: Not submitted yet.");
        }

        // Keep the client alive for 1 minute to receive callbacks
        Thread.sleep(60000);
    }
}