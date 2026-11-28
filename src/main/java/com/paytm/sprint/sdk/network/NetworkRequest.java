package com.paytm.sprint.sdk.network;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+Bg\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001a\u001a\u00020\u001bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u0015\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003Ju\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014¨\u0006,"}, d2 = {"Lcom/paytm/sprint/sdk/network/NetworkRequest;", "", "url", "", "method", "Lcom/paytm/sprint/sdk/network/HttpMethod;", "headers", "", "queryParams", ScanNPayPaymentsConstants.BODY, "timeout", "", "metadata", "<init>", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/network/HttpMethod;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;JLjava/util/Map;)V", "getUrl", "()Ljava/lang/String;", "getMethod", "()Lcom/paytm/sprint/sdk/network/HttpMethod;", "getHeaders", "()Ljava/util/Map;", "getQueryParams", "getBody", "getTimeout", "()J", "getMetadata", "toBuilder", "Lcom/paytm/sprint/sdk/network/NetworkRequest$Builder;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Builder", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NetworkRequest {
    private final String body;
    private final Map<String, String> headers;
    private final Map<String, Object> metadata;
    private final HttpMethod method;
    private final Map<String, String> queryParams;
    private final long timeout;
    private final String url;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u001a\u0010\b\u001a\u00020\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012J\u0016\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u001a\u0010\n\u001a\u00020\u00002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0001J\u001a\u0010\u000e\u001a\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0012J\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/paytm/sprint/sdk/network/NetworkRequest$Builder;", "", "<init>", "()V", "url", "", "method", "Lcom/paytm/sprint/sdk/network/HttpMethod;", "headers", "", "queryParams", ScanNPayPaymentsConstants.BODY, "timeout", "", "metadata", SFAsyncDataSourceManager.DESTINATION_HEADER, "key", "value", "", "queryParam", "params", "ms", "build", "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private String body;
        private String url = "";
        private HttpMethod method = HttpMethod.GET;
        private Map<String, String> headers = new LinkedHashMap();
        private Map<String, String> queryParams = new LinkedHashMap();
        private long timeout = 30000;
        private Map<String, Object> metadata = new LinkedHashMap();

        public final Builder body(String body) {
            this.body = body;
            return this;
        }

        public final NetworkRequest build() {
            if (this.url.length() > 0) {
                return new NetworkRequest(this.url, this.method, MapsKt.toMap(this.headers), MapsKt.toMap(this.queryParams), this.body, this.timeout, MapsKt.toMap(this.metadata), null);
            }
            throw new IllegalArgumentException("URL must not be empty");
        }

        public final Builder header(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.put(key, value);
            return this;
        }

        public final Builder headers(Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers.putAll(headers);
            return this;
        }

        public final Builder metadata(String key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.metadata.put(key, value);
            return this;
        }

        public final Builder method(HttpMethod method) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.method = method;
            return this;
        }

        public final Builder queryParam(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.queryParams.put(key, value);
            return this;
        }

        public final Builder queryParams(Map<String, String> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.queryParams.putAll(params);
            return this;
        }

        public final Builder timeout(long ms2) {
            this.timeout = ms2;
            return this;
        }

        public final Builder url(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            return this;
        }

        public final Builder metadata(Map<String, ? extends Object> metadata) {
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            this.metadata.putAll(metadata);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000bJ.\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000b¨\u0006\u000e"}, d2 = {"Lcom/paytm/sprint/sdk/network/NetworkRequest$Companion;", "", "<init>", "()V", "builder", "Lcom/paytm/sprint/sdk/network/NetworkRequest$Builder;", CJRConstants.KEY_ACTION_GET, "Lcom/paytm/sprint/sdk/network/NetworkRequest;", "url", "", "headers", "", "post", ScanNPayPaymentsConstants.BODY, "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NetworkRequest get$default(Companion companion, String str, Map map, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.get(str, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NetworkRequest post$default(Companion companion, String str, String str2, Map map, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.post(str, str2, map);
        }

        public final Builder builder() {
            return new Builder();
        }

        public final NetworkRequest get(String url, Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Builder().url(url).method(HttpMethod.GET).headers(headers).build();
        }

        public final NetworkRequest post(String url, String body, Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Builder().url(url).method(HttpMethod.POST).body(body).headers(headers).build();
        }

        private Companion() {
        }
    }

    public /* synthetic */ NetworkRequest(String str, HttpMethod httpMethod, Map map, Map map2, String str2, long j10, Map map3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, httpMethod, map, map2, str2, j10, map3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetworkRequest copy$default(NetworkRequest networkRequest, String str, HttpMethod httpMethod, Map map, Map map2, String str2, long j10, Map map3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = networkRequest.url;
        }
        if ((i10 & 2) != 0) {
            httpMethod = networkRequest.method;
        }
        if ((i10 & 4) != 0) {
            map = networkRequest.headers;
        }
        if ((i10 & 8) != 0) {
            map2 = networkRequest.queryParams;
        }
        if ((i10 & 16) != 0) {
            str2 = networkRequest.body;
        }
        if ((i10 & 32) != 0) {
            j10 = networkRequest.timeout;
        }
        if ((i10 & 64) != 0) {
            map3 = networkRequest.metadata;
        }
        Map map4 = map3;
        long j11 = j10;
        String str3 = str2;
        Map map5 = map;
        return networkRequest.copy(str, httpMethod, map5, map2, str3, j11, map4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HttpMethod getMethod() {
        return this.method;
    }

    public final Map<String, String> component3() {
        return this.headers;
    }

    public final Map<String, String> component4() {
        return this.queryParams;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTimeout() {
        return this.timeout;
    }

    public final Map<String, Object> component7() {
        return this.metadata;
    }

    public final NetworkRequest copy(String url, HttpMethod method, Map<String, String> headers, Map<String, String> queryParams, String body, long timeout, Map<String, ? extends Object> metadata) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new NetworkRequest(url, method, headers, queryParams, body, timeout, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkRequest)) {
            return false;
        }
        NetworkRequest networkRequest = (NetworkRequest) other;
        return Intrinsics.areEqual(this.url, networkRequest.url) && this.method == networkRequest.method && Intrinsics.areEqual(this.headers, networkRequest.headers) && Intrinsics.areEqual(this.queryParams, networkRequest.queryParams) && Intrinsics.areEqual(this.body, networkRequest.body) && this.timeout == networkRequest.timeout && Intrinsics.areEqual(this.metadata, networkRequest.metadata);
    }

    public final String getBody() {
        return this.body;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final Map<String, Object> getMetadata() {
        return this.metadata;
    }

    public final HttpMethod getMethod() {
        return this.method;
    }

    public final Map<String, String> getQueryParams() {
        return this.queryParams;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((((this.url.hashCode() * 31) + this.method.hashCode()) * 31) + this.headers.hashCode()) * 31) + this.queryParams.hashCode()) * 31;
        String str = this.body;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.timeout)) * 31) + this.metadata.hashCode();
    }

    public final Builder toBuilder() {
        return new Builder().url(this.url).method(this.method).headers(this.headers).queryParams(this.queryParams).body(this.body).timeout(this.timeout).metadata(this.metadata);
    }

    private NetworkRequest(String str, HttpMethod httpMethod, Map<String, String> map, Map<String, String> map2, String str2, long j10, Map<String, ? extends Object> map3) {
        this.url = str;
        this.method = httpMethod;
        this.headers = map;
        this.queryParams = map2;
        this.body = str2;
        this.timeout = j10;
        this.metadata = map3;
    }

    public String toString() {
        return aOrlEQzSQza.LbH + this.url + ", method=" + this.method + ", headers=" + this.headers + ", queryParams=" + this.queryParams + ", body=" + this.body + ", timeout=" + this.timeout + ", metadata=" + this.metadata + ")";
    }
}
