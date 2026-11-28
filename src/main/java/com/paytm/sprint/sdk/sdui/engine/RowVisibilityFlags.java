package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/RowVisibilityFlags;", "", "hasIconImage", "", "hasTitle", "hasSubtitle", "hasSubtitleImage", "isFavourite", "showDividerAfterRow", "<init>", "(ZZZZZZ)V", "getHasIconImage", "()Z", "getHasTitle", "getHasSubtitle", "getHasSubtitleImage", "getShowDividerAfterRow", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RowVisibilityFlags {
    public static final int $stable = 0;
    private final boolean hasIconImage;
    private final boolean hasSubtitle;
    private final boolean hasSubtitleImage;
    private final boolean hasTitle;
    private final boolean isFavourite;
    private final boolean showDividerAfterRow;

    public RowVisibilityFlags(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.hasIconImage = z10;
        this.hasTitle = z11;
        this.hasSubtitle = z12;
        this.hasSubtitleImage = z13;
        this.isFavourite = z14;
        this.showDividerAfterRow = z15;
    }

    public static /* synthetic */ RowVisibilityFlags copy$default(RowVisibilityFlags rowVisibilityFlags, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = rowVisibilityFlags.hasIconImage;
        }
        if ((i10 & 2) != 0) {
            z11 = rowVisibilityFlags.hasTitle;
        }
        if ((i10 & 4) != 0) {
            z12 = rowVisibilityFlags.hasSubtitle;
        }
        if ((i10 & 8) != 0) {
            z13 = rowVisibilityFlags.hasSubtitleImage;
        }
        if ((i10 & 16) != 0) {
            z14 = rowVisibilityFlags.isFavourite;
        }
        if ((i10 & 32) != 0) {
            z15 = rowVisibilityFlags.showDividerAfterRow;
        }
        boolean z16 = z14;
        boolean z17 = z15;
        return rowVisibilityFlags.copy(z10, z11, z12, z13, z16, z17);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasIconImage() {
        return this.hasIconImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasTitle() {
        return this.hasTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasSubtitle() {
        return this.hasSubtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHasSubtitleImage() {
        return this.hasSubtitleImage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsFavourite() {
        return this.isFavourite;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowDividerAfterRow() {
        return this.showDividerAfterRow;
    }

    public final RowVisibilityFlags copy(boolean hasIconImage, boolean hasTitle, boolean hasSubtitle, boolean hasSubtitleImage, boolean isFavourite, boolean showDividerAfterRow) {
        return new RowVisibilityFlags(hasIconImage, hasTitle, hasSubtitle, hasSubtitleImage, isFavourite, showDividerAfterRow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RowVisibilityFlags)) {
            return false;
        }
        RowVisibilityFlags rowVisibilityFlags = (RowVisibilityFlags) other;
        return this.hasIconImage == rowVisibilityFlags.hasIconImage && this.hasTitle == rowVisibilityFlags.hasTitle && this.hasSubtitle == rowVisibilityFlags.hasSubtitle && this.hasSubtitleImage == rowVisibilityFlags.hasSubtitleImage && this.isFavourite == rowVisibilityFlags.isFavourite && this.showDividerAfterRow == rowVisibilityFlags.showDividerAfterRow;
    }

    public final boolean getHasIconImage() {
        return this.hasIconImage;
    }

    public final boolean getHasSubtitle() {
        return this.hasSubtitle;
    }

    public final boolean getHasSubtitleImage() {
        return this.hasSubtitleImage;
    }

    public final boolean getHasTitle() {
        return this.hasTitle;
    }

    public final boolean getShowDividerAfterRow() {
        return this.showDividerAfterRow;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.hasIconImage) * 31) + Boolean.hashCode(this.hasTitle)) * 31) + Boolean.hashCode(this.hasSubtitle)) * 31) + Boolean.hashCode(this.hasSubtitleImage)) * 31) + Boolean.hashCode(this.isFavourite)) * 31) + Boolean.hashCode(this.showDividerAfterRow);
    }

    public final boolean isFavourite() {
        return this.isFavourite;
    }

    public String toString() {
        return "RowVisibilityFlags(hasIconImage=" + this.hasIconImage + ", hasTitle=" + this.hasTitle + ", hasSubtitle=" + this.hasSubtitle + ", hasSubtitleImage=" + this.hasSubtitleImage + YiyAhAFssd.GzG + this.isFavourite + ", showDividerAfterRow=" + this.showDividerAfterRow + ")";
    }
}
