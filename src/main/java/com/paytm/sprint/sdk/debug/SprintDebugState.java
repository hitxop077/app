package com.paytm.sprint.sdk.debug;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003JX\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\nHÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017¨\u0006("}, d2 = {"Lcom/paytm/sprint/sdk/debug/SprintDebugState;", "", "activeTab", "Lcom/paytm/sprint/sdk/debug/DebugTab;", "isExpanded", "", "cacheDurationMs", "", "networkDurationMs", "warnCount", "", "actionCount", "bindingCount", "<init>", "(Lcom/paytm/sprint/sdk/debug/DebugTab;ZLjava/lang/Long;Ljava/lang/Long;III)V", "getActiveTab", "()Lcom/paytm/sprint/sdk/debug/DebugTab;", "()Z", "getCacheDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNetworkDurationMs", "getWarnCount", "()I", "getActionCount", "getBindingCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/paytm/sprint/sdk/debug/DebugTab;ZLjava/lang/Long;Ljava/lang/Long;III)Lcom/paytm/sprint/sdk/debug/SprintDebugState;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SprintDebugState {
    public static final int $stable = 0;
    private final int actionCount;
    private final DebugTab activeTab;
    private final int bindingCount;
    private final Long cacheDurationMs;
    private final boolean isExpanded;
    private final Long networkDurationMs;
    private final int warnCount;

    public SprintDebugState() {
        this(null, false, null, null, 0, 0, 0, 127, null);
    }

    public static /* synthetic */ SprintDebugState copy$default(SprintDebugState sprintDebugState, DebugTab debugTab, boolean z10, Long l10, Long l11, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            debugTab = sprintDebugState.activeTab;
        }
        if ((i13 & 2) != 0) {
            z10 = sprintDebugState.isExpanded;
        }
        if ((i13 & 4) != 0) {
            l10 = sprintDebugState.cacheDurationMs;
        }
        if ((i13 & 8) != 0) {
            l11 = sprintDebugState.networkDurationMs;
        }
        if ((i13 & 16) != 0) {
            i10 = sprintDebugState.warnCount;
        }
        if ((i13 & 32) != 0) {
            i11 = sprintDebugState.actionCount;
        }
        if ((i13 & 64) != 0) {
            i12 = sprintDebugState.bindingCount;
        }
        int i14 = i11;
        int i15 = i12;
        int i16 = i10;
        Long l12 = l10;
        return sprintDebugState.copy(debugTab, z10, l12, l11, i16, i14, i15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DebugTab getActiveTab() {
        return this.activeTab;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCacheDurationMs() {
        return this.cacheDurationMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getNetworkDurationMs() {
        return this.networkDurationMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getWarnCount() {
        return this.warnCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getActionCount() {
        return this.actionCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getBindingCount() {
        return this.bindingCount;
    }

    public final SprintDebugState copy(DebugTab activeTab, boolean isExpanded, Long cacheDurationMs, Long networkDurationMs, int warnCount, int actionCount, int bindingCount) {
        Intrinsics.checkNotNullParameter(activeTab, "activeTab");
        return new SprintDebugState(activeTab, isExpanded, cacheDurationMs, networkDurationMs, warnCount, actionCount, bindingCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintDebugState)) {
            return false;
        }
        SprintDebugState sprintDebugState = (SprintDebugState) other;
        return this.activeTab == sprintDebugState.activeTab && this.isExpanded == sprintDebugState.isExpanded && Intrinsics.areEqual(this.cacheDurationMs, sprintDebugState.cacheDurationMs) && Intrinsics.areEqual(this.networkDurationMs, sprintDebugState.networkDurationMs) && this.warnCount == sprintDebugState.warnCount && this.actionCount == sprintDebugState.actionCount && this.bindingCount == sprintDebugState.bindingCount;
    }

    public final int getActionCount() {
        return this.actionCount;
    }

    public final DebugTab getActiveTab() {
        return this.activeTab;
    }

    public final int getBindingCount() {
        return this.bindingCount;
    }

    public final Long getCacheDurationMs() {
        return this.cacheDurationMs;
    }

    public final Long getNetworkDurationMs() {
        return this.networkDurationMs;
    }

    public final int getWarnCount() {
        return this.warnCount;
    }

    public int hashCode() {
        int iHashCode = ((this.activeTab.hashCode() * 31) + Boolean.hashCode(this.isExpanded)) * 31;
        Long l10 = this.cacheDurationMs;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.networkDurationMs;
        return ((((((iHashCode2 + (l11 != null ? l11.hashCode() : 0)) * 31) + Integer.hashCode(this.warnCount)) * 31) + Integer.hashCode(this.actionCount)) * 31) + Integer.hashCode(this.bindingCount);
    }

    public final boolean isExpanded() {
        return this.isExpanded;
    }

    public String toString() {
        return "SprintDebugState(activeTab=" + this.activeTab + ", isExpanded=" + this.isExpanded + ", cacheDurationMs=" + this.cacheDurationMs + ", networkDurationMs=" + this.networkDurationMs + ", warnCount=" + this.warnCount + ", actionCount=" + this.actionCount + ", bindingCount=" + this.bindingCount + ")";
    }

    public SprintDebugState(DebugTab activeTab, boolean z10, Long l10, Long l11, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(activeTab, "activeTab");
        this.activeTab = activeTab;
        this.isExpanded = z10;
        this.cacheDurationMs = l10;
        this.networkDurationMs = l11;
        this.warnCount = i10;
        this.actionCount = i11;
        this.bindingCount = i12;
    }

    public /* synthetic */ SprintDebugState(DebugTab debugTab, boolean z10, Long l10, Long l11, int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? DebugTab.CYCLE : debugTab, (i13 & 2) != 0 ? true : z10, (i13 & 4) != 0 ? null : l10, (i13 & 8) != 0 ? null : l11, (i13 & 16) != 0 ? 0 : i10, (i13 & 32) != 0 ? 0 : i11, (i13 & 64) != 0 ? 0 : i12);
    }
}
