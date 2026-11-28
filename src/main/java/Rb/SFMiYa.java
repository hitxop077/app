package Rb;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.PNhZ1c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    public static final void oZ7qYn(String str, String str2, String str3, String str4, long j10) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("appmanager_keys_fetch_time");
        n1vNRFSd.iQPti(str);
        n1vNRFSd.pIeOLUO0(str2);
        n1vNRFSd.cNOKsX(str3);
        n1vNRFSd.u4hrVG5i(str4);
        n1vNRFSd.tF6en9aP(j10);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public static final void osx7Pl0E(String str, String str2, String str3, String str4, long j10) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("appmanager_time");
        n1vNRFSd.iQPti(str);
        n1vNRFSd.pIeOLUO0(str2);
        n1vNRFSd.cNOKsX(str3);
        n1vNRFSd.u4hrVG5i(str4);
        n1vNRFSd.tF6en9aP(j10);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public static final void q1ORKN(String str, String str2) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("appmanager_threshold");
        n1vNRFSd.pIeOLUO0(str);
        n1vNRFSd.pfHToxF(str2);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public static final void zPJpxWz(Long l10, long j10, Long l11, int i10) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.xAepMXB("appManagerLog");
        n1vNRFSd.tV9jQB5("appmanager_page_index_reset");
        n1vNRFSd.pIeOLUO0(String.valueOf(l10));
        n1vNRFSd.cNOKsX(String.valueOf(j10));
        n1vNRFSd.u4hrVG5i(String.valueOf(l11));
        n1vNRFSd.aB0u11(i10);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public final void dUI84(final String source, final String keyName, final String keyType, final long j10, final String flow) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(flow, "flow");
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: Rb.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                SFMiYa.oZ7qYn(source, keyName, keyType, flow, j10);
            }
        });
    }

    public final void ivfTYNl(final String source, final String keyName, final String keyType, final long j10, final String flow) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(flow, "flow");
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: Rb.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                SFMiYa.osx7Pl0E(source, keyName, keyType, flow, j10);
            }
        });
    }

    public final void qLLw0g(long j10, long j11, long j12, final String flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        final String str = j10 + "|" + j11 + "|" + j12;
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: Rb.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                SFMiYa.q1ORKN(flow, str);
            }
        });
    }

    public final void rjljd6i(final Long l10, final long j10, final Long l11, final int i10) {
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: Rb.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                SFMiYa.zPJpxWz(l10, j10, l11, i10);
            }
        });
    }
}
