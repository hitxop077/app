package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeAnalyticsConfig;", "", "impressionEvent", "", "actionEvent", "dismissEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImpressionEvent", "()Ljava/lang/String;", "getActionEvent", "getDismissEvent", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SimpleNudgeAnalyticsConfig {
    public static final int $stable = 0;
    private final String actionEvent;
    private final String dismissEvent;
    private final String impressionEvent;

    public SimpleNudgeAnalyticsConfig() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SimpleNudgeAnalyticsConfig copy$default(SimpleNudgeAnalyticsConfig simpleNudgeAnalyticsConfig, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = simpleNudgeAnalyticsConfig.impressionEvent;
        }
        if ((i10 & 2) != 0) {
            str2 = simpleNudgeAnalyticsConfig.actionEvent;
        }
        if ((i10 & 4) != 0) {
            str3 = simpleNudgeAnalyticsConfig.dismissEvent;
        }
        return simpleNudgeAnalyticsConfig.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImpressionEvent() {
        return this.impressionEvent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionEvent() {
        return this.actionEvent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDismissEvent() {
        return this.dismissEvent;
    }

    public final SimpleNudgeAnalyticsConfig copy(String impressionEvent, String actionEvent, String dismissEvent) {
        return new SimpleNudgeAnalyticsConfig(impressionEvent, actionEvent, dismissEvent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleNudgeAnalyticsConfig)) {
            return false;
        }
        SimpleNudgeAnalyticsConfig simpleNudgeAnalyticsConfig = (SimpleNudgeAnalyticsConfig) other;
        return Intrinsics.areEqual(this.impressionEvent, simpleNudgeAnalyticsConfig.impressionEvent) && Intrinsics.areEqual(this.actionEvent, simpleNudgeAnalyticsConfig.actionEvent) && Intrinsics.areEqual(this.dismissEvent, simpleNudgeAnalyticsConfig.dismissEvent);
    }

    public final String getActionEvent() {
        return this.actionEvent;
    }

    public final String getDismissEvent() {
        return this.dismissEvent;
    }

    public final String getImpressionEvent() {
        return this.impressionEvent;
    }

    public int hashCode() {
        String str = this.impressionEvent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actionEvent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dismissEvent;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "SimpleNudgeAnalyticsConfig(impressionEvent=" + this.impressionEvent + ", actionEvent=" + this.actionEvent + ", dismissEvent=" + this.dismissEvent + ")";
    }

    public SimpleNudgeAnalyticsConfig(String str, String str2, String str3) {
        this.impressionEvent = str;
        this.actionEvent = str2;
        this.dismissEvent = str3;
    }

    public /* synthetic */ SimpleNudgeAnalyticsConfig(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
