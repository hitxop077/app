package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0001*BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010#\u001a\u00020\u0006HÆ\u0003JT\u0010$\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u000bHÖ\u0001J\t\u0010)\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "", "sources", "", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "storeAt", "", "renderMode", "shimmer", "Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;", "ttl", "", "prefetch", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;Ljava/lang/Integer;Ljava/lang/String;)V", "getSources", "()Ljava/util/List;", "getStoreAt", "()Ljava/lang/String;", "getRenderMode", "getShimmer", "()Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;", "getTtl", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPrefetch", "mayPrefetch", "", "getMayPrefetch", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;Ljava/lang/Integer;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DataProviderConfig {
    public static final String RENDER_MODE_DEFERRED = "deferred";
    public static final String RENDER_MODE_IMMEDIATE = "immediate";
    private final String prefetch;
    private final String renderMode;
    private final ShimmerConfig shimmer;
    private final List<DataProviderSourceConfig> sources;
    private final String storeAt;
    private final Integer ttl;
    public static final int $stable = 8;

    public DataProviderConfig(List<DataProviderSourceConfig> sources, String storeAt, String renderMode, ShimmerConfig shimmerConfig, Integer num, String prefetch) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Intrinsics.checkNotNullParameter(renderMode, "renderMode");
        Intrinsics.checkNotNullParameter(prefetch, "prefetch");
        this.sources = sources;
        this.storeAt = storeAt;
        this.renderMode = renderMode;
        this.shimmer = shimmerConfig;
        this.ttl = num;
        this.prefetch = prefetch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataProviderConfig copy$default(DataProviderConfig dataProviderConfig, List list, String str, String str2, ShimmerConfig shimmerConfig, Integer num, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = dataProviderConfig.sources;
        }
        if ((i10 & 2) != 0) {
            str = dataProviderConfig.storeAt;
        }
        if ((i10 & 4) != 0) {
            str2 = dataProviderConfig.renderMode;
        }
        if ((i10 & 8) != 0) {
            shimmerConfig = dataProviderConfig.shimmer;
        }
        if ((i10 & 16) != 0) {
            num = dataProviderConfig.ttl;
        }
        if ((i10 & 32) != 0) {
            str3 = dataProviderConfig.prefetch;
        }
        Integer num2 = num;
        String str4 = str3;
        return dataProviderConfig.copy(list, str, str2, shimmerConfig, num2, str4);
    }

    public final List<DataProviderSourceConfig> component1() {
        return this.sources;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreAt() {
        return this.storeAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRenderMode() {
        return this.renderMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ShimmerConfig getShimmer() {
        return this.shimmer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTtl() {
        return this.ttl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrefetch() {
        return this.prefetch;
    }

    public final DataProviderConfig copy(List<DataProviderSourceConfig> sources, String storeAt, String renderMode, ShimmerConfig shimmer, Integer ttl, String prefetch) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Intrinsics.checkNotNullParameter(renderMode, "renderMode");
        Intrinsics.checkNotNullParameter(prefetch, "prefetch");
        return new DataProviderConfig(sources, storeAt, renderMode, shimmer, ttl, prefetch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataProviderConfig)) {
            return false;
        }
        DataProviderConfig dataProviderConfig = (DataProviderConfig) other;
        return Intrinsics.areEqual(this.sources, dataProviderConfig.sources) && Intrinsics.areEqual(this.storeAt, dataProviderConfig.storeAt) && Intrinsics.areEqual(this.renderMode, dataProviderConfig.renderMode) && Intrinsics.areEqual(this.shimmer, dataProviderConfig.shimmer) && Intrinsics.areEqual(this.ttl, dataProviderConfig.ttl) && Intrinsics.areEqual(this.prefetch, dataProviderConfig.prefetch);
    }

    public final boolean getMayPrefetch() {
        String string = StringsKt.trim((CharSequence) this.prefetch).toString();
        return string.length() > 0 && !StringsKt.equals(string, SDKConstants.FALSE, true);
    }

    public final String getPrefetch() {
        return this.prefetch;
    }

    public final String getRenderMode() {
        return this.renderMode;
    }

    public final ShimmerConfig getShimmer() {
        return this.shimmer;
    }

    public final List<DataProviderSourceConfig> getSources() {
        return this.sources;
    }

    public final String getStoreAt() {
        return this.storeAt;
    }

    public final Integer getTtl() {
        return this.ttl;
    }

    public int hashCode() {
        int iHashCode = ((((this.sources.hashCode() * 31) + this.storeAt.hashCode()) * 31) + this.renderMode.hashCode()) * 31;
        ShimmerConfig shimmerConfig = this.shimmer;
        int iHashCode2 = (iHashCode + (shimmerConfig == null ? 0 : shimmerConfig.hashCode())) * 31;
        Integer num = this.ttl;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.prefetch.hashCode();
    }

    public String toString() {
        return "DataProviderConfig(sources=" + this.sources + ", storeAt=" + this.storeAt + ", renderMode=" + this.renderMode + ", shimmer=" + this.shimmer + ", ttl=" + this.ttl + ", prefetch=" + this.prefetch + ")";
    }

    public /* synthetic */ DataProviderConfig(List list, String str, String str2, ShimmerConfig shimmerConfig, Integer num, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i10 & 4) != 0 ? RENDER_MODE_DEFERRED : str2, (i10 & 8) != 0 ? null : shimmerConfig, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? AKXHYEfN.DtcnoyRTrvkCp : str3);
    }
}
