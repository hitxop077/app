package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/SheetHeightCacheInfo;", "", "heightPx", "", "isNetworkRender", "", "<init>", "(IZ)V", "getHeightPx", "()I", "()Z", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SheetHeightCacheInfo {
    public static final int $stable = 0;
    private final int heightPx;
    private final boolean isNetworkRender;

    public SheetHeightCacheInfo(int i10, boolean z10) {
        this.heightPx = i10;
        this.isNetworkRender = z10;
    }

    public static /* synthetic */ SheetHeightCacheInfo copy$default(SheetHeightCacheInfo sheetHeightCacheInfo, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = sheetHeightCacheInfo.heightPx;
        }
        if ((i11 & 2) != 0) {
            z10 = sheetHeightCacheInfo.isNetworkRender;
        }
        return sheetHeightCacheInfo.copy(i10, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHeightPx() {
        return this.heightPx;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsNetworkRender() {
        return this.isNetworkRender;
    }

    public final SheetHeightCacheInfo copy(int heightPx, boolean isNetworkRender) {
        return new SheetHeightCacheInfo(heightPx, isNetworkRender);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SheetHeightCacheInfo)) {
            return false;
        }
        SheetHeightCacheInfo sheetHeightCacheInfo = (SheetHeightCacheInfo) other;
        return this.heightPx == sheetHeightCacheInfo.heightPx && this.isNetworkRender == sheetHeightCacheInfo.isNetworkRender;
    }

    public final int getHeightPx() {
        return this.heightPx;
    }

    public int hashCode() {
        return (Integer.hashCode(this.heightPx) * 31) + Boolean.hashCode(this.isNetworkRender);
    }

    public final boolean isNetworkRender() {
        return this.isNetworkRender;
    }

    public String toString() {
        return "SheetHeightCacheInfo(heightPx=" + this.heightPx + ", isNetworkRender=" + this.isNetworkRender + ")";
    }
}
