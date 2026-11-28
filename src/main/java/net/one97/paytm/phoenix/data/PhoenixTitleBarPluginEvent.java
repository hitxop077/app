package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0010\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0082\u0001\u0010\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !¨\u0006\""}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "", "SetTitleBarText", "ShowTitleBar", "SetBackButtonColor", "SetBackButtonTextColor", "SetStatusBarColor", "SetTitleTextColor", "SetTitleBarColor", "SetTitleBarImage", "SetToolbarSeparatorColor", "SetToolbarSeparatorVisibility", "SetBackButton", "SetBottomNavigationBarConfig", "SetOrientation", "ShowMenuButton", "OverrideCrossToBack", "ShowStatusBar", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$OverrideCrossToBack;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetBackButton;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetBackButtonColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetBackButtonTextColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetBottomNavigationBarConfig;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetOrientation;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetStatusBarColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetTitleBarColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetTitleBarImage;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetTitleBarText;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetTitleTextColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetToolbarSeparatorColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetToolbarSeparatorVisibility;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$ShowMenuButton;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$ShowStatusBar;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$ShowTitleBar;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixTitleBarPluginEvent {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$OverrideCrossToBack;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "overrideCrossToBack", "", "<init>", "(Z)V", "getOverrideCrossToBack", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OverrideCrossToBack implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final boolean overrideCrossToBack;

        public OverrideCrossToBack(boolean z10) {
            this.overrideCrossToBack = z10;
        }

        public static /* synthetic */ OverrideCrossToBack copy$default(OverrideCrossToBack overrideCrossToBack, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = overrideCrossToBack.overrideCrossToBack;
            }
            return overrideCrossToBack.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOverrideCrossToBack() {
            return this.overrideCrossToBack;
        }

        public final OverrideCrossToBack copy(boolean overrideCrossToBack) {
            return new OverrideCrossToBack(overrideCrossToBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OverrideCrossToBack) && this.overrideCrossToBack == ((OverrideCrossToBack) other).overrideCrossToBack;
        }

        public final boolean getOverrideCrossToBack() {
            return this.overrideCrossToBack;
        }

        public int hashCode() {
            return Boolean.hashCode(this.overrideCrossToBack);
        }

        public String toString() {
            return "OverrideCrossToBack(overrideCrossToBack=" + this.overrideCrossToBack + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetBackButton;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "setBackButton", "", "<init>", "(Ljava/lang/String;)V", "getSetBackButton", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetBackButton implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final String setBackButton;

        public SetBackButton(String str) {
            this.setBackButton = str;
        }

        public static /* synthetic */ SetBackButton copy$default(SetBackButton setBackButton, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = setBackButton.setBackButton;
            }
            return setBackButton.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSetBackButton() {
            return this.setBackButton;
        }

        public final SetBackButton copy(String setBackButton) {
            return new SetBackButton(setBackButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetBackButton) && Intrinsics.areEqual(this.setBackButton, ((SetBackButton) other).setBackButton);
        }

        public final String getSetBackButton() {
            return this.setBackButton;
        }

        public int hashCode() {
            String str = this.setBackButton;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "SetBackButton(setBackButton=" + this.setBackButton + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetBackButtonColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "backButtonColor", "", "overrideCrossToBack", "", "<init>", "(Ljava/lang/Integer;Z)V", "getBackButtonColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOverrideCrossToBack", "()Z", "component1", "component2", "copy", "(Ljava/lang/Integer;Z)Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetBackButtonColor;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetBackButtonColor implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final Integer backButtonColor;
        private final boolean overrideCrossToBack;

        public SetBackButtonColor(Integer num, boolean z10) {
            this.backButtonColor = num;
            this.overrideCrossToBack = z10;
        }

        public static /* synthetic */ SetBackButtonColor copy$default(SetBackButtonColor setBackButtonColor, Integer num, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = setBackButtonColor.backButtonColor;
            }
            if ((i10 & 2) != 0) {
                z10 = setBackButtonColor.overrideCrossToBack;
            }
            return setBackButtonColor.copy(num, z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getBackButtonColor() {
            return this.backButtonColor;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getOverrideCrossToBack() {
            return this.overrideCrossToBack;
        }

        public final SetBackButtonColor copy(Integer backButtonColor, boolean overrideCrossToBack) {
            return new SetBackButtonColor(backButtonColor, overrideCrossToBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetBackButtonColor)) {
                return false;
            }
            SetBackButtonColor setBackButtonColor = (SetBackButtonColor) other;
            return Intrinsics.areEqual(this.backButtonColor, setBackButtonColor.backButtonColor) && this.overrideCrossToBack == setBackButtonColor.overrideCrossToBack;
        }

        public final Integer getBackButtonColor() {
            return this.backButtonColor;
        }

        public final boolean getOverrideCrossToBack() {
            return this.overrideCrossToBack;
        }

        public int hashCode() {
            Integer num = this.backButtonColor;
            return ((num == null ? 0 : num.hashCode()) * 31) + Boolean.hashCode(this.overrideCrossToBack);
        }

        public String toString() {
            return "SetBackButtonColor(backButtonColor=" + this.backButtonColor + ", overrideCrossToBack=" + this.overrideCrossToBack + ")";
        }

        public /* synthetic */ SetBackButtonColor(Integer num, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(num, (i10 & 2) != 0 ? false : z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetBackButtonTextColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "backButtonTextColor", "", "<init>", "(I)V", "getBackButtonTextColor", "()I", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetBackButtonTextColor implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final int backButtonTextColor;

        public SetBackButtonTextColor(int i10) {
            this.backButtonTextColor = i10;
        }

        public static /* synthetic */ SetBackButtonTextColor copy$default(SetBackButtonTextColor setBackButtonTextColor, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = setBackButtonTextColor.backButtonTextColor;
            }
            return setBackButtonTextColor.copy(i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBackButtonTextColor() {
            return this.backButtonTextColor;
        }

        public final SetBackButtonTextColor copy(int backButtonTextColor) {
            return new SetBackButtonTextColor(backButtonTextColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetBackButtonTextColor) && this.backButtonTextColor == ((SetBackButtonTextColor) other).backButtonTextColor;
        }

        public final int getBackButtonTextColor() {
            return this.backButtonTextColor;
        }

        public int hashCode() {
            return Integer.hashCode(this.backButtonTextColor);
        }

        public String toString() {
            return "SetBackButtonTextColor(backButtonTextColor=" + this.backButtonTextColor + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetBottomNavigationBarConfig;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "bottomNavigationBarConfig", "Lnet/one97/paytm/phoenix/data/BottomNavigationBarConfig;", "<init>", "(Lnet/one97/paytm/phoenix/data/BottomNavigationBarConfig;)V", "getBottomNavigationBarConfig", "()Lnet/one97/paytm/phoenix/data/BottomNavigationBarConfig;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetBottomNavigationBarConfig implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final BottomNavigationBarConfig bottomNavigationBarConfig;

        public SetBottomNavigationBarConfig(BottomNavigationBarConfig bottomNavigationBarConfig) {
            Intrinsics.checkNotNullParameter(bottomNavigationBarConfig, "bottomNavigationBarConfig");
            this.bottomNavigationBarConfig = bottomNavigationBarConfig;
        }

        public static /* synthetic */ SetBottomNavigationBarConfig copy$default(SetBottomNavigationBarConfig setBottomNavigationBarConfig, BottomNavigationBarConfig bottomNavigationBarConfig, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bottomNavigationBarConfig = setBottomNavigationBarConfig.bottomNavigationBarConfig;
            }
            return setBottomNavigationBarConfig.copy(bottomNavigationBarConfig);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BottomNavigationBarConfig getBottomNavigationBarConfig() {
            return this.bottomNavigationBarConfig;
        }

        public final SetBottomNavigationBarConfig copy(BottomNavigationBarConfig bottomNavigationBarConfig) {
            Intrinsics.checkNotNullParameter(bottomNavigationBarConfig, "bottomNavigationBarConfig");
            return new SetBottomNavigationBarConfig(bottomNavigationBarConfig);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetBottomNavigationBarConfig) && Intrinsics.areEqual(this.bottomNavigationBarConfig, ((SetBottomNavigationBarConfig) other).bottomNavigationBarConfig);
        }

        public final BottomNavigationBarConfig getBottomNavigationBarConfig() {
            return this.bottomNavigationBarConfig;
        }

        public int hashCode() {
            return this.bottomNavigationBarConfig.hashCode();
        }

        public String toString() {
            return "SetBottomNavigationBarConfig(bottomNavigationBarConfig=" + this.bottomNavigationBarConfig + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetOrientation;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "orientation", "", "<init>", "(Ljava/lang/String;)V", "getOrientation", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetOrientation implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final String orientation;

        public SetOrientation(String str) {
            this.orientation = str;
        }

        public static /* synthetic */ SetOrientation copy$default(SetOrientation setOrientation, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = setOrientation.orientation;
            }
            return setOrientation.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrientation() {
            return this.orientation;
        }

        public final SetOrientation copy(String orientation) {
            return new SetOrientation(orientation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetOrientation) && Intrinsics.areEqual(this.orientation, ((SetOrientation) other).orientation);
        }

        public final String getOrientation() {
            return this.orientation;
        }

        public int hashCode() {
            String str = this.orientation;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "SetOrientation(orientation=" + this.orientation + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetStatusBarColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "statusBarColor", "", "statusBarStyle", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getStatusBarColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatusBarStyle", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetStatusBarColor;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetStatusBarColor implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final Integer statusBarColor;
        private final Integer statusBarStyle;

        public SetStatusBarColor() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ SetStatusBarColor copy$default(SetStatusBarColor setStatusBarColor, Integer num, Integer num2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = setStatusBarColor.statusBarColor;
            }
            if ((i10 & 2) != 0) {
                num2 = setStatusBarColor.statusBarStyle;
            }
            return setStatusBarColor.copy(num, num2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getStatusBarColor() {
            return this.statusBarColor;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getStatusBarStyle() {
            return this.statusBarStyle;
        }

        public final SetStatusBarColor copy(Integer statusBarColor, Integer statusBarStyle) {
            return new SetStatusBarColor(statusBarColor, statusBarStyle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetStatusBarColor)) {
                return false;
            }
            SetStatusBarColor setStatusBarColor = (SetStatusBarColor) other;
            return Intrinsics.areEqual(this.statusBarColor, setStatusBarColor.statusBarColor) && Intrinsics.areEqual(this.statusBarStyle, setStatusBarColor.statusBarStyle);
        }

        public final Integer getStatusBarColor() {
            return this.statusBarColor;
        }

        public final Integer getStatusBarStyle() {
            return this.statusBarStyle;
        }

        public int hashCode() {
            Integer num = this.statusBarColor;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.statusBarStyle;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            return "SetStatusBarColor(statusBarColor=" + this.statusBarColor + ", statusBarStyle=" + this.statusBarStyle + ")";
        }

        public SetStatusBarColor(Integer num, Integer num2) {
            this.statusBarColor = num;
            this.statusBarStyle = num2;
        }

        public /* synthetic */ SetStatusBarColor(Integer num, Integer num2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetTitleBarColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "titleBarColor", "", "<init>", "(Ljava/lang/Integer;)V", "getTitleBarColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetTitleBarColor;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetTitleBarColor implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final Integer titleBarColor;

        public SetTitleBarColor(Integer num) {
            this.titleBarColor = num;
        }

        public static /* synthetic */ SetTitleBarColor copy$default(SetTitleBarColor setTitleBarColor, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = setTitleBarColor.titleBarColor;
            }
            return setTitleBarColor.copy(num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getTitleBarColor() {
            return this.titleBarColor;
        }

        public final SetTitleBarColor copy(Integer titleBarColor) {
            return new SetTitleBarColor(titleBarColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetTitleBarColor) && Intrinsics.areEqual(this.titleBarColor, ((SetTitleBarColor) other).titleBarColor);
        }

        public final Integer getTitleBarColor() {
            return this.titleBarColor;
        }

        public int hashCode() {
            Integer num = this.titleBarColor;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "SetTitleBarColor(titleBarColor=" + this.titleBarColor + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetTitleBarImage;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "image", "", "<init>", "(Ljava/lang/String;)V", "getImage", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetTitleBarImage implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final String image;

        public SetTitleBarImage(String image) {
            Intrinsics.checkNotNullParameter(image, "image");
            this.image = image;
        }

        public static /* synthetic */ SetTitleBarImage copy$default(SetTitleBarImage setTitleBarImage, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = setTitleBarImage.image;
            }
            return setTitleBarImage.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImage() {
            return this.image;
        }

        public final SetTitleBarImage copy(String image) {
            Intrinsics.checkNotNullParameter(image, "image");
            return new SetTitleBarImage(image);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetTitleBarImage) && Intrinsics.areEqual(this.image, ((SetTitleBarImage) other).image);
        }

        public final String getImage() {
            return this.image;
        }

        public int hashCode() {
            return this.image.hashCode();
        }

        public String toString() {
            return "SetTitleBarImage(image=" + this.image + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetTitleBarText;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetTitleBarText implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final String text;

        public SetTitleBarText(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public static /* synthetic */ SetTitleBarText copy$default(SetTitleBarText setTitleBarText, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = setTitleBarText.text;
            }
            return setTitleBarText.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final SetTitleBarText copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new SetTitleBarText(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetTitleBarText) && Intrinsics.areEqual(this.text, ((SetTitleBarText) other).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "SetTitleBarText(text=" + this.text + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetTitleTextColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "titleTextColor", "", "<init>", "(Ljava/lang/Integer;)V", "getTitleTextColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetTitleTextColor;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetTitleTextColor implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final Integer titleTextColor;

        public SetTitleTextColor(Integer num) {
            this.titleTextColor = num;
        }

        public static /* synthetic */ SetTitleTextColor copy$default(SetTitleTextColor setTitleTextColor, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = setTitleTextColor.titleTextColor;
            }
            return setTitleTextColor.copy(num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getTitleTextColor() {
            return this.titleTextColor;
        }

        public final SetTitleTextColor copy(Integer titleTextColor) {
            return new SetTitleTextColor(titleTextColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetTitleTextColor) && Intrinsics.areEqual(this.titleTextColor, ((SetTitleTextColor) other).titleTextColor);
        }

        public final Integer getTitleTextColor() {
            return this.titleTextColor;
        }

        public int hashCode() {
            Integer num = this.titleTextColor;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "SetTitleTextColor(titleTextColor=" + this.titleTextColor + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetToolbarSeparatorColor;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "toolbarSeparatorColor", "", "<init>", "(Ljava/lang/Integer;)V", "getToolbarSeparatorColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetToolbarSeparatorColor;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetToolbarSeparatorColor implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final Integer toolbarSeparatorColor;

        public SetToolbarSeparatorColor() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ SetToolbarSeparatorColor copy$default(SetToolbarSeparatorColor setToolbarSeparatorColor, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = setToolbarSeparatorColor.toolbarSeparatorColor;
            }
            return setToolbarSeparatorColor.copy(num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getToolbarSeparatorColor() {
            return this.toolbarSeparatorColor;
        }

        public final SetToolbarSeparatorColor copy(Integer toolbarSeparatorColor) {
            return new SetToolbarSeparatorColor(toolbarSeparatorColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetToolbarSeparatorColor) && Intrinsics.areEqual(this.toolbarSeparatorColor, ((SetToolbarSeparatorColor) other).toolbarSeparatorColor);
        }

        public final Integer getToolbarSeparatorColor() {
            return this.toolbarSeparatorColor;
        }

        public int hashCode() {
            Integer num = this.toolbarSeparatorColor;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "SetToolbarSeparatorColor(toolbarSeparatorColor=" + this.toolbarSeparatorColor + ")";
        }

        public SetToolbarSeparatorColor(Integer num) {
            this.toolbarSeparatorColor = num;
        }

        public /* synthetic */ SetToolbarSeparatorColor(Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : num);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$SetToolbarSeparatorVisibility;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "toolbarSeparatorVisible", "", "<init>", "(Z)V", "getToolbarSeparatorVisible", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetToolbarSeparatorVisibility implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final boolean toolbarSeparatorVisible;

        public SetToolbarSeparatorVisibility(boolean z10) {
            this.toolbarSeparatorVisible = z10;
        }

        public static /* synthetic */ SetToolbarSeparatorVisibility copy$default(SetToolbarSeparatorVisibility setToolbarSeparatorVisibility, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = setToolbarSeparatorVisibility.toolbarSeparatorVisible;
            }
            return setToolbarSeparatorVisibility.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getToolbarSeparatorVisible() {
            return this.toolbarSeparatorVisible;
        }

        public final SetToolbarSeparatorVisibility copy(boolean toolbarSeparatorVisible) {
            return new SetToolbarSeparatorVisibility(toolbarSeparatorVisible);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetToolbarSeparatorVisibility) && this.toolbarSeparatorVisible == ((SetToolbarSeparatorVisibility) other).toolbarSeparatorVisible;
        }

        public final boolean getToolbarSeparatorVisible() {
            return this.toolbarSeparatorVisible;
        }

        public int hashCode() {
            return Boolean.hashCode(this.toolbarSeparatorVisible);
        }

        public String toString() {
            return "SetToolbarSeparatorVisibility(toolbarSeparatorVisible=" + this.toolbarSeparatorVisible + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$ShowMenuButton;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "showMenuButton", "", "<init>", "(Z)V", "getShowMenuButton", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowMenuButton implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final boolean showMenuButton;

        public ShowMenuButton(boolean z10) {
            this.showMenuButton = z10;
        }

        public static /* synthetic */ ShowMenuButton copy$default(ShowMenuButton showMenuButton, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = showMenuButton.showMenuButton;
            }
            return showMenuButton.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowMenuButton() {
            return this.showMenuButton;
        }

        public final ShowMenuButton copy(boolean showMenuButton) {
            return new ShowMenuButton(showMenuButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowMenuButton) && this.showMenuButton == ((ShowMenuButton) other).showMenuButton;
        }

        public final boolean getShowMenuButton() {
            return this.showMenuButton;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showMenuButton);
        }

        public String toString() {
            return "ShowMenuButton(showMenuButton=" + this.showMenuButton + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$ShowStatusBar;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "showStatusBar", "", "<init>", "(Z)V", "getShowStatusBar", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowStatusBar implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final boolean showStatusBar;

        public ShowStatusBar(boolean z10) {
            this.showStatusBar = z10;
        }

        public static /* synthetic */ ShowStatusBar copy$default(ShowStatusBar showStatusBar, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = showStatusBar.showStatusBar;
            }
            return showStatusBar.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowStatusBar() {
            return this.showStatusBar;
        }

        public final ShowStatusBar copy(boolean showStatusBar) {
            return new ShowStatusBar(showStatusBar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowStatusBar) && this.showStatusBar == ((ShowStatusBar) other).showStatusBar;
        }

        public final boolean getShowStatusBar() {
            return this.showStatusBar;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showStatusBar);
        }

        public String toString() {
            return "ShowStatusBar(showStatusBar=" + this.showStatusBar + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$ShowTitleBar;", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "showTitleBar", "", "<init>", "(Z)V", "getShowTitleBar", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowTitleBar implements PhoenixTitleBarPluginEvent {
        public static final int $stable = 0;
        private final boolean showTitleBar;

        public ShowTitleBar(boolean z10) {
            this.showTitleBar = z10;
        }

        public static /* synthetic */ ShowTitleBar copy$default(ShowTitleBar showTitleBar, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = showTitleBar.showTitleBar;
            }
            return showTitleBar.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowTitleBar() {
            return this.showTitleBar;
        }

        public final ShowTitleBar copy(boolean showTitleBar) {
            return new ShowTitleBar(showTitleBar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowTitleBar) && this.showTitleBar == ((ShowTitleBar) other).showTitleBar;
        }

        public final boolean getShowTitleBar() {
            return this.showTitleBar;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showTitleBar);
        }

        public String toString() {
            return "ShowTitleBar(showTitleBar=" + this.showTitleBar + ")";
        }
    }
}
