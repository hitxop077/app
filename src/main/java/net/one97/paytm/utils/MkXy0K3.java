package net.one97.paytm.utils;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MkXy0K3 implements p222h7.AAnYcst {
    public static final MkXy0K3 eszJ2B0a = new MkXy0K3();

    public static final void ivfTYNl(String str, String str2, String str3, p253i7.RFQ3AA8 rfq3aa8, int i10, long j10, String str4) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5(p222h7.AAnYcst.EnumC1393AAnYcst.TASK_LOGGING.toString());
        n1vNRFSd.hykDcAq(str);
        n1vNRFSd.pIeOLUO0(str2);
        n1vNRFSd.cNOKsX(str3);
        if (rfq3aa8 != null) {
            n1vNRFSd.u4hrVG5i(rfq3aa8.uTIfLNK0());
            n1vNRFSd.pe41HzYS(rfq3aa8.uYRSwDm());
            n1vNRFSd.sgCXktTD(rfq3aa8.aXYSYCVY());
            Long lIvfTYNl = rfq3aa8.ivfTYNl();
            if (lIvfTYNl != null) {
                n1vNRFSd.pv6OM(lIvfTYNl.longValue());
            }
            Long lOsx7Pl0E = rfq3aa8.osx7Pl0E();
            if (lOsx7Pl0E != null) {
                n1vNRFSd.nZaGFW(lOsx7Pl0E.longValue());
            }
            Long lDUI84 = rfq3aa8.dUI84();
            if (lDUI84 != null) {
                n1vNRFSd.tF6en9aP(lDUI84.longValue());
            }
            n1vNRFSd.jwHWK = rfq3aa8.rJCQt16();
            n1vNRFSd.pfHToxF(rfq3aa8.mTWLV());
            Long lEszJ2B0a = rfq3aa8.eszJ2B0a();
            if (lEszJ2B0a != null) {
                n1vNRFSd.yeAakhkZ(lEszJ2B0a.longValue());
            }
            Long lQLLw0g = rfq3aa8.qLLw0g();
            if (lQLLw0g != null) {
                n1vNRFSd.nCkWf(lQLLw0g.longValue());
            }
            Long lOZ7qYn = rfq3aa8.oZ7qYn();
            if (lOZ7qYn != null) {
                n1vNRFSd.pjLCAo(lOZ7qYn.longValue());
            }
            Long lQ1ORKN = rfq3aa8.q1ORKN();
            if (lQ1ORKN != null) {
                n1vNRFSd.ixFdeR(lQ1ORKN.longValue());
            }
        }
        n1vNRFSd.aB0u11(i10);
        n1vNRFSd.nZaGFW = j10;
        n1vNRFSd.vBYu1(str4);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public static final void osx7Pl0E(String str, String str2, String str3, String str4, String str5, int i10) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5(p222h7.AAnYcst.EnumC1393AAnYcst.TASK_ENQUEUE.toString());
        n1vNRFSd.hykDcAq(str);
        n1vNRFSd.vBYu1(str2);
        n1vNRFSd.pIeOLUO0(str3);
        n1vNRFSd.cNOKsX(str4);
        n1vNRFSd.u4hrVG5i(str5);
        n1vNRFSd.aB0u11(i10);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // p222h7.AAnYcst
    public void aXYSYCVY(final String uri, final String jobName, final String vertical, final int i10, final long j10, final String customMessage1, String customMessage2, final p253i7.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(jobName, "jobName");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(customMessage2, "customMessage2");
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.CadWAic
            @Override // java.lang.Runnable
            public final void run() {
                MkXy0K3.ivfTYNl(uri, jobName, customMessage1, rfq3aa8, i10, j10, vertical);
            }
        });
    }

    @Override // p222h7.AAnYcst
    public void eszJ2B0a(final String uri, final String jobName, final String vertical, final String constraints, final int i10, final String customMessage2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(jobName, "jobName");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(customMessage2, "customMessage2");
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.F2eIDhA8
            @Override // java.lang.Runnable
            public final void run() {
                MkXy0K3.osx7Pl0E(uri, vertical, jobName, constraints, customMessage2, i10);
            }
        });
    }
}
