package com.paytm.network.utils;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.lifecycle.AfGFIA;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytm.network.NetworkState;
import com.paytm.network.listener.MatricesEventListener;
import com.paytm.network.networkstate.NetworkStateSample;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0014¢\u0006\u0004\b&\u0010\u0017J\r\u0010'\u001a\u00020\u0014¢\u0006\u0004\b'\u0010\u0019J\u000f\u0010)\u001a\u00020\bH\u0000¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010-\u001a\u00020*H\u0000¢\u0006\u0004\b+\u0010,J\u0017\u00101\u001a\u00020\b2\u0006\u0010.\u001a\u00020*H\u0000¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\b2\u0006\u0010.\u001a\u00020*H\u0000¢\u0006\u0004\b2\u00100J\u000f\u00105\u001a\u00020\bH\u0000¢\u0006\u0004\b4\u0010\u0003J\u000f\u00107\u001a\u00020\bH\u0000¢\u0006\u0004\b6\u0010\u0003J\u0017\u00109\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b8\u0010\u0012R\u0014\u0010:\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010;R\u0016\u0010?\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010=R\u0016\u0010B\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010=R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020*0O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\"\u0010T\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010=\u001a\u0004\bU\u0010\u0019\"\u0004\bV\u0010\u0017R.\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010^\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010=\u001a\u0004\b^\u0010\u0019\"\u0004\b_\u0010\u0017R\u0016\u0010a\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006c"}, d2 = {"Lcom/paytm/network/utils/NetworkStateUtils;", "", "<init>", "()V", "Lcom/paytm/network/listener/MatricesEventListener;", "matrix", "", "domainName", "", "onDnsConnectStart", "(Lcom/paytm/network/listener/MatricesEventListener;Ljava/lang/String;)V", "url", "onConnectStart", "", "connectionTime", "onConnectEnd", "(JLcom/paytm/network/listener/MatricesEventListener;)V", "stopNetworkMonitorTimer", "(Lcom/paytm/network/listener/MatricesEventListener;)V", "clearAllTimers", "", SFMiYa.WEEX_VIEW_VISIBLE_KEY, "setBannerVisible", "(Z)V", "getBannerVisible", "()Z", "", "type", "setVisibleNWBnrType", "(I)V", "getVisibleNWBnrType", "()I", "screenName", "setCurrentScreenName", "(Ljava/lang/String;)V", "getCurrentScreenName", "()Ljava/lang/String;", Ac.RFQ3AA8.GTM_EVENT_CLICKED, "setOkClicked", "getOkClicked", "removeExpiredStateSamples$networkmodule_release", "removeExpiredStateSamples", "Lcom/paytm/network/NetworkState;", "calcAppNetworkState$networkmodule_release", "()Lcom/paytm/network/NetworkState;", "calcAppNetworkState", "state", "calcAppNetworkStateAndNotify$networkmodule_release", "(Lcom/paytm/network/NetworkState;)V", "calcAppNetworkStateAndNotify", "setAppNetworkStateAndNotify$networkmodule_release", "setAppNetworkStateAndNotify", "startNetworkStateResetTimer$networkmodule_release", "startNetworkStateResetTimer", "printCurrentNetworkStateSequence$networkmodule_release", "printCurrentNetworkStateSequence", "startConnectionMonitorTimer$networkmodule_release", "startConnectionMonitorTimer", RkpDetection.RKP_TAG, "Ljava/lang/String;", "redBannerVisible", "Z", "screenAfterHomePause", "appNetworkState", "Lcom/paytm/network/NetworkState;", "isAppNetworkStateResetTimerActive", "visibleNWBnrType", "I", "okClicked", "", "Lcom/paytm/network/networkstate/NetworkStateSample;", "networkStateSequence", "Ljava/util/List;", "Landroid/os/HandlerThread;", "timerThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Landroidx/lifecycle/AfGFIA;", "NETWORK_STATE", "Landroidx/lifecycle/AfGFIA;", "getNETWORK_STATE", "()Landroidx/lifecycle/AfGFIA;", "homeScreenPaused", "getHomeScreenPaused", "setHomeScreenPaused", "", "activityStateMap", "Ljava/util/Map;", "getActivityStateMap", "()Ljava/util/Map;", "setActivityStateMap", "(Ljava/util/Map;)V", "isAppLaunchedInNoInternet", "setAppLaunchedInNoInternet", "Ljava/lang/Runnable;", "networkStateResetTimer", "Ljava/lang/Runnable;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkStateUtils {
    private static final AfGFIA NETWORK_STATE;
    private static final String TAG = "NetworkState : NetworkStateUtils";
    private static Map<String, Boolean> activityStateMap;
    private static NetworkState appNetworkState;
    private static Handler handler;
    private static boolean homeScreenPaused;
    private static boolean isAppLaunchedInNoInternet;
    private static boolean isAppNetworkStateResetTimerActive;
    private static Runnable networkStateResetTimer;
    private static final List<NetworkStateSample> networkStateSequence;
    private static boolean okClicked;
    private static boolean redBannerVisible;
    private static HandlerThread timerThread;
    private static int visibleNWBnrType;
    public static final NetworkStateUtils INSTANCE = new NetworkStateUtils();
    private static String screenAfterHomePause = "";

    static {
        NetworkState networkState = NetworkState.UNDEFINED;
        appNetworkState = networkState;
        visibleNWBnrType = -100;
        List<NetworkStateSample> listSynchronizedList = Collections.synchronizedList(new SizeLimitedList(10));
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        networkStateSequence = listSynchronizedList;
        timerThread = new HandlerThread("timerThread", 10);
        NETWORK_STATE = new AfGFIA(networkState);
        activityStateMap = new LinkedHashMap();
        networkStateResetTimer = new Runnable() { // from class: com.paytm.network.utils.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                NetworkStateUtils.networkStateResetTimer$lambda$6();
            }
        };
    }

    private NetworkStateUtils() {
    }

    @JvmStatic
    public static final void clearAllTimers() {
        synchronized (INSTANCE) {
            try {
                Handler handler2 = handler;
                if (handler2 != null) {
                    handler2.removeCallbacksAndMessages(null);
                }
                networkStateSequence.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void networkStateResetTimer$lambda$6() {
        NetworkStateUtils networkStateUtils = INSTANCE;
        synchronized (networkStateUtils) {
            NetworkState networkState = NetworkState.UNDEFINED;
            networkStateUtils.setAppNetworkStateAndNotify$networkmodule_release(networkState);
            Objects.toString(networkState);
            isAppNetworkStateResetTimerActive = false;
            Unit unit = Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final void onConnectEnd(long connectionTime, MatricesEventListener matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        NetworkStateUtils networkStateUtils = INSTANCE;
        synchronized (networkStateUtils) {
            try {
                if (connectionTime < NetworkModule.getConnectionThreshold()) {
                    stopNetworkMonitorTimer(matrix);
                    NetworkState networkState = NetworkState.GOOD;
                    networkStateUtils.calcAppNetworkStateAndNotify$networkmodule_release(networkState);
                    matrix.setNetworkState(networkState);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JvmStatic
    public static final void onConnectStart(MatricesEventListener matrix, String url) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        Intrinsics.checkNotNullParameter(url, "url");
        if (matrix.connectionMonitorTimer == null) {
            onDnsConnectStart(matrix, url);
        }
    }

    @JvmStatic
    public static final void onDnsConnectStart(final MatricesEventListener matrix, final String domainName) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        matrix.connectionMonitorTimer = new Runnable() { // from class: com.paytm.network.utils.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                NetworkStateUtils.onDnsConnectStart$lambda$1(domainName, matrix);
            }
        };
        INSTANCE.startConnectionMonitorTimer$networkmodule_release(matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDnsConnectStart$lambda$1(String str, MatricesEventListener matricesEventListener) {
        NetworkStateUtils networkStateUtils = INSTANCE;
        synchronized (networkStateUtils) {
            NetworkState networkState = NetworkState.POOR;
            networkStateUtils.calcAppNetworkStateAndNotify$networkmodule_release(networkState);
            matricesEventListener.setNetworkState(networkState);
            networkStateUtils.startConnectionMonitorTimer$networkmodule_release(matricesEventListener);
            Unit unit = Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final void stopNetworkMonitorTimer(MatricesEventListener matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        synchronized (INSTANCE) {
            try {
                Runnable runnable = matrix.connectionMonitorTimer;
                if (runnable != null) {
                    Handler handler2 = handler;
                    if (handler2 != null) {
                        handler2.removeCallbacks(runnable);
                    }
                    matrix.connectionMonitorTimer = null;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final NetworkState calcAppNetworkState$networkmodule_release() {
        int i10 = 0;
        int i11 = 0;
        for (NetworkStateSample networkStateSample : networkStateSequence) {
            if (networkStateSample.getState() == NetworkState.GOOD) {
                i10++;
            }
            if (networkStateSample.getState() == NetworkState.POOR) {
                i11++;
            }
        }
        if (i10 > i11) {
            return NetworkState.GOOD;
        }
        return i11 > i10 ? NetworkState.POOR : NetworkState.UNDEFINED;
    }

    public final void calcAppNetworkStateAndNotify$networkmodule_release(NetworkState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        networkStateSequence.add(new NetworkStateSample(state, System.currentTimeMillis()));
        removeExpiredStateSamples$networkmodule_release();
        printCurrentNetworkStateSequence$networkmodule_release();
        NetworkState networkStateCalcAppNetworkState$networkmodule_release = calcAppNetworkState$networkmodule_release();
        networkStateCalcAppNetworkState$networkmodule_release.name();
        if (networkStateCalcAppNetworkState$networkmodule_release != appNetworkState) {
            setAppNetworkStateAndNotify$networkmodule_release(networkStateCalcAppNetworkState$networkmodule_release);
        }
        startNetworkStateResetTimer$networkmodule_release();
    }

    public final Map<String, Boolean> getActivityStateMap() {
        return activityStateMap;
    }

    public final boolean getBannerVisible() {
        return redBannerVisible;
    }

    public final String getCurrentScreenName() {
        return screenAfterHomePause;
    }

    public final boolean getHomeScreenPaused() {
        return homeScreenPaused;
    }

    public final AfGFIA getNETWORK_STATE() {
        return NETWORK_STATE;
    }

    public final boolean getOkClicked() {
        return okClicked;
    }

    public final int getVisibleNWBnrType() {
        return visibleNWBnrType;
    }

    public final boolean isAppLaunchedInNoInternet() {
        return isAppLaunchedInNoInternet;
    }

    public final void printCurrentNetworkStateSequence$networkmodule_release() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<NetworkStateSample> it2 = networkStateSequence.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next().getState().name());
            sb2.append(", ");
        }
    }

    public final void removeExpiredStateSamples$networkmodule_release() {
        ListIterator<NetworkStateSample> listIterator = networkStateSequence.listIterator();
        while (listIterator.hasNext()) {
            if (System.currentTimeMillis() - listIterator.next().getTimeStamp() > NetworkModule.getNetworkStateExpiry()) {
                listIterator.remove();
            }
        }
    }

    public final void setActivityStateMap(Map<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        activityStateMap = map;
    }

    public final void setAppLaunchedInNoInternet(boolean z10) {
        isAppLaunchedInNoInternet = z10;
    }

    public final void setAppNetworkStateAndNotify$networkmodule_release(NetworkState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        appNetworkState = state;
        NETWORK_STATE.postValue(state);
        isAppLaunchedInNoInternet = false;
        appNetworkState.name();
    }

    public final void setBannerVisible(boolean visible) {
        redBannerVisible = visible;
    }

    public final void setCurrentScreenName(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        screenAfterHomePause = screenName;
    }

    public final void setHomeScreenPaused(boolean z10) {
        homeScreenPaused = z10;
    }

    public final void setOkClicked(boolean clicked) {
        okClicked = clicked;
    }

    public final void setVisibleNWBnrType(int type) {
        visibleNWBnrType = type;
    }

    public final void startNetworkStateResetTimer$networkmodule_release() {
        Handler handler2;
        if (isAppNetworkStateResetTimerActive && (handler2 = handler) != null) {
            handler2.removeCallbacks(networkStateResetTimer);
        }
        Handler handler3 = handler;
        if (handler3 != null) {
            handler3.postDelayed(networkStateResetTimer, NetworkModule.getNetworkStateExpiry());
        }
        isAppNetworkStateResetTimerActive = true;
    }

    public final void startConnectionMonitorTimer$networkmodule_release(MatricesEventListener matrix) {
        Intrinsics.checkNotNullParameter(matrix, DxFIWmn.VkiwBLofrbtvY);
        synchronized (INSTANCE) {
            try {
                if (matrix.connectionMonitorTimer != null && !matrix.isConnected() && appNetworkState != NetworkState.NO_INTERNET) {
                    Handler handler2 = handler;
                    if (handler2 != null) {
                        handler2.postDelayed(matrix.connectionMonitorTimer, NetworkModule.getConnectionThreshold());
                    }
                    matrix.incConnectionMonitorCount();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
