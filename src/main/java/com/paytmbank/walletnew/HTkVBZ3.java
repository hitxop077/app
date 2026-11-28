package com.paytmbank.walletnew;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class HTkVBZ3 {
    public static volatile HTkVBZ3 eszJ2B0a;

    public static HTkVBZ3 eszJ2B0a(Context context) {
        if (eszJ2B0a == null) {
            synchronized (HTkVBZ3.class.getName()) {
                try {
                    if (eszJ2B0a == null) {
                        eszJ2B0a = new HTkVBZ3();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }

    public static void zDWsfFRp(GMtmhHQ gMtmhHQ) {
        eszJ2B0a(null).aXYSYCVY(gMtmhHQ);
    }

    public void aXYSYCVY(GMtmhHQ gMtmhHQ) {
        if (gMtmhHQ instanceof JWMyM) {
            ((JWMyM) gMtmhHQ).aXYSYCVY();
        } else if (gMtmhHQ instanceof MwFCYRl) {
            ((MwFCYRl) gMtmhHQ).ivfTYNl();
        }
    }

    public void eLbhX59K(GMtmhHQ gMtmhHQ, ROakya rOakya) {
        if (gMtmhHQ instanceof JWMyM) {
            ((JWMyM) gMtmhHQ).eLbhX59K(rOakya);
        } else if (gMtmhHQ instanceof MwFCYRl) {
            ((MwFCYRl) gMtmhHQ).eLbhX59K(rOakya);
        }
    }
}
