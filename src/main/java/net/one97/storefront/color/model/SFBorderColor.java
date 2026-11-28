package net.one97.storefront.color.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lnet/one97/storefront/color/model/SFBorderColor;", "Lnet/one97/storefront/color/model/SFBaseColorModel;", "colorEnum", "Lnet/one97/storefront/color/SFPalette$BORDER;", "defaultColor", "", "sfDrivenColor", "", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/color/SFPalette$BORDER;ILjava/lang/String;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getColorEnum", "()Lnet/one97/storefront/color/SFPalette$BORDER;", "getDefaultColor", "()I", "getSfDrivenColor", "()Ljava/lang/String;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SFBorderColor extends SFBaseColorModel {
    public static final int $stable = 8;
    private final SFPalette.BORDER colorEnum;
    private final CustomAction customAction;
    private final int defaultColor;
    private final String sfDrivenColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFBorderColor(SFPalette.BORDER colorEnum, int i10, String str, CustomAction customAction) {
        super(colorEnum, i10, str, customAction);
        Intrinsics.checkNotNullParameter(colorEnum, "colorEnum");
        this.colorEnum = colorEnum;
        this.defaultColor = i10;
        this.sfDrivenColor = str;
        this.customAction = customAction;
    }

    public static /* synthetic */ SFBorderColor copy$default(SFBorderColor sFBorderColor, SFPalette.BORDER border, int i10, String str, CustomAction customAction, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            border = sFBorderColor.colorEnum;
        }
        if ((i11 & 2) != 0) {
            i10 = sFBorderColor.defaultColor;
        }
        if ((i11 & 4) != 0) {
            str = sFBorderColor.sfDrivenColor;
        }
        if ((i11 & 8) != 0) {
            customAction = sFBorderColor.customAction;
        }
        return sFBorderColor.copy(border, i10, str, customAction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SFPalette.BORDER getColorEnum() {
        return this.colorEnum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDefaultColor() {
        return this.defaultColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSfDrivenColor() {
        return this.sfDrivenColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final SFBorderColor copy(SFPalette.BORDER colorEnum, int defaultColor, String sfDrivenColor, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(colorEnum, "colorEnum");
        return new SFBorderColor(colorEnum, defaultColor, sfDrivenColor, customAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SFBorderColor)) {
            return false;
        }
        SFBorderColor sFBorderColor = (SFBorderColor) other;
        return this.colorEnum == sFBorderColor.colorEnum && this.defaultColor == sFBorderColor.defaultColor && Intrinsics.areEqual(this.sfDrivenColor, sFBorderColor.sfDrivenColor) && Intrinsics.areEqual(this.customAction, sFBorderColor.customAction);
    }

    @Override // net.one97.storefront.color.model.SFBaseColorModel
    public CustomAction getCustomAction() {
        return this.customAction;
    }

    @Override // net.one97.storefront.color.model.SFBaseColorModel
    public int getDefaultColor() {
        return this.defaultColor;
    }

    @Override // net.one97.storefront.color.model.SFBaseColorModel
    public String getSfDrivenColor() {
        return this.sfDrivenColor;
    }

    public int hashCode() {
        int iHashCode = ((this.colorEnum.hashCode() * 31) + Integer.hashCode(this.defaultColor)) * 31;
        String str = this.sfDrivenColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CustomAction customAction = this.customAction;
        return iHashCode2 + (customAction != null ? customAction.hashCode() : 0);
    }

    public String toString() {
        return "SFBorderColor(colorEnum=" + this.colorEnum + ", defaultColor=" + this.defaultColor + ", sfDrivenColor=" + this.sfDrivenColor + ", customAction=" + this.customAction + ")";
    }

    @Override // net.one97.storefront.color.model.SFBaseColorModel
    public SFPalette.BORDER getColorEnum() {
        return this.colorEnum;
    }
}
