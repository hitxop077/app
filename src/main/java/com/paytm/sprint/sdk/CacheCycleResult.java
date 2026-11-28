package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.cache.CacheType;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003Ja\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/CacheCycleResult;", "", "layoutJson", "", "dataJson", p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, "Lcom/paytm/sprint/sdk/cache/CacheType;", "dataType", "layoutFailed", "", "dataFailed", "success", "durationMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/cache/CacheType;Lcom/paytm/sprint/sdk/cache/CacheType;ZZZJ)V", "getLayoutJson", "()Ljava/lang/String;", "getDataJson", "getLayoutType", "()Lcom/paytm/sprint/sdk/cache/CacheType;", "getDataType", "getLayoutFailed", "()Z", "getDataFailed", "getSuccess", "getDurationMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CacheCycleResult {
    public static final int $stable = 0;
    private final boolean dataFailed;
    private final String dataJson;
    private final CacheType dataType;
    private final long durationMs;
    private final boolean layoutFailed;
    private final String layoutJson;
    private final CacheType layoutType;
    private final boolean success;

    public CacheCycleResult(String str, String str2, CacheType cacheType, CacheType cacheType2, boolean z10, boolean z11, boolean z12, long j10) {
        this.layoutJson = str;
        this.dataJson = str2;
        this.layoutType = cacheType;
        this.dataType = cacheType2;
        this.layoutFailed = z10;
        this.dataFailed = z11;
        this.success = z12;
        this.durationMs = j10;
    }

    public static /* synthetic */ CacheCycleResult copy$default(CacheCycleResult cacheCycleResult, String str, String str2, CacheType cacheType, CacheType cacheType2, boolean z10, boolean z11, boolean z12, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cacheCycleResult.layoutJson;
        }
        if ((i10 & 2) != 0) {
            str2 = cacheCycleResult.dataJson;
        }
        if ((i10 & 4) != 0) {
            cacheType = cacheCycleResult.layoutType;
        }
        if ((i10 & 8) != 0) {
            cacheType2 = cacheCycleResult.dataType;
        }
        if ((i10 & 16) != 0) {
            z10 = cacheCycleResult.layoutFailed;
        }
        if ((i10 & 32) != 0) {
            z11 = cacheCycleResult.dataFailed;
        }
        if ((i10 & 64) != 0) {
            z12 = cacheCycleResult.success;
        }
        if ((i10 & 128) != 0) {
            j10 = cacheCycleResult.durationMs;
        }
        long j11 = j10;
        boolean z13 = z11;
        boolean z14 = z12;
        boolean z15 = z10;
        CacheType cacheType3 = cacheType;
        return cacheCycleResult.copy(str, str2, cacheType3, cacheType2, z15, z13, z14, j11);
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
    public final CacheType getLayoutType() {
        return this.layoutType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CacheType getDataType() {
        return this.dataType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getLayoutFailed() {
        return this.layoutFailed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getDataFailed() {
        return this.dataFailed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    public final CacheCycleResult copy(String layoutJson, String dataJson, CacheType layoutType, CacheType dataType, boolean layoutFailed, boolean dataFailed, boolean success, long durationMs) {
        return new CacheCycleResult(layoutJson, dataJson, layoutType, dataType, layoutFailed, dataFailed, success, durationMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheCycleResult)) {
            return false;
        }
        CacheCycleResult cacheCycleResult = (CacheCycleResult) other;
        return Intrinsics.areEqual(this.layoutJson, cacheCycleResult.layoutJson) && Intrinsics.areEqual(this.dataJson, cacheCycleResult.dataJson) && this.layoutType == cacheCycleResult.layoutType && this.dataType == cacheCycleResult.dataType && this.layoutFailed == cacheCycleResult.layoutFailed && this.dataFailed == cacheCycleResult.dataFailed && this.success == cacheCycleResult.success && this.durationMs == cacheCycleResult.durationMs;
    }

    public final boolean getDataFailed() {
        return this.dataFailed;
    }

    public final String getDataJson() {
        return this.dataJson;
    }

    public final CacheType getDataType() {
        return this.dataType;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final boolean getLayoutFailed() {
        return this.layoutFailed;
    }

    public final String getLayoutJson() {
        return this.layoutJson;
    }

    public final CacheType getLayoutType() {
        return this.layoutType;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        String str = this.layoutJson;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dataJson;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CacheType cacheType = this.layoutType;
        int iHashCode3 = (iHashCode2 + (cacheType == null ? 0 : cacheType.hashCode())) * 31;
        CacheType cacheType2 = this.dataType;
        return ((((((((iHashCode3 + (cacheType2 != null ? cacheType2.hashCode() : 0)) * 31) + Boolean.hashCode(this.layoutFailed)) * 31) + Boolean.hashCode(this.dataFailed)) * 31) + Boolean.hashCode(this.success)) * 31) + Long.hashCode(this.durationMs);
    }

    public String toString() {
        return "CacheCycleResult(layoutJson=" + this.layoutJson + ", dataJson=" + this.dataJson + ", layoutType=" + this.layoutType + ", dataType=" + this.dataType + ", layoutFailed=" + this.layoutFailed + ", dataFailed=" + this.dataFailed + ", success=" + this.success + ", durationMs=" + this.durationMs + ")";
    }
}
