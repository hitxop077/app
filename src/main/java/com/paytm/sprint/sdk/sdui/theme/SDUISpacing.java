package com.paytm.sprint.sdk.sdui.theme;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/SDUISpacing;", "", "xs", "", "sm", "md", "lg", "xl", "xxl", "<init>", "(IIIIII)V", "getXs", "()I", "getSm", "getMd", "getLg", "getXl", "getXxl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SDUISpacing {
    public static final int $stable = 0;
    private final int lg;
    private final int md;
    private final int sm;
    private final int xl;
    private final int xs;
    private final int xxl;

    public SDUISpacing() {
        this(0, 0, 0, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ SDUISpacing copy$default(SDUISpacing sDUISpacing, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i10 = sDUISpacing.xs;
        }
        if ((i16 & 2) != 0) {
            i11 = sDUISpacing.sm;
        }
        if ((i16 & 4) != 0) {
            i12 = sDUISpacing.md;
        }
        if ((i16 & 8) != 0) {
            i13 = sDUISpacing.lg;
        }
        if ((i16 & 16) != 0) {
            i14 = sDUISpacing.xl;
        }
        if ((i16 & 32) != 0) {
            i15 = sDUISpacing.xxl;
        }
        int i17 = i14;
        int i18 = i15;
        return sDUISpacing.copy(i10, i11, i12, i13, i17, i18);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getXs() {
        return this.xs;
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

    public final SDUISpacing copy(int xs2, int sm2, int md2, int lg2, int xl2, int xxl) {
        return new SDUISpacing(xs2, sm2, md2, lg2, xl2, xxl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUISpacing)) {
            return false;
        }
        SDUISpacing sDUISpacing = (SDUISpacing) other;
        return this.xs == sDUISpacing.xs && this.sm == sDUISpacing.sm && this.md == sDUISpacing.md && this.lg == sDUISpacing.lg && this.xl == sDUISpacing.xl && this.xxl == sDUISpacing.xxl;
    }

    public final int getLg() {
        return this.lg;
    }

    public final int getMd() {
        return this.md;
    }

    public final int getSm() {
        return this.sm;
    }

    public final int getXl() {
        return this.xl;
    }

    public final int getXs() {
        return this.xs;
    }

    public final int getXxl() {
        return this.xxl;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.xs) * 31) + Integer.hashCode(this.sm)) * 31) + Integer.hashCode(this.md)) * 31) + Integer.hashCode(this.lg)) * 31) + Integer.hashCode(this.xl)) * 31) + Integer.hashCode(this.xxl);
    }

    public String toString() {
        return "SDUISpacing(xs=" + this.xs + ", sm=" + this.sm + ", md=" + this.md + ", lg=" + this.lg + ", xl=" + this.xl + ", xxl=" + this.xxl + ")";
    }

    public SDUISpacing(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.xs = i10;
        this.sm = i11;
        this.md = i12;
        this.lg = i13;
        this.xl = i14;
        this.xxl = i15;
    }

    public /* synthetic */ SDUISpacing(int i10, int i11, int i12, int i13, int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 4 : i10, (i16 & 2) != 0 ? 8 : i11, (i16 & 4) != 0 ? 16 : i12, (i16 & 8) != 0 ? 24 : i13, (i16 & 16) != 0 ? 32 : i14, (i16 & 32) != 0 ? 48 : i15);
    }
}
