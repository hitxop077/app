package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 {
    public final N1vNRFSd aXYSYCVY;
    public N1vNRFSd eLbhX59K;
    public final String eszJ2B0a;

    public /* synthetic */ W7Cnq5(String str, XbU7b xbU7b) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(null);
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = n1vNRFSd;
        str.getClass();
        this.eszJ2B0a = str;
    }

    public final W7Cnq5 aXYSYCVY(String str, Object obj) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(null);
        this.eLbhX59K.eLbhX59K = n1vNRFSd;
        this.eLbhX59K = n1vNRFSd;
        n1vNRFSd.aXYSYCVY = obj;
        n1vNRFSd.eszJ2B0a = str;
        return this;
    }

    public final W7Cnq5 eszJ2B0a(String str, int i10) {
        String strValueOf = String.valueOf(i10);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(null);
        this.eLbhX59K.eLbhX59K = rfq3aa8;
        this.eLbhX59K = rfq3aa8;
        rfq3aa8.aXYSYCVY = strValueOf;
        rfq3aa8.eszJ2B0a = "errorCode";
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.eszJ2B0a);
        sb2.append('{');
        N1vNRFSd n1vNRFSd = this.aXYSYCVY.eLbhX59K;
        String str = "";
        while (n1vNRFSd != null) {
            Object obj = n1vNRFSd.aXYSYCVY;
            boolean z10 = n1vNRFSd instanceof RFQ3AA8;
            sb2.append(str);
            String str2 = n1vNRFSd.eszJ2B0a;
            if (str2 != null) {
                sb2.append(str2);
                sb2.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            n1vNRFSd = n1vNRFSd.eLbhX59K;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
