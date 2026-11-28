package defpackage;

import p167fe.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final String aXYSYCVY() {
        p167fe.MY3jR mY3jRAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String strOZ7qYn = mY3jRAXYSYCVY != null ? mY3jRAXYSYCVY.oZ7qYn("google_server_client_id") : null;
        if (strOZ7qYn == null || strOZ7qYn.length() == 0) {
            return mY3jRAXYSYCVY != null ? mY3jRAXYSYCVY.isStaging() : false ? "72943469767-19eet5afsph904chof8qck49jkp3pua4.apps.googleusercontent.com" : "698748364405-fq1auivrel6eb82eu7pardagq0h3tq2r.apps.googleusercontent.com";
        }
        return strOZ7qYn;
    }

    public final String eszJ2B0a() {
        p167fe.MY3jR mY3jRAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String strOZ7qYn = mY3jRAXYSYCVY != null ? mY3jRAXYSYCVY.oZ7qYn("emailParseBaseUrl") : null;
        if (strOZ7qYn == null || strOZ7qYn.length() == 0) {
            return mY3jRAXYSYCVY != null ? mY3jRAXYSYCVY.isStaging() : false ? "https://stg-epsignals.paytm.com" : "https://epsignals.paytm.com";
        }
        return strOZ7qYn;
    }
}
