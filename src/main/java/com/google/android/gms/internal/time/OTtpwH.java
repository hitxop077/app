package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class OTtpwH {
    public static final OTtpwH eszJ2B0a = new B7jyquGm();
    public static final OTtpwH aXYSYCVY = new B7jyquGm();

    public static OTtpwH aXYSYCVY(OTtpwH oTtpwH, OTtpwH oTtpwH2) {
        OTtpwH oTtpwH3;
        OTtpwH oTtpwH4;
        if (oTtpwH == null) {
            return oTtpwH2;
        }
        if (oTtpwH2 == null || oTtpwH == (oTtpwH3 = eszJ2B0a) || oTtpwH2 == (oTtpwH4 = aXYSYCVY)) {
            return oTtpwH;
        }
        return (oTtpwH2 == oTtpwH3 || oTtpwH == oTtpwH4) ? oTtpwH2 : new IGWlX(oTtpwH, oTtpwH2);
    }

    public abstract void eszJ2B0a();
}
