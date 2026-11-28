package net.one97.storefront.view.viewholder;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/view/viewholder/ListSmallTiHeaderSpacing;", "", "titleTopPx", "", "headerStubTopPx", "spacerTopPx", "spacerHeightPx", "<init>", "(IIII)V", "getTitleTopPx", "()I", "getHeaderStubTopPx", "getSpacerTopPx", "getSpacerHeightPx", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ListSmallTiHeaderSpacing {
    public static final int $stable = 0;
    private final int headerStubTopPx;
    private final int spacerHeightPx;
    private final int spacerTopPx;
    private final int titleTopPx;

    public ListSmallTiHeaderSpacing(int i10, int i11, int i12, int i13) {
        this.titleTopPx = i10;
        this.headerStubTopPx = i11;
        this.spacerTopPx = i12;
        this.spacerHeightPx = i13;
    }

    public static /* synthetic */ ListSmallTiHeaderSpacing copy$default(ListSmallTiHeaderSpacing listSmallTiHeaderSpacing, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = listSmallTiHeaderSpacing.titleTopPx;
        }
        if ((i14 & 2) != 0) {
            i11 = listSmallTiHeaderSpacing.headerStubTopPx;
        }
        if ((i14 & 4) != 0) {
            i12 = listSmallTiHeaderSpacing.spacerTopPx;
        }
        if ((i14 & 8) != 0) {
            i13 = listSmallTiHeaderSpacing.spacerHeightPx;
        }
        return listSmallTiHeaderSpacing.copy(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTitleTopPx() {
        return this.titleTopPx;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeaderStubTopPx() {
        return this.headerStubTopPx;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSpacerTopPx() {
        return this.spacerTopPx;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSpacerHeightPx() {
        return this.spacerHeightPx;
    }

    public final ListSmallTiHeaderSpacing copy(int titleTopPx, int headerStubTopPx, int spacerTopPx, int spacerHeightPx) {
        return new ListSmallTiHeaderSpacing(titleTopPx, headerStubTopPx, spacerTopPx, spacerHeightPx);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListSmallTiHeaderSpacing)) {
            return false;
        }
        ListSmallTiHeaderSpacing listSmallTiHeaderSpacing = (ListSmallTiHeaderSpacing) other;
        return this.titleTopPx == listSmallTiHeaderSpacing.titleTopPx && this.headerStubTopPx == listSmallTiHeaderSpacing.headerStubTopPx && this.spacerTopPx == listSmallTiHeaderSpacing.spacerTopPx && this.spacerHeightPx == listSmallTiHeaderSpacing.spacerHeightPx;
    }

    public final int getHeaderStubTopPx() {
        return this.headerStubTopPx;
    }

    public final int getSpacerHeightPx() {
        return this.spacerHeightPx;
    }

    public final int getSpacerTopPx() {
        return this.spacerTopPx;
    }

    public final int getTitleTopPx() {
        return this.titleTopPx;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.titleTopPx) * 31) + Integer.hashCode(this.headerStubTopPx)) * 31) + Integer.hashCode(this.spacerTopPx)) * 31) + Integer.hashCode(this.spacerHeightPx);
    }

    public String toString() {
        return "ListSmallTiHeaderSpacing(titleTopPx=" + this.titleTopPx + ", headerStubTopPx=" + this.headerStubTopPx + ", spacerTopPx=" + this.spacerTopPx + ", spacerHeightPx=" + this.spacerHeightPx + ")";
    }
}
