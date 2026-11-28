package net.one97.paytm.utils;

import com.paytm.integrity.IntegrityHawkeye;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FjjWA4N implements IntegrityHawkeye {
    public static final FjjWA4N eszJ2B0a = new FjjWA4N();

    public static final void eLbhX59K(String str, String str2, String str3, String str4, String str5, int i10, int i11, String str6) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5(str);
        n1vNRFSd.hykDcAq(str2);
        n1vNRFSd.pIeOLUO0(str3);
        n1vNRFSd.cNOKsX(str4);
        n1vNRFSd.pfHToxF(str5);
        n1vNRFSd.aB0u11(i10);
        n1vNRFSd.sgCXktTD(i11);
        n1vNRFSd.vBYu1(str6);
        String str7 = PI2oT3rO.RFQ3AA8.LocalError.stringValue;
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        PI2oT3rO.qLLw0g(n1vNRFSd, str7, companion.aXYSYCVY());
        HashMap map = new HashMap();
        map.put("event_category", str);
        map.put("event_action", str2);
        map.put("event_label", str3);
        map.put("event_label2", str4);
        map.put("event_label3", str5);
        map.put("vertical_name", str6);
        net.one97.paytm.gtm.LNd998w.jwHWK("Integrity", map, companion.aXYSYCVY());
    }

    public static final void zDWsfFRp(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, int i11, long j10, long j11, long j12, String str9) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5(str);
        n1vNRFSd.hykDcAq(str2);
        n1vNRFSd.pIeOLUO0(str3);
        n1vNRFSd.cNOKsX(str4);
        n1vNRFSd.u4hrVG5i(str5);
        n1vNRFSd.pfHToxF(str6);
        n1vNRFSd.leZeY(str7);
        n1vNRFSd.vBYu1(str8);
        n1vNRFSd.aB0u11(i10);
        n1vNRFSd.sgCXktTD(i11);
        n1vNRFSd.tF6en9aP(j10);
        n1vNRFSd.pv6OM = j11 / ((long) 60000);
        n1vNRFSd.nZaGFW = j12;
        n1vNRFSd.iQPti(str9);
        String str10 = PI2oT3rO.RFQ3AA8.LocalError.stringValue;
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        PI2oT3rO.qLLw0g(n1vNRFSd, str10, companion.aXYSYCVY());
        HashMap map = new HashMap();
        map.put("event_category", str);
        map.put("event_action", str2);
        map.put("event_label", str3);
        map.put("event_label2", str4);
        map.put("event_label3", str5);
        map.put("event_label4", str6);
        map.put(Ac.RFQ3AA8.GTM_KEY_TYPE, str7);
        map.put("vertical_name", str8);
        map.put("event_label5", str9);
        net.one97.paytm.gtm.LNd998w.jwHWK("Integrity", map, companion.aXYSYCVY());
    }

    @Override // com.paytm.integrity.IntegrityHawkeye
    public void sendHawkEyeErrorEvent(final String flowName, final String uri, final String errorMessage, final String customMessage, final String customMessage1, final int i10, final int i11, final String verticalName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.ZIAa4n
            @Override // java.lang.Runnable
            public final void run() {
                FjjWA4N.eLbhX59K(flowName, uri, customMessage, customMessage1, errorMessage, i10, i11, verticalName);
            }
        });
    }

    @Override // com.paytm.integrity.IntegrityHawkeye
    public void sendHawkVerdictLog(final String flowName, final String uri, final String customMessage, final String customMessage1, final String customMessage2, final String errorMessage, final String responseType, final String verticalName, final int i10, final int i11, final long j10, final long j11, final String categoryId, final long j12) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(customMessage2, "customMessage2");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.Wg91SLQ
            @Override // java.lang.Runnable
            public final void run() {
                FjjWA4N.zDWsfFRp(flowName, uri, customMessage, customMessage1, customMessage2, errorMessage, responseType, verticalName, i10, i11, j10, j11, j12, categoryId);
            }
        });
    }
}
