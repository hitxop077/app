package ufqbs2;

import dwu4u.Bv3FS;
import dwu4u.GU39Hcg;
import dwu4u.RkdvoZ;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static boolean aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static Set eLbhX59K = new HashSet();

    public static final boolean aXYSYCVY(String eventName) {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (aXYSYCVY) {
                return eLbhX59K.contains(eventName);
            }
            return false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
            return false;
        }
    }

    public static final void eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return;
        }
        try {
            eszJ2B0a.eLbhX59K();
            Set set = eLbhX59K;
            if (set != null && !set.isEmpty()) {
                aXYSYCVY = true;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
        }
    }

    public final void eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            GU39Hcg gU39HcgRJCQt16 = Bv3FS.rJCQt16(O5Z56VT6.uTIfLNK0(), false);
            if (gU39HcgRJCQt16 == null) {
                return;
            }
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            HashSet hashSetQ1ORKN = RkdvoZ.q1ORKN(gU39HcgRJCQt16.aXYSYCVY());
            if (hashSetQ1ORKN == null) {
                return;
            }
            eLbhX59K = hashSetQ1ORKN;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
