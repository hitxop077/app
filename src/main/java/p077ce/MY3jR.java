package p077ce;

import kotlin.jvm.internal.Intrinsics;
import p167fe.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final String aXYSYCVY = "oauthTokenUpdateGoogleSignIn";
    public static final String eLbhX59K = "oauthCheckReconsentGoogleSignIn";

    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[PHI: r5
  0x0032: PHI (r5v8 java.lang.String) = (r5v4 java.lang.String), (r5v11 java.lang.String) binds: [B:30:0x005e, B:14:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    public final String aXYSYCVY(String key) {
        String strOZ7qYn;
        String strOZ7qYn2;
        Intrinsics.checkNotNullParameter(key, "key");
        String str = eLbhX59K;
        String str2 = "";
        if (Intrinsics.areEqual(key, str)) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            p167fe.MY3jR mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
            strOZ7qYn = mY3jRAXYSYCVY != null ? mY3jRAXYSYCVY.oZ7qYn(str) : null;
            if (strOZ7qYn == null || strOZ7qYn.length() == 0) {
                str2 = "/token/v1/reconsent-required";
            } else {
                p167fe.MY3jR mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                if (mY3jRAXYSYCVY2 != null && (strOZ7qYn2 = mY3jRAXYSYCVY2.oZ7qYn(str)) != null) {
                    str2 = strOZ7qYn2;
                }
            }
        } else {
            String str3 = aXYSYCVY;
            if (Intrinsics.areEqual(key, str3)) {
                RFQ3AA8 rfq3aa9 = RFQ3AA8.eszJ2B0a;
                p167fe.MY3jR mY3jRAXYSYCVY3 = rfq3aa9.aXYSYCVY();
                strOZ7qYn = mY3jRAXYSYCVY3 != null ? mY3jRAXYSYCVY3.oZ7qYn(str3) : null;
                if (strOZ7qYn == null || strOZ7qYn.length() == 0) {
                    str2 = "/token/v1/exchange";
                } else {
                    p167fe.MY3jR mY3jRAXYSYCVY4 = rfq3aa9.aXYSYCVY();
                    if (mY3jRAXYSYCVY4 != null && (strOZ7qYn2 = mY3jRAXYSYCVY4.oZ7qYn(str3)) != null) {
                        str2 = strOZ7qYn2;
                    }
                }
            }
        }
        return defpackage.MY3jR.eszJ2B0a.eszJ2B0a() + str2;
    }

    public final String eLbhX59K() {
        return aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return eLbhX59K;
    }
}
