package net.one97.paytm.upi;

import android.content.Context;
import java.util.ArrayList;
import java.util.Map;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.nativesdk.BuildConfig;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class QChIE25g {
    public static QChIE25g osx7Pl0E;
    public GMtmhHQ ivfTYNl;
    public Qn.AAnYcst zDWsfFRp;
    public boolean eszJ2B0a = false;
    public String aXYSYCVY = "release";
    public String eLbhX59K = "paytm";

    public static void dUI84(Context context) {
        try {
            String strANB31q = p497q7.Lx1jI.aNB31q(context);
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            String str = osx7Pl0E.eLbhX59K;
            if (strANB31q == null) {
                strANB31q = "";
            }
            mY3jR.dUI84(new net.one97.paytm.pluginupi.common.model.JmXmcSi(str, strANB31q, "androidapp", "net.one97.paytm", BuildConfig.CLIENT_ID, "Basic bWFya2V0LWFwcDo5YTA3MTc2Mi1hNDk5LTRiZDktOTE0YS00MzYxZTdjM2Y0YmM=", ""), Wn.U080F.eszJ2B0a);
            mY3jR.qLLw0g(Wn.LNd998w.eszJ2B0a, Wn.SFMiYa.eszJ2B0a, Wn.MY3jR.eszJ2B0a);
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(context, e10, "UpiSdkManager.intiPluginSdk", "init_paytm_upi_plugin_sdk_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
        }
    }

    public static GMtmhHQ eLbhX59K() {
        QChIE25g qChIE25g = osx7Pl0E;
        if (qChIE25g == null) {
            return null;
        }
        return qChIE25g.ivfTYNl;
    }

    public static boolean oZ7qYn() {
        QChIE25g qChIE25g = osx7Pl0E;
        return (qChIE25g == null || qChIE25g.ivfTYNl == null) ? false : true;
    }

    public static void osx7Pl0E(Context context, GMtmhHQ gMtmhHQ) {
        if (osx7Pl0E == null) {
            osx7Pl0E = new QChIE25g();
            UpiGTMLoader.cD2sVQK();
            UpiGTMLoader.pv6OM().aunfN(new MY3jR());
        }
        if (gMtmhHQ != null) {
            osx7Pl0E.uYRSwDm(gMtmhHQ);
        }
        dUI84(context);
    }

    public static QChIE25g zDWsfFRp() {
        QChIE25g qChIE25g = osx7Pl0E;
        if (qChIE25g != null) {
            return qChIE25g;
        }
        throw new IllegalStateException("Paytm Upi SDK may not have been initialized.");
    }

    public static boolean zPJpxWz() {
        return (osx7Pl0E == null || net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E() == null) ? false : true;
    }

    public AnalyticsEventBuilder aXYSYCVY(String str) {
        return new AnalyticsEventBuilder(str);
    }

    public Qn.AAnYcst eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public GMtmhHQ ivfTYNl() {
        return this.ivfTYNl;
    }

    public void q1ORKN(Qn.AAnYcst aAnYcst) {
        this.zDWsfFRp = aAnYcst;
    }

    public void qLLw0g(String str) {
        this.aXYSYCVY = str;
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.zPJpxWz(str);
    }

    public boolean rjljd6i() {
        return true;
    }

    public void uTIfLNK0(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public void uYRSwDm(GMtmhHQ gMtmhHQ) {
        this.ivfTYNl = gMtmhHQ;
    }

    public void yxejkub() {
        O0DWnU.eszJ2B0a("123 h5 bridge", "subscribeEventFluxUpi called:");
        net.one97.paytm.pluginupi.eventflux.W7Cnq5.njNibPNp.oZ7qYn();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements yj.Qq2TyU2J.MY3jR {
        @Override // yj.Qq2TyU2J.MY3jR
        public void akPTh9t(Context context, Map map) {
        }

        @Override // yj.Qq2TyU2J.MY3jR
        public void sendOpenScreenWithDeviceInfo(String str, String str2, Context context) {
        }

        @Override // yj.Qq2TyU2J.MY3jR
        public void sendNewCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        }

        @Override // yj.Qq2TyU2J.MY3jR
        public void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        }

        @Override // yj.Qq2TyU2J.MY3jR
        public void sendNewCustomGTMEventsWithMultipleLabel(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5) {
        }

        @Override // yj.Qq2TyU2J.MY3jR
        public void sendOpenScreenGTMEventWithMultipleLabels(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5) {
        }
    }
}
