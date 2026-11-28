package Va;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static final Ta.N1vNRFSd eszJ2B0a = new W7Cnq5();
    public static final Runnable aXYSYCVY = new LNd998w();
    public static final Ta.MY3jR eLbhX59K = new C0210MY3jR();
    public static final Ta.LNd998w zDWsfFRp = new AAnYcst();
    public static final Ta.LNd998w ivfTYNl = new N1vNRFSd();
    public static final Ta.LNd998w osx7Pl0E = new JQAVH();
    public static final Ta.XbU7b dUI84 = new RFQ3AA8();
    public static final Ta.W7Cnq5 oZ7qYn = new Lx1jI();
    public static final Ta.W7Cnq5 rjljd6i = new XbU7b();
    public static final Ta.GU39Hcg zPJpxWz = new HicDZW();
    public static final Ta.LNd998w qLLw0g = new GU39Hcg();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Ta.LNd998w {
        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void accept(ju.RFQ3AA8 rfq3aa8) {
            rfq3aa8.request(LongCompanionObject.MAX_VALUE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Ta.GU39Hcg {
        @Override // Ta.GU39Hcg
        public Object get() {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Ta.LNd998w {
        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            Za.MY3jR.mTWLV(new Sa.LNd998w(th2));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements Ta.W7Cnq5 {
        @Override // Ta.W7Cnq5
        public boolean test(Object obj) {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Ta.LNd998w {
        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            Za.MY3jR.mTWLV(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ta.XbU7b {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Ta.W7Cnq5 {
        @Override // Ta.W7Cnq5
        public boolean test(Object obj) {
            return false;
        }
    }

    public static Ta.N1vNRFSd aXYSYCVY() {
        return eszJ2B0a;
    }

    public static Ta.LNd998w eszJ2B0a() {
        return zDWsfFRp;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Runnable {
        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: Va.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0210MY3jR implements Ta.MY3jR {
        public String toString() {
            return "EmptyAction";
        }

        @Override // Ta.MY3jR
        public void run() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ta.LNd998w {
        public String toString() {
            return "EmptyConsumer";
        }

        @Override // Ta.LNd998w
        public void accept(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Ta.N1vNRFSd {
        public String toString() {
            return "IdentityFunction";
        }

        @Override // Ta.N1vNRFSd
        public Object apply(Object obj) {
            return obj;
        }
    }
}
