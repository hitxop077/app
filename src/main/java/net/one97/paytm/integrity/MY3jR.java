package net.one97.paytm.integrity;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.utils.PI2oT3rO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements S5.MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    @Override // S5.MY3jR
    public void aXYSYCVY(String flowname, String customMessage, String customMessage1, String errorMessage, int i10, long j10) {
        Intrinsics.checkNotNullParameter(flowname, "flowname");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5(flowname);
        n1vNRFSd.rxiMtKDl(customMessage);
        n1vNRFSd.elpzZmY(customMessage1);
        n1vNRFSd.jAMNa31d(errorMessage);
        n1vNRFSd.aB0u11((int) j10);
        n1vNRFSd.sgCXktTD(i10);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        n1vNRFSd.aB0u11 = bv3FS.uYRSwDm(companion.aXYSYCVY());
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.HealthLog.stringValue, companion.aXYSYCVY());
    }

    @Override // S5.MY3jR
    public void eszJ2B0a(String event, Map map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(map, "map");
        net.one97.paytm.gtm.XbU7b.eszJ2B0a(event, map, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }
}
