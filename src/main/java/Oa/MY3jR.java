package Oa;

import Qa.Gyx10a;
import Sa.AAnYcst;
import Ta.N1vNRFSd;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static volatile N1vNRFSd aXYSYCVY;
    public static volatile N1vNRFSd eszJ2B0a;

    public static Gyx10a aXYSYCVY(N1vNRFSd n1vNRFSd, Callable callable) {
        Gyx10a gyx10a = (Gyx10a) eszJ2B0a(n1vNRFSd, callable);
        if (gyx10a != null) {
            return gyx10a;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    public static Gyx10a eLbhX59K(Callable callable) {
        try {
            Gyx10a gyx10a = (Gyx10a) callable.call();
            if (gyx10a != null) {
                return gyx10a;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th2) {
            throw AAnYcst.eszJ2B0a(th2);
        }
    }

    public static Object eszJ2B0a(N1vNRFSd n1vNRFSd, Object obj) {
        try {
            return n1vNRFSd.apply(obj);
        } catch (Throwable th2) {
            throw AAnYcst.eszJ2B0a(th2);
        }
    }

    public static Gyx10a ivfTYNl(Gyx10a gyx10a) {
        if (gyx10a == null) {
            throw new NullPointerException("scheduler == null");
        }
        N1vNRFSd n1vNRFSd = aXYSYCVY;
        return n1vNRFSd == null ? gyx10a : (Gyx10a) eszJ2B0a(n1vNRFSd, gyx10a);
    }

    public static Gyx10a zDWsfFRp(Callable callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        N1vNRFSd n1vNRFSd = eszJ2B0a;
        return n1vNRFSd == null ? eLbhX59K(callable) : aXYSYCVY(n1vNRFSd, callable);
    }
}
