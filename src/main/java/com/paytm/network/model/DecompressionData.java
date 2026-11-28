package com.paytm.network.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ2\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/paytm/network/model/DecompressionData;", "", "responseBody", "", "decompressionTime", "", "decompressedResponseSize", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getResponseBody", "()Ljava/lang/String;", "setResponseBody", "(Ljava/lang/String;)V", "getDecompressionTime", "()Ljava/lang/Long;", "setDecompressionTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getDecompressedResponseSize", "setDecompressedResponseSize", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/paytm/network/model/DecompressionData;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DecompressionData {
    private Long decompressedResponseSize;
    private Long decompressionTime;
    private String responseBody;

    public DecompressionData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DecompressionData copy$default(DecompressionData decompressionData, String str, Long l10, Long l11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = decompressionData.responseBody;
        }
        if ((i10 & 2) != 0) {
            l10 = decompressionData.decompressionTime;
        }
        if ((i10 & 4) != 0) {
            l11 = decompressionData.decompressedResponseSize;
        }
        return decompressionData.copy(str, l10, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResponseBody() {
        return this.responseBody;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getDecompressionTime() {
        return this.decompressionTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getDecompressedResponseSize() {
        return this.decompressedResponseSize;
    }

    public final DecompressionData copy(String responseBody, Long decompressionTime, Long decompressedResponseSize) {
        return new DecompressionData(responseBody, decompressionTime, decompressedResponseSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DecompressionData)) {
            return false;
        }
        DecompressionData decompressionData = (DecompressionData) other;
        return Intrinsics.areEqual(this.responseBody, decompressionData.responseBody) && Intrinsics.areEqual(this.decompressionTime, decompressionData.decompressionTime) && Intrinsics.areEqual(this.decompressedResponseSize, decompressionData.decompressedResponseSize);
    }

    public final Long getDecompressedResponseSize() {
        return this.decompressedResponseSize;
    }

    public final Long getDecompressionTime() {
        return this.decompressionTime;
    }

    public final String getResponseBody() {
        return this.responseBody;
    }

    public int hashCode() {
        String str = this.responseBody;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.decompressionTime;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.decompressedResponseSize;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    public final void setDecompressedResponseSize(Long l10) {
        this.decompressedResponseSize = l10;
    }

    public final void setDecompressionTime(Long l10) {
        this.decompressionTime = l10;
    }

    public final void setResponseBody(String str) {
        this.responseBody = str;
    }

    public String toString() {
        return "DecompressionData(responseBody=" + this.responseBody + ", decompressionTime=" + this.decompressionTime + ", decompressedResponseSize=" + this.decompressedResponseSize + ")";
    }

    public DecompressionData(String str, Long l10, Long l11) {
        this.responseBody = str;
        this.decompressionTime = l10;
        this.decompressedResponseSize = l11;
    }

    public /* synthetic */ DecompressionData(String str, Long l10, Long l11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? -1L : l10, (i10 & 4) != 0 ? -1L : l11);
    }
}
