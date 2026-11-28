package p549s;

import B.AAnYcst;
import Q.MY3jR;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.List;
import java.util.concurrent.ExecutorService;
import p183g.W7Cnq5;
import p579t.Bv3FS;
import p579t.LNd998w;
import p669w.HicDZW;
import p669w.I1KGSb0S;
import p669w.RkdvoZ;
import p669w.VVpVRy;
import p669w.ZKBAd;
import p698x.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg {
    public final RkdvoZ eszJ2B0a;

    public GU39Hcg(RkdvoZ rkdvoZ) {
        this.eszJ2B0a = rkdvoZ;
    }

    public static GU39Hcg aXYSYCVY() {
        GU39Hcg gU39Hcg = (GU39Hcg) W7Cnq5.uYRSwDm().zPJpxWz(GU39Hcg.class);
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public static GU39Hcg eLbhX59K(W7Cnq5 w7Cnq5, R.GU39Hcg gU39Hcg, MY3jR mY3jR, MY3jR mY3jR2, MY3jR mY3jR3, ExecutorService executorService, ExecutorService executorService2) {
        Context contextQ1ORKN = w7Cnq5.q1ORKN();
        String packageName = contextQ1ORKN.getPackageName();
        p579t.W7Cnq5.osx7Pl0E().dUI84("Initializing Firebase Crashlytics " + RkdvoZ.uYRSwDm() + " for " + packageName);
        XbU7b xbU7b = new XbU7b(executorService, executorService2);
        C.W7Cnq5 w7Cnq6 = new C.W7Cnq5(contextQ1ORKN);
        ZKBAd zKBAd = new ZKBAd(w7Cnq5);
        I1KGSb0S i1KGSb0S = new I1KGSb0S(contextQ1ORKN, packageName, gU39Hcg, zKBAd);
        LNd998w lNd998w = new LNd998w(mY3jR);
        LNd998w lNd998w2 = new LNd998w(mY3jR2);
        VVpVRy vVpVRy = new VVpVRy(zKBAd, w7Cnq6);
        com.google.firebase.sessions.api.MY3jR.ivfTYNl(vVpVRy);
        RkdvoZ rkdvoZ = new RkdvoZ(w7Cnq5, i1KGSb0S, lNd998w, zKBAd, lNd998w2.ivfTYNl(), lNd998w2.zDWsfFRp(), w7Cnq6, vVpVRy, new Bv3FS(mY3jR3), xbU7b);
        String strELbhX59K = w7Cnq5.rJCQt16().eLbhX59K();
        String strUTIfLNK0 = HicDZW.uTIfLNK0(contextQ1ORKN);
        List<p669w.XbU7b> listZPJpxWz = HicDZW.zPJpxWz(contextQ1ORKN);
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Mapping file ID is: " + strUTIfLNK0);
        for (p669w.XbU7b xbU7b2 : listZPJpxWz) {
            p579t.W7Cnq5.osx7Pl0E().aXYSYCVY(String.format("Build id for %s on %s: %s", xbU7b2.eLbhX59K(), xbU7b2.eszJ2B0a(), xbU7b2.aXYSYCVY()));
        }
        try {
            p669w.MY3jR mY3jREszJ2B0a = p669w.MY3jR.eszJ2B0a(contextQ1ORKN, i1KGSb0S, strELbhX59K, strUTIfLNK0, listZPJpxWz, new p579t.XbU7b(contextQ1ORKN));
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("Installer package name is: " + mY3jREszJ2B0a.zDWsfFRp);
            E.W7Cnq5 w7Cnq5Q1ORKN = E.W7Cnq5.q1ORKN(contextQ1ORKN, strELbhX59K, i1KGSb0S, new AAnYcst(), mY3jREszJ2B0a.osx7Pl0E, mY3jREszJ2B0a.dUI84, w7Cnq6, zKBAd);
            w7Cnq5Q1ORKN.mTWLV(xbU7b).ivfTYNl(new OnFailureListener() { // from class: s.W7Cnq5
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Error fetching settings.", exc);
                }
            });
            if (rkdvoZ.oyaOvpOs(mY3jREszJ2B0a, w7Cnq5Q1ORKN)) {
                rkdvoZ.q1ORKN(w7Cnq5Q1ORKN);
            }
            return new GU39Hcg(rkdvoZ);
        } catch (PackageManager.NameNotFoundException e10) {
            p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Error retrieving app package info.", e10);
            return null;
        }
    }

    public void dUI84(String str) {
        this.eszJ2B0a.bsO5Vo(str);
    }

    public void ivfTYNl(Throwable th2) {
        if (th2 == null) {
            p579t.W7Cnq5.osx7Pl0E().qLLw0g("A null value was passed to recordException. Ignoring.");
        } else {
            this.eszJ2B0a.rJCQt16(th2);
        }
    }

    public void osx7Pl0E(String str, String str2) {
        this.eszJ2B0a.n84TFkA9(str, str2);
    }

    public void zDWsfFRp(String str) {
        this.eszJ2B0a.mTWLV(str);
    }
}
