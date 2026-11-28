package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006!"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/PressFeedbackValues;", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "type", "Lcom/paytm/sprint/sdk/sdui/engine/PressFeedbackType;", "color", "", "android", "Lcom/paytm/sprint/sdk/sdui/engine/AndroidPressFeedbackValues;", "respondsToAncestor", "<init>", "(ZLcom/paytm/sprint/sdk/sdui/engine/PressFeedbackType;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/AndroidPressFeedbackValues;Z)V", "getEnabled", "()Z", "getType", "()Lcom/paytm/sprint/sdk/sdui/engine/PressFeedbackType;", "getColor", "()Ljava/lang/String;", "getAndroid", "()Lcom/paytm/sprint/sdk/sdui/engine/AndroidPressFeedbackValues;", "getRespondsToAncestor", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PressFeedbackValues {
    public static final int $stable = 0;
    private final AndroidPressFeedbackValues android;
    private final String color;
    private final boolean enabled;
    private final boolean respondsToAncestor;
    private final PressFeedbackType type;

    public PressFeedbackValues() {
        this(false, null, null, null, false, 31, null);
    }

    public static /* synthetic */ PressFeedbackValues copy$default(PressFeedbackValues pressFeedbackValues, boolean z10, PressFeedbackType pressFeedbackType, String str, AndroidPressFeedbackValues androidPressFeedbackValues, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = pressFeedbackValues.enabled;
        }
        if ((i10 & 2) != 0) {
            pressFeedbackType = pressFeedbackValues.type;
        }
        if ((i10 & 4) != 0) {
            str = pressFeedbackValues.color;
        }
        if ((i10 & 8) != 0) {
            androidPressFeedbackValues = pressFeedbackValues.android;
        }
        if ((i10 & 16) != 0) {
            z11 = pressFeedbackValues.respondsToAncestor;
        }
        boolean z12 = z11;
        String str2 = str;
        return pressFeedbackValues.copy(z10, pressFeedbackType, str2, androidPressFeedbackValues, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PressFeedbackType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AndroidPressFeedbackValues getAndroid() {
        return this.android;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getRespondsToAncestor() {
        return this.respondsToAncestor;
    }

    public final PressFeedbackValues copy(boolean enabled, PressFeedbackType type, String color, AndroidPressFeedbackValues android2, boolean respondsToAncestor) {
        return new PressFeedbackValues(enabled, type, color, android2, respondsToAncestor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PressFeedbackValues)) {
            return false;
        }
        PressFeedbackValues pressFeedbackValues = (PressFeedbackValues) other;
        return this.enabled == pressFeedbackValues.enabled && this.type == pressFeedbackValues.type && Intrinsics.areEqual(this.color, pressFeedbackValues.color) && Intrinsics.areEqual(this.android, pressFeedbackValues.android) && this.respondsToAncestor == pressFeedbackValues.respondsToAncestor;
    }

    public final AndroidPressFeedbackValues getAndroid() {
        return this.android;
    }

    public final String getColor() {
        return this.color;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getRespondsToAncestor() {
        return this.respondsToAncestor;
    }

    public final PressFeedbackType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        PressFeedbackType pressFeedbackType = this.type;
        int iHashCode2 = (iHashCode + (pressFeedbackType == null ? 0 : pressFeedbackType.hashCode())) * 31;
        String str = this.color;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        AndroidPressFeedbackValues androidPressFeedbackValues = this.android;
        return ((iHashCode3 + (androidPressFeedbackValues != null ? androidPressFeedbackValues.hashCode() : 0)) * 31) + Boolean.hashCode(this.respondsToAncestor);
    }

    public String toString() {
        return "PressFeedbackValues(enabled=" + this.enabled + ", type=" + this.type + ", color=" + this.color + ", android=" + this.android + ", respondsToAncestor=" + this.respondsToAncestor + ")";
    }

    public PressFeedbackValues(boolean z10, PressFeedbackType pressFeedbackType, String str, AndroidPressFeedbackValues androidPressFeedbackValues, boolean z11) {
        this.enabled = z10;
        this.type = pressFeedbackType;
        this.color = str;
        this.android = androidPressFeedbackValues;
        this.respondsToAncestor = z11;
    }

    public /* synthetic */ PressFeedbackValues(boolean z10, PressFeedbackType pressFeedbackType, String str, AndroidPressFeedbackValues androidPressFeedbackValues, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? null : pressFeedbackType, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : androidPressFeedbackValues, (i10 & 16) != 0 ? false : z11);
    }
}
