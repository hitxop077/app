package cflp1x3;

import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static volatile boolean zDWsfFRp;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final CountDownLatch aXYSYCVY = new CountDownLatch(1);
    public static final QLaNltKD eLbhX59K = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(S104V.aXYSYCVY(null, 1, null)));

    public final void aXYSYCVY() {
        CountDownLatch countDownLatch;
        if (zDWsfFRp) {
            return;
        }
        synchronized (this) {
            if (zDWsfFRp) {
                return;
            }
            try {
                try {
                    long jNanoTime = System.nanoTime();
                    System.loadLibrary("itsobciw");
                    try {
                        Hb.MY3jR.aXYSYCVY.countDown();
                    } catch (Throwable unused) {
                    }
                    System.loadLibrary("hxzimxwy");
                    try {
                        Hb.MY3jR.aXYSYCVY.countDown();
                    } catch (Throwable unused2) {
                    }
                    zDWsfFRp = true;
                    double dNanoTime = (System.nanoTime() - jNanoTime) / 1000000.0d;
                    Intrinsics.checkNotNullExpressionValue(String.format("Libraries loaded in %.2fms on " + Thread.currentThread().getName(), Arrays.copyOf(new Object[]{Double.valueOf(dNanoTime)}, 1)), "format(...)");
                    try {
                        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                        Hb.MY3jR.eszJ2B0a(NVYHbAY.yDLVZ());
                    } catch (Throwable unused3) {
                    }
                    countDownLatch = aXYSYCVY;
                } catch (UnsatisfiedLinkError e10) {
                    e10.toString();
                    LogUtil logUtil = LogUtil.INSTANCE;
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    logUtil.isSoFileExit(NVYHbAY.yDLVZ());
                    countDownLatch = aXYSYCVY;
                }
                countDownLatch.countDown();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                aXYSYCVY.countDown();
                throw th2;
            }
        }
    }

    public final void eszJ2B0a() {
        if (zDWsfFRp) {
            return;
        }
        Thread.currentThread().getName();
        aXYSYCVY.await(2L, TimeUnit.SECONDS);
        if (zDWsfFRp) {
            return;
        }
        aXYSYCVY();
    }
}
