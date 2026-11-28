package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgePolicyConfig;", "", "maxDisplayCount", "", "cooldownBetweenShowsMs", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Long;)V", "getMaxDisplayCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCooldownBetweenShowsMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;)Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgePolicyConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SimpleNudgePolicyConfig {
    public static final int $stable = 0;
    private final Long cooldownBetweenShowsMs;
    private final Integer maxDisplayCount;

    public SimpleNudgePolicyConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SimpleNudgePolicyConfig copy$default(SimpleNudgePolicyConfig simpleNudgePolicyConfig, Integer num, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = simpleNudgePolicyConfig.maxDisplayCount;
        }
        if ((i10 & 2) != 0) {
            l10 = simpleNudgePolicyConfig.cooldownBetweenShowsMs;
        }
        return simpleNudgePolicyConfig.copy(num, l10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMaxDisplayCount() {
        return this.maxDisplayCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getCooldownBetweenShowsMs() {
        return this.cooldownBetweenShowsMs;
    }

    public final SimpleNudgePolicyConfig copy(Integer maxDisplayCount, Long cooldownBetweenShowsMs) {
        return new SimpleNudgePolicyConfig(maxDisplayCount, cooldownBetweenShowsMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleNudgePolicyConfig)) {
            return false;
        }
        SimpleNudgePolicyConfig simpleNudgePolicyConfig = (SimpleNudgePolicyConfig) other;
        return Intrinsics.areEqual(this.maxDisplayCount, simpleNudgePolicyConfig.maxDisplayCount) && Intrinsics.areEqual(this.cooldownBetweenShowsMs, simpleNudgePolicyConfig.cooldownBetweenShowsMs);
    }

    public final Long getCooldownBetweenShowsMs() {
        return this.cooldownBetweenShowsMs;
    }

    public final Integer getMaxDisplayCount() {
        return this.maxDisplayCount;
    }

    public int hashCode() {
        Integer num = this.maxDisplayCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l10 = this.cooldownBetweenShowsMs;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    public String toString() {
        return "SimpleNudgePolicyConfig(maxDisplayCount=" + this.maxDisplayCount + ", cooldownBetweenShowsMs=" + this.cooldownBetweenShowsMs + ")";
    }

    public SimpleNudgePolicyConfig(Integer num, Long l10) {
        this.maxDisplayCount = num;
        this.cooldownBetweenShowsMs = l10;
    }

    public /* synthetic */ SimpleNudgePolicyConfig(Integer num, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : l10);
    }
}
