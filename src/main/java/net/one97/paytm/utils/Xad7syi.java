package net.one97.paytm.utils;

import Z1.RXa.UMYqOM;
import android.content.Context;
import android.provider.Settings;
import java.text.SimpleDateFormat;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Xad7syi {
    public static final Xad7syi eszJ2B0a = new Xad7syi();
    public static final MY3jR aXYSYCVY = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR implements P7.GU39Hcg {
        public static final void zDWsfFRp(P7.W7Cnq5 w7Cnq5) {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            n1vNRFSd.vBYu1("JARVIS");
            n1vNRFSd.tV9jQB5(w7Cnq5.eLbhX59K());
            n1vNRFSd.pfHToxF(w7Cnq5.aXYSYCVY());
            n1vNRFSd.hykDcAq(w7Cnq5.ivfTYNl());
            n1vNRFSd.aB0u11(w7Cnq5.eszJ2B0a());
            n1vNRFSd.g6RGH0(w7Cnq5.zDWsfFRp());
            PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
        }

        @Override // P7.GU39Hcg
        public void aXYSYCVY(Context context, String uri, boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Xad7syi.eszJ2B0a.qLLw0g(context, uri, z10);
        }

        @Override // P7.GU39Hcg
        public void eszJ2B0a(final P7.W7Cnq5 event) {
            Intrinsics.checkNotNullParameter(event, "event");
            PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.S104V
                @Override // java.lang.Runnable
                public final void run() {
                    Xad7syi.MY3jR.zDWsfFRp(event);
                }
            });
        }
    }

    public static final void mTWLV(Context context) {
        p497q7.ZQB7k zQB7k = p497q7.ZQB7k.eszJ2B0a;
        if (zQB7k.q1ORKN(context) && zQB7k.uTIfLNK0(context, GTMLoader.pGHyP().r5PETn("trueTimeCacheExpiry", 3600L))) {
            zQB7k.eLbhX59K(context);
        }
        List listDQccS3 = GTMLoader.pGHyP().dQccS3();
        Intrinsics.checkNotNullExpressionValue(listDQccS3, "getTrueTimeNtpHosts(...)");
        zQB7k.mTWLV(context, listDQccS3, true, GTMLoader.pGHyP().rOicYIrx(), aXYSYCVY);
    }

    public static final void yxejkub(final Context context) {
        p497q7.ZQB7k.eszJ2B0a.oZ7qYn().execute(new Runnable() { // from class: net.one97.paytm.utils.OTtpwH
            @Override // java.lang.Runnable
            public final void run() {
                Xad7syi.mTWLV(context);
            }
        });
    }

    public static final void zPJpxWz(Context context) {
        Xad7syi xad7syi = eszJ2B0a;
        int iDUI84 = xad7syi.dUI84(context);
        if (iDUI84 > xad7syi.ivfTYNl(context)) {
            p497q7.ZQB7k.eszJ2B0a.eLbhX59K(context);
            xad7syi.uTIfLNK0(context, iDUI84);
        }
        p497q7.ZQB7k zQB7k = p497q7.ZQB7k.eszJ2B0a;
        if (zQB7k.q1ORKN(context) && zQB7k.uTIfLNK0(context, GTMLoader.pGHyP().r5PETn("trueTimeCacheExpiry", 3600L))) {
            zQB7k.eLbhX59K(context);
        }
        List listDQccS3 = GTMLoader.pGHyP().dQccS3();
        Intrinsics.checkNotNullExpressionValue(listDQccS3, "getTrueTimeNtpHosts(...)");
        zQB7k.zPJpxWz(context, listDQccS3, true, GTMLoader.pGHyP().rOicYIrx(), aXYSYCVY);
    }

    public final int dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return Settings.Global.getInt(context.getContentResolver(), "boot_count");
        } catch (Settings.SettingNotFoundException unused) {
            return ivfTYNl(context) + 1;
        }
    }

    public final int ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CPitRVD.eszJ2B0a.eszJ2B0a(context).rJCQt16("boot_count", 0, false);
    }

    public final int oZ7qYn(Context context) {
        try {
            Settings.Global.getInt(context.getContentResolver(), "boot_count");
            return 1;
        } catch (Settings.SettingNotFoundException unused) {
            return 0;
        }
    }

    public final String osx7Pl0E(Context context) {
        if (context != null) {
            try {
                return Settings.System.getString(context.getContentResolver(), "auto_time");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final void qLLw0g(final Context context, final String uri, final boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (p497q7.ZQB7k.eszJ2B0a.uYRSwDm()) {
            PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.QeEV5ji
                @Override // java.lang.Runnable
                public final void run() {
                    Xad7syi.q1ORKN(context, uri, z10);
                }
            });
        }
    }

    public final void rjljd6i(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        p497q7.ZQB7k.eszJ2B0a.oZ7qYn().execute(new Runnable() { // from class: net.one97.paytm.utils.Sk4GIh
            @Override // java.lang.Runnable
            public final void run() {
                Xad7syi.zPJpxWz(context);
            }
        });
    }

    public final void uTIfLNK0(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        CPitRVD.eszJ2B0a.eszJ2B0a(context).eTQUrp("boot_count", i10, false);
    }

    public final void uYRSwDm(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        p497q7.ZQB7k.eszJ2B0a.oZ7qYn().execute(new Runnable() { // from class: net.one97.paytm.utils.UhFXwfhx
            @Override // java.lang.Runnable
            public final void run() {
                Xad7syi.yxejkub(context);
            }
        });
    }

    public static final void q1ORKN(Context context, String str, boolean z10) {
        long jIvfTYNl = p497q7.ZQB7k.eszJ2B0a.ivfTYNl();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = jIvfTYNl - jCurrentTimeMillis;
        long jAbs = Math.abs(j10);
        if (jAbs > 2147483647L) {
            return;
        }
        Xad7syi xad7syi = eszJ2B0a;
        String strOsx7Pl0E = xad7syi.osx7Pl0E(context);
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(UMYqOM.yIygvplCLjVk);
        n1vNRFSd.tV9jQB5("true_time_difference");
        n1vNRFSd.hykDcAq(str);
        n1vNRFSd.jwHWK = z10;
        n1vNRFSd.pIeOLUO0("metricRequestTime=truetime, metricResponseTime=deviceTime, customValue=delta, customValue1=|delta|, customMessage1=dateAutoSync,totalRoundTripTime=hasBootCountSetting");
        double d10 = jIvfTYNl;
        n1vNRFSd.yeAakhkZ(d10);
        double d11 = jCurrentTimeMillis;
        n1vNRFSd.nCkWf(d11);
        n1vNRFSd.aB0u11((int) j10);
        n1vNRFSd.sgCXktTD((int) jAbs);
        if (strOsx7Pl0E == null) {
            strOsx7Pl0E = "";
        }
        n1vNRFSd.cNOKsX(strOsx7Pl0E);
        n1vNRFSd.nZaGFW = xad7syi.oZ7qYn(context);
        n1vNRFSd.owktvLvb("truetime = " + new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS").format(Double.valueOf(d10)) + " , devicetime = " + new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS").format(Double.valueOf(d11)));
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }
}
