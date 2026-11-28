package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/AndroidPressFeedbackValues;", "", "bounded", "", "radius", "", "<init>", "(ZLjava/lang/Integer;)V", "getBounded", "()Z", "getRadius", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ZLjava/lang/Integer;)Lcom/paytm/sprint/sdk/sdui/engine/AndroidPressFeedbackValues;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AndroidPressFeedbackValues {
    public static final int $stable = 0;
    private final boolean bounded;
    private final Integer radius;

    public AndroidPressFeedbackValues() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ AndroidPressFeedbackValues copy$default(AndroidPressFeedbackValues androidPressFeedbackValues, boolean z10, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = androidPressFeedbackValues.bounded;
        }
        if ((i10 & 2) != 0) {
            num = androidPressFeedbackValues.radius;
        }
        return androidPressFeedbackValues.copy(z10, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getBounded() {
        return this.bounded;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRadius() {
        return this.radius;
    }

    public final AndroidPressFeedbackValues copy(boolean bounded, Integer radius) {
        return new AndroidPressFeedbackValues(bounded, radius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidPressFeedbackValues)) {
            return false;
        }
        AndroidPressFeedbackValues androidPressFeedbackValues = (AndroidPressFeedbackValues) other;
        return this.bounded == androidPressFeedbackValues.bounded && Intrinsics.areEqual(this.radius, androidPressFeedbackValues.radius);
    }

    public final boolean getBounded() {
        return this.bounded;
    }

    public final Integer getRadius() {
        return this.radius;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.bounded) * 31;
        Integer num = this.radius;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "AndroidPressFeedbackValues(bounded=" + this.bounded + ", radius=" + this.radius + ")";
    }

    public AndroidPressFeedbackValues(boolean z10, Integer num) {
        this.bounded = z10;
        this.radius = num;
    }

    public /* synthetic */ AndroidPressFeedbackValues(boolean z10, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? null : num);
    }
}
