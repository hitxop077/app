package P7;

import android.content.Context;
import android.os.SystemClock;
import java.util.Date;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class XbU7b {
    public String eszJ2B0a = "1.us.pool.ntp.org";
    public static final XbU7b aXYSYCVY = new XbU7b();
    public static final AAnYcst eLbhX59K = new AAnYcst();
    public static final N1vNRFSd zDWsfFRp = new N1vNRFSd();
    public static float ivfTYNl = 100.0f;
    public static float osx7Pl0E = 100.0f;
    public static int dUI84 = 750;
    public static int oZ7qYn = SDKConstants.DEFAULT_TIMEOUT;

    public static long aXYSYCVY() {
        N1vNRFSd n1vNRFSd = zDWsfFRp;
        long jIvfTYNl = n1vNRFSd.uTIfLNK0() ? n1vNRFSd.ivfTYNl() : eLbhX59K.ivfTYNl();
        if (jIvfTYNl != 0) {
            return jIvfTYNl;
        }
        throw new RuntimeException("expected SNTP time from last boot to be cached. couldn't find it.");
    }

    public static boolean dUI84() {
        return zDWsfFRp.uTIfLNK0() || eLbhX59K.osx7Pl0E();
    }

    public static XbU7b eLbhX59K() {
        return aXYSYCVY;
    }

    public static long eszJ2B0a() {
        N1vNRFSd n1vNRFSd = zDWsfFRp;
        long jZDWsfFRp = n1vNRFSd.uTIfLNK0() ? n1vNRFSd.zDWsfFRp() : eLbhX59K.zDWsfFRp();
        if (jZDWsfFRp != 0) {
            return jZDWsfFRp;
        }
        throw new RuntimeException("expected device time from last boot to be cached. couldn't find it.");
    }

    public static boolean oZ7qYn() {
        return zDWsfFRp.uTIfLNK0();
    }

    public static synchronized void qLLw0g() {
        N1vNRFSd n1vNRFSd = zDWsfFRp;
        if (n1vNRFSd.uTIfLNK0()) {
            eLbhX59K.eszJ2B0a(n1vNRFSd);
        }
    }

    public static Date rjljd6i() {
        if (!dUI84()) {
            throw new IllegalStateException("You need to call init() on TrueTime at least once.");
        }
        return new Date(aXYSYCVY() + (SystemClock.elapsedRealtime() - eszJ2B0a()));
    }

    public static void zDWsfFRp() {
        zDWsfFRp.aXYSYCVY();
    }

    public void ivfTYNl() {
        osx7Pl0E(this.eszJ2B0a);
    }

    public void osx7Pl0E(String str) {
        if (dUI84()) {
            return;
        }
        zPJpxWz(str);
        qLLw0g();
    }

    public synchronized XbU7b q1ORKN(int i10) {
        oZ7qYn = i10;
        return aXYSYCVY;
    }

    public synchronized XbU7b uTIfLNK0(GU39Hcg gU39Hcg) {
        zDWsfFRp.zPJpxWz(gU39Hcg);
        return aXYSYCVY;
    }

    public synchronized XbU7b uYRSwDm(String str) {
        this.eszJ2B0a = str;
        return aXYSYCVY;
    }

    public synchronized XbU7b yxejkub(Context context) {
        eLbhX59K.eLbhX59K(new LNd998w(context));
        return aXYSYCVY;
    }

    public long[] zPJpxWz(String str) {
        return zDWsfFRp.rjljd6i(str, ivfTYNl, osx7Pl0E, dUI84, oZ7qYn);
    }
}
