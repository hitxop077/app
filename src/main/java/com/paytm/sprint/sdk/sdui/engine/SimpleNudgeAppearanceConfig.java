package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J2\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeAppearanceConfig;", "", "colors", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeChromeColors;", "cornerRadiusDp", "", "showDismissButton", "", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeChromeColors;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getColors", "()Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeChromeColors;", "getCornerRadiusDp", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShowDismissButton", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeChromeColors;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeAppearanceConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SimpleNudgeAppearanceConfig {
    public static final int $stable = 0;
    private final SimpleNudgeChromeColors colors;
    private final Integer cornerRadiusDp;
    private final Boolean showDismissButton;

    public SimpleNudgeAppearanceConfig() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SimpleNudgeAppearanceConfig copy$default(SimpleNudgeAppearanceConfig simpleNudgeAppearanceConfig, SimpleNudgeChromeColors simpleNudgeChromeColors, Integer num, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            simpleNudgeChromeColors = simpleNudgeAppearanceConfig.colors;
        }
        if ((i10 & 2) != 0) {
            num = simpleNudgeAppearanceConfig.cornerRadiusDp;
        }
        if ((i10 & 4) != 0) {
            bool = simpleNudgeAppearanceConfig.showDismissButton;
        }
        return simpleNudgeAppearanceConfig.copy(simpleNudgeChromeColors, num, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SimpleNudgeChromeColors getColors() {
        return this.colors;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCornerRadiusDp() {
        return this.cornerRadiusDp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getShowDismissButton() {
        return this.showDismissButton;
    }

    public final SimpleNudgeAppearanceConfig copy(SimpleNudgeChromeColors colors, Integer cornerRadiusDp, Boolean showDismissButton) {
        return new SimpleNudgeAppearanceConfig(colors, cornerRadiusDp, showDismissButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleNudgeAppearanceConfig)) {
            return false;
        }
        SimpleNudgeAppearanceConfig simpleNudgeAppearanceConfig = (SimpleNudgeAppearanceConfig) other;
        return Intrinsics.areEqual(this.colors, simpleNudgeAppearanceConfig.colors) && Intrinsics.areEqual(this.cornerRadiusDp, simpleNudgeAppearanceConfig.cornerRadiusDp) && Intrinsics.areEqual(this.showDismissButton, simpleNudgeAppearanceConfig.showDismissButton);
    }

    public final SimpleNudgeChromeColors getColors() {
        return this.colors;
    }

    public final Integer getCornerRadiusDp() {
        return this.cornerRadiusDp;
    }

    public final Boolean getShowDismissButton() {
        return this.showDismissButton;
    }

    public int hashCode() {
        SimpleNudgeChromeColors simpleNudgeChromeColors = this.colors;
        int iHashCode = (simpleNudgeChromeColors == null ? 0 : simpleNudgeChromeColors.hashCode()) * 31;
        Integer num = this.cornerRadiusDp;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.showDismissButton;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SimpleNudgeAppearanceConfig(colors=" + this.colors + ", cornerRadiusDp=" + this.cornerRadiusDp + ", showDismissButton=" + this.showDismissButton + ")";
    }

    public SimpleNudgeAppearanceConfig(SimpleNudgeChromeColors simpleNudgeChromeColors, Integer num, Boolean bool) {
        this.colors = simpleNudgeChromeColors;
        this.cornerRadiusDp = num;
        this.showDismissButton = bool;
    }

    public /* synthetic */ SimpleNudgeAppearanceConfig(SimpleNudgeChromeColors simpleNudgeChromeColors, Integer num, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : simpleNudgeChromeColors, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : bool);
    }
}
