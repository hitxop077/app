package okhttp3.internal.platform;

import Rq.N1vNRFSd;
import Sq.W7Cnq5;
import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final Context aXYSYCVY() {
        Object objIvfTYNl = RFQ3AA8.eszJ2B0a.ivfTYNl();
        N1vNRFSd n1vNRFSd = objIvfTYNl instanceof N1vNRFSd ? (N1vNRFSd) objIvfTYNl : null;
        if (n1vNRFSd != null) {
            return n1vNRFSd.getApplicationContext();
        }
        return null;
    }

    public final boolean eLbhX59K() {
        return true;
    }

    public final RFQ3AA8 eszJ2B0a() {
        W7Cnq5.eszJ2B0a.aXYSYCVY();
        RFQ3AA8 rfq3aa8EszJ2B0a = MY3jR.osx7Pl0E.eszJ2B0a();
        if (rfq3aa8EszJ2B0a == null) {
            rfq3aa8EszJ2B0a = AAnYcst.osx7Pl0E.eszJ2B0a();
        }
        if (rfq3aa8EszJ2B0a != null) {
            return rfq3aa8EszJ2B0a;
        }
        throw new IllegalStateException("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT);
    }

    public final void zDWsfFRp(Context context) {
        Object objIvfTYNl = RFQ3AA8.eszJ2B0a.ivfTYNl();
        N1vNRFSd n1vNRFSd = objIvfTYNl instanceof N1vNRFSd ? (N1vNRFSd) objIvfTYNl : null;
        if (n1vNRFSd != null) {
            n1vNRFSd.eszJ2B0a(context);
        }
    }
}
