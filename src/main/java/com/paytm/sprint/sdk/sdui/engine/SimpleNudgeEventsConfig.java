package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006\""}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeEventsConfig;", "", "emitOnShow", "", "emitOnDismiss", "emitOnAction", "onShow", "", "onDismiss", "onAction", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmitOnShow", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEmitOnDismiss", "getEmitOnAction", "getOnShow", "()Ljava/lang/String;", "getOnDismiss", "getOnAction", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeEventsConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SimpleNudgeEventsConfig {
    public static final int $stable = 0;
    private final Boolean emitOnAction;
    private final Boolean emitOnDismiss;
    private final Boolean emitOnShow;
    private final String onAction;
    private final String onDismiss;
    private final String onShow;

    public SimpleNudgeEventsConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ SimpleNudgeEventsConfig copy$default(SimpleNudgeEventsConfig simpleNudgeEventsConfig, Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = simpleNudgeEventsConfig.emitOnShow;
        }
        if ((i10 & 2) != 0) {
            bool2 = simpleNudgeEventsConfig.emitOnDismiss;
        }
        if ((i10 & 4) != 0) {
            bool3 = simpleNudgeEventsConfig.emitOnAction;
        }
        if ((i10 & 8) != 0) {
            str = simpleNudgeEventsConfig.onShow;
        }
        if ((i10 & 16) != 0) {
            str2 = simpleNudgeEventsConfig.onDismiss;
        }
        if ((i10 & 32) != 0) {
            str3 = simpleNudgeEventsConfig.onAction;
        }
        String str4 = str2;
        String str5 = str3;
        return simpleNudgeEventsConfig.copy(bool, bool2, bool3, str, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEmitOnShow() {
        return this.emitOnShow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getEmitOnDismiss() {
        return this.emitOnDismiss;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getEmitOnAction() {
        return this.emitOnAction;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOnShow() {
        return this.onShow;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOnDismiss() {
        return this.onDismiss;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOnAction() {
        return this.onAction;
    }

    public final SimpleNudgeEventsConfig copy(Boolean emitOnShow, Boolean emitOnDismiss, Boolean emitOnAction, String onShow, String onDismiss, String onAction) {
        return new SimpleNudgeEventsConfig(emitOnShow, emitOnDismiss, emitOnAction, onShow, onDismiss, onAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleNudgeEventsConfig)) {
            return false;
        }
        SimpleNudgeEventsConfig simpleNudgeEventsConfig = (SimpleNudgeEventsConfig) other;
        return Intrinsics.areEqual(this.emitOnShow, simpleNudgeEventsConfig.emitOnShow) && Intrinsics.areEqual(this.emitOnDismiss, simpleNudgeEventsConfig.emitOnDismiss) && Intrinsics.areEqual(this.emitOnAction, simpleNudgeEventsConfig.emitOnAction) && Intrinsics.areEqual(this.onShow, simpleNudgeEventsConfig.onShow) && Intrinsics.areEqual(this.onDismiss, simpleNudgeEventsConfig.onDismiss) && Intrinsics.areEqual(this.onAction, simpleNudgeEventsConfig.onAction);
    }

    public final Boolean getEmitOnAction() {
        return this.emitOnAction;
    }

    public final Boolean getEmitOnDismiss() {
        return this.emitOnDismiss;
    }

    public final Boolean getEmitOnShow() {
        return this.emitOnShow;
    }

    public final String getOnAction() {
        return this.onAction;
    }

    public final String getOnDismiss() {
        return this.onDismiss;
    }

    public final String getOnShow() {
        return this.onShow;
    }

    public int hashCode() {
        Boolean bool = this.emitOnShow;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.emitOnDismiss;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.emitOnAction;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.onShow;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.onDismiss;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.onAction;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "SimpleNudgeEventsConfig(emitOnShow=" + this.emitOnShow + ", emitOnDismiss=" + this.emitOnDismiss + ", emitOnAction=" + this.emitOnAction + ", onShow=" + this.onShow + ", onDismiss=" + this.onDismiss + ", onAction=" + this.onAction + ")";
    }

    public SimpleNudgeEventsConfig(Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3) {
        this.emitOnShow = bool;
        this.emitOnDismiss = bool2;
        this.emitOnAction = bool3;
        this.onShow = str;
        this.onDismiss = str2;
        this.onAction = str3;
    }

    public /* synthetic */ SimpleNudgeEventsConfig(Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2, (i10 & 4) != 0 ? null : bool3, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3);
    }
}
