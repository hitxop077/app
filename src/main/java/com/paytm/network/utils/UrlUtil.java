package com.paytm.network.utils;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Bv3FS;
import p497q7.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007J(\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0002J\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0005J\u0016\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0005J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u001c\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/paytm/network/utils/UrlUtil;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "constructUrl", "mUrl", "mPath", "mContext", "Landroid/content/Context;", "mRequestQueryParamsMap", "", "isDefaultParamsNeeded", "", "appendSimSubscriptionId", "populateRequestQueryParams", "", "uriBuilder", "Landroid/net/Uri$Builder;", "requestQueryMap", "isHTTPURLisAllowed", "isDebug", "url", "isValidAPIUrl", "isHttpDomainWhitelisted", "domainExistingList", "domains", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UrlUtil {
    public static final UrlUtil INSTANCE = new UrlUtil();
    private static final String TAG = "UrlUtil";

    private UrlUtil() {
    }

    private final boolean isHttpDomainWhitelisted(String url) {
        String lowerCase;
        List<String> httpWhitelistedDomains;
        String lowerCase2;
        String string;
        String host;
        Uri uri = Uri.parse(url);
        if (uri == null || (host = uri.getHost()) == null) {
            lowerCase = null;
        } else {
            lowerCase = host.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase == null || lowerCase.length() == 0 || (httpWhitelistedDomains = NetworkModule.getHttpWhitelistedDomains()) == null) {
            return false;
        }
        for (String str : httpWhitelistedDomains) {
            if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
                lowerCase2 = null;
            } else {
                lowerCase2 = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            }
            if (lowerCase2 != null && lowerCase2.length() != 0) {
                if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                    return true;
                }
                if (StringsKt.endsWith$default(lowerCase, "." + lowerCase2, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void populateRequestQueryParams(Uri.Builder uriBuilder, Map<String, String> requestQueryMap) {
        if (uriBuilder == null) {
            return;
        }
        uriBuilder.clearQuery();
        if (requestQueryMap != null) {
            for (String str : requestQueryMap.keySet()) {
                uriBuilder.appendQueryParameter(str, requestQueryMap.get(str));
            }
        }
    }

    public final String constructUrl(String mUrl, String mPath, Context mContext, Map<String, String> mRequestQueryParamsMap, boolean isDefaultParamsNeeded, boolean appendSimSubscriptionId) {
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        try {
            HashMap map = new HashMap();
            if (isDefaultParamsNeeded) {
                Map<? extends String, ? extends String> mapDUI84 = Bv3FS.dUI84(mContext, false);
                Objects.toString(mapDUI84);
                Intrinsics.checkNotNull(mapDUI84);
                map.putAll(mapDUI84);
            }
            if (appendSimSubscriptionId) {
                map.put("simSubscriptionId", XR9Xco.eszJ2B0a.osx7Pl0E(mContext));
            }
            if (mRequestQueryParamsMap != null) {
                map.putAll(mRequestQueryParamsMap);
            }
            Uri uri = Uri.parse(mUrl);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            HashMap map2 = new HashMap();
            for (String str : queryParameterNames) {
                map2.put(str, uri.getQueryParameter(str));
            }
            HashMap<String, String> mapDecodeQueryParamMap = CJRCommonNetworkUtils.decodeQueryParamMap(map2);
            Intrinsics.checkNotNullExpressionValue(mapDecodeQueryParamMap, "decodeQueryParamMap(...)");
            map.putAll(mapDecodeQueryParamMap);
            Uri.Builder builderBuildUpon = Uri.parse(mUrl).buildUpon();
            populateRequestQueryParams(builderBuildUpon, map);
            if (mPath != null) {
                builderBuildUpon.appendEncodedPath(mPath);
            }
            return builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final boolean domainExistingList(String url, List<String> domains) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(domains, "domains");
        Iterator<String> it2 = domains.iterator();
        while (it2.hasNext()) {
            if (StringsKt.contains$default((CharSequence) url, (CharSequence) it2.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isHTTPURLisAllowed(boolean isDebug, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return isDebug || !URLUtil.isHttpUrl(url);
    }

    public final boolean isValidAPIUrl(boolean isDebug, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (URLUtil.isValidUrl(url)) {
            if (isDebug) {
                return true;
            }
            if (!isDebug && !URLUtil.isHttpUrl(url)) {
                return true;
            }
            if (!isDebug && URLUtil.isHttpUrl(url) && isHttpDomainWhitelisted(url)) {
                return true;
            }
        }
        return false;
    }
}
