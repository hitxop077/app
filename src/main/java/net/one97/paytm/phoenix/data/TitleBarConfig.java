package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/phoenix/data/TitleBarConfig;", "", "titleTextColor", "", "titleBarColor", "backButtonColor", "backButtonTextColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitleTextColor", "()Ljava/lang/String;", "getTitleBarColor", "getBackButtonColor", "getBackButtonTextColor", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TitleBarConfig {
    public static final int $stable = 0;
    private final String backButtonColor;
    private final String backButtonTextColor;
    private final String titleBarColor;
    private final String titleTextColor;

    public TitleBarConfig(String titleTextColor, String titleBarColor, String backButtonColor, String backButtonTextColor) {
        Intrinsics.checkNotNullParameter(titleTextColor, "titleTextColor");
        Intrinsics.checkNotNullParameter(titleBarColor, "titleBarColor");
        Intrinsics.checkNotNullParameter(backButtonColor, "backButtonColor");
        Intrinsics.checkNotNullParameter(backButtonTextColor, "backButtonTextColor");
        this.titleTextColor = titleTextColor;
        this.titleBarColor = titleBarColor;
        this.backButtonColor = backButtonColor;
        this.backButtonTextColor = backButtonTextColor;
    }

    public static /* synthetic */ TitleBarConfig copy$default(TitleBarConfig titleBarConfig, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = titleBarConfig.titleTextColor;
        }
        if ((i10 & 2) != 0) {
            str2 = titleBarConfig.titleBarColor;
        }
        if ((i10 & 4) != 0) {
            str3 = titleBarConfig.backButtonColor;
        }
        if ((i10 & 8) != 0) {
            str4 = titleBarConfig.backButtonTextColor;
        }
        return titleBarConfig.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleTextColor() {
        return this.titleTextColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleBarColor() {
        return this.titleBarColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackButtonColor() {
        return this.backButtonColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBackButtonTextColor() {
        return this.backButtonTextColor;
    }

    public final TitleBarConfig copy(String titleTextColor, String titleBarColor, String backButtonColor, String backButtonTextColor) {
        Intrinsics.checkNotNullParameter(titleTextColor, "titleTextColor");
        Intrinsics.checkNotNullParameter(titleBarColor, "titleBarColor");
        Intrinsics.checkNotNullParameter(backButtonColor, "backButtonColor");
        Intrinsics.checkNotNullParameter(backButtonTextColor, "backButtonTextColor");
        return new TitleBarConfig(titleTextColor, titleBarColor, backButtonColor, backButtonTextColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitleBarConfig)) {
            return false;
        }
        TitleBarConfig titleBarConfig = (TitleBarConfig) other;
        return Intrinsics.areEqual(this.titleTextColor, titleBarConfig.titleTextColor) && Intrinsics.areEqual(this.titleBarColor, titleBarConfig.titleBarColor) && Intrinsics.areEqual(this.backButtonColor, titleBarConfig.backButtonColor) && Intrinsics.areEqual(this.backButtonTextColor, titleBarConfig.backButtonTextColor);
    }

    public final String getBackButtonColor() {
        return this.backButtonColor;
    }

    public final String getBackButtonTextColor() {
        return this.backButtonTextColor;
    }

    public final String getTitleBarColor() {
        return this.titleBarColor;
    }

    public final String getTitleTextColor() {
        return this.titleTextColor;
    }

    public int hashCode() {
        return (((((this.titleTextColor.hashCode() * 31) + this.titleBarColor.hashCode()) * 31) + this.backButtonColor.hashCode()) * 31) + this.backButtonTextColor.hashCode();
    }

    public String toString() {
        return "TitleBarConfig(titleTextColor=" + this.titleTextColor + ", titleBarColor=" + this.titleBarColor + ", backButtonColor=" + this.backButtonColor + ", backButtonTextColor=" + this.backButtonTextColor + ")";
    }
}
