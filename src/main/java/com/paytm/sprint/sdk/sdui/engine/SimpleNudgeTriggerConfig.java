package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeTriggerConfig;", "", "showOn", "", "<init>", "(Ljava/lang/String;)V", "getShowOn", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SimpleNudgeTriggerConfig {
    public static final int $stable = 0;
    private final String showOn;

    public SimpleNudgeTriggerConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SimpleNudgeTriggerConfig copy$default(SimpleNudgeTriggerConfig simpleNudgeTriggerConfig, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = simpleNudgeTriggerConfig.showOn;
        }
        return simpleNudgeTriggerConfig.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShowOn() {
        return this.showOn;
    }

    public final SimpleNudgeTriggerConfig copy(String showOn) {
        Intrinsics.checkNotNullParameter(showOn, "showOn");
        return new SimpleNudgeTriggerConfig(showOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SimpleNudgeTriggerConfig) && Intrinsics.areEqual(this.showOn, ((SimpleNudgeTriggerConfig) other).showOn);
    }

    public final String getShowOn() {
        return this.showOn;
    }

    public int hashCode() {
        return this.showOn.hashCode();
    }

    public String toString() {
        return "SimpleNudgeTriggerConfig(showOn=" + this.showOn + ")";
    }

    public SimpleNudgeTriggerConfig(String showOn) {
        Intrinsics.checkNotNullParameter(showOn, "showOn");
        this.showOn = showOn;
    }

    public /* synthetic */ SimpleNudgeTriggerConfig(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "on_long_press" : str);
    }
}
