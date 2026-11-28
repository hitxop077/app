package net.one97.paytm.vipcashback.helper;

import android.content.Context;
import net.one97.paytm.vipcashback.kmp.KMPJourneyWidgetDelegateImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class N1vNRFSd {
    public static N1vNRFSd eLbhX59K;
    public String aXYSYCVY;
    public HicDZW eszJ2B0a;

    public N1vNRFSd(String str) {
        this.aXYSYCVY = str;
    }

    public static Boolean dUI84() {
        return Boolean.valueOf(eLbhX59K == null);
    }

    public static HicDZW eLbhX59K() {
        if (zDWsfFRp() != null) {
            return zDWsfFRp().eszJ2B0a;
        }
        return null;
    }

    public static Rp.MY3jR eszJ2B0a(String str, String str2, Context context) {
        return "com.paytm.cashback".equals(context.getPackageName()) ? new Rp.MY3jR(str, str2, true) : new Rp.MY3jR(str, str2);
    }

    public static void ivfTYNl(HicDZW hicDZW, String str) {
        osx7Pl0E(hicDZW, str, null);
    }

    public static void osx7Pl0E(HicDZW hicDZW, String str, Tp.MY3jR mY3jR) {
        if (eLbhX59K == null) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(str);
            eLbhX59K = n1vNRFSd;
            n1vNRFSd.eszJ2B0a = hicDZW;
            String buildType = hicDZW.getBuildType() != null ? hicDZW.getBuildType() : "";
            Context applicationContext = hicDZW.getApplicationContext();
            Up.MY3jR.C0204MY3jR c0204MY3jRELbhX59K = new Up.MY3jR.C0204MY3jR().oZ7qYn(new Qp.AAnYcst()).ivfTYNl(new Qp.MY3jR()).rjljd6i(new Qp.RFQ3AA8()).qLLw0g(new Qp.N1vNRFSd(applicationContext)).zPJpxWz(new Qp.LNd998w(applicationContext)).osx7Pl0E(new KMPJourneyWidgetDelegateImpl(applicationContext)).zDWsfFRp(new Qp.XbU7b(applicationContext)).dUI84(new Tp.RFQ3AA8()).eLbhX59K(eszJ2B0a(buildType, str, applicationContext));
            if (mY3jR != null) {
                c0204MY3jRELbhX59K.aXYSYCVY(mY3jR);
            }
            Up.MY3jR.qLLw0g.aXYSYCVY(c0204MY3jRELbhX59K);
        }
    }

    public static N1vNRFSd zDWsfFRp() {
        if (Boolean.TRUE.equals(dUI84())) {
            net.one97.paytm.vipcashback.utils.XR9Xco.eszJ2B0a.eszJ2B0a();
        }
        return eLbhX59K;
    }

    public String aXYSYCVY() {
        return this.aXYSYCVY;
    }
}
