package net.one97.paytm.phoenix.core;

import Fi.JQAVH;
import Fi.W7Cnq5;
import net.one97.paytm.phoenix.manager.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public static W7Cnq5 aXYSYCVY;
    public static JQAVH eLbhX59K;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final int zDWsfFRp = 8;

    public JQAVH aXYSYCVY() {
        JQAVH gU39Hcg;
        JQAVH jqavh = eLbhX59K;
        if (jqavh != null) {
            return jqavh;
        }
        synchronized (this) {
            gU39Hcg = eLbhX59K;
            if (gU39Hcg == null) {
                gU39Hcg = new GU39Hcg();
                eLbhX59K = gU39Hcg;
            }
        }
        return gU39Hcg;
    }

    public W7Cnq5 eszJ2B0a() {
        W7Cnq5 w7Cnq5;
        W7Cnq5 w7Cnq6 = aXYSYCVY;
        if (w7Cnq6 != null) {
            return w7Cnq6;
        }
        synchronized (this) {
            w7Cnq5 = aXYSYCVY;
            if (w7Cnq5 == null) {
                w7Cnq5 = new net.one97.paytm.phoenix.manager.W7Cnq5();
                aXYSYCVY = w7Cnq5;
            }
        }
        return w7Cnq5;
    }
}
