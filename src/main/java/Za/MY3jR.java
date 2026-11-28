package Za;

import Qa.AAnYcst;
import Qa.AXWzg4r;
import Qa.Bv3FS;
import Qa.Gyx10a;
import Qa.HicDZW;
import Qa.JQAVH;
import Qa.NUIvmoc;
import Qa.VI3TfJlk;
import Sa.RFQ3AA8;
import Sa.W7Cnq5;
import Sa.XbU7b;
import Ta.GU39Hcg;
import Ta.LNd998w;
import Ta.N1vNRFSd;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static volatile N1vNRFSd aXYSYCVY;
    public static volatile N1vNRFSd dUI84;
    public static volatile N1vNRFSd eLbhX59K;
    public static volatile LNd998w eszJ2B0a;
    public static volatile N1vNRFSd ivfTYNl;
    public static volatile N1vNRFSd oZ7qYn;
    public static volatile N1vNRFSd osx7Pl0E;
    public static volatile N1vNRFSd q1ORKN;
    public static volatile N1vNRFSd qLLw0g;
    public static volatile N1vNRFSd rjljd6i;
    public static volatile N1vNRFSd uTIfLNK0;
    public static volatile N1vNRFSd uYRSwDm;
    public static volatile N1vNRFSd zDWsfFRp;
    public static volatile N1vNRFSd zPJpxWz;

    public static Gyx10a aXYSYCVY(N1vNRFSd n1vNRFSd, GU39Hcg gU39Hcg) {
        Object objEszJ2B0a = eszJ2B0a(n1vNRFSd, gU39Hcg);
        Objects.requireNonNull(objEszJ2B0a, "Scheduler Supplier result can't be null");
        return (Gyx10a) objEszJ2B0a;
    }

    public static void c1pvtY(Throwable th2) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }

    public static Gyx10a dUI84(GU39Hcg gU39Hcg) {
        Objects.requireNonNull(gU39Hcg, "Scheduler Supplier can't be null");
        N1vNRFSd n1vNRFSd = osx7Pl0E;
        return n1vNRFSd == null ? eLbhX59K(gU39Hcg) : aXYSYCVY(n1vNRFSd, gU39Hcg);
    }

    public static Gyx10a eLbhX59K(GU39Hcg gU39Hcg) {
        try {
            Object obj = gU39Hcg.get();
            Objects.requireNonNull(obj, "Scheduler Supplier result can't be null");
            return (Gyx10a) obj;
        } catch (Throwable th2) {
            throw p269io.reactivex.rxjava3.internal.util.N1vNRFSd.osx7Pl0E(th2);
        }
    }

    public static Object eszJ2B0a(N1vNRFSd n1vNRFSd, Object obj) {
        try {
            return n1vNRFSd.apply(obj);
        } catch (Throwable th2) {
            throw p269io.reactivex.rxjava3.internal.util.N1vNRFSd.osx7Pl0E(th2);
        }
    }

    public static Gyx10a ivfTYNl(GU39Hcg gU39Hcg) {
        Objects.requireNonNull(gU39Hcg, "Scheduler Supplier can't be null");
        N1vNRFSd n1vNRFSd = eLbhX59K;
        return n1vNRFSd == null ? eLbhX59K(gU39Hcg) : aXYSYCVY(n1vNRFSd, gU39Hcg);
    }

    public static Runnable jAM6dcNA(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        N1vNRFSd n1vNRFSd = aXYSYCVY;
        return n1vNRFSd == null ? runnable : (Runnable) eszJ2B0a(n1vNRFSd, runnable);
    }

    public static void mTWLV(Throwable th2) {
        LNd998w lNd998w = eszJ2B0a;
        if (th2 == null) {
            th2 = p269io.reactivex.rxjava3.internal.util.N1vNRFSd.aXYSYCVY("onError called with a null Throwable.");
        } else if (!rjljd6i(th2)) {
            th2 = new W7Cnq5(th2);
        }
        if (lNd998w != null) {
            try {
                lNd998w.accept(th2);
                return;
            } catch (Throwable th3) {
                th3.printStackTrace();
                c1pvtY(th3);
            }
        }
        th2.printStackTrace();
        c1pvtY(th2);
    }

    public static Gyx10a oZ7qYn(GU39Hcg gU39Hcg) {
        Objects.requireNonNull(gU39Hcg, "Scheduler Supplier can't be null");
        N1vNRFSd n1vNRFSd = zDWsfFRp;
        return n1vNRFSd == null ? eLbhX59K(gU39Hcg) : aXYSYCVY(n1vNRFSd, gU39Hcg);
    }

    public static Gyx10a osx7Pl0E(GU39Hcg gU39Hcg) {
        Objects.requireNonNull(gU39Hcg, "Scheduler Supplier can't be null");
        N1vNRFSd n1vNRFSd = ivfTYNl;
        return n1vNRFSd == null ? eLbhX59K(gU39Hcg) : aXYSYCVY(n1vNRFSd, gU39Hcg);
    }

    public static HicDZW q1ORKN(HicDZW hicDZW) {
        N1vNRFSd n1vNRFSd = q1ORKN;
        return n1vNRFSd != null ? (HicDZW) eszJ2B0a(n1vNRFSd, hicDZW) : hicDZW;
    }

    public static Qa.N1vNRFSd qLLw0g(Qa.N1vNRFSd n1vNRFSd) {
        N1vNRFSd n1vNRFSd2 = zPJpxWz;
        return n1vNRFSd2 != null ? (Qa.N1vNRFSd) eszJ2B0a(n1vNRFSd2, n1vNRFSd) : n1vNRFSd;
    }

    public static Gyx10a rJCQt16(Gyx10a gyx10a) {
        N1vNRFSd n1vNRFSd = rjljd6i;
        return n1vNRFSd == null ? gyx10a : (Gyx10a) eszJ2B0a(n1vNRFSd, gyx10a);
    }

    public static boolean rjljd6i(Throwable th2) {
        return (th2 instanceof Sa.LNd998w) || (th2 instanceof RFQ3AA8) || (th2 instanceof XbU7b) || (th2 instanceof IllegalStateException) || (th2 instanceof NullPointerException) || (th2 instanceof IllegalArgumentException) || (th2 instanceof Sa.MY3jR);
    }

    public static Gyx10a rtsRj(Gyx10a gyx10a) {
        N1vNRFSd n1vNRFSd = oZ7qYn;
        return n1vNRFSd == null ? gyx10a : (Gyx10a) eszJ2B0a(n1vNRFSd, gyx10a);
    }

    public static Bv3FS uTIfLNK0(Bv3FS bv3FS) {
        N1vNRFSd n1vNRFSd = qLLw0g;
        return n1vNRFSd != null ? (Bv3FS) eszJ2B0a(n1vNRFSd, bv3FS) : bv3FS;
    }

    public static NUIvmoc uYRSwDm(NUIvmoc nUIvmoc) {
        N1vNRFSd n1vNRFSd = uTIfLNK0;
        return n1vNRFSd != null ? (NUIvmoc) eszJ2B0a(n1vNRFSd, nUIvmoc) : nUIvmoc;
    }

    public static Gyx10a yxejkub(Gyx10a gyx10a) {
        N1vNRFSd n1vNRFSd = dUI84;
        return n1vNRFSd == null ? gyx10a : (Gyx10a) eszJ2B0a(n1vNRFSd, gyx10a);
    }

    public static Gyx10a zDWsfFRp(Executor executor, boolean z10, boolean z11) {
        return new p269io.reactivex.rxjava3.internal.schedulers.LNd998w(executor, z10, z11);
    }

    public static AAnYcst zPJpxWz(AAnYcst aAnYcst) {
        N1vNRFSd n1vNRFSd = uYRSwDm;
        return n1vNRFSd != null ? (AAnYcst) eszJ2B0a(n1vNRFSd, aAnYcst) : aAnYcst;
    }

    public static AXWzg4r bsO5Vo(NUIvmoc nUIvmoc, AXWzg4r aXWzg4r) {
        return aXWzg4r;
    }

    public static VI3TfJlk n84TFkA9(Bv3FS bv3FS, VI3TfJlk vI3TfJlk) {
        return vI3TfJlk;
    }

    public static JQAVH oyaOvpOs(HicDZW hicDZW, JQAVH jqavh) {
        return jqavh;
    }

    public static ju.AAnYcst sMxPLer(Qa.N1vNRFSd n1vNRFSd, ju.AAnYcst aAnYcst) {
        return aAnYcst;
    }
}
