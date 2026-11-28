package com.paytm.sprint.sdk.analytics;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019JB\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/ComponentState;", "", "typingCount", "", "changeCount", "scrollPosition", "lastFireTime", "", "previousToggleValue", "", "<init>", "(IIIJLjava/lang/Boolean;)V", "getTypingCount", "()I", "setTypingCount", "(I)V", "getChangeCount", "setChangeCount", "getScrollPosition", "setScrollPosition", "getLastFireTime", "()J", "setLastFireTime", "(J)V", "getPreviousToggleValue", "()Ljava/lang/Boolean;", "setPreviousToggleValue", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(IIIJLjava/lang/Boolean;)Lcom/paytm/sprint/sdk/analytics/ComponentState;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class ComponentState {
    private int changeCount;
    private long lastFireTime;
    private Boolean previousToggleValue;
    private int scrollPosition;
    private int typingCount;

    public ComponentState() {
        this(0, 0, 0, 0L, null, 31, null);
    }

    public static /* synthetic */ ComponentState copy$default(ComponentState componentState, int i10, int i11, int i12, long j10, Boolean bool, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = componentState.typingCount;
        }
        if ((i13 & 2) != 0) {
            i11 = componentState.changeCount;
        }
        if ((i13 & 4) != 0) {
            i12 = componentState.scrollPosition;
        }
        if ((i13 & 8) != 0) {
            j10 = componentState.lastFireTime;
        }
        if ((i13 & 16) != 0) {
            bool = componentState.previousToggleValue;
        }
        Boolean bool2 = bool;
        int i14 = i12;
        return componentState.copy(i10, i11, i14, j10, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTypingCount() {
        return this.typingCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getChangeCount() {
        return this.changeCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getScrollPosition() {
        return this.scrollPosition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getLastFireTime() {
        return this.lastFireTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getPreviousToggleValue() {
        return this.previousToggleValue;
    }

    public final ComponentState copy(int typingCount, int changeCount, int scrollPosition, long lastFireTime, Boolean previousToggleValue) {
        return new ComponentState(typingCount, changeCount, scrollPosition, lastFireTime, previousToggleValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComponentState)) {
            return false;
        }
        ComponentState componentState = (ComponentState) other;
        return this.typingCount == componentState.typingCount && this.changeCount == componentState.changeCount && this.scrollPosition == componentState.scrollPosition && this.lastFireTime == componentState.lastFireTime && Intrinsics.areEqual(this.previousToggleValue, componentState.previousToggleValue);
    }

    public final int getChangeCount() {
        return this.changeCount;
    }

    public final long getLastFireTime() {
        return this.lastFireTime;
    }

    public final Boolean getPreviousToggleValue() {
        return this.previousToggleValue;
    }

    public final int getScrollPosition() {
        return this.scrollPosition;
    }

    public final int getTypingCount() {
        return this.typingCount;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.typingCount) * 31) + Integer.hashCode(this.changeCount)) * 31) + Integer.hashCode(this.scrollPosition)) * 31) + Long.hashCode(this.lastFireTime)) * 31;
        Boolean bool = this.previousToggleValue;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final void setChangeCount(int i10) {
        this.changeCount = i10;
    }

    public final void setLastFireTime(long j10) {
        this.lastFireTime = j10;
    }

    public final void setPreviousToggleValue(Boolean bool) {
        this.previousToggleValue = bool;
    }

    public final void setScrollPosition(int i10) {
        this.scrollPosition = i10;
    }

    public final void setTypingCount(int i10) {
        this.typingCount = i10;
    }

    public String toString() {
        return "ComponentState(typingCount=" + this.typingCount + ", changeCount=" + this.changeCount + ", scrollPosition=" + this.scrollPosition + ", lastFireTime=" + this.lastFireTime + ", previousToggleValue=" + this.previousToggleValue + ")";
    }

    public ComponentState(int i10, int i11, int i12, long j10, Boolean bool) {
        this.typingCount = i10;
        this.changeCount = i11;
        this.scrollPosition = i12;
        this.lastFireTime = j10;
        this.previousToggleValue = bool;
    }

    public /* synthetic */ ComponentState(int i10, int i11, int i12, long j10, Boolean bool, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? 0 : i12, (i13 & 8) != 0 ? 0L : j10, (i13 & 16) != 0 ? null : bool);
    }
}
