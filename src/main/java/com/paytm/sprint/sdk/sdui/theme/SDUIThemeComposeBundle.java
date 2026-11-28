package com.paytm.sprint.sdk.sdui.theme;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/SDUIThemeComposeBundle;", "", "colors", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorsCompose;", "typography", "Lcom/paytm/sprint/sdk/sdui/theme/SDUITypographyCompose;", "spacing", "Lcom/paytm/sprint/sdk/sdui/theme/SDUISpacing;", "borderRadius", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIBorderRadius;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorsCompose;Lcom/paytm/sprint/sdk/sdui/theme/SDUITypographyCompose;Lcom/paytm/sprint/sdk/sdui/theme/SDUISpacing;Lcom/paytm/sprint/sdk/sdui/theme/SDUIBorderRadius;)V", "getColors", "()Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorsCompose;", "getTypography", "()Lcom/paytm/sprint/sdk/sdui/theme/SDUITypographyCompose;", "getSpacing", "()Lcom/paytm/sprint/sdk/sdui/theme/SDUISpacing;", "getBorderRadius", "()Lcom/paytm/sprint/sdk/sdui/theme/SDUIBorderRadius;", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SDUIThemeComposeBundle {
    public static final int $stable = 0;
    private final SDUIBorderRadius borderRadius;
    private final SDUIColorsCompose colors;
    private final SDUISpacing spacing;
    private final SDUITypographyCompose typography;

    public SDUIThemeComposeBundle() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ SDUIThemeComposeBundle copy$default(SDUIThemeComposeBundle sDUIThemeComposeBundle, SDUIColorsCompose sDUIColorsCompose, SDUITypographyCompose sDUITypographyCompose, SDUISpacing sDUISpacing, SDUIBorderRadius sDUIBorderRadius, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sDUIColorsCompose = sDUIThemeComposeBundle.colors;
        }
        if ((i10 & 2) != 0) {
            sDUITypographyCompose = sDUIThemeComposeBundle.typography;
        }
        if ((i10 & 4) != 0) {
            sDUISpacing = sDUIThemeComposeBundle.spacing;
        }
        if ((i10 & 8) != 0) {
            sDUIBorderRadius = sDUIThemeComposeBundle.borderRadius;
        }
        return sDUIThemeComposeBundle.copy(sDUIColorsCompose, sDUITypographyCompose, sDUISpacing, sDUIBorderRadius);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SDUIColorsCompose getColors() {
        return this.colors;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SDUITypographyCompose getTypography() {
        return this.typography;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SDUISpacing getSpacing() {
        return this.spacing;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SDUIBorderRadius getBorderRadius() {
        return this.borderRadius;
    }

    public final SDUIThemeComposeBundle copy(SDUIColorsCompose colors, SDUITypographyCompose typography, SDUISpacing spacing, SDUIBorderRadius borderRadius) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(typography, "typography");
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        Intrinsics.checkNotNullParameter(borderRadius, "borderRadius");
        return new SDUIThemeComposeBundle(colors, typography, spacing, borderRadius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIThemeComposeBundle)) {
            return false;
        }
        SDUIThemeComposeBundle sDUIThemeComposeBundle = (SDUIThemeComposeBundle) other;
        return Intrinsics.areEqual(this.colors, sDUIThemeComposeBundle.colors) && Intrinsics.areEqual(this.typography, sDUIThemeComposeBundle.typography) && Intrinsics.areEqual(this.spacing, sDUIThemeComposeBundle.spacing) && Intrinsics.areEqual(this.borderRadius, sDUIThemeComposeBundle.borderRadius);
    }

    public final SDUIBorderRadius getBorderRadius() {
        return this.borderRadius;
    }

    public final SDUIColorsCompose getColors() {
        return this.colors;
    }

    public final SDUISpacing getSpacing() {
        return this.spacing;
    }

    public final SDUITypographyCompose getTypography() {
        return this.typography;
    }

    public int hashCode() {
        return (((((this.colors.hashCode() * 31) + this.typography.hashCode()) * 31) + this.spacing.hashCode()) * 31) + this.borderRadius.hashCode();
    }

    public String toString() {
        return "SDUIThemeComposeBundle(colors=" + this.colors + ", typography=" + this.typography + ", spacing=" + this.spacing + ", borderRadius=" + this.borderRadius + ")";
    }

    public SDUIThemeComposeBundle(SDUIColorsCompose colors, SDUITypographyCompose typography, SDUISpacing spacing, SDUIBorderRadius borderRadius) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(typography, "typography");
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        Intrinsics.checkNotNullParameter(borderRadius, "borderRadius");
        this.colors = colors;
        this.typography = typography;
        this.spacing = spacing;
        this.borderRadius = borderRadius;
    }

    public /* synthetic */ SDUIThemeComposeBundle(SDUIColorsCompose sDUIColorsCompose, SDUITypographyCompose sDUITypographyCompose, SDUISpacing sDUISpacing, SDUIBorderRadius sDUIBorderRadius, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new SDUIColorsCompose(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 16383, null) : sDUIColorsCompose, (i10 & 2) != 0 ? new SDUITypographyCompose(null, null, null, null, null, null, null, null, null, 511, null) : sDUITypographyCompose, (i10 & 4) != 0 ? new SDUISpacing(0, 0, 0, 0, 0, 0, 63, null) : sDUISpacing, (i10 & 8) != 0 ? new SDUIBorderRadius(0, 0, 0, 0, 0, 0, 0, 127, null) : sDUIBorderRadius);
    }
}
