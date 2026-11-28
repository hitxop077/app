package iwt6f;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public static final void ivfTYNl() {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            eszJ2B0a.eLbhX59K();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public static final void osx7Pl0E() {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            eszJ2B0a.eLbhX59K();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public static final void zDWsfFRp(Context context) {
        GU39Hcg.AAnYcst aAnYcst;
        GU39Hcg gU39HcgELbhX59K;
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            if (VVpVRy.eszJ2B0a("com.android.billingclient.api.Purchase") == null || (gU39HcgELbhX59K = (aAnYcst = GU39Hcg.rtsRj).eLbhX59K(context)) == null || !aAnYcst.osx7Pl0E().get()) {
                return;
            }
            if (JQAVH.zDWsfFRp()) {
                gU39HcgELbhX59K.mTWLV("inapp", new Runnable() { // from class: iwt6f.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        XbU7b.ivfTYNl();
                    }
                });
            } else {
                gU39HcgELbhX59K.yxejkub("inapp", new Runnable() { // from class: iwt6f.N1vNRFSd
                    @Override // java.lang.Runnable
                    public final void run() {
                        XbU7b.osx7Pl0E();
                    }
                });
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public final void eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            JQAVH jqavh = JQAVH.eszJ2B0a;
            GU39Hcg.AAnYcst aAnYcst = GU39Hcg.rtsRj;
            JQAVH.ivfTYNl(aAnYcst.zDWsfFRp(), aAnYcst.ivfTYNl());
            aAnYcst.zDWsfFRp().clear();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
