package p549s;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p579t.W7Cnq5;
import p610u.MY3jR;
import p610u.N1vNRFSd;
import p610u.XbU7b;
import p640v.AAnYcst;
import p640v.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public volatile MY3jR aXYSYCVY;
    public volatile AAnYcst eLbhX59K;
    public final Q.MY3jR eszJ2B0a;
    public final List zDWsfFRp;

    public LNd998w(Q.MY3jR mY3jR) {
        this(mY3jR, new RFQ3AA8(), new XbU7b());
    }

    public static p306k.MY3jR.InterfaceC1484MY3jR dUI84(p306k.MY3jR mY3jR, N1vNRFSd n1vNRFSd) {
        p306k.MY3jR.InterfaceC1484MY3jR interfaceC1484MY3jRAXYSYCVY = mY3jR.aXYSYCVY("clx", n1vNRFSd);
        if (interfaceC1484MY3jRAXYSYCVY != null) {
            return interfaceC1484MY3jRAXYSYCVY;
        }
        W7Cnq5.osx7Pl0E().aXYSYCVY("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        p306k.MY3jR.InterfaceC1484MY3jR interfaceC1484MY3jRAXYSYCVY2 = mY3jR.aXYSYCVY("crash", n1vNRFSd);
        if (interfaceC1484MY3jRAXYSYCVY2 != null) {
            W7Cnq5.osx7Pl0E().qLLw0g("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return interfaceC1484MY3jRAXYSYCVY2;
    }

    public static /* synthetic */ void eLbhX59K(LNd998w lNd998w, p640v.MY3jR mY3jR) {
        synchronized (lNd998w) {
            try {
                if (lNd998w.eLbhX59K instanceof RFQ3AA8) {
                    lNd998w.zDWsfFRp.add(mY3jR);
                }
                lNd998w.eLbhX59K.eszJ2B0a(mY3jR);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ void eszJ2B0a(LNd998w lNd998w, Q.AAnYcst aAnYcst) {
        lNd998w.getClass();
        W7Cnq5.osx7Pl0E().aXYSYCVY("AnalyticsConnector now available.");
        p306k.MY3jR mY3jR = (p306k.MY3jR) aAnYcst.get();
        N1vNRFSd n1vNRFSd = new N1vNRFSd(mY3jR);
        N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
        if (dUI84(mY3jR, n1vNRFSd2) == null) {
            W7Cnq5.osx7Pl0E().qLLw0g("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        W7Cnq5.osx7Pl0E().aXYSYCVY("Registered Firebase Analytics listener.");
        p610u.LNd998w lNd998w2 = new p610u.LNd998w();
        p610u.RFQ3AA8 rfq3aa8 = new p610u.RFQ3AA8(n1vNRFSd, 500, TimeUnit.MILLISECONDS);
        synchronized (lNd998w) {
            try {
                Iterator it2 = lNd998w.zDWsfFRp.iterator();
                while (it2.hasNext()) {
                    lNd998w2.eszJ2B0a((p640v.MY3jR) it2.next());
                }
                n1vNRFSd2.zDWsfFRp(lNd998w2);
                n1vNRFSd2.ivfTYNl(rfq3aa8);
                lNd998w.eLbhX59K = lNd998w2;
                lNd998w.aXYSYCVY = rfq3aa8;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public AAnYcst ivfTYNl() {
        return new AAnYcst() { // from class: s.MY3jR
            @Override // p640v.AAnYcst
            public final void eszJ2B0a(p640v.MY3jR mY3jR) {
                LNd998w.eLbhX59K(this.eszJ2B0a, mY3jR);
            }
        };
    }

    public final void osx7Pl0E() {
        this.eszJ2B0a.eszJ2B0a(new Q.MY3jR.InterfaceC0163MY3jR() { // from class: s.RFQ3AA8
            @Override // Q.MY3jR.InterfaceC0163MY3jR
            public final void eszJ2B0a(Q.AAnYcst aAnYcst) {
                LNd998w.eszJ2B0a(this.eszJ2B0a, aAnYcst);
            }
        });
    }

    public MY3jR zDWsfFRp() {
        return new MY3jR() { // from class: s.AAnYcst
            @Override // p610u.MY3jR
            public final void eszJ2B0a(String str, Bundle bundle) {
                this.eszJ2B0a.aXYSYCVY.eszJ2B0a(str, bundle);
            }
        };
    }

    public LNd998w(Q.MY3jR mY3jR, AAnYcst aAnYcst, MY3jR mY3jR2) {
        this.eszJ2B0a = mY3jR;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = new ArrayList();
        this.aXYSYCVY = mY3jR2;
        osx7Pl0E();
    }
}
