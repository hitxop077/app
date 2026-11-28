package a4dh7ol;

import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {
    public static Object aXYSYCVY(Task task, long j10, TimeUnit timeUnit) throws TimeoutException {
        f5zilcb.VVpVRy.qLLw0g();
        f5zilcb.VVpVRy.rjljd6i();
        f5zilcb.VVpVRy.uYRSwDm(task, "Task must not be null");
        f5zilcb.VVpVRy.uYRSwDm(timeUnit, "TimeUnit must not be null");
        if (task.rJCQt16()) {
            return q1ORKN(task);
        }
        U080F u080f = new U080F(null);
        uTIfLNK0(task, u080f);
        if (u080f.eLbhX59K(j10, timeUnit)) {
            return q1ORKN(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static Task dUI84(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return osx7Pl0E(null);
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            if (((Task) it2.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        QChIE25g qChIE25g = new QChIE25g();
        Gyx10a gyx10a = new Gyx10a(collection.size(), qChIE25g);
        Iterator it3 = collection.iterator();
        while (it3.hasNext()) {
            uTIfLNK0((Task) it3.next(), gyx10a);
        }
        return qChIE25g;
    }

    public static Task eLbhX59K(Executor executor, Callable callable) {
        f5zilcb.VVpVRy.uYRSwDm(executor, "Executor must not be null");
        f5zilcb.VVpVRy.uYRSwDm(callable, "Callback must not be null");
        QChIE25g qChIE25g = new QChIE25g();
        executor.execute(new UvR31Td(qChIE25g, callable));
        return qChIE25g;
    }

    public static Object eszJ2B0a(Task task) throws InterruptedException {
        f5zilcb.VVpVRy.qLLw0g();
        f5zilcb.VVpVRy.rjljd6i();
        f5zilcb.VVpVRy.uYRSwDm(task, "Task must not be null");
        if (task.rJCQt16()) {
            return q1ORKN(task);
        }
        U080F u080f = new U080F(null);
        uTIfLNK0(task, u080f);
        u080f.eszJ2B0a();
        return q1ORKN(task);
    }

    public static Task ivfTYNl(Exception exc) {
        QChIE25g qChIE25g = new QChIE25g();
        qChIE25g.n84TFkA9(exc);
        return qChIE25g;
    }

    public static Task oZ7qYn(Task... taskArr) {
        return (taskArr == null || taskArr.length == 0) ? osx7Pl0E(null) : dUI84(Arrays.asList(taskArr));
    }

    public static Task osx7Pl0E(Object obj) {
        QChIE25g qChIE25g = new QChIE25g();
        qChIE25g.bsO5Vo(obj);
        return qChIE25g;
    }

    public static Object q1ORKN(Task task) throws ExecutionException {
        if (task.jAM6dcNA()) {
            return task.uYRSwDm();
        }
        if (task.mTWLV()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.uTIfLNK0());
    }

    public static Task qLLw0g(Task... taskArr) {
        return (taskArr == null || taskArr.length == 0) ? osx7Pl0E(Collections.EMPTY_LIST) : rjljd6i(Arrays.asList(taskArr));
    }

    public static Task rjljd6i(Collection collection) {
        return zPJpxWz(JQAVH.eszJ2B0a, collection);
    }

    public static void uTIfLNK0(Task task, VI3TfJlk vI3TfJlk) {
        Executor executor = JQAVH.aXYSYCVY;
        task.rjljd6i(executor, vI3TfJlk);
        task.osx7Pl0E(executor, vI3TfJlk);
        task.aXYSYCVY(executor, vI3TfJlk);
    }

    public static Task zDWsfFRp() {
        QChIE25g qChIE25g = new QChIE25g();
        qChIE25g.sMxPLer();
        return qChIE25g;
    }

    public static Task zPJpxWz(Executor executor, Collection collection) {
        return (collection == null || collection.isEmpty()) ? osx7Pl0E(Collections.EMPTY_LIST) : dUI84(collection).q1ORKN(executor, new VVpVRy(collection));
    }
}
