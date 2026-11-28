package com.paytm.network.utils;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.network.model.Header;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.CronetProvider;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b2\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000e\u0018\u00010\rJ\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eJ6\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u00132\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000e\u0018\u00010\rJ6\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00132\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000e\u0018\u00010\rJ\u0015\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bJ\u0015\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/paytm/network/utils/CronetUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "mGson", "Lcom/google/gson/Gson;", "getMGson", "()Lcom/google/gson/Gson;", "generateHeadersAsKeyValueMap", "", "responseHeaders", "", "", "generateHeadersListAsKeyValueMap", "Lcom/paytm/network/model/Header;", "getNetworkHeaderAsList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "allHeaders", "getNetworkVolleyHeaderAsList", "Lcom/android/volley/Header;", "isCronetProviderAvailable", "", "context", "Landroid/content/Context;", "isCronetProviderAvailable$networkmodule_release", "getAvailableCronetProviders", "getAvailableCronetProviders$networkmodule_release", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetUtils {
    private static final String TAG = "CronetUtils";
    public static final CronetUtils INSTANCE = new CronetUtils();
    private static final Gson mGson = new Gson();

    private CronetUtils() {
    }

    public final Map<String, String> generateHeadersAsKeyValueMap(Map<String, ? extends List<String>> responseHeaders) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (responseHeaders != null) {
            for (Map.Entry<String, ? extends List<String>> entry : responseHeaders.entrySet()) {
                String key = entry.getKey();
                int size = entry.getValue().size();
                List<String> value = entry.getValue();
                linkedHashMap.put(key, size == 1 ? value.get(0) : value.toString());
            }
        }
        return linkedHashMap;
    }

    public final Map<String, String> generateHeadersListAsKeyValueMap(List<Header> responseHeaders) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (responseHeaders != null) {
            for (Header header : responseHeaders) {
                linkedHashMap.put(header.getName(), header.getValue());
            }
        }
        return linkedHashMap;
    }

    public final String getAvailableCronetProviders$networkmodule_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        for (CronetProvider cronetProvider : CronetProvider.getAllProviders(context)) {
            str = str + "{" + cronetProvider.getName() + "|" + cronetProvider.getVersion() + "|" + cronetProvider.isEnabled() + "}";
            cronetProvider.getName();
            cronetProvider.getVersion();
            cronetProvider.isEnabled();
        }
        return str;
    }

    public final Gson getMGson() {
        return mGson;
    }

    public final ArrayList<Header> getNetworkHeaderAsList(Map<String, ? extends List<String>> allHeaders) {
        if (allHeaders == null) {
            return new ArrayList<>();
        }
        ArrayList<Header> arrayList = new ArrayList<>(allHeaders.size());
        for (Map.Entry<String, ? extends List<String>> entry : allHeaders.entrySet()) {
            String key = entry.getKey();
            int size = entry.getValue().size();
            List<String> value = entry.getValue();
            arrayList.add(new Header(key, size == 1 ? value.get(0) : value.toString()));
        }
        return arrayList;
    }

    public final ArrayList<com.android.volley.Header> getNetworkVolleyHeaderAsList(Map<String, ? extends List<String>> allHeaders) {
        if (allHeaders == null) {
            return new ArrayList<>();
        }
        ArrayList<com.android.volley.Header> arrayList = new ArrayList<>(allHeaders.size());
        for (Map.Entry<String, ? extends List<String>> entry : allHeaders.entrySet()) {
            String key = entry.getKey();
            int size = entry.getValue().size();
            List<String> value = entry.getValue();
            arrayList.add(new com.android.volley.Header(key, size == 1 ? value.get(0) : value.toString()));
        }
        return arrayList;
    }

    public final boolean isCronetProviderAvailable$networkmodule_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        for (CronetProvider cronetProvider : CronetProvider.getAllProviders(context)) {
            if ((!Intrinsics.areEqual(cronetProvider.getName(), CronetProvider.PROVIDER_NAME_FALLBACK)) & cronetProvider.isEnabled()) {
                return true;
            }
        }
        return false;
    }
}
