package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeActionAppearanceConfig;", "", "colors", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeActionChromeColors;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeActionChromeColors;)V", "getColors", "()Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeActionChromeColors;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SimpleNudgeActionAppearanceConfig {
    public static final int $stable = 0;
    private final SimpleNudgeActionChromeColors colors;

    public SimpleNudgeActionAppearanceConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SimpleNudgeActionAppearanceConfig copy$default(SimpleNudgeActionAppearanceConfig simpleNudgeActionAppearanceConfig, SimpleNudgeActionChromeColors simpleNudgeActionChromeColors, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            simpleNudgeActionChromeColors = simpleNudgeActionAppearanceConfig.colors;
        }
        return simpleNudgeActionAppearanceConfig.copy(simpleNudgeActionChromeColors);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SimpleNudgeActionChromeColors getColors() {
        return this.colors;
    }

    public final SimpleNudgeActionAppearanceConfig copy(SimpleNudgeActionChromeColors colors) {
        return new SimpleNudgeActionAppearanceConfig(colors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SimpleNudgeActionAppearanceConfig) && Intrinsics.areEqual(this.colors, ((SimpleNudgeActionAppearanceConfig) other).colors);
    }

    public final SimpleNudgeActionChromeColors getColors() {
        return this.colors;
    }

    public int hashCode() {
        SimpleNudgeActionChromeColors simpleNudgeActionChromeColors = this.colors;
        if (simpleNudgeActionChromeColors == null) {
            return 0;
        }
        return simpleNudgeActionChromeColors.hashCode();
    }

    public String toString() {
        return "SimpleNudgeActionAppearanceConfig(colors=" + this.colors + ")";
    }

    public SimpleNudgeActionAppearanceConfig(SimpleNudgeActionChromeColors simpleNudgeActionChromeColors) {
        this.colors = simpleNudgeActionChromeColors;
    }

    public /* synthetic */ SimpleNudgeActionAppearanceConfig(SimpleNudgeActionChromeColors simpleNudgeActionChromeColors, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : simpleNudgeActionChromeColors);
    }
}
