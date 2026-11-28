package com.paytm.sprint.sdk.sdui.theme;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeData;", "", "colors", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorStrings;", "typographyJson", "Lcom/paytm/sprint/sdk/sdui/theme/SDUITypographyJson;", "spacing", "Lcom/paytm/sprint/sdk/sdui/theme/SDUISpacing;", "borderRadius", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIBorderRadius;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorStrings;Lcom/paytm/sprint/sdk/sdui/theme/SDUITypographyJson;Lcom/paytm/sprint/sdk/sdui/theme/SDUISpacing;Lcom/paytm/sprint/sdk/sdui/theme/SDUIBorderRadius;)V", "getColors", "()Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorStrings;", "getTypographyJson", "()Lcom/paytm/sprint/sdk/sdui/theme/SDUITypographyJson;", "getSpacing", "()Lcom/paytm/sprint/sdk/sdui/theme/SDUISpacing;", "getBorderRadius", "()Lcom/paytm/sprint/sdk/sdui/theme/SDUIBorderRadius;", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SDUIThemeData {
    public static final int $stable = 0;
    private final SDUIBorderRadius borderRadius;
    private final SDUIColorStrings colors;
    private final SDUISpacing spacing;
    private final SDUITypographyJson typographyJson;

    public SDUIThemeData() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ SDUIThemeData copy$default(SDUIThemeData sDUIThemeData, SDUIColorStrings sDUIColorStrings, SDUITypographyJson sDUITypographyJson, SDUISpacing sDUISpacing, SDUIBorderRadius sDUIBorderRadius, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sDUIColorStrings = sDUIThemeData.colors;
        }
        if ((i10 & 2) != 0) {
            sDUITypographyJson = sDUIThemeData.typographyJson;
        }
        if ((i10 & 4) != 0) {
            sDUISpacing = sDUIThemeData.spacing;
        }
        if ((i10 & 8) != 0) {
            sDUIBorderRadius = sDUIThemeData.borderRadius;
        }
        return sDUIThemeData.copy(sDUIColorStrings, sDUITypographyJson, sDUISpacing, sDUIBorderRadius);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SDUIColorStrings getColors() {
        return this.colors;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SDUITypographyJson getTypographyJson() {
        return this.typographyJson;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SDUISpacing getSpacing() {
        return this.spacing;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SDUIBorderRadius getBorderRadius() {
        return this.borderRadius;
    }

    public final SDUIThemeData copy(SDUIColorStrings colors, SDUITypographyJson typographyJson, SDUISpacing spacing, SDUIBorderRadius borderRadius) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(typographyJson, "typographyJson");
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        Intrinsics.checkNotNullParameter(borderRadius, "borderRadius");
        return new SDUIThemeData(colors, typographyJson, spacing, borderRadius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIThemeData)) {
            return false;
        }
        SDUIThemeData sDUIThemeData = (SDUIThemeData) other;
        return Intrinsics.areEqual(this.colors, sDUIThemeData.colors) && Intrinsics.areEqual(this.typographyJson, sDUIThemeData.typographyJson) && Intrinsics.areEqual(this.spacing, sDUIThemeData.spacing) && Intrinsics.areEqual(this.borderRadius, sDUIThemeData.borderRadius);
    }

    public final SDUIBorderRadius getBorderRadius() {
        return this.borderRadius;
    }

    public final SDUIColorStrings getColors() {
        return this.colors;
    }

    public final SDUISpacing getSpacing() {
        return this.spacing;
    }

    public final SDUITypographyJson getTypographyJson() {
        return this.typographyJson;
    }

    public int hashCode() {
        return (((((this.colors.hashCode() * 31) + this.typographyJson.hashCode()) * 31) + this.spacing.hashCode()) * 31) + this.borderRadius.hashCode();
    }

    public String toString() {
        return "SDUIThemeData(colors=" + this.colors + ", typographyJson=" + this.typographyJson + ", spacing=" + this.spacing + ", borderRadius=" + this.borderRadius + ")";
    }

    public SDUIThemeData(SDUIColorStrings colors, SDUITypographyJson typographyJson, SDUISpacing spacing, SDUIBorderRadius borderRadius) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(typographyJson, "typographyJson");
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        Intrinsics.checkNotNullParameter(borderRadius, "borderRadius");
        this.colors = colors;
        this.typographyJson = typographyJson;
        this.spacing = spacing;
        this.borderRadius = borderRadius;
    }

    public /* synthetic */ SDUIThemeData(SDUIColorStrings sDUIColorStrings, SDUITypographyJson sDUITypographyJson, SDUISpacing sDUISpacing, SDUIBorderRadius sDUIBorderRadius, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new SDUIColorStrings(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null) : sDUIColorStrings, (i10 & 2) != 0 ? new SDUITypographyJson(null, null, null, null, null, null, null, null, null, 511, null) : sDUITypographyJson, (i10 & 4) != 0 ? new SDUISpacing(0, 0, 0, 0, 0, 0, 63, null) : sDUISpacing, (i10 & 8) != 0 ? new SDUIBorderRadius(0, 0, 0, 0, 0, 0, 0, 127, null) : sDUIBorderRadius);
    }
}
