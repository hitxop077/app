package Y;

import R.GU39Hcg;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p276j0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public static final p094d0.MY3jR rjljd6i = p094d0.MY3jR.ivfTYNl();
    public final p004a0.MY3jR aXYSYCVY;
    public final GU39Hcg dUI84;
    public final com.google.firebase.perf.util.XbU7b eLbhX59K;
    public final Map eszJ2B0a = new ConcurrentHashMap();
    public final p183g.W7Cnq5 ivfTYNl;
    public final Q.AAnYcst oZ7qYn;
    public final Q.AAnYcst osx7Pl0E;
    public Boolean zDWsfFRp;

    public N1vNRFSd(p183g.W7Cnq5 w7Cnq5, Q.AAnYcst aAnYcst, GU39Hcg gU39Hcg, Q.AAnYcst aAnYcst2, RemoteConfigManager remoteConfigManager, p004a0.MY3jR mY3jR, SessionManager sessionManager) {
        this.zDWsfFRp = null;
        this.ivfTYNl = w7Cnq5;
        this.osx7Pl0E = aAnYcst;
        this.dUI84 = gU39Hcg;
        this.oZ7qYn = aAnYcst2;
        if (w7Cnq5 == null) {
            this.zDWsfFRp = Boolean.FALSE;
            this.aXYSYCVY = mY3jR;
            this.eLbhX59K = new com.google.firebase.perf.util.XbU7b(new Bundle());
            return;
        }
        Lx1jI.qLLw0g().jAM6dcNA(w7Cnq5, gU39Hcg, aAnYcst2);
        Context contextQ1ORKN = w7Cnq5.q1ORKN();
        com.google.firebase.perf.util.XbU7b xbU7bEszJ2B0a = eszJ2B0a(contextQ1ORKN);
        this.eLbhX59K = xbU7bEszJ2B0a;
        remoteConfigManager.setFirebaseRemoteConfigProvider(aAnYcst);
        this.aXYSYCVY = mY3jR;
        mY3jR.fIz14cTt(xbU7bEszJ2B0a);
        mY3jR.aNB31q(contextQ1ORKN);
        sessionManager.setApplicationContext(contextQ1ORKN);
        this.zDWsfFRp = mY3jR.zPJpxWz();
        p094d0.MY3jR mY3jR2 = rjljd6i;
        if (mY3jR2.oZ7qYn() && zDWsfFRp()) {
            mY3jR2.osx7Pl0E(String.format("Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: %s", p094d0.AAnYcst.aXYSYCVY(w7Cnq5.rJCQt16().ivfTYNl(), contextQ1ORKN.getPackageName())));
        }
    }

    public static N1vNRFSd eLbhX59K() {
        return (N1vNRFSd) p183g.W7Cnq5.uYRSwDm().zPJpxWz(N1vNRFSd.class);
    }

    public static com.google.firebase.perf.util.XbU7b eszJ2B0a(Context context) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e10) {
            e10.getMessage();
            bundle = null;
        }
        return bundle != null ? new com.google.firebase.perf.util.XbU7b(bundle) : new com.google.firebase.perf.util.XbU7b();
    }

    public static Trace osx7Pl0E(String str) {
        Trace traceELbhX59K = Trace.eLbhX59K(str);
        traceELbhX59K.start();
        return traceELbhX59K;
    }

    public Map aXYSYCVY() {
        return new HashMap(this.eszJ2B0a);
    }

    public Trace ivfTYNl(String str) {
        return Trace.eLbhX59K(str);
    }

    public boolean zDWsfFRp() {
        Boolean bool = this.zDWsfFRp;
        return bool != null ? bool.booleanValue() : p183g.W7Cnq5.uYRSwDm().sMxPLer();
    }
}
