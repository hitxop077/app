package com.paytm.network.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.paytm.network.model.ConnectionMatrices;
import java.io.Closeable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\nJ\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\r\u001a\u00020\u0005J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00102\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\fJ\"\u0010\u0012\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u00142\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u0014\u0018\u00010\fJ\u0010\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005J\n\u0010\u0019\u001a\u00020\u000f*\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/paytm/network/utils/CommonUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getDelta", "", "start", "end", "(Ljava/lang/Long;Ljava/lang/Long;)J", "parseAkamaiData", "", "data", "addServerAndEdgeLatenciesData", "", "Lcom/paytm/network/model/ConnectionMatrices;", "akamaiDataMap", "getServerResponseTime", "", "T", "headers", "isIdempotentMethod", "", "method", "closeWithoutEror", "Ljava/io/Closeable;", "checkVPN", "context", "Landroid/content/Context;", "isDeviceOnVpn", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonUtils {
    public static final CommonUtils INSTANCE = new CommonUtils();
    private static final String TAG = "CommonUtils";

    private CommonUtils() {
    }

    public final void addServerAndEdgeLatenciesData(ConnectionMatrices data, Map<String, String> akamaiDataMap) {
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(akamaiDataMap, "akamaiDataMap");
        String str = akamaiDataMap.get(CJRNetworkConstants.HEADER_AKAMAI_DATA_CD);
        int iIntValue = -1;
        data.setCdTm((str == null || (intOrNull2 = StringsKt.toIntOrNull(str)) == null) ? -1 : intOrNull2.intValue());
        String str2 = akamaiDataMap.get(CJRNetworkConstants.HEADER_AKAMAI_DATA_BE);
        if (str2 != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
            iIntValue = intOrNull.intValue();
        }
        data.setBeTm(iIntValue);
    }

    public final boolean checkVPN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getApplicationContext().getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo networkInfo = ((ConnectivityManager) systemService).getNetworkInfo(17);
            if (networkInfo != null) {
                return networkInfo.isConnectedOrConnecting();
            }
            return false;
        } catch (Throwable th2) {
            th2.getMessage();
            return false;
        }
    }

    public final void closeWithoutEror(Closeable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public final long getDelta(Long start, Long end) {
        long jLongValue = start != null ? start.longValue() : 0L;
        long jLongValue2 = end != null ? end.longValue() : 0L;
        if (jLongValue == 0 || jLongValue2 == 0) {
            return 0L;
        }
        return Math.abs(jLongValue - jLongValue2);
    }

    public final <T> int getServerResponseTime(Map<String, ? extends T> headers) {
        String string;
        Object objFirstOrNull;
        if (headers != null) {
            try {
                T t10 = headers.get("x-server-response-time");
                if (t10 instanceof String) {
                    string = (String) t10;
                } else {
                    string = (!(t10 instanceof List) || (objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) t10)) == null) ? null : objFirstOrNull.toString();
                }
                if (string == null) {
                    string = "-1";
                }
                return MathKt.roundToInt(Double.parseDouble(string));
            } catch (NumberFormatException e10) {
                e10.getMessage();
            }
        }
        return -1;
    }

    public final boolean isDeviceOnVpn(Context context) {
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

    public final boolean isIdempotentMethod(String method) {
        if (method != null) {
            return StringsKt.contentEquals(method, "GET", true) || StringsKt.contentEquals(method, "HEAD", true) || StringsKt.contentEquals(method, "OPTIONS", true) || StringsKt.contentEquals(method, "TRACE", true);
        }
        return false;
    }

    public final Map<String, String> parseAkamaiData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = StringsKt.split$default((CharSequence) data, new String[]{";", " "}, false, 0, 6, (Object) null).iterator();
        while (it2.hasNext()) {
            List listSplit$default = StringsKt.split$default((CharSequence) it2.next(), new String[]{SFMiYa.COLON}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2 && ((CharSequence) listSplit$default.get(1)).length() > 0 && !Intrinsics.areEqual(listSplit$default.get(1), SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                linkedHashMap.put(listSplit$default.get(0), listSplit$default.get(1));
            }
        }
        return linkedHashMap;
    }
}
