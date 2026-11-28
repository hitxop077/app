package net.one97.storefront.utils;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/utils/ScrollIndicatorScrollState;", "", "isScrollable", "", "progressPercent", "", "<init>", "(ZI)V", "()Z", "getProgressPercent", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScrollIndicatorScrollState {
    public static final int $stable = 0;
    private final boolean isScrollable;
    private final int progressPercent;

    public ScrollIndicatorScrollState(boolean z10, int i10) {
        this.isScrollable = z10;
        this.progressPercent = i10;
    }

    public static /* synthetic */ ScrollIndicatorScrollState copy$default(ScrollIndicatorScrollState scrollIndicatorScrollState, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = scrollIndicatorScrollState.isScrollable;
        }
        if ((i11 & 2) != 0) {
            i10 = scrollIndicatorScrollState.progressPercent;
        }
        return scrollIndicatorScrollState.copy(z10, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsScrollable() {
        return this.isScrollable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getProgressPercent() {
        return this.progressPercent;
    }

    public final ScrollIndicatorScrollState copy(boolean isScrollable, int progressPercent) {
        return new ScrollIndicatorScrollState(isScrollable, progressPercent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollIndicatorScrollState)) {
            return false;
        }
        ScrollIndicatorScrollState scrollIndicatorScrollState = (ScrollIndicatorScrollState) other;
        return this.isScrollable == scrollIndicatorScrollState.isScrollable && this.progressPercent == scrollIndicatorScrollState.progressPercent;
    }

    public final int getProgressPercent() {
        return this.progressPercent;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isScrollable) * 31) + Integer.hashCode(this.progressPercent);
    }

    public final boolean isScrollable() {
        return this.isScrollable;
    }

    public String toString() {
        return "ScrollIndicatorScrollState(isScrollable=" + this.isScrollable + ", progressPercent=" + this.progressPercent + ")";
    }
}
