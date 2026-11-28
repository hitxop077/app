package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003Ja\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010%\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/NetworkCycleResult;", "", "layoutJson", "", "dataJson", "layoutFailed", "", "dataFailed", "success", "durationMs", "", "layoutErrorType", "Lcom/paytm/sprint/sdk/NetworkErrorType;", "dataErrorType", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZJLcom/paytm/sprint/sdk/NetworkErrorType;Lcom/paytm/sprint/sdk/NetworkErrorType;)V", "getLayoutJson", "()Ljava/lang/String;", "getDataJson", "getLayoutFailed", "()Z", "getDataFailed", "getSuccess", "getDurationMs", "()J", "getLayoutErrorType", "()Lcom/paytm/sprint/sdk/NetworkErrorType;", "getDataErrorType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NetworkCycleResult {
    public static final int $stable = 0;
    private final NetworkErrorType dataErrorType;
    private final boolean dataFailed;
    private final String dataJson;
    private final long durationMs;
    private final NetworkErrorType layoutErrorType;
    private final boolean layoutFailed;
    private final String layoutJson;
    private final boolean success;

    public NetworkCycleResult(String str, String str2, boolean z10, boolean z11, boolean z12, long j10, NetworkErrorType networkErrorType, NetworkErrorType networkErrorType2) {
        this.layoutJson = str;
        this.dataJson = str2;
        this.layoutFailed = z10;
        this.dataFailed = z11;
        this.success = z12;
        this.durationMs = j10;
        this.layoutErrorType = networkErrorType;
        this.dataErrorType = networkErrorType2;
    }

    public static /* synthetic */ NetworkCycleResult copy$default(NetworkCycleResult networkCycleResult, String str, String str2, boolean z10, boolean z11, boolean z12, long j10, NetworkErrorType networkErrorType, NetworkErrorType networkErrorType2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = networkCycleResult.layoutJson;
        }
        if ((i10 & 2) != 0) {
            str2 = networkCycleResult.dataJson;
        }
        if ((i10 & 4) != 0) {
            z10 = networkCycleResult.layoutFailed;
        }
        if ((i10 & 8) != 0) {
            z11 = networkCycleResult.dataFailed;
        }
        if ((i10 & 16) != 0) {
            z12 = networkCycleResult.success;
        }
        if ((i10 & 32) != 0) {
            j10 = networkCycleResult.durationMs;
        }
        if ((i10 & 64) != 0) {
            networkErrorType = networkCycleResult.layoutErrorType;
        }
        if ((i10 & 128) != 0) {
            networkErrorType2 = networkCycleResult.dataErrorType;
        }
        long j11 = j10;
        boolean z13 = z11;
        boolean z14 = z12;
        boolean z15 = z10;
        return networkCycleResult.copy(str, str2, z15, z13, z14, j11, networkErrorType, networkErrorType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLayoutJson() {
        return this.layoutJson;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDataJson() {
        return this.dataJson;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLayoutFailed() {
        return this.layoutFailed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDataFailed() {
        return this.dataFailed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final NetworkErrorType getLayoutErrorType() {
        return this.layoutErrorType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final NetworkErrorType getDataErrorType() {
        return this.dataErrorType;
    }

    public final NetworkCycleResult copy(String layoutJson, String dataJson, boolean layoutFailed, boolean dataFailed, boolean success, long durationMs, NetworkErrorType layoutErrorType, NetworkErrorType dataErrorType) {
        return new NetworkCycleResult(layoutJson, dataJson, layoutFailed, dataFailed, success, durationMs, layoutErrorType, dataErrorType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkCycleResult)) {
            return false;
        }
        NetworkCycleResult networkCycleResult = (NetworkCycleResult) other;
        return Intrinsics.areEqual(this.layoutJson, networkCycleResult.layoutJson) && Intrinsics.areEqual(this.dataJson, networkCycleResult.dataJson) && this.layoutFailed == networkCycleResult.layoutFailed && this.dataFailed == networkCycleResult.dataFailed && this.success == networkCycleResult.success && this.durationMs == networkCycleResult.durationMs && this.layoutErrorType == networkCycleResult.layoutErrorType && this.dataErrorType == networkCycleResult.dataErrorType;
    }

    public final NetworkErrorType getDataErrorType() {
        return this.dataErrorType;
    }

    public final boolean getDataFailed() {
        return this.dataFailed;
    }

    public final String getDataJson() {
        return this.dataJson;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final NetworkErrorType getLayoutErrorType() {
        return this.layoutErrorType;
    }

    public final boolean getLayoutFailed() {
        return this.layoutFailed;
    }

    public final String getLayoutJson() {
        return this.layoutJson;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        String str = this.layoutJson;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dataJson;
        int iHashCode2 = (((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.layoutFailed)) * 31) + Boolean.hashCode(this.dataFailed)) * 31) + Boolean.hashCode(this.success)) * 31) + Long.hashCode(this.durationMs)) * 31;
        NetworkErrorType networkErrorType = this.layoutErrorType;
        int iHashCode3 = (iHashCode2 + (networkErrorType == null ? 0 : networkErrorType.hashCode())) * 31;
        NetworkErrorType networkErrorType2 = this.dataErrorType;
        return iHashCode3 + (networkErrorType2 != null ? networkErrorType2.hashCode() : 0);
    }

    public String toString() {
        return "NetworkCycleResult(layoutJson=" + this.layoutJson + ", dataJson=" + this.dataJson + ", layoutFailed=" + this.layoutFailed + ", dataFailed=" + this.dataFailed + ", success=" + this.success + ", durationMs=" + this.durationMs + ", layoutErrorType=" + this.layoutErrorType + ", dataErrorType=" + this.dataErrorType + ")";
    }

    public /* synthetic */ NetworkCycleResult(String str, String str2, boolean z10, boolean z11, boolean z12, long j10, NetworkErrorType networkErrorType, NetworkErrorType networkErrorType2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z10, z11, z12, j10, (i10 & 64) != 0 ? null : networkErrorType, (i10 & 128) != 0 ? null : networkErrorType2);
    }
}
