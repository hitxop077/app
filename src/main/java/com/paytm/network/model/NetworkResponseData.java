package com.paytm.network.model;

import com.paytm.network.utils.PaytmNetworkConstants;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u000e\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\b\u0012\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00103\u001a\u00020\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\u001d\u00108\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000eHÆ\u0003J\u0017\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\u0011\u0010:\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\bHÆ\u0003J\t\u0010>\u001a\u00020\bHÆ\u0003J¶\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020\u0003HÖ\u0001J\t\u0010D\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R%\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\"\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0016\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010%R\u0011\u0010\u0017\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0011\u0010\u0018\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010%¨\u0006E"}, d2 = {"Lcom/paytm/network/model/NetworkResponseData;", "", "finishedReason", "", "statusCode", "data", "", "notModified", "", "networkTimeMs", "", "allHeaders", "Ljava/util/ArrayList;", "Lcom/paytm/network/model/Header;", "Lkotlin/collections/ArrayList;", "headers", "", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "protocol", "isEncoded", "wasCached", PaytmNetworkConstants.IS_REQUEST_SENT, "<init>", "(ILjava/lang/Integer;[BZJLjava/util/ArrayList;Ljava/util/Map;Ljava/lang/Exception;Ljava/lang/String;ZZZ)V", "getFinishedReason", "()I", "getStatusCode", "()Ljava/lang/Integer;", "setStatusCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getData", "()[B", "getNotModified", "()Z", "getNetworkTimeMs", "()J", "getAllHeaders", "()Ljava/util/ArrayList;", "getHeaders", "()Ljava/util/Map;", "getException", "()Ljava/lang/Exception;", "setException", "(Ljava/lang/Exception;)V", "getProtocol", "()Ljava/lang/String;", "getWasCached", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(ILjava/lang/Integer;[BZJLjava/util/ArrayList;Ljava/util/Map;Ljava/lang/Exception;Ljava/lang/String;ZZZ)Lcom/paytm/network/model/NetworkResponseData;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NetworkResponseData {
    private final ArrayList<Header> allHeaders;
    private final byte[] data;
    private Exception exception;
    private final int finishedReason;
    private final Map<String, String> headers;
    private final boolean isEncoded;
    private final boolean isRequestSent;
    private final long networkTimeMs;
    private final boolean notModified;
    private final String protocol;
    private Integer statusCode;
    private final boolean wasCached;

    public NetworkResponseData(int i10, Integer num, byte[] bArr, boolean z10, long j10, ArrayList<Header> arrayList, Map<String, String> map, Exception exc, String str, boolean z11, boolean z12, boolean z13) {
        this.finishedReason = i10;
        this.statusCode = num;
        this.data = bArr;
        this.notModified = z10;
        this.networkTimeMs = j10;
        this.allHeaders = arrayList;
        this.headers = map;
        this.exception = exc;
        this.protocol = str;
        this.isEncoded = z11;
        this.wasCached = z12;
        this.isRequestSent = z13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetworkResponseData copy$default(NetworkResponseData networkResponseData, int i10, Integer num, byte[] bArr, boolean z10, long j10, ArrayList arrayList, Map map, Exception exc, String str, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = networkResponseData.finishedReason;
        }
        return networkResponseData.copy(i10, (i11 & 2) != 0 ? networkResponseData.statusCode : num, (i11 & 4) != 0 ? networkResponseData.data : bArr, (i11 & 8) != 0 ? networkResponseData.notModified : z10, (i11 & 16) != 0 ? networkResponseData.networkTimeMs : j10, (i11 & 32) != 0 ? networkResponseData.allHeaders : arrayList, (i11 & 64) != 0 ? networkResponseData.headers : map, (i11 & 128) != 0 ? networkResponseData.exception : exc, (i11 & 256) != 0 ? networkResponseData.protocol : str, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? networkResponseData.isEncoded : z11, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? networkResponseData.wasCached : z12, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? networkResponseData.isRequestSent : z13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFinishedReason() {
        return this.finishedReason;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsEncoded() {
        return this.isEncoded;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getWasCached() {
        return this.wasCached;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsRequestSent() {
        return this.isRequestSent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNotModified() {
        return this.notModified;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getNetworkTimeMs() {
        return this.networkTimeMs;
    }

    public final ArrayList<Header> component6() {
        return this.allHeaders;
    }

    public final Map<String, String> component7() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProtocol() {
        return this.protocol;
    }

    public final NetworkResponseData copy(int finishedReason, Integer statusCode, byte[] data, boolean notModified, long networkTimeMs, ArrayList<Header> allHeaders, Map<String, String> headers, Exception exception, String protocol, boolean isEncoded, boolean wasCached, boolean isRequestSent) {
        return new NetworkResponseData(finishedReason, statusCode, data, notModified, networkTimeMs, allHeaders, headers, exception, protocol, isEncoded, wasCached, isRequestSent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkResponseData)) {
            return false;
        }
        NetworkResponseData networkResponseData = (NetworkResponseData) other;
        return this.finishedReason == networkResponseData.finishedReason && Intrinsics.areEqual(this.statusCode, networkResponseData.statusCode) && Intrinsics.areEqual(this.data, networkResponseData.data) && this.notModified == networkResponseData.notModified && this.networkTimeMs == networkResponseData.networkTimeMs && Intrinsics.areEqual(this.allHeaders, networkResponseData.allHeaders) && Intrinsics.areEqual(this.headers, networkResponseData.headers) && Intrinsics.areEqual(this.exception, networkResponseData.exception) && Intrinsics.areEqual(this.protocol, networkResponseData.protocol) && this.isEncoded == networkResponseData.isEncoded && this.wasCached == networkResponseData.wasCached && this.isRequestSent == networkResponseData.isRequestSent;
    }

    public final ArrayList<Header> getAllHeaders() {
        return this.allHeaders;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final Exception getException() {
        return this.exception;
    }

    public final int getFinishedReason() {
        return this.finishedReason;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final long getNetworkTimeMs() {
        return this.networkTimeMs;
    }

    public final boolean getNotModified() {
        return this.notModified;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final boolean getWasCached() {
        return this.wasCached;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.finishedReason) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        byte[] bArr = this.data;
        int iHashCode3 = (Long.hashCode(this.networkTimeMs) + ((Boolean.hashCode(this.notModified) + ((iHashCode2 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31)) * 31)) * 31;
        ArrayList<Header> arrayList = this.allHeaders;
        int iHashCode4 = (iHashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Map<String, String> map = this.headers;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Exception exc = this.exception;
        int iHashCode6 = (iHashCode5 + (exc == null ? 0 : exc.hashCode())) * 31;
        String str = this.protocol;
        return Boolean.hashCode(this.isRequestSent) + ((Boolean.hashCode(this.wasCached) + ((Boolean.hashCode(this.isEncoded) + ((iHashCode6 + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final boolean isEncoded() {
        return this.isEncoded;
    }

    public final boolean isRequestSent() {
        return this.isRequestSent;
    }

    public final void setException(Exception exc) {
        this.exception = exc;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public String toString() {
        return "NetworkResponseData(finishedReason=" + this.finishedReason + ", statusCode=" + this.statusCode + ", data=" + Arrays.toString(this.data) + ", notModified=" + this.notModified + ", networkTimeMs=" + this.networkTimeMs + ", allHeaders=" + this.allHeaders + ", headers=" + this.headers + ", exception=" + this.exception + ", protocol=" + this.protocol + ", isEncoded=" + this.isEncoded + ", wasCached=" + this.wasCached + ", isRequestSent=" + this.isRequestSent + ")";
    }
}
