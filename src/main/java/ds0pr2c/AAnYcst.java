package ds0pr2c;

import android.app.Activity;
import dwu4u.Bv3FS;
import dwu4u.GU39Hcg;
import dwu4u.RkdvoZ;
import kotlin.jvm.internal.Intrinsics;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static boolean eLbhX59K;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final String aXYSYCVY = AAnYcst.class.getCanonicalName();

    public static final void aXYSYCVY() {
        try {
            if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
                return;
            }
            try {
                O5Z56VT6.rtsRj().execute(new Runnable() { // from class: ds0pr2c.MY3jR
                    @Override // java.lang.Runnable
                    public final void run() {
                        AAnYcst.eLbhX59K();
                    }
                });
            } catch (Exception e10) {
                RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                RkdvoZ.wZvYQ(aXYSYCVY, e10);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }

    public static final void eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return;
        }
        try {
            if (dwu4u.MY3jR.osx7Pl0E.oZ7qYn(O5Z56VT6.q1ORKN())) {
                return;
            }
            eszJ2B0a.ivfTYNl();
            eLbhX59K = true;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }

    public static final void zDWsfFRp(Activity activity) {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (eLbhX59K && !LNd998w.zDWsfFRp.eLbhX59K().isEmpty()) {
                    XbU7b.xINpNt2d.ivfTYNl(activity);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }

    public final void ivfTYNl() {
        String strRjljd6i;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            GU39Hcg gU39HcgRJCQt16 = Bv3FS.rJCQt16(O5Z56VT6.uTIfLNK0(), false);
            if (gU39HcgRJCQt16 == null || (strRjljd6i = gU39HcgRJCQt16.rjljd6i()) == null) {
                return;
            }
            LNd998w.zDWsfFRp.zDWsfFRp(strRjljd6i);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
