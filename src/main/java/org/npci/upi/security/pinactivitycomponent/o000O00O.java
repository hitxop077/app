package org.npci.upi.security.pinactivitycomponent;

import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class o000O00O {
    public static X509Certificate OooO00o;
    public static X509Certificate OooO0O0;

    static {
        try {
            OooO00o = o00Ooo.OooO0O0(new String(OooOO0O.OooO00o("c2lnbmVyLXVwaS5jcnQ=", 2)));
        } catch (IOException | CertificateException e10) {
            o000Oo0.OooO00o(e10);
        }
        try {
            OooO0O0 = o00Ooo.OooO0O0(new String(OooOO0O.OooO00o("c2lnbmVyLWVydXBlZS5jcnQ=", 2)));
        } catch (IOException | CertificateException e11) {
            o000Oo0.OooO00o(e11);
        }
    }

    public static String OooO00o(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
        if (!str.equals("ERUPEE")) {
            return OooO00o != null ? "20180331" : "";
        }
        X509Certificate x509Certificate = OooO0O0;
        return x509Certificate != null ? simpleDateFormat.format(x509Certificate.getNotAfter()) : "";
    }

    public static PublicKey OooO0O0(String str) {
        if (str.equals("ERUPEE")) {
            X509Certificate x509Certificate = OooO0O0;
            if (x509Certificate != null) {
                return x509Certificate.getPublicKey();
            }
            return null;
        }
        X509Certificate x509Certificate2 = OooO00o;
        if (x509Certificate2 != null) {
            return x509Certificate2.getPublicKey();
        }
        return null;
    }
}
