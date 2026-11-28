package net.one97.paytm.storefront;

import java.text.SimpleDateFormat;
import java.util.Date;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.utils.PI2oT3rO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RFQ3AA8 {
    public static void aXYSYCVY(PI2oT3rO.N1vNRFSd n1vNRFSd, PI2oT3rO.RFQ3AA8 rfq3aa8) {
        eszJ2B0a(n1vNRFSd, rfq3aa8.stringValue);
    }

    public static void eszJ2B0a(PI2oT3rO.N1vNRFSd n1vNRFSd, String str) {
        try {
            n1vNRFSd.supclA("10.86.13");
            n1vNRFSd.cn2fu(String.valueOf(722046));
            n1vNRFSd.xAepMXB(str);
            n1vNRFSd.e13FQ6(p189g5.AAnYcst.aXYSYCVY(CJRJarvisApplication.getAppContext()));
            n1vNRFSd.tLvuDX9(net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.hOK23P5());
            n1vNRFSd.fJF5ikJ(p497q7.LNd998w.z3luKc(CJRJarvisApplication.getAppContext()));
            n1vNRFSd.dSqtT(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(new Date()));
            n1vNRFSd.vBYu1("androidapp");
        } catch (Exception unused) {
        }
        PI2oT3rO.qLLw0g(n1vNRFSd, str, CJRJarvisApplication.getAppContext());
    }
}
