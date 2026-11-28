package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ShadowValues;", "", "elevation", "", "color", "", "<init>", "(ILjava/lang/String;)V", "getElevation", "()I", "getColor", "()Ljava/lang/String;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShadowValues {
    public static final int $stable = 0;
    private final String color;
    private final int elevation;

    public ShadowValues() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ShadowValues copy$default(ShadowValues shadowValues, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = shadowValues.elevation;
        }
        if ((i11 & 2) != 0) {
            str = shadowValues.color;
        }
        return shadowValues.copy(i10, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getElevation() {
        return this.elevation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    public final ShadowValues copy(int elevation, String color) {
        return new ShadowValues(elevation, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShadowValues)) {
            return false;
        }
        ShadowValues shadowValues = (ShadowValues) other;
        return this.elevation == shadowValues.elevation && Intrinsics.areEqual(this.color, shadowValues.color);
    }

    public final String getColor() {
        return this.color;
    }

    public final int getElevation() {
        return this.elevation;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.elevation) * 31;
        String str = this.color;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ShadowValues(elevation=" + this.elevation + ", color=" + this.color + ")";
    }

    public ShadowValues(int i10, String str) {
        this.elevation = i10;
        this.color = str;
    }

    public /* synthetic */ ShadowValues(int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 4 : i10, (i11 & 2) != 0 ? null : str);
    }
}
