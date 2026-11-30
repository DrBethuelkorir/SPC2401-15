package org.kiptoo.server;



import org.kiptoo.common.GradeService;
import org.kiptoo.common.StudentListener;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GradeServiceImpl extends UnicastRemoteObject implements GradeService {

    private final Map<String, Integer> marks = new ConcurrentHashMap<>();
    private final Map<String, StudentListener> subscribers = new ConcurrentHashMap<>();
    private final ExecutorService notifierPool = Executors.newFixedThreadPool(20);

    public GradeServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public void submitMark(String sid, String unit, int mark) {
        if (mark < 0 || mark > 100) throw new IllegalArgumentException("mark out of range");
        marks.put(sid + "|" + unit, mark);
    }

    @Override
    public int getMark(String sid, String unit) {
        Integer m = marks.get(sid + "|" + unit);
        if (m == null) throw new IllegalArgumentException("no mark found");
        return m;
    }

    @Override
    public void publishMarks(String unit) {
        // Snapshot subscribers outside any lock
        List<Map.Entry<String, StudentListener>> snapshot = List.copyOf(subscribers.entrySet());
        for (Map.Entry<String, StudentListener> e : snapshot) {
            notifierPool.submit(() -> {
                try {
                    e.getValue().markPublished(unit);
                } catch (RemoteException ex) {
                    System.out.println("[WARN] " + e.getKey() + " unreachable; removing");
                    subscribers.remove(e.getKey());
                }
            });
        }
    }

    @Override
    public void subscribe(String sid, StudentListener listener) {
        subscribers.put(sid, listener);
    }

    @Override
    public void unsubscribe(String sid) {
        subscribers.remove(sid);
    }
}