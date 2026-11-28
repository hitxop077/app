package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/BorderValues;", "", p497q7.SFMiYa.WIDTH, "", "color", "", "radius", "<init>", "(ILjava/lang/String;Ljava/lang/Integer;)V", "getWidth", "()I", "getColor", "()Ljava/lang/String;", "getRadius", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/sdui/engine/BorderValues;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BorderValues {
    public static final int $stable = 0;
    private final String color;
    private final Integer radius;
    private final int width;

    public BorderValues() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ BorderValues copy$default(BorderValues borderValues, int i10, String str, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = borderValues.width;
        }
        if ((i11 & 2) != 0) {
            str = borderValues.color;
        }
        if ((i11 & 4) != 0) {
            num = borderValues.radius;
        }
        return borderValues.copy(i10, str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRadius() {
        return this.radius;
    }

    public final BorderValues copy(int width, String color, Integer radius) {
        Intrinsics.checkNotNullParameter(color, "color");
        return new BorderValues(width, color, radius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderValues)) {
            return false;
        }
        BorderValues borderValues = (BorderValues) other;
        return this.width == borderValues.width && Intrinsics.areEqual(this.color, borderValues.color) && Intrinsics.areEqual(this.radius, borderValues.radius);
    }

    public final String getColor() {
        return this.color;
    }

    public final Integer getRadius() {
        return this.radius;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.width) * 31) + this.color.hashCode()) * 31;
        Integer num = this.radius;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "BorderValues(width=" + this.width + ", color=" + this.color + ", radius=" + this.radius + ")";
    }

    public BorderValues(int i10, String color, Integer num) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.width = i10;
        this.color = color;
        this.radius = num;
    }

    public /* synthetic */ BorderValues(int i10, String str, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 1 : i10, (i11 & 2) != 0 ? "#E0E0E0" : str, (i11 & 4) != 0 ? null : num);
    }
}
