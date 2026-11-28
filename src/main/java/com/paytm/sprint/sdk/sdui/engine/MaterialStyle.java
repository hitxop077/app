package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JR\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;", "", "type", "", p497q7.SFMiYa.INSURANCE_VARIENT, "tint", "shape", "cornerRadius", "", "interactive", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)V", "getType", "()Ljava/lang/String;", "getVariant", "getTint", "getShape", "getCornerRadius", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInteractive", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MaterialStyle {
    public static final int $stable = 0;
    private final Integer cornerRadius;
    private final boolean interactive;
    private final String shape;
    private final String tint;
    private final String type;
    private final String variant;

    public MaterialStyle(String type, String str, String str2, String str3, Integer num, boolean z10) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.variant = str;
        this.tint = str2;
        this.shape = str3;
        this.cornerRadius = num;
        this.interactive = z10;
    }

    public static /* synthetic */ MaterialStyle copy$default(MaterialStyle materialStyle, String str, String str2, String str3, String str4, Integer num, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = materialStyle.type;
        }
        if ((i10 & 2) != 0) {
            str2 = materialStyle.variant;
        }
        if ((i10 & 4) != 0) {
            str3 = materialStyle.tint;
        }
        if ((i10 & 8) != 0) {
            str4 = materialStyle.shape;
        }
        if ((i10 & 16) != 0) {
            num = materialStyle.cornerRadius;
        }
        if ((i10 & 32) != 0) {
            z10 = materialStyle.interactive;
        }
        Integer num2 = num;
        boolean z11 = z10;
        return materialStyle.copy(str, str2, str3, str4, num2, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTint() {
        return this.tint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getInteractive() {
        return this.interactive;
    }

    public final MaterialStyle copy(String type, String variant, String tint, String shape, Integer cornerRadius, boolean interactive) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new MaterialStyle(type, variant, tint, shape, cornerRadius, interactive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaterialStyle)) {
            return false;
        }
        MaterialStyle materialStyle = (MaterialStyle) other;
        return Intrinsics.areEqual(this.type, materialStyle.type) && Intrinsics.areEqual(this.variant, materialStyle.variant) && Intrinsics.areEqual(this.tint, materialStyle.tint) && Intrinsics.areEqual(this.shape, materialStyle.shape) && Intrinsics.areEqual(this.cornerRadius, materialStyle.cornerRadius) && this.interactive == materialStyle.interactive;
    }

    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    public final boolean getInteractive() {
        return this.interactive;
    }

    public final String getShape() {
        return this.shape;
    }

    public final String getTint() {
        return this.tint;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVariant() {
        return this.variant;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.variant;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tint;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shape;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.cornerRadius;
        return ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.interactive);
    }

    public String toString() {
        return "MaterialStyle(type=" + this.type + ", variant=" + this.variant + ", tint=" + this.tint + ", shape=" + this.shape + ", cornerRadius=" + this.cornerRadius + ", interactive=" + this.interactive + ")";
    }

    public /* synthetic */ MaterialStyle(String str, String str2, String str3, String str4, Integer num, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? false : z10);
    }
}
