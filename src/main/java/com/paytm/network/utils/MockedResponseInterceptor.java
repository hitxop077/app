package com.paytm.network.utils;

import java.util.Map;
import kotlin.Metadata;
import okhttp3.Request;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J(\u0010\u0002\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0016\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\nH&¨\u0006\u000b"}, d2 = {"Lcom/paytm/network/utils/MockedResponseInterceptor;", "", "modifyRequest", "Lokhttp3/Request$Builder;", "request", "Lcom/android/volley/Request;", "builder", "", "url", "headerMap", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MockedResponseInterceptor {
    String modifyRequest(String url, Map<String, String> headerMap);

    Request.Builder modifyRequest(com.android.volley.Request<?> request, Request.Builder builder);
}
