package com.paytm.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.SystemClock;
import android.util.Pair;
import com.android.volley.Header;
import com.android.volley.NetworkResponse;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkCustomVolleyError;
import com.paytm.network.utils.NetworkModule;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0007J*\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00152\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0007J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u0017H\u0007J+\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b#\u0010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/paytm/network/CellularNetworkHelper;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "FLOW_TAG", "NETWORK_SWITCH_FLOW_NAME", "SWTICH_CELLULAR_NETWORK_SDK", "DEFAULT_TIMEOUT_MS", "", "CELLULAR_UNAVAILABLE_ERROR_CODE", "CELLULAR_UNAVAILABLE_IO_MESSAGE", "OUTCOME_AVAILABLE", "OUTCOME_UNAVAILABLE", "OUTCOME_TIMEOUT", "buildCellularNetworkRequest", "Landroid/net/NetworkRequest;", "createCellularUnavailableVolleyError", "Lcom/paytm/network/model/NetworkCustomVolleyError;", "acquireForRequest", "Landroid/util/Pair;", "Landroid/net/Network;", "Landroid/net/ConnectivityManager$NetworkCallback;", "context", "Landroid/content/Context;", "timeoutMs", "release", "", "callback", "reportCellularSwitchHawkEye", "durationElapsed", "", "outcome", SDKConstants.GA_KEY_RESULT_CODE, "reportCellularSwitchHawkEye$networkmodule_release", "(JLjava/lang/String;Ljava/lang/Integer;)V", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CellularNetworkHelper {
    public static final int CELLULAR_UNAVAILABLE_ERROR_CODE = -888;
    public static final String CELLULAR_UNAVAILABLE_IO_MESSAGE = "cellular_unavailable";
    public static final int DEFAULT_TIMEOUT_MS = 7000;
    private static final String FLOW_TAG = "NwCellSw";
    public static final CellularNetworkHelper INSTANCE = new CellularNetworkHelper();
    private static final String NETWORK_SWITCH_FLOW_NAME = "cellular switch";
    public static final String OUTCOME_AVAILABLE = "available";
    public static final String OUTCOME_TIMEOUT = "timeout";
    public static final String OUTCOME_UNAVAILABLE = "unavailable";
    private static final String SWTICH_CELLULAR_NETWORK_SDK = "networkSDK";
    private static final String TAG = "CellNetAcquire";

    private CellularNetworkHelper() {
    }

    @JvmStatic
    public static final Pair<Network, ConnectivityManager.NetworkCallback> acquireForRequest(Context context, int timeoutMs) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = Build.VERSION.SDK_INT;
        NetworkModule.getCellularNetworkAcquireTimeoutMs();
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            return new Pair<>(null, null);
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.paytm.network.CellularNetworkHelper$acquireForRequest$callback$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network net2) {
                Intrinsics.checkNotNullParameter(net2, "net");
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                objectRef.element = net2;
                booleanRef.element = true;
                Objects.toString(net2);
                CellularNetworkHelper.reportCellularSwitchHawkEye$networkmodule_release$default(CellularNetworkHelper.INSTANCE, jElapsedRealtime2, CellularNetworkHelper.OUTCOME_AVAILABLE, null, 4, null);
                countDownLatch.countDown();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                booleanRef.element = true;
                CellularNetworkHelper.INSTANCE.reportCellularSwitchHawkEye$networkmodule_release(jElapsedRealtime2, CellularNetworkHelper.OUTCOME_UNAVAILABLE, Integer.valueOf(CellularNetworkHelper.CELLULAR_UNAVAILABLE_ERROR_CODE));
                countDownLatch.countDown();
            }
        };
        NetworkRequest networkRequestBuildCellularNetworkRequest = buildCellularNetworkRequest();
        try {
            if (i10 >= 30) {
                connectivityManager.requestNetwork(networkRequestBuildCellularNetworkRequest, networkCallback, timeoutMs);
            } else {
                connectivityManager.requestNetwork(networkRequestBuildCellularNetworkRequest, networkCallback);
            }
            if (!countDownLatch.await(timeoutMs, TimeUnit.MILLISECONDS)) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                Objects.toString(objectRef.element);
                if (!booleanRef.element) {
                    reportCellularSwitchHawkEye$networkmodule_release$default(INSTANCE, jElapsedRealtime2, "timeout", null, 4, null);
                    booleanRef.element = true;
                }
            }
            T t10 = objectRef.element;
            if (t10 == 0) {
                SystemClock.elapsedRealtime();
                Intrinsics.checkNotNull(applicationContext);
                release(applicationContext, networkCallback);
                return new Pair<>(null, null);
            }
            t10.toString();
            T t11 = objectRef.element;
            SystemClock.elapsedRealtime();
            Objects.toString(t11);
            return new Pair<>(objectRef.element, networkCallback);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            Intrinsics.checkNotNull(applicationContext);
            release(applicationContext, networkCallback);
            return new Pair<>(null, null);
        }
    }

    public static /* synthetic */ Pair acquireForRequest$default(Context context, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = DEFAULT_TIMEOUT_MS;
        }
        return acquireForRequest(context, i10);
    }

    @JvmStatic
    public static final NetworkRequest buildCellularNetworkRequest() {
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addCapability(12).addCapability(13).build();
        Intrinsics.checkNotNullExpressionValue(networkRequestBuild, "build(...)");
        return networkRequestBuild;
    }

    @JvmStatic
    public static final NetworkCustomVolleyError createCellularUnavailableVolleyError() {
        NetworkCustomVolleyError networkCustomVolleyError = new NetworkCustomVolleyError(String.valueOf(CELLULAR_UNAVAILABLE_ERROR_CODE), new NetworkResponse(CELLULAR_UNAVAILABLE_ERROR_CODE, (byte[]) null, false, 0L, (List<Header>) CollectionsKt.emptyList()));
        networkCustomVolleyError.setErrorType(NetworkCustomError.ErrorType.NoConnectionError);
        return networkCustomVolleyError;
    }

    @JvmStatic
    public static final void release(Context context, ConnectivityManager.NetworkCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (callback == null) {
            Objects.toString(callback);
            return;
        }
        Object systemService = context.getApplicationContext().getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(callback);
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void reportCellularSwitchHawkEye$networkmodule_release$default(CellularNetworkHelper cellularNetworkHelper, long j10, String str, Integer num, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        cellularNetworkHelper.reportCellularSwitchHawkEye$networkmodule_release(j10, str, num);
    }

    public final void reportCellularSwitchHawkEye$networkmodule_release(long durationElapsed, String outcome, Integer resultCode) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        NetworkModuleProvider provider = NetworkModule.getProvider();
        if (provider != null) {
            NetworkModuleProvider.DefaultImpls.logHawkEyeEvent$default(provider, null, NETWORK_SWITCH_FLOW_NAME, resultCode, "switch triggered - networkSDK", outcome, null, null, null, null, null, null, Long.valueOf(durationElapsed), 2017, null);
        }
    }
}
