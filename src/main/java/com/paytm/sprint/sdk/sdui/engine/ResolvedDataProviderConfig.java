package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010!\u001a\u00020\rHÆ\u0003JT\u0010\"\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u000bHÖ\u0001J\t\u0010'\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", "", "sources", "", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "storeAt", "", "renderMode", "shimmer", "Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;", "ttl", "", "prefetch", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;Ljava/lang/Integer;Z)V", "getSources", "()Ljava/util/List;", "getStoreAt", "()Ljava/lang/String;", "getRenderMode", "getShimmer", "()Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;", "getTtl", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPrefetch", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;Ljava/lang/Integer;Z)Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResolvedDataProviderConfig {
    public static final int $stable = 8;
    private final boolean prefetch;
    private final String renderMode;
    private final ShimmerConfig shimmer;
    private final List<DataProviderSourceConfig> sources;
    private final String storeAt;
    private final Integer ttl;

    public ResolvedDataProviderConfig(List<DataProviderSourceConfig> sources, String storeAt, String renderMode, ShimmerConfig shimmerConfig, Integer num, boolean z10) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Intrinsics.checkNotNullParameter(renderMode, "renderMode");
        this.sources = sources;
        this.storeAt = storeAt;
        this.renderMode = renderMode;
        this.shimmer = shimmerConfig;
        this.ttl = num;
        this.prefetch = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResolvedDataProviderConfig copy$default(ResolvedDataProviderConfig resolvedDataProviderConfig, List list, String str, String str2, ShimmerConfig shimmerConfig, Integer num, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = resolvedDataProviderConfig.sources;
        }
        if ((i10 & 2) != 0) {
            str = resolvedDataProviderConfig.storeAt;
        }
        if ((i10 & 4) != 0) {
            str2 = resolvedDataProviderConfig.renderMode;
        }
        if ((i10 & 8) != 0) {
            shimmerConfig = resolvedDataProviderConfig.shimmer;
        }
        if ((i10 & 16) != 0) {
            num = resolvedDataProviderConfig.ttl;
        }
        if ((i10 & 32) != 0) {
            z10 = resolvedDataProviderConfig.prefetch;
        }
        Integer num2 = num;
        boolean z11 = z10;
        return resolvedDataProviderConfig.copy(list, str, str2, shimmerConfig, num2, z11);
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
    public final boolean getPrefetch() {
        return this.prefetch;
    }

    public final ResolvedDataProviderConfig copy(List<DataProviderSourceConfig> sources, String storeAt, String renderMode, ShimmerConfig shimmer, Integer ttl, boolean prefetch) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Intrinsics.checkNotNullParameter(renderMode, "renderMode");
        return new ResolvedDataProviderConfig(sources, storeAt, renderMode, shimmer, ttl, prefetch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedDataProviderConfig)) {
            return false;
        }
        ResolvedDataProviderConfig resolvedDataProviderConfig = (ResolvedDataProviderConfig) other;
        return Intrinsics.areEqual(this.sources, resolvedDataProviderConfig.sources) && Intrinsics.areEqual(this.storeAt, resolvedDataProviderConfig.storeAt) && Intrinsics.areEqual(this.renderMode, resolvedDataProviderConfig.renderMode) && Intrinsics.areEqual(this.shimmer, resolvedDataProviderConfig.shimmer) && Intrinsics.areEqual(this.ttl, resolvedDataProviderConfig.ttl) && this.prefetch == resolvedDataProviderConfig.prefetch;
    }

    public final boolean getPrefetch() {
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
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.prefetch);
    }

    public String toString() {
        return "ResolvedDataProviderConfig(sources=" + this.sources + ", storeAt=" + this.storeAt + ", renderMode=" + this.renderMode + ", shimmer=" + this.shimmer + ", ttl=" + this.ttl + ", prefetch=" + this.prefetch + ")";
    }

    public /* synthetic */ ResolvedDataProviderConfig(List list, String str, String str2, ShimmerConfig shimmerConfig, Integer num, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i10 & 4) != 0 ? DataProviderConfig.RENDER_MODE_DEFERRED : str2, (i10 & 8) != 0 ? null : shimmerConfig, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? false : z10);
    }
}
