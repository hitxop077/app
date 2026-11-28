package net.one97.paytm.phoenix.util;

import android.net.TrafficStats;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.provider.NetworkRequestProvider;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BgOcqi {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void eszJ2B0a(String url, JSONObject req_body_obj, String method, Map map, NetworkRequestProvider.NetworkRequestResponseListener listener) throws IOException {
        byte[] bArrBytes;
        byte[] bArrBytes2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(req_body_obj, "req_body_obj");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        OkHttpClient okHttpClient = new OkHttpClient();
        TrafficStats.setThreadStatsTag(1000);
        Request.Builder builderUrl = new Request.Builder().url(url);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = method.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1335458389:
                if (lowerCase.equals(SFConstants.DELETE_ITEM)) {
                    RequestBody.Companion companion = RequestBody.INSTANCE;
                    String string = req_body_obj.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    builderUrl.delete(companion.create((MediaType) null, string));
                }
                break;
            case 102230:
                if (lowerCase.equals(CJRConstants.KEY_ACTION_GET)) {
                    builderUrl.get();
                }
                break;
            case 111375:
                if (lowerCase.equals("put")) {
                    RequestBody.Companion companion2 = RequestBody.INSTANCE;
                    String string2 = req_body_obj.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    builderUrl.put(companion2.create((MediaType) null, string2));
                }
                break;
            case 3198432:
                if (lowerCase.equals(ScanNPayPaymentsConstants.HEAD)) {
                    builderUrl.head();
                }
                break;
            case 3446944:
                if (lowerCase.equals("post")) {
                    RequestBody.Companion companion3 = RequestBody.INSTANCE;
                    String string3 = req_body_obj.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    builderUrl.post(companion3.create((MediaType) null, string3));
                }
                break;
            case 106438728:
                if (lowerCase.equals("patch")) {
                    RequestBody.Companion companion4 = RequestBody.INSTANCE;
                    String string4 = req_body_obj.toString();
                    Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                    builderUrl.patch(companion4.create((MediaType) null, string4));
                }
                break;
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getValue();
                if (str != null) {
                    builderUrl.addHeader((String) entry.getKey(), str);
                }
            }
        }
        Response responseExecute = FirebasePerfOkHttpClient.execute(okHttpClient.newCall(builderUrl.build()));
        try {
            if (responseExecute.getIsSuccessful()) {
                int iCode = responseExecute.code();
                String strMessage = responseExecute.message();
                ResponseBody responseBodyBody = responseExecute.body();
                listener.onResponse(iCode, strMessage, (responseBodyBody == null || (bArrBytes2 = responseBodyBody.bytes()) == null) ? null : new String(bArrBytes2, Charsets.UTF_8));
            } else {
                int iCode2 = responseExecute.code();
                String strMessage2 = responseExecute.message();
                ResponseBody responseBodyBody2 = responseExecute.body();
                listener.onErrorResponse(iCode2, strMessage2, (responseBodyBody2 == null || (bArrBytes = responseBodyBody2.bytes()) == null) ? null : new String(bArrBytes, Charsets.UTF_8));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(responseExecute, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(responseExecute, th2);
                throw th3;
            }
        }
    }
}
