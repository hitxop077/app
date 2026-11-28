package net.one97.storefront.utils;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lnet/one97/storefront/utils/BannerNxnLayoutSpec;", "", "spanCount", "", "cellWidthDp", "cellHeightDp", "itemCornerRadiusDp", "hasTitle", "", "zeroItemMargins", "<init>", "(IIIIZZ)V", "getSpanCount", "()I", "getCellWidthDp", "getCellHeightDp", "getItemCornerRadiusDp", "getHasTitle", "()Z", "getZeroItemMargins", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BannerNxnLayoutSpec {
    public static final int $stable = 0;
    private final int cellHeightDp;
    private final int cellWidthDp;
    private final boolean hasTitle;
    private final int itemCornerRadiusDp;
    private final int spanCount;
    private final boolean zeroItemMargins;

    public BannerNxnLayoutSpec(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        this.spanCount = i10;
        this.cellWidthDp = i11;
        this.cellHeightDp = i12;
        this.itemCornerRadiusDp = i13;
        this.hasTitle = z10;
        this.zeroItemMargins = z11;
    }

    public static /* synthetic */ BannerNxnLayoutSpec copy$default(BannerNxnLayoutSpec bannerNxnLayoutSpec, int i10, int i11, int i12, int i13, boolean z10, boolean z11, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = bannerNxnLayoutSpec.spanCount;
        }
        if ((i14 & 2) != 0) {
            i11 = bannerNxnLayoutSpec.cellWidthDp;
        }
        if ((i14 & 4) != 0) {
            i12 = bannerNxnLayoutSpec.cellHeightDp;
        }
        if ((i14 & 8) != 0) {
            i13 = bannerNxnLayoutSpec.itemCornerRadiusDp;
        }
        if ((i14 & 16) != 0) {
            z10 = bannerNxnLayoutSpec.hasTitle;
        }
        if ((i14 & 32) != 0) {
            z11 = bannerNxnLayoutSpec.zeroItemMargins;
        }
        boolean z12 = z10;
        boolean z13 = z11;
        return bannerNxnLayoutSpec.copy(i10, i11, i12, i13, z12, z13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSpanCount() {
        return this.spanCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCellWidthDp() {
        return this.cellWidthDp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCellHeightDp() {
        return this.cellHeightDp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getItemCornerRadiusDp() {
        return this.itemCornerRadiusDp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasTitle() {
        return this.hasTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getZeroItemMargins() {
        return this.zeroItemMargins;
    }

    public final BannerNxnLayoutSpec copy(int spanCount, int cellWidthDp, int cellHeightDp, int itemCornerRadiusDp, boolean hasTitle, boolean zeroItemMargins) {
        return new BannerNxnLayoutSpec(spanCount, cellWidthDp, cellHeightDp, itemCornerRadiusDp, hasTitle, zeroItemMargins);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerNxnLayoutSpec)) {
            return false;
        }
        BannerNxnLayoutSpec bannerNxnLayoutSpec = (BannerNxnLayoutSpec) other;
        return this.spanCount == bannerNxnLayoutSpec.spanCount && this.cellWidthDp == bannerNxnLayoutSpec.cellWidthDp && this.cellHeightDp == bannerNxnLayoutSpec.cellHeightDp && this.itemCornerRadiusDp == bannerNxnLayoutSpec.itemCornerRadiusDp && this.hasTitle == bannerNxnLayoutSpec.hasTitle && this.zeroItemMargins == bannerNxnLayoutSpec.zeroItemMargins;
    }

    public final int getCellHeightDp() {
        return this.cellHeightDp;
    }

    public final int getCellWidthDp() {
        return this.cellWidthDp;
    }

    public final boolean getHasTitle() {
        return this.hasTitle;
    }

    public final int getItemCornerRadiusDp() {
        return this.itemCornerRadiusDp;
    }

    public final int getSpanCount() {
        return this.spanCount;
    }

    public final boolean getZeroItemMargins() {
        return this.zeroItemMargins;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.spanCount) * 31) + Integer.hashCode(this.cellWidthDp)) * 31) + Integer.hashCode(this.cellHeightDp)) * 31) + Integer.hashCode(this.itemCornerRadiusDp)) * 31) + Boolean.hashCode(this.hasTitle)) * 31) + Boolean.hashCode(this.zeroItemMargins);
    }

    public String toString() {
        return "BannerNxnLayoutSpec(spanCount=" + this.spanCount + ", cellWidthDp=" + this.cellWidthDp + ", cellHeightDp=" + this.cellHeightDp + ", itemCornerRadiusDp=" + this.itemCornerRadiusDp + ", hasTitle=" + this.hasTitle + ", zeroItemMargins=" + this.zeroItemMargins + ")";
    }

    public /* synthetic */ BannerNxnLayoutSpec(int i10, int i11, int i12, int i13, boolean z10, boolean z11, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, i13, (i14 & 16) != 0 ? true : z10, (i14 & 32) != 0 ? false : z11);
    }
}
