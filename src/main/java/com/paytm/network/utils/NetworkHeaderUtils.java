package com.paytm.network.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import com.paytm.network.NetworkApiUtils;
import com.paytm.network.NetworkModuleProvider;
import com.paytm.utility.permission.VVpVRy;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\rJ\u0017\u0010\u000e\u001a\n \u000f*\u0004\u0018\u00010\u00050\u0005H\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u00050\u0005H\u0001¢\u0006\u0004\b\u0013\u0010\u0011J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/paytm/network/utils/NetworkHeaderUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getDefaultHeaders", "", "mHeaders", "mUrl", "mContext", "Landroid/content/Context;", "getUrlWithoutParam", "getUrlWithoutParam$networkmodule_release", "getManufacturer", "kotlin.jvm.PlatformType", "getManufacturer$networkmodule_release", "()Ljava/lang/String;", "getDeviceModel", "getDeviceModel$networkmodule_release", "isVpnConnectionActive", "", "context", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkHeaderUtils {
    public static final NetworkHeaderUtils INSTANCE = new NetworkHeaderUtils();
    private static final String TAG = "NetworkHeaderUtils";

    private NetworkHeaderUtils() {
    }

    public final String getDeviceModel$networkmodule_release() {
        return Build.MODEL;
    }

    public final String getManufacturer$networkmodule_release() {
        return Build.MANUFACTURER;
    }

    public final String getUrlWithoutParam$networkmodule_release(String mUrl) {
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        return (String) StringsKt.split$default((CharSequence) mUrl, new String[]{"?"}, false, 0, 6, (Object) null).get(0);
    }

    public final boolean isVpnConnectionActive(Context context) {
        NetworkCapabilities networkCapabilities;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(4);
        } catch (Throwable th2) {
            th2.getMessage();
            return false;
        }
    }

    public final Map<String, String> getDefaultHeaders(Map<String, String> mHeaders, String mUrl, Context mContext) {
        String first;
        String second;
        Intrinsics.checkNotNullParameter(mHeaders, "mHeaders");
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        Intrinsics.checkNotNullParameter(mContext, jGfEYZZVjlBl.skjO);
        String urlWithoutParam$networkmodule_release = getUrlWithoutParam$networkmodule_release(mUrl);
        if (!mHeaders.containsKey("Accept-Encoding") && !mHeaders.containsKey("accept-encoding")) {
            BrotliUtils brotliUtils = BrotliUtils.INSTANCE;
            if (brotliUtils.isBrotliEnabledForApi(urlWithoutParam$networkmodule_release) && brotliUtils.isBrotliEnabledForClient()) {
                mHeaders.put("Accept-Encoding", "br,gzip");
                mHeaders.put(CJRNetworkConstants.ENABLE_BOTF_KEY, "true");
            } else {
                mHeaders.put("Accept-Encoding", "gzip");
            }
        }
        if (NetworkApiUtils.isServerLatencyApisEnabled(urlWithoutParam$networkmodule_release)) {
            mHeaders.put("x-get-server-response-time", "true");
        }
        String strOsx7Pl0E = XR9Xco.eszJ2B0a.osx7Pl0E(mContext);
        if (strOsx7Pl0E.length() > 0) {
            mHeaders.put("x-sim-sub-id", strOsx7Pl0E);
        }
        NetworkModuleProvider provider = NetworkModule.getProvider();
        if (provider != null) {
            Boolean deviceBindingStatus = provider.getDeviceBindingStatus();
            if (deviceBindingStatus != null) {
                mHeaders.put("x-deb-status", String.valueOf(deviceBindingStatus.booleanValue()));
            }
            mHeaders.put("x-intg", String.valueOf(provider.getIntegrityLevel(mContext)));
            mHeaders.put("x-call", String.valueOf(provider.isCallActive(mContext) ? 1 : 0));
            mHeaders.put("x-tamp", String.valueOf(provider.getAppTemperVerdict(mContext) ? 1 : 0));
            mHeaders.put("x-clon", String.valueOf(provider.getCloneEnvironmentVerdict(mContext) ? 1 : 0));
            mHeaders.put(CJRNetworkConstants.INTEGRITY_SOURCE_KEY, String.valueOf(provider.getIntegritySource(mContext)));
            Pair<String, String> location = provider.getLocation(mContext);
            String str = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
            if (location == null || (first = location.getFirst()) == null) {
                first = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
            }
            if (location != null && (second = location.getSecond()) != null) {
                str = second;
            }
            mHeaders.put(CJRNetworkConstants.LOCATION_KEY, first + "," + str);
            mHeaders.put(CJRNetworkConstants.STORE_INSTALL_KEY, String.valueOf(provider.getInstallSourceValue(mContext)));
        }
        boolean z10 = VVpVRy.eLbhX59K(mContext, "android.permission.ACCESS_LOCATION") || VVpVRy.eLbhX59K(mContext, "android.permission.ACCESS_COARSE_LOCATION") || VVpVRy.eLbhX59K(mContext, "android.permission.ACCESS_FINE_LOCATION");
        mHeaders.put(CJRNetworkConstants.LOCATION_INTEGRITY_KEY, z10 + "," + p497q7.LNd998w.eImdmIyv(mContext) + "," + p497q7.LNd998w.jdF33N(mContext));
        String strZ3luKc = p497q7.LNd998w.z3luKc(mContext);
        if (strZ3luKc == null) {
            strZ3luKc = "UNKNOWN";
        }
        mHeaders.put(CJRNetworkConstants.NETWORK_TYPE_KEY, strZ3luKc);
        mHeaders.put("x-id", p497q7.LNd998w.rrOpSI(mContext));
        mHeaders.put("x-mfg", getManufacturer$networkmodule_release());
        mHeaders.put("x-model", getDeviceModel$networkmodule_release());
        CommonUtils commonUtils = CommonUtils.INSTANCE;
        if (commonUtils.isDeviceOnVpn(mContext)) {
            mHeaders.put(CJRNetworkConstants.VPN_TRANSPORT_KEY, String.valueOf(commonUtils.isDeviceOnVpn(mContext)));
        }
        return mHeaders;
    }
}
