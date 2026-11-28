package net.one97.storefront.widgets.providers;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lnet/one97/storefront/widgets/providers/FloatingLayoutConfig;", "", "xPerc", "", "yPerc", "widthPerc", "aspectRatio", "", "bottomOffsetPx", "marginHorizontalPx", "<init>", "(IIIDII)V", "getXPerc", "()I", "getYPerc", "getWidthPerc", "getAspectRatio", "()D", "getBottomOffsetPx", "getMarginHorizontalPx", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FloatingLayoutConfig {
    public static final int $stable = 0;
    private final double aspectRatio;
    private final int bottomOffsetPx;
    private final int marginHorizontalPx;
    private final int widthPerc;
    private final int xPerc;
    private final int yPerc;

    public FloatingLayoutConfig(int i10, int i11, int i12, double d10, int i13, int i14) {
        this.xPerc = i10;
        this.yPerc = i11;
        this.widthPerc = i12;
        this.aspectRatio = d10;
        this.bottomOffsetPx = i13;
        this.marginHorizontalPx = i14;
    }

    public static /* synthetic */ FloatingLayoutConfig copy$default(FloatingLayoutConfig floatingLayoutConfig, int i10, int i11, int i12, double d10, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = floatingLayoutConfig.xPerc;
        }
        if ((i15 & 2) != 0) {
            i11 = floatingLayoutConfig.yPerc;
        }
        if ((i15 & 4) != 0) {
            i12 = floatingLayoutConfig.widthPerc;
        }
        if ((i15 & 8) != 0) {
            d10 = floatingLayoutConfig.aspectRatio;
        }
        if ((i15 & 16) != 0) {
            i13 = floatingLayoutConfig.bottomOffsetPx;
        }
        if ((i15 & 32) != 0) {
            i14 = floatingLayoutConfig.marginHorizontalPx;
        }
        double d11 = d10;
        int i16 = i12;
        return floatingLayoutConfig.copy(i10, i11, i16, d11, i13, i14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getXPerc() {
        return this.xPerc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getYPerc() {
        return this.yPerc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWidthPerc() {
        return this.widthPerc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getAspectRatio() {
        return this.aspectRatio;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBottomOffsetPx() {
        return this.bottomOffsetPx;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMarginHorizontalPx() {
        return this.marginHorizontalPx;
    }

    public final FloatingLayoutConfig copy(int xPerc, int yPerc, int widthPerc, double aspectRatio, int bottomOffsetPx, int marginHorizontalPx) {
        return new FloatingLayoutConfig(xPerc, yPerc, widthPerc, aspectRatio, bottomOffsetPx, marginHorizontalPx);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloatingLayoutConfig)) {
            return false;
        }
        FloatingLayoutConfig floatingLayoutConfig = (FloatingLayoutConfig) other;
        return this.xPerc == floatingLayoutConfig.xPerc && this.yPerc == floatingLayoutConfig.yPerc && this.widthPerc == floatingLayoutConfig.widthPerc && Double.compare(this.aspectRatio, floatingLayoutConfig.aspectRatio) == 0 && this.bottomOffsetPx == floatingLayoutConfig.bottomOffsetPx && this.marginHorizontalPx == floatingLayoutConfig.marginHorizontalPx;
    }

    public final double getAspectRatio() {
        return this.aspectRatio;
    }

    public final int getBottomOffsetPx() {
        return this.bottomOffsetPx;
    }

    public final int getMarginHorizontalPx() {
        return this.marginHorizontalPx;
    }

    public final int getWidthPerc() {
        return this.widthPerc;
    }

    public final int getXPerc() {
        return this.xPerc;
    }

    public final int getYPerc() {
        return this.yPerc;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.xPerc) * 31) + Integer.hashCode(this.yPerc)) * 31) + Integer.hashCode(this.widthPerc)) * 31) + Double.hashCode(this.aspectRatio)) * 31) + Integer.hashCode(this.bottomOffsetPx)) * 31) + Integer.hashCode(this.marginHorizontalPx);
    }

    public String toString() {
        return "FloatingLayoutConfig(xPerc=" + this.xPerc + ", yPerc=" + this.yPerc + ", widthPerc=" + this.widthPerc + ", aspectRatio=" + this.aspectRatio + ", bottomOffsetPx=" + this.bottomOffsetPx + ", marginHorizontalPx=" + this.marginHorizontalPx + ")";
    }
}
