package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LazyRowScrollMetrics;", "", "scrollProgress", "", "viewportFraction", "<init>", "(FF)V", "getScrollProgress", "()F", "getViewportFraction", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class LazyRowScrollMetrics {
    private final float scrollProgress;
    private final float viewportFraction;

    public LazyRowScrollMetrics(float f10, float f11) {
        this.scrollProgress = f10;
        this.viewportFraction = f11;
    }

    public static /* synthetic */ LazyRowScrollMetrics copy$default(LazyRowScrollMetrics lazyRowScrollMetrics, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = lazyRowScrollMetrics.scrollProgress;
        }
        if ((i10 & 2) != 0) {
            f11 = lazyRowScrollMetrics.viewportFraction;
        }
        return lazyRowScrollMetrics.copy(f10, f11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getScrollProgress() {
        return this.scrollProgress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getViewportFraction() {
        return this.viewportFraction;
    }

    public final LazyRowScrollMetrics copy(float scrollProgress, float viewportFraction) {
        return new LazyRowScrollMetrics(scrollProgress, viewportFraction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LazyRowScrollMetrics)) {
            return false;
        }
        LazyRowScrollMetrics lazyRowScrollMetrics = (LazyRowScrollMetrics) other;
        return Float.compare(this.scrollProgress, lazyRowScrollMetrics.scrollProgress) == 0 && Float.compare(this.viewportFraction, lazyRowScrollMetrics.viewportFraction) == 0;
    }

    public final float getScrollProgress() {
        return this.scrollProgress;
    }

    public final float getViewportFraction() {
        return this.viewportFraction;
    }

    public int hashCode() {
        return (Float.hashCode(this.scrollProgress) * 31) + Float.hashCode(this.viewportFraction);
    }

    public String toString() {
        return "LazyRowScrollMetrics(scrollProgress=" + this.scrollProgress + ", viewportFraction=" + this.viewportFraction + ")";
    }
}
