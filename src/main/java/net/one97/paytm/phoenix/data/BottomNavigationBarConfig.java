package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/phoenix/data/BottomNavigationBarConfig;", "", "bottomBarColor", "", "lightBottomBar", "", "<init>", "(IZ)V", "getBottomBarColor", "()I", "getLightBottomBar", "()Z", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BottomNavigationBarConfig {
    public static final int $stable = 0;
    private final int bottomBarColor;
    private final boolean lightBottomBar;

    public BottomNavigationBarConfig(int i10, boolean z10) {
        this.bottomBarColor = i10;
        this.lightBottomBar = z10;
    }

    public static /* synthetic */ BottomNavigationBarConfig copy$default(BottomNavigationBarConfig bottomNavigationBarConfig, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = bottomNavigationBarConfig.bottomBarColor;
        }
        if ((i11 & 2) != 0) {
            z10 = bottomNavigationBarConfig.lightBottomBar;
        }
        return bottomNavigationBarConfig.copy(i10, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBottomBarColor() {
        return this.bottomBarColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLightBottomBar() {
        return this.lightBottomBar;
    }

    public final BottomNavigationBarConfig copy(int bottomBarColor, boolean lightBottomBar) {
        return new BottomNavigationBarConfig(bottomBarColor, lightBottomBar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomNavigationBarConfig)) {
            return false;
        }
        BottomNavigationBarConfig bottomNavigationBarConfig = (BottomNavigationBarConfig) other;
        return this.bottomBarColor == bottomNavigationBarConfig.bottomBarColor && this.lightBottomBar == bottomNavigationBarConfig.lightBottomBar;
    }

    public final int getBottomBarColor() {
        return this.bottomBarColor;
    }

    public final boolean getLightBottomBar() {
        return this.lightBottomBar;
    }

    public int hashCode() {
        return (Integer.hashCode(this.bottomBarColor) * 31) + Boolean.hashCode(this.lightBottomBar);
    }

    public String toString() {
        return "BottomNavigationBarConfig(bottomBarColor=" + this.bottomBarColor + ", lightBottomBar=" + this.lightBottomBar + ")";
    }

    public /* synthetic */ BottomNavigationBarConfig(int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? true : z10);
    }
}
