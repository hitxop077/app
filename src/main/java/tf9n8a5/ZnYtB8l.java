package tf9n8a5;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLongArray;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZnYtB8l {
    public static final long[] aXYSYCVY(Context context) {
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            return new long[]{0, 0};
        }
        AtomicLongArray atomicLongArray = new AtomicLongArray(2);
        ConnectivityManager.NetworkCallback[] networkCallbackArr = new ConnectivityManager.NetworkCallback[2];
        CountDownLatch countDownLatch = new CountDownLatch(1);
        int[] iArr = {0, 1};
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                EY5bX eY5bX = new EY5bX(atomicLongArray, i10, countDownLatch);
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(iArr[i10]).addCapability(12).addCapability(15).build();
                try {
                    if (Build.VERSION.SDK_INT >= 26) {
                        connectivityManager.requestNetwork(networkRequestBuild, eY5bX, 1200);
                    } else {
                        connectivityManager.requestNetwork(networkRequestBuild, eY5bX);
                    }
                } catch (Throwable th2) {
                    LogUtil.error$default(LogUtil.INSTANCE, "Zr4", th2.toString(), null, 4, null);
                    eY5bX = null;
                }
                networkCallbackArr[i10] = eY5bX;
            } catch (Throwable th3) {
                eszJ2B0a(connectivityManager, networkCallbackArr);
                throw th3;
            }
        }
        if (countDownLatch.await(1200L, TimeUnit.MILLISECONDS)) {
            Thread.sleep(120L);
        }
        eszJ2B0a(connectivityManager, networkCallbackArr);
        return new long[]{atomicLongArray.get(0), atomicLongArray.get(1)};
    }

    public static void eszJ2B0a(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback[] networkCallbackArr) {
        for (ConnectivityManager.NetworkCallback networkCallback : ArraysKt.filterNotNull(networkCallbackArr)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                connectivityManager.unregisterNetworkCallback(networkCallback);
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }
}
