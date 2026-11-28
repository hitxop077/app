package androidx.work.impl.utils;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class QLaNltKD {
    public static final String ivfTYNl = androidx.work.H8UuVVi.rjljd6i("WorkTimer");
    public final androidx.work.I1KGSb0S eszJ2B0a;
    public final Map aXYSYCVY = new HashMap();
    public final Map eLbhX59K = new HashMap();
    public final Object zDWsfFRp = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Runnable {
        public final QLaNltKD njNibPNp;
        public final weea2.VVpVRy vo5p9AUA;

        public AAnYcst(QLaNltKD qLaNltKD, weea2.VVpVRy vVpVRy) {
            this.njNibPNp = qLaNltKD;
            this.vo5p9AUA = vVpVRy;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.njNibPNp.zDWsfFRp) {
                try {
                    if (((AAnYcst) this.njNibPNp.aXYSYCVY.remove(this.vo5p9AUA)) != null) {
                        MY3jR mY3jR = (MY3jR) this.njNibPNp.eLbhX59K.remove(this.vo5p9AUA);
                        if (mY3jR != null) {
                            mY3jR.eszJ2B0a(this.vo5p9AUA);
                        }
                    } else {
                        androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.vo5p9AUA));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(weea2.VVpVRy vVpVRy);
    }

    public QLaNltKD(androidx.work.I1KGSb0S i1KGSb0S) {
        this.eszJ2B0a = i1KGSb0S;
    }

    public void aXYSYCVY(weea2.VVpVRy vVpVRy) {
        synchronized (this.zDWsfFRp) {
            try {
                if (((AAnYcst) this.aXYSYCVY.remove(vVpVRy)) != null) {
                    androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(ivfTYNl, "Stopping timer for " + vVpVRy);
                    this.eLbhX59K.remove(vVpVRy);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void eszJ2B0a(weea2.VVpVRy vVpVRy, long j10, MY3jR mY3jR) {
        synchronized (this.zDWsfFRp) {
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(ivfTYNl, "Starting timer for " + vVpVRy);
            aXYSYCVY(vVpVRy);
            AAnYcst aAnYcst = new AAnYcst(this, vVpVRy);
            this.aXYSYCVY.put(vVpVRy, aAnYcst);
            this.eLbhX59K.put(vVpVRy, mY3jR);
            this.eszJ2B0a.aXYSYCVY(j10, aAnYcst);
        }
    }
}
