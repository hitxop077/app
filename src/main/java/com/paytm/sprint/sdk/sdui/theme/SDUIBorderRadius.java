package com.paytm.sprint.sdk.sdui.theme;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/SDUIBorderRadius;", "", "none", "", "sm", "md", "lg", "xl", "xxl", "full", "<init>", "(IIIIIII)V", "getNone", "()I", "getSm", "getMd", "getLg", "getXl", "getXxl", "getFull", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SDUIBorderRadius {
    public static final int $stable = 0;
    private final int full;
    private final int lg;
    private final int md;
    private final int none;
    private final int sm;
    private final int xl;
    private final int xxl;

    public SDUIBorderRadius() {
        this(0, 0, 0, 0, 0, 0, 0, 127, null);
    }

    public static /* synthetic */ SDUIBorderRadius copy$default(SDUIBorderRadius sDUIBorderRadius, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i10 = sDUIBorderRadius.none;
        }
        if ((i17 & 2) != 0) {
            i11 = sDUIBorderRadius.sm;
        }
        if ((i17 & 4) != 0) {
            i12 = sDUIBorderRadius.md;
        }
        if ((i17 & 8) != 0) {
            i13 = sDUIBorderRadius.lg;
        }
        if ((i17 & 16) != 0) {
            i14 = sDUIBorderRadius.xl;
        }
        if ((i17 & 32) != 0) {
            i15 = sDUIBorderRadius.xxl;
        }
        if ((i17 & 64) != 0) {
            i16 = sDUIBorderRadius.full;
        }
        int i18 = i15;
        int i19 = i16;
        int i20 = i14;
        int i21 = i12;
        return sDUIBorderRadius.copy(i10, i11, i21, i13, i20, i18, i19);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNone() {
        return this.none;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSm() {
        return this.sm;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMd() {
        return this.md;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLg() {
        return this.lg;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getXl() {
        return this.xl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getXxl() {
        return this.xxl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getFull() {
        return this.full;
    }

    public final SDUIBorderRadius copy(int none, int sm2, int md2, int lg2, int xl2, int xxl, int full) {
        return new SDUIBorderRadius(none, sm2, md2, lg2, xl2, xxl, full);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIBorderRadius)) {
            return false;
        }
        SDUIBorderRadius sDUIBorderRadius = (SDUIBorderRadius) other;
        return this.none == sDUIBorderRadius.none && this.sm == sDUIBorderRadius.sm && this.md == sDUIBorderRadius.md && this.lg == sDUIBorderRadius.lg && this.xl == sDUIBorderRadius.xl && this.xxl == sDUIBorderRadius.xxl && this.full == sDUIBorderRadius.full;
    }

    public final int getFull() {
        return this.full;
    }

    public final int getLg() {
        return this.lg;
    }

    public final int getMd() {
        return this.md;
    }

    public final int getNone() {
        return this.none;
    }

    public final int getSm() {
        return this.sm;
    }

    public final int getXl() {
        return this.xl;
    }

    public final int getXxl() {
        return this.xxl;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.none) * 31) + Integer.hashCode(this.sm)) * 31) + Integer.hashCode(this.md)) * 31) + Integer.hashCode(this.lg)) * 31) + Integer.hashCode(this.xl)) * 31) + Integer.hashCode(this.xxl)) * 31) + Integer.hashCode(this.full);
    }

    public String toString() {
        return "SDUIBorderRadius(none=" + this.none + ", sm=" + this.sm + ", md=" + this.md + ", lg=" + this.lg + ", xl=" + this.xl + ", xxl=" + this.xxl + ", full=" + this.full + ")";
    }

    public SDUIBorderRadius(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.none = i10;
        this.sm = i11;
        this.md = i12;
        this.lg = i13;
        this.xl = i14;
        this.xxl = i15;
        this.full = i16;
    }

    public /* synthetic */ SDUIBorderRadius(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this((i17 & 1) != 0 ? 0 : i10, (i17 & 2) != 0 ? 4 : i11, (i17 & 4) != 0 ? 8 : i12, (i17 & 8) != 0 ? 12 : i13, (i17 & 16) != 0 ? 16 : i14, (i17 & 32) != 0 ? 24 : i15, (i17 & 64) != 0 ? 9999 : i16);
    }
}
