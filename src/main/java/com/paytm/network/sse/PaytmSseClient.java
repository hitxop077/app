package com.paytm.network.sse;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jb\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\u0011"}, d2 = {"Lcom/paytm/network/sse/PaytmSseClient;", "", "<init>", "()V", "create", "Lcom/paytm/network/sse/PaytmSseConnection;", "url", "", "headers", "", "keepAliveSec", "", "queryParams", "defaultParamsNeeded", "", "defaultHeadersNeeded", p497q7.SFMiYa.SUBSCRIPTION_ID, "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmSseClient {
    public static final PaytmSseClient INSTANCE = new PaytmSseClient();

    private PaytmSseClient() {
    }

    @JvmStatic
    public static final PaytmSseConnection create(String url, Map<String, String> headers, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return create$default(url, headers, i10, null, false, false, null, 120, null);
    }

    public static /* synthetic */ PaytmSseConnection create$default(String str, Map map, int i10, Map map2, boolean z10, boolean z11, String str2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            map2 = MapsKt.emptyMap();
        }
        Map map3 = map2;
        boolean z12 = (i11 & 16) != 0 ? true : z10;
        boolean z13 = (i11 & 32) != 0 ? true : z11;
        if ((i11 & 64) != 0) {
            str2 = null;
        }
        return create(str, map, i10, map3, z12, z13, str2);
    }

    @JvmStatic
    public static final PaytmSseConnection create(String url, Map<String, String> headers, int i10, Map<String, String> queryParams) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        return create$default(url, headers, i10, queryParams, false, false, null, 112, null);
    }

    @JvmStatic
    public static final PaytmSseConnection create(String url, Map<String, String> headers, int i10, Map<String, String> queryParams, boolean z10) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        return create$default(url, headers, i10, queryParams, z10, false, null, 96, null);
    }

    @JvmStatic
    public static final PaytmSseConnection create(String url, Map<String, String> headers, int i10, Map<String, String> queryParams, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        return create$default(url, headers, i10, queryParams, z10, z11, null, 64, null);
    }

    @JvmStatic
    public static final PaytmSseConnection create(String url, Map<String, String> headers, int keepAliveSec, Map<String, String> queryParams, boolean defaultParamsNeeded, boolean defaultHeadersNeeded, String subscriptionId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        if (StringsKt.isBlank(url)) {
            throw new IllegalArgumentException("url must not be blank");
        }
        if (keepAliveSec > 0) {
            return new SseConnectionImpl(url, headers, keepAliveSec, queryParams, defaultParamsNeeded, defaultHeadersNeeded, subscriptionId, null, null, null, null, null, null, null, null, null, 0, 0, 0L, null, 1048448, null);
        }
        throw new IllegalArgumentException(("keepAliveSec must be > 0 (got " + keepAliveSec + ")").toString());
    }
}
