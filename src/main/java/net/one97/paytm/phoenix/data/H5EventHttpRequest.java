package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jb\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0007HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00063"}, d2 = {"Lnet/one97/paytm/phoenix/data/H5EventHttpRequest;", "", "url", "", "method", "data", "timeout", "", SFMiYa.KEY_RESPONSE_TYPE, "responseCharset", "headers", "Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getMethod", "setMethod", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "getTimeout", "()Ljava/lang/Integer;", "setTimeout", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getResponseType", "setResponseType", "getResponseCharset", "setResponseCharset", "getHeaders", "()Lorg/json/JSONObject;", "setHeaders", "(Lorg/json/JSONObject;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)Lnet/one97/paytm/phoenix/data/H5EventHttpRequest;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class H5EventHttpRequest {
    public static final int $stable = 8;
    private Object data;
    private JSONObject headers;
    private String method;
    private String responseCharset;
    private String responseType;
    private Integer timeout;
    private String url;

    public H5EventHttpRequest(String str, String str2, Object obj, Integer num, String str3, String str4, JSONObject jSONObject) {
        this.url = str;
        this.method = str2;
        this.data = obj;
        this.timeout = num;
        this.responseType = str3;
        this.responseCharset = str4;
        this.headers = jSONObject;
    }

    public static /* synthetic */ H5EventHttpRequest copy$default(H5EventHttpRequest h5EventHttpRequest, String str, String str2, Object obj, Integer num, String str3, String str4, JSONObject jSONObject, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = h5EventHttpRequest.url;
        }
        if ((i10 & 2) != 0) {
            str2 = h5EventHttpRequest.method;
        }
        if ((i10 & 4) != 0) {
            obj = h5EventHttpRequest.data;
        }
        if ((i10 & 8) != 0) {
            num = h5EventHttpRequest.timeout;
        }
        if ((i10 & 16) != 0) {
            str3 = h5EventHttpRequest.responseType;
        }
        if ((i10 & 32) != 0) {
            str4 = h5EventHttpRequest.responseCharset;
        }
        if ((i10 & 64) != 0) {
            jSONObject = h5EventHttpRequest.headers;
        }
        String str5 = str4;
        JSONObject jSONObject2 = jSONObject;
        String str6 = str3;
        Object obj3 = obj;
        return h5EventHttpRequest.copy(str, str2, obj3, num, str6, str5, jSONObject2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResponseType() {
        return this.responseType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResponseCharset() {
        return this.responseCharset;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final JSONObject getHeaders() {
        return this.headers;
    }

    public final H5EventHttpRequest copy(String url, String method, Object data, Integer timeout, String responseType, String responseCharset, JSONObject headers) {
        return new H5EventHttpRequest(url, method, data, timeout, responseType, responseCharset, headers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof H5EventHttpRequest)) {
            return false;
        }
        H5EventHttpRequest h5EventHttpRequest = (H5EventHttpRequest) other;
        return Intrinsics.areEqual(this.url, h5EventHttpRequest.url) && Intrinsics.areEqual(this.method, h5EventHttpRequest.method) && Intrinsics.areEqual(this.data, h5EventHttpRequest.data) && Intrinsics.areEqual(this.timeout, h5EventHttpRequest.timeout) && Intrinsics.areEqual(this.responseType, h5EventHttpRequest.responseType) && Intrinsics.areEqual(this.responseCharset, h5EventHttpRequest.responseCharset) && Intrinsics.areEqual(this.headers, h5EventHttpRequest.headers);
    }

    public final Object getData() {
        return this.data;
    }

    public final JSONObject getHeaders() {
        return this.headers;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getResponseCharset() {
        return this.responseCharset;
    }

    public final String getResponseType() {
        return this.responseType;
    }

    public final Integer getTimeout() {
        return this.timeout;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.method;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.data;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num = this.timeout;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.responseType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.responseCharset;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        JSONObject jSONObject = this.headers;
        return iHashCode6 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final void setData(Object obj) {
        this.data = obj;
    }

    public final void setHeaders(JSONObject jSONObject) {
        this.headers = jSONObject;
    }

    public final void setMethod(String str) {
        this.method = str;
    }

    public final void setResponseCharset(String str) {
        this.responseCharset = str;
    }

    public final void setResponseType(String str) {
        this.responseType = str;
    }

    public final void setTimeout(Integer num) {
        this.timeout = num;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "H5EventHttpRequest(url=" + this.url + ", method=" + this.method + ", data=" + this.data + ", timeout=" + this.timeout + ", responseType=" + this.responseType + ", responseCharset=" + this.responseCharset + ", headers=" + this.headers + ")";
    }

    public /* synthetic */ H5EventHttpRequest(String str, String str2, Object obj, Integer num, String str3, String str4, JSONObject jSONObject, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? "GET" : str2, obj, (i10 & 8) != 0 ? 60 : num, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : jSONObject);
    }
}
