package com.paytm.network.errorlogging;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\t\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\n\u0012\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\b\u0010\"\u001a\u00020\u0003H\u0016J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010)\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\nHÆ\u0003J\u0013\u0010*\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\nHÆ\u0003Jy\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\t\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\nHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R$\u0010\t\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001f¨\u00061"}, d2 = {"Lcom/paytm/network/errorlogging/UriDetail;", "", "responsetime", "", "responseSize", "uri", "httpcode", "responsemsg", "exception", "requestHeaders", "", "responseHeader", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getResponsetime", "()Ljava/lang/String;", "setResponsetime", "(Ljava/lang/String;)V", "getResponseSize", "setResponseSize", "getUri", "setUri", "getHttpcode", "setHttpcode", "getResponsemsg", "setResponsemsg", "getException", "setException", "getRequestHeaders", "()Ljava/util/Map;", "setRequestHeaders", "(Ljava/util/Map;)V", "getResponseHeader", "setResponseHeader", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UriDetail {
    private String exception;
    private String httpcode;
    private Map<?, ?> requestHeaders;
    private Map<?, ?> responseHeader;
    private String responseSize;
    private String responsemsg;
    private String responsetime;
    private String uri;

    public UriDetail() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UriDetail copy$default(UriDetail uriDetail, String str, String str2, String str3, String str4, String str5, String str6, Map map, Map map2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = uriDetail.responsetime;
        }
        if ((i10 & 2) != 0) {
            str2 = uriDetail.responseSize;
        }
        if ((i10 & 4) != 0) {
            str3 = uriDetail.uri;
        }
        if ((i10 & 8) != 0) {
            str4 = uriDetail.httpcode;
        }
        if ((i10 & 16) != 0) {
            str5 = uriDetail.responsemsg;
        }
        if ((i10 & 32) != 0) {
            str6 = uriDetail.exception;
        }
        if ((i10 & 64) != 0) {
            map = uriDetail.requestHeaders;
        }
        if ((i10 & 128) != 0) {
            map2 = uriDetail.responseHeader;
        }
        Map map3 = map;
        Map map4 = map2;
        String str7 = str5;
        String str8 = str6;
        return uriDetail.copy(str, str2, str3, str4, str7, str8, map3, map4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResponsetime() {
        return this.responsetime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponseSize() {
        return this.responseSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHttpcode() {
        return this.httpcode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResponsemsg() {
        return this.responsemsg;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getException() {
        return this.exception;
    }

    public final Map<?, ?> component7() {
        return this.requestHeaders;
    }

    public final Map<?, ?> component8() {
        return this.responseHeader;
    }

    public final UriDetail copy(String responsetime, String responseSize, String uri, String httpcode, String responsemsg, String exception, Map<?, ?> requestHeaders, Map<?, ?> responseHeader) {
        return new UriDetail(responsetime, responseSize, uri, httpcode, responsemsg, exception, requestHeaders, responseHeader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UriDetail)) {
            return false;
        }
        UriDetail uriDetail = (UriDetail) other;
        return Intrinsics.areEqual(this.responsetime, uriDetail.responsetime) && Intrinsics.areEqual(this.responseSize, uriDetail.responseSize) && Intrinsics.areEqual(this.uri, uriDetail.uri) && Intrinsics.areEqual(this.httpcode, uriDetail.httpcode) && Intrinsics.areEqual(this.responsemsg, uriDetail.responsemsg) && Intrinsics.areEqual(this.exception, uriDetail.exception) && Intrinsics.areEqual(this.requestHeaders, uriDetail.requestHeaders) && Intrinsics.areEqual(this.responseHeader, uriDetail.responseHeader);
    }

    public final String getException() {
        return this.exception;
    }

    public final String getHttpcode() {
        return this.httpcode;
    }

    public final Map<?, ?> getRequestHeaders() {
        return this.requestHeaders;
    }

    public final Map<?, ?> getResponseHeader() {
        return this.responseHeader;
    }

    public final String getResponseSize() {
        return this.responseSize;
    }

    public final String getResponsemsg() {
        return this.responsemsg;
    }

    public final String getResponsetime() {
        return this.responsetime;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        String str = this.responsetime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.responseSize;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uri;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.httpcode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.responsemsg;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.exception;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map<?, ?> map = this.requestHeaders;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        Map<?, ?> map2 = this.responseHeader;
        return iHashCode7 + (map2 != null ? map2.hashCode() : 0);
    }

    public final void setException(String str) {
        this.exception = str;
    }

    public final void setHttpcode(String str) {
        this.httpcode = str;
    }

    public final void setRequestHeaders(Map<?, ?> map) {
        this.requestHeaders = map;
    }

    public final void setResponseHeader(Map<?, ?> map) {
        this.responseHeader = map;
    }

    public final void setResponseSize(String str) {
        this.responseSize = str;
    }

    public final void setResponsemsg(String str) {
        this.responsemsg = str;
    }

    public final void setResponsetime(String str) {
        this.responsetime = str;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public String toString() {
        return "uriDetail{responsetime='" + this.responsetime + "', responseSize='" + this.responseSize + "', uri='" + this.uri + "', httpcode='" + this.httpcode + "', responsemsg='" + this.responsemsg + "', exception='" + this.exception + "', requestHeaders=" + this.requestHeaders + ", responseHeader=" + this.responseHeader + "}";
    }

    public UriDetail(String str, String str2, String str3, String str4, String str5, String str6, Map<?, ?> map, Map<?, ?> map2) {
        this.responsetime = str;
        this.responseSize = str2;
        this.uri = str3;
        this.httpcode = str4;
        this.responsemsg = str5;
        this.exception = str6;
        this.requestHeaders = map;
        this.responseHeader = map2;
    }

    public /* synthetic */ UriDetail(String str, String str2, String str3, String str4, String str5, String str6, Map map, Map map2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : map, (i10 & 128) != 0 ? null : map2);
    }
}
