package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/NudgeAppearanceConfig;", "", "showOn", "", "showWhen", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getShowOn", "()Ljava/lang/String;", "getShowWhen", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NudgeAppearanceConfig {
    public static final int $stable = 0;
    private final String showOn;
    private final String showWhen;

    public NudgeAppearanceConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NudgeAppearanceConfig copy$default(NudgeAppearanceConfig nudgeAppearanceConfig, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nudgeAppearanceConfig.showOn;
        }
        if ((i10 & 2) != 0) {
            str2 = nudgeAppearanceConfig.showWhen;
        }
        return nudgeAppearanceConfig.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShowOn() {
        return this.showOn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShowWhen() {
        return this.showWhen;
    }

    public final NudgeAppearanceConfig copy(String showOn, String showWhen) {
        Intrinsics.checkNotNullParameter(showOn, "showOn");
        return new NudgeAppearanceConfig(showOn, showWhen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NudgeAppearanceConfig)) {
            return false;
        }
        NudgeAppearanceConfig nudgeAppearanceConfig = (NudgeAppearanceConfig) other;
        return Intrinsics.areEqual(this.showOn, nudgeAppearanceConfig.showOn) && Intrinsics.areEqual(this.showWhen, nudgeAppearanceConfig.showWhen);
    }

    public final String getShowOn() {
        return this.showOn;
    }

    public final String getShowWhen() {
        return this.showWhen;
    }

    public int hashCode() {
        int iHashCode = this.showOn.hashCode() * 31;
        String str = this.showWhen;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "NudgeAppearanceConfig(showOn=" + this.showOn + ", showWhen=" + this.showWhen + ")";
    }

    public NudgeAppearanceConfig(String showOn, String str) {
        Intrinsics.checkNotNullParameter(showOn, "showOn");
        this.showOn = showOn;
        this.showWhen = str;
    }

    public /* synthetic */ NudgeAppearanceConfig(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "long_press" : str, (i10 & 2) != 0 ? null : str2);
    }
}
