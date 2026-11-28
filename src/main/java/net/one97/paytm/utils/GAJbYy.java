package net.one97.paytm.utils;

import android.content.Context;
import android.os.AsyncTask;
import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GAJbYy {
    public static volatile boolean aXYSYCVY;
    public static volatile long dUI84;
    public static volatile boolean eLbhX59K;
    public static volatile long oZ7qYn;
    public static volatile boolean q1ORKN;
    public static volatile long qLLw0g;
    public static volatile long rjljd6i;
    public static volatile long zDWsfFRp;
    public static volatile boolean zPJpxWz;
    public static final GAJbYy eszJ2B0a = new GAJbYy();
    public static final long ivfTYNl = TimeUnit.SECONDS.toMillis(60);
    public static final long osx7Pl0E = TimeUnit.MINUTES.toMillis(30);
    public static final Object uTIfLNK0 = new Object();
    public static final int uYRSwDm = 8;

    public static final void bsO5Vo(long j10, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        eLbhX59K = false;
        exception.getMessage();
        System.currentTimeMillis();
        Bi.LNd998w.eszJ2B0a.qLLw0g(CJRJarvisApplication.INSTANCE.aXYSYCVY(), "refreshTimeSignalFailed", System.currentTimeMillis() - j10, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? false : false);
    }

    public static final void mK94T(String str, Long l10, long j10, String str2) {
        String string;
        try {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            n1vNRFSd.pfHToxF("TRUST_TIME_SIGNAL_SKIPPED");
            n1vNRFSd.tV9jQB5("trust_time_signal");
            n1vNRFSd.vBYu1("JARVIS");
            n1vNRFSd.pIeOLUO0(str);
            if (l10 == null || (string = l10.toString()) == null) {
                string = SDKConstants.UNKNOWN;
            }
            n1vNRFSd.cNOKsX(string);
            n1vNRFSd.u4hrVG5i(String.valueOf(j10));
            n1vNRFSd.zgyCN88q(str2);
            n1vNRFSd.aB0u11(l10 != null ? Integer.valueOf(eszJ2B0a.nyeBEo(l10.longValue())).intValue() : -1);
            n1vNRFSd.sgCXktTD(eszJ2B0a.nyeBEo(j10));
            PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final void mTWLV(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void n84TFkA9(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void rJCQt16(long j10, Context context, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        System.currentTimeMillis();
        exception.getMessage();
        Bi.LNd998w.eszJ2B0a.qLLw0g(context, "initTrustedTimeClientFailed", System.currentTimeMillis() - j10, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? false : false);
        aXYSYCVY = false;
    }

    public static final Unit sMxPLer(long j10, cfjx7a8d.LNd998w lNd998w) {
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        companion.rjljd6i(lNd998w);
        eLbhX59K = false;
        System.currentTimeMillis();
        Bi.LNd998w.eszJ2B0a.qLLw0g(companion.aXYSYCVY(), "refreshTimeSignalSuccess", System.currentTimeMillis() - j10, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? false : false);
        return Unit.INSTANCE;
    }

    public static final void uYRSwDm(final Context context) {
        try {
            aXYSYCVY = true;
            System.currentTimeMillis();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                Task taskEszJ2B0a = cfjx7a8d.RFQ3AA8.eszJ2B0a(context);
                final Function1 function1 = new Function1() { // from class: net.one97.paytm.utils.EzDLb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GAJbYy.yxejkub(context, jCurrentTimeMillis, (cfjx7a8d.LNd998w) obj);
                    }
                };
                Intrinsics.checkNotNull(taskEszJ2B0a.oZ7qYn(new OnSuccessListener() { // from class: net.one97.paytm.utils.I8loLBkM
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        GAJbYy.mTWLV(function1, obj);
                    }
                }).ivfTYNl(new OnFailureListener() { // from class: net.one97.paytm.utils.SiyNFU
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        GAJbYy.rJCQt16(jCurrentTimeMillis, context, exc);
                    }
                }));
            } catch (Throwable th2) {
                th2.getMessage();
                Bi.LNd998w.eszJ2B0a.qLLw0g(context, "initTrustedTimeClientThrowable", System.currentTimeMillis() - jCurrentTimeMillis, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? false : false);
                aXYSYCVY = false;
                Ac.HicDZW.zDWsfFRp(th2);
            }
            System.currentTimeMillis();
        } catch (Exception unused) {
            aXYSYCVY = false;
        }
    }

    public static final Unit yxejkub(Context context, long j10, cfjx7a8d.LNd998w lNd998w) {
        CJRJarvisApplication.INSTANCE.rjljd6i(lNd998w);
        Bi.LNd998w.eszJ2B0a.qLLw0g(context, "initTrustedTimeClient", System.currentTimeMillis() - j10, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? false : false);
        System.currentTimeMillis();
        aXYSYCVY = false;
        return Unit.INSTANCE;
    }

    public final void c1pvtY() {
        if (aXYSYCVY) {
            return;
        }
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        cfjx7a8d.LNd998w lNd998wZDWsfFRp = companion.zDWsfFRp();
        if (lNd998wZDWsfFRp != null) {
            lNd998wZDWsfFRp.eszJ2B0a();
        }
        uTIfLNK0(companion.aXYSYCVY());
    }

    public final void eImdmIyv(final String str, final Long l10, final long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!q1ORKN || jElapsedRealtime - qLLw0g >= osx7Pl0E) {
            qLLw0g = jElapsedRealtime;
            q1ORKN = true;
            final String strQLLw0g = qLLw0g();
            PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.LV4CzgpJ
                @Override // java.lang.Runnable
                public final void run() {
                    GAJbYy.mK94T(str, l10, j10, strQLLw0g);
                }
            });
        }
    }

    public final Long eTQUrp(cuinv0ii.AAnYcst aAnYcst) {
        try {
            cuinv0ii.MY3jR mY3jRAXYSYCVY = aAnYcst.aXYSYCVY();
            if (mY3jRAXYSYCVY == null) {
                return null;
            }
            Long lEszJ2B0a = mY3jRAXYSYCVY.eszJ2B0a();
            cfjx7a8d.AAnYcst aAnYcstEszJ2B0a = aAnYcst.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(aAnYcstEszJ2B0a, "getAcquisitionTicks(...)");
            long jZDWsfFRp = aAnYcstEszJ2B0a.zDWsfFRp(aAnYcstEszJ2B0a.aXYSYCVY().aXYSYCVY());
            String strQ1ORKN = q1ORKN(lEszJ2B0a, jZDWsfFRp);
            if (strQ1ORKN != null) {
                eImdmIyv(strQ1ORKN, lEszJ2B0a, jZDWsfFRp);
                return null;
            }
            Long lValueOf = Long.valueOf(mY3jRAXYSYCVY.aXYSYCVY());
            if (lValueOf.longValue() > 0) {
                return lValueOf;
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final boolean jAM6dcNA() {
        try {
            return CJRJarvisApplication.INSTANCE.aXYSYCVY().isAppLaunching();
        } catch (Throwable unused) {
            return true;
        }
    }

    public final int nyeBEo(long j10) {
        return (int) RangesKt.coerceIn(TimeUnit.MILLISECONDS.toSeconds(j10), -2147483648L, 2147483647L);
    }

    public final void oyaOvpOs() {
        synchronized (uTIfLNK0) {
            if (eLbhX59K) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - zDWsfFRp < 1000) {
                return;
            }
            eLbhX59K = true;
            zDWsfFRp = jCurrentTimeMillis;
            Unit unit = Unit.INSTANCE;
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                Task taskEszJ2B0a = cfjx7a8d.RFQ3AA8.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY());
                final Function1 function1 = new Function1() { // from class: net.one97.paytm.utils.DuA2vx
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GAJbYy.sMxPLer(jCurrentTimeMillis2, (cfjx7a8d.LNd998w) obj);
                    }
                };
                Intrinsics.checkNotNull(taskEszJ2B0a.oZ7qYn(new OnSuccessListener() { // from class: net.one97.paytm.utils.ArqY6z
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        GAJbYy.n84TFkA9(function1, obj);
                    }
                }).ivfTYNl(new OnFailureListener() { // from class: net.one97.paytm.utils.ANdw3bYe
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        GAJbYy.bsO5Vo(jCurrentTimeMillis2, exc);
                    }
                }));
            } catch (Throwable th2) {
                eLbhX59K = false;
                th2.getMessage();
                Bi.LNd998w.eszJ2B0a.qLLw0g(CJRJarvisApplication.INSTANCE.aXYSYCVY(), "refreshTimeSignalThrowable", System.currentTimeMillis() - jCurrentTimeMillis2, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? false : false);
            }
        }
    }

    public final String q1ORKN(Long l10, long j10) {
        rtsRj();
        if (dUI84 > 0 && l10 != null && l10.longValue() > dUI84) {
            return "error_high";
        }
        if (oZ7qYn <= 0 || j10 <= oZ7qYn) {
            return null;
        }
        return "age_high";
    }

    public final String qLLw0g() {
        try {
            return p497q7.ZQB7k.eszJ2B0a.uYRSwDm() ? "TRUE" : "SYSTEM";
        } catch (Throwable unused) {
            return "SYSTEM";
        }
    }

    public final void rjljd6i() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        dUI84 = timeUnit.toMillis(300L);
        oZ7qYn = timeUnit.toMillis(0L);
    }

    public final void rtsRj() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!zPJpxWz || jElapsedRealtime - rjljd6i >= ivfTYNl) {
            if (jAM6dcNA()) {
                rjljd6i();
                return;
            }
            try {
                GTMLoader gTMLoaderPGHyP = GTMLoader.pGHyP();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                dUI84 = timeUnit.toMillis(gTMLoaderPGHyP.aaT6EaG());
                oZ7qYn = timeUnit.toMillis(gTMLoaderPGHyP.cS1hSU());
            } catch (Throwable unused) {
                rjljd6i();
            }
            rjljd6i = jElapsedRealtime;
            zPJpxWz = true;
        }
    }

    public final void uTIfLNK0(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GTMLoader gTMLoaderPGHyP = GTMLoader.pGHyP();
        if (gTMLoaderPGHyP != null ? gTMLoaderPGHyP.c8t6q() : true) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.utils.MHwrO
                @Override // java.lang.Runnable
                public final void run() {
                    GAJbYy.uYRSwDm(context);
                }
            });
        }
    }

    public final Long zPJpxWz() {
        cfjx7a8d.LNd998w lNd998wZDWsfFRp = CJRJarvisApplication.INSTANCE.zDWsfFRp();
        if (lNd998wZDWsfFRp == null) {
            c1pvtY();
            return null;
        }
        cuinv0ii.AAnYcst aAnYcstEszJ2B0a = lNd998wZDWsfFRp.eszJ2B0a();
        if (aAnYcstEszJ2B0a != null) {
            return eTQUrp(aAnYcstEszJ2B0a);
        }
        oyaOvpOs();
        return null;
    }
}
