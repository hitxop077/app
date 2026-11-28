package p369m0;

import Q.AAnYcst;
import R.GU39Hcg;
import a4dh7ol.Lx1jI;
import an89d.HicDZW;
import an89d.XbU7b;
import android.app.Application;
import android.content.Context;
import androidx.camera.view.H8UuVVi;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import com.google.firebase.remoteconfig.internal.LNd998w;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p183g.W7Cnq5;
import p214h.RFQ3AA8;
import p400n0.Bv3FS;
import p400n0.N1vNRFSd;
import p400n0.NUIvmoc;
import p400n0.VI3TfJlk;
import p400n0.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JmXmcSi implements p460p0.MY3jR {
    public final Context aXYSYCVY;
    public final AAnYcst dUI84;
    public final ScheduledExecutorService eLbhX59K;
    public final Map eszJ2B0a;
    public final GU39Hcg ivfTYNl;
    public final String oZ7qYn;
    public final RFQ3AA8 osx7Pl0E;
    public Map rjljd6i;
    public final W7Cnq5 zDWsfFRp;
    public static final XbU7b zPJpxWz = HicDZW.eLbhX59K();
    public static final Random qLLw0g = new Random();
    public static final Map q1ORKN = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements jcwfs78.RFQ3AA8.MY3jR {
        public static final AtomicReference eszJ2B0a = new AtomicReference();

        public static void eLbhX59K(Context context) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference = eszJ2B0a;
            if (atomicReference.get() == null) {
                MY3jR mY3jR = new MY3jR();
                if (H8UuVVi.eszJ2B0a(atomicReference, null, mY3jR)) {
                    jcwfs78.RFQ3AA8.osx7Pl0E(application);
                    jcwfs78.RFQ3AA8.ivfTYNl().zDWsfFRp(mY3jR);
                }
            }
        }

        @Override // jcwfs78.RFQ3AA8.MY3jR
        public void eszJ2B0a(boolean z10) {
            JmXmcSi.rJCQt16(z10);
        }
    }

    public JmXmcSi(Context context, ScheduledExecutorService scheduledExecutorService, W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg, RFQ3AA8 rfq3aa8, AAnYcst aAnYcst) {
        this(context, scheduledExecutorService, w7Cnq5, gU39Hcg, rfq3aa8, aAnYcst, true);
    }

    public static /* synthetic */ p306k.MY3jR aXYSYCVY() {
        return null;
    }

    public static boolean mTWLV(W7Cnq5 w7Cnq5) {
        return w7Cnq5.mTWLV().equals("[DEFAULT]");
    }

    public static NUIvmoc q1ORKN(W7Cnq5 w7Cnq5, String str, AAnYcst aAnYcst) {
        if (mTWLV(w7Cnq5) && str.equals("firebase")) {
            return new NUIvmoc(aAnYcst);
        }
        return null;
    }

    public static LNd998w qLLw0g(Context context, String str, String str2) {
        return new LNd998w(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    public static synchronized void rJCQt16(boolean z10) {
        Iterator it2 = q1ORKN.values().iterator();
        while (it2.hasNext()) {
            ((JQAVH) it2.next()).oyaOvpOs(z10);
        }
    }

    public static boolean yxejkub(W7Cnq5 w7Cnq5, String str) {
        return str.equals("firebase") && mTWLV(w7Cnq5);
    }

    public JQAVH dUI84() {
        return ivfTYNl("firebase");
    }

    @Override // p460p0.MY3jR
    public void eszJ2B0a(String str, p490q0.XbU7b xbU7b) {
        ivfTYNl(str).uYRSwDm().ivfTYNl(xbU7b);
    }

    public synchronized JQAVH ivfTYNl(String str) throws Throwable {
        Throwable th2;
        try {
            try {
                N1vNRFSd n1vNRFSdOsx7Pl0E = osx7Pl0E(str, "fetch");
                N1vNRFSd n1vNRFSdOsx7Pl0E2 = osx7Pl0E(str, "activate");
                N1vNRFSd n1vNRFSdOsx7Pl0E3 = osx7Pl0E(str, "defaults");
                LNd998w lNd998wQLLw0g = qLLw0g(this.aXYSYCVY, this.oZ7qYn, str);
                Bv3FS bv3FSZPJpxWz = zPJpxWz(n1vNRFSdOsx7Pl0E2, n1vNRFSdOsx7Pl0E3);
                final NUIvmoc nUIvmocQ1ORKN = q1ORKN(this.zDWsfFRp, str, this.dUI84);
                if (nUIvmocQ1ORKN != null) {
                    try {
                        bv3FSZPJpxWz.aXYSYCVY(new an89d.LNd998w() { // from class: m0.NUIvmoc
                            @Override // an89d.LNd998w
                            public final void accept(Object obj, Object obj2) {
                                nUIvmocQ1ORKN.eszJ2B0a((String) obj, (com.google.firebase.remoteconfig.internal.AAnYcst) obj2);
                            }
                        });
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                return zDWsfFRp(this.zDWsfFRp, str, this.ivfTYNl, this.osx7Pl0E, this.eLbhX59K, n1vNRFSdOsx7Pl0E, n1vNRFSdOsx7Pl0E2, n1vNRFSdOsx7Pl0E3, oZ7qYn(str, n1vNRFSdOsx7Pl0E, lNd998wQLLw0g), bv3FSZPJpxWz, lNd998wQLLw0g, uYRSwDm(n1vNRFSdOsx7Pl0E2, n1vNRFSdOsx7Pl0E3));
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public synchronized com.google.firebase.remoteconfig.internal.RFQ3AA8 oZ7qYn(String str, N1vNRFSd n1vNRFSd, LNd998w lNd998w) {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return new com.google.firebase.remoteconfig.internal.RFQ3AA8(this.ivfTYNl, mTWLV(this.zDWsfFRp) ? this.dUI84 : new AAnYcst() { // from class: m0.AXWzg4r
            @Override // Q.AAnYcst
            public final Object get() {
                return JmXmcSi.aXYSYCVY();
            }
        }, this.eLbhX59K, zPJpxWz, qLLw0g, n1vNRFSd, rjljd6i(this.zDWsfFRp.rJCQt16().aXYSYCVY(), str, lNd998w), lNd998w, this.rjljd6i);
    }

    public final N1vNRFSd osx7Pl0E(String str, String str2) {
        return N1vNRFSd.oZ7qYn(this.eLbhX59K, VI3TfJlk.eLbhX59K(this.aXYSYCVY, String.format("%s_%s_%s_%s.json", "frc", this.oZ7qYn, str, str2)));
    }

    public ConfigFetchHttpClient rjljd6i(String str, String str2, LNd998w lNd998w) {
        return new ConfigFetchHttpClient(this.aXYSYCVY, this.zDWsfFRp.rJCQt16().eLbhX59K(), str, str2, lNd998w.aXYSYCVY(), lNd998w.aXYSYCVY());
    }

    public synchronized VVpVRy uTIfLNK0(W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg, com.google.firebase.remoteconfig.internal.RFQ3AA8 rfq3aa8, N1vNRFSd n1vNRFSd, Context context, String str, LNd998w lNd998w) {
        return new VVpVRy(w7Cnq5, gU39Hcg, rfq3aa8, n1vNRFSd, context, str, lNd998w, this.eLbhX59K);
    }

    public final p431o0.N1vNRFSd uYRSwDm(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
        return new p431o0.N1vNRFSd(n1vNRFSd, p431o0.MY3jR.eszJ2B0a(n1vNRFSd, n1vNRFSd2), this.eLbhX59K);
    }

    public synchronized JQAVH zDWsfFRp(W7Cnq5 w7Cnq5, String str, GU39Hcg gU39Hcg, RFQ3AA8 rfq3aa8, Executor executor, N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2, N1vNRFSd n1vNRFSd3, com.google.firebase.remoteconfig.internal.RFQ3AA8 rfq3aa9, Bv3FS bv3FS, LNd998w lNd998w, p431o0.N1vNRFSd n1vNRFSd4) throws Throwable {
        JmXmcSi jmXmcSi;
        String str2;
        try {
            try {
                if (this.eszJ2B0a.containsKey(str)) {
                    jmXmcSi = this;
                    str2 = str;
                } else {
                    jmXmcSi = this;
                    str2 = str;
                    JQAVH jqavh = new JQAVH(this.aXYSYCVY, w7Cnq5, gU39Hcg, yxejkub(w7Cnq5, str) ? rfq3aa8 : null, executor, n1vNRFSd, n1vNRFSd2, n1vNRFSd3, rfq3aa9, bv3FS, lNd998w, uTIfLNK0(w7Cnq5, gU39Hcg, rfq3aa9, n1vNRFSd2, this.aXYSYCVY, str, lNd998w), n1vNRFSd4);
                    jqavh.n84TFkA9();
                    jmXmcSi.eszJ2B0a.put(str2, jqavh);
                    q1ORKN.put(str2, jqavh);
                }
                return (JQAVH) jmXmcSi.eszJ2B0a.get(str2);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public final Bv3FS zPJpxWz(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
        return new Bv3FS(this.eLbhX59K, n1vNRFSd, n1vNRFSd2);
    }

    public JmXmcSi(Context context, ScheduledExecutorService scheduledExecutorService, W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg, RFQ3AA8 rfq3aa8, AAnYcst aAnYcst, boolean z10) {
        this.eszJ2B0a = new HashMap();
        this.rjljd6i = new HashMap();
        this.aXYSYCVY = context;
        this.eLbhX59K = scheduledExecutorService;
        this.zDWsfFRp = w7Cnq5;
        this.ivfTYNl = gU39Hcg;
        this.osx7Pl0E = rfq3aa8;
        this.dUI84 = aAnYcst;
        this.oZ7qYn = w7Cnq5.rJCQt16().eLbhX59K();
        MY3jR.eLbhX59K(context);
        if (z10) {
            Lx1jI.eLbhX59K(scheduledExecutorService, new Callable() { // from class: m0.O5Z56VT6
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.njNibPNp.dUI84();
                }
            });
        }
    }
}
