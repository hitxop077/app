package com.paytm.network.utils;

import android.net.Uri;
import java.net.URI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Request;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J(\u0010\u0004\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0016\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\fH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u001a\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0007¨\u0006\u0014"}, d2 = {"Lcom/paytm/network/utils/MockedResponseInterceptorImpl;", "Lcom/paytm/network/utils/MockedResponseInterceptor;", "<init>", "()V", "modifyRequest", "Lokhttp3/Request$Builder;", "request", "Lcom/android/volley/Request;", "builder", "", "url", "headerMap", "", "getInterceptedUrl", "originalRequest", "Landroid/net/Uri;", "getInterceptedPath", "automationUri", "Ljava/net/URI;", "originalUriPath", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MockedResponseInterceptorImpl implements MockedResponseInterceptor {
    public final String getInterceptedPath(URI automationUri, String originalUriPath) {
        String strTrim;
        String strTrim2;
        Intrinsics.checkNotNullParameter(automationUri, "automationUri");
        StringBuilder sb2 = new StringBuilder();
        String path = automationUri.getPath();
        String str = "";
        if (path == null || (strTrim = StringsKt.trim(path, '/')) == null) {
            strTrim = "";
        }
        if (strTrim.length() > 0) {
            sb2.append('/');
            sb2.append(strTrim);
        }
        if (originalUriPath != null && (strTrim2 = StringsKt.trim(originalUriPath, '/')) != null) {
            str = strTrim2;
        }
        if (str.length() > 0) {
            sb2.append('/');
            sb2.append(str);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getInterceptedUrl(Uri originalRequest) {
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        URI uri = new URI(NetworkModule.getAutomationUrl());
        String interceptedPath = getInterceptedPath(uri, originalRequest.getPath());
        String scheme = uri.getScheme();
        String host = uri.getHost();
        URI uri2 = new URI(scheme, host != null ? StringsKt.trim(host, '/') : null, interceptedPath, originalRequest.getQuery(), null);
        uri2.toString();
        String string = uri2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.paytm.network.utils.MockedResponseInterceptor
    public Request.Builder modifyRequest(com.android.volley.Request<?> request, Request.Builder builder) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (!NetworkModule.isResponseIntercepted().booleanValue()) {
            return builder;
        }
        request.getUrl();
        Uri uri = Uri.parse(request.getUrl());
        Intrinsics.checkNotNull(uri);
        builder.url(getInterceptedUrl(uri));
        builder.addHeader("x-original-hostname", uri.getScheme() + "://" + uri.getHost());
        String automationId = NetworkModule.getAutomationId();
        Intrinsics.checkNotNullExpressionValue(automationId, "getAutomationId(...)");
        builder.addHeader("x-automation-id", automationId);
        uri.getHost();
        NetworkModule.getAutomationId();
        return builder;
    }

    @Override // com.paytm.network.utils.MockedResponseInterceptor
    public String modifyRequest(String url, Map<String, String> headerMap) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        if (!NetworkModule.isResponseIntercepted().booleanValue()) {
            return url;
        }
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNull(uri);
        String interceptedUrl = getInterceptedUrl(uri);
        headerMap.put("x-original-hostname", uri.getScheme() + "://" + uri.getHost());
        headerMap.put("x-automation-id", NetworkModule.getAutomationId());
        uri.getHost();
        NetworkModule.getAutomationId();
        return interceptedUrl;
    }
}
