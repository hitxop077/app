package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/phoenix/data/StatusBarConfig;", "", "statusBarStyle", "", "statusBarColor", "", "<init>", "(ILjava/lang/String;)V", "getStatusBarStyle", "()I", "getStatusBarColor", "()Ljava/lang/String;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StatusBarConfig {
    public static final int $stable = 0;
    private final String statusBarColor;
    private final int statusBarStyle;

    public StatusBarConfig(int i10, String statusBarColor) {
        Intrinsics.checkNotNullParameter(statusBarColor, "statusBarColor");
        this.statusBarStyle = i10;
        this.statusBarColor = statusBarColor;
    }

    public static /* synthetic */ StatusBarConfig copy$default(StatusBarConfig statusBarConfig, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = statusBarConfig.statusBarStyle;
        }
        if ((i11 & 2) != 0) {
            str = statusBarConfig.statusBarColor;
        }
        return statusBarConfig.copy(i10, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatusBarStyle() {
        return this.statusBarStyle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatusBarColor() {
        return this.statusBarColor;
    }

    public final StatusBarConfig copy(int statusBarStyle, String statusBarColor) {
        Intrinsics.checkNotNullParameter(statusBarColor, "statusBarColor");
        return new StatusBarConfig(statusBarStyle, statusBarColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatusBarConfig)) {
            return false;
        }
        StatusBarConfig statusBarConfig = (StatusBarConfig) other;
        return this.statusBarStyle == statusBarConfig.statusBarStyle && Intrinsics.areEqual(this.statusBarColor, statusBarConfig.statusBarColor);
    }

    public final String getStatusBarColor() {
        return this.statusBarColor;
    }

    public final int getStatusBarStyle() {
        return this.statusBarStyle;
    }

    public int hashCode() {
        return (Integer.hashCode(this.statusBarStyle) * 31) + this.statusBarColor.hashCode();
    }

    public String toString() {
        return "StatusBarConfig(statusBarStyle=" + this.statusBarStyle + ", statusBarColor=" + this.statusBarColor + ")";
    }
}
