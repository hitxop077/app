package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jr\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;", "", "url", "", "httpMethod", "headers", "", "queryParams", ScanNPayPaymentsConstants.BODY, "Lkotlinx/serialization/json/JsonElement;", "timeoutMs", "", "responsePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlinx/serialization/json/JsonElement;Ljava/lang/Long;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getHttpMethod", "getHeaders", "()Ljava/util/Map;", "getQueryParams", "getBody", "()Lkotlinx/serialization/json/JsonElement;", "getTimeoutMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getResponsePath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlinx/serialization/json/JsonElement;Ljava/lang/Long;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ApiRequestConfig {
    public static final int $stable = 8;
    private final JsonElement body;
    private final Map<String, String> headers;
    private final String httpMethod;
    private final Map<String, String> queryParams;
    private final String responsePath;
    private final Long timeoutMs;
    private final String url;

    public ApiRequestConfig(String url, String httpMethod, Map<String, String> headers, Map<String, String> queryParams, JsonElement jsonElement, Long l10, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(httpMethod, "httpMethod");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        this.url = url;
        this.httpMethod = httpMethod;
        this.headers = headers;
        this.queryParams = queryParams;
        this.body = jsonElement;
        this.timeoutMs = l10;
        this.responsePath = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiRequestConfig copy$default(ApiRequestConfig apiRequestConfig, String str, String str2, Map map, Map map2, JsonElement jsonElement, Long l10, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = apiRequestConfig.url;
        }
        if ((i10 & 2) != 0) {
            str2 = apiRequestConfig.httpMethod;
        }
        if ((i10 & 4) != 0) {
            map = apiRequestConfig.headers;
        }
        if ((i10 & 8) != 0) {
            map2 = apiRequestConfig.queryParams;
        }
        if ((i10 & 16) != 0) {
            jsonElement = apiRequestConfig.body;
        }
        if ((i10 & 32) != 0) {
            l10 = apiRequestConfig.timeoutMs;
        }
        if ((i10 & 64) != 0) {
            str3 = apiRequestConfig.responsePath;
        }
        Long l11 = l10;
        String str4 = str3;
        JsonElement jsonElement2 = jsonElement;
        Map map3 = map;
        return apiRequestConfig.copy(str, str2, map3, map2, jsonElement2, l11, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHttpMethod() {
        return this.httpMethod;
    }

    public final Map<String, String> component3() {
        return this.headers;
    }

    public final Map<String, String> component4() {
        return this.queryParams;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final JsonElement getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResponsePath() {
        return this.responsePath;
    }

    public final ApiRequestConfig copy(String url, String httpMethod, Map<String, String> headers, Map<String, String> queryParams, JsonElement body, Long timeoutMs, String responsePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(httpMethod, "httpMethod");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        return new ApiRequestConfig(url, httpMethod, headers, queryParams, body, timeoutMs, responsePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiRequestConfig)) {
            return false;
        }
        ApiRequestConfig apiRequestConfig = (ApiRequestConfig) other;
        return Intrinsics.areEqual(this.url, apiRequestConfig.url) && Intrinsics.areEqual(this.httpMethod, apiRequestConfig.httpMethod) && Intrinsics.areEqual(this.headers, apiRequestConfig.headers) && Intrinsics.areEqual(this.queryParams, apiRequestConfig.queryParams) && Intrinsics.areEqual(this.body, apiRequestConfig.body) && Intrinsics.areEqual(this.timeoutMs, apiRequestConfig.timeoutMs) && Intrinsics.areEqual(this.responsePath, apiRequestConfig.responsePath);
    }

    public final JsonElement getBody() {
        return this.body;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getHttpMethod() {
        return this.httpMethod;
    }

    public final Map<String, String> getQueryParams() {
        return this.queryParams;
    }

    public final String getResponsePath() {
        return this.responsePath;
    }

    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((((this.url.hashCode() * 31) + this.httpMethod.hashCode()) * 31) + this.headers.hashCode()) * 31) + this.queryParams.hashCode()) * 31;
        JsonElement jsonElement = this.body;
        int iHashCode2 = (iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        Long l10 = this.timeoutMs;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.responsePath;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ApiRequestConfig(url=" + this.url + ", httpMethod=" + this.httpMethod + ", headers=" + this.headers + ", queryParams=" + this.queryParams + ", body=" + this.body + ", timeoutMs=" + this.timeoutMs + ", responsePath=" + this.responsePath + ")";
    }

    public /* synthetic */ ApiRequestConfig(String str, String str2, Map map, Map map2, JsonElement jsonElement, Long l10, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? "GET" : str2, (i10 & 4) != 0 ? MapsKt.emptyMap() : map, (i10 & 8) != 0 ? MapsKt.emptyMap() : map2, (i10 & 16) != 0 ? null : jsonElement, (i10 & 32) != 0 ? null : l10, (i10 & 64) != 0 ? null : str3);
    }
}
