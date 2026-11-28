package Nd;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Lx1jI implements Serializable {
    public static final int $stable = 0;
    private final int height;
    private final String txnId;
    private final int width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f450x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f451y;

    public Lx1jI(int i10, int i11, int i12, int i13, String str) {
        this.f450x = i10;
        this.f451y = i11;
        this.width = i12;
        this.height = i13;
        this.txnId = str;
    }

    public static /* synthetic */ Lx1jI copy$default(Lx1jI lx1jI, int i10, int i11, int i12, int i13, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = lx1jI.f450x;
        }
        if ((i14 & 2) != 0) {
            i11 = lx1jI.f451y;
        }
        if ((i14 & 4) != 0) {
            i12 = lx1jI.width;
        }
        if ((i14 & 8) != 0) {
            i13 = lx1jI.height;
        }
        if ((i14 & 16) != 0) {
            str = lx1jI.txnId;
        }
        String str2 = str;
        int i15 = i12;
        return lx1jI.copy(i10, i11, i15, i13, str2);
    }

    public final int component1() {
        return this.f450x;
    }

    public final int component2() {
        return this.f451y;
    }

    public final int component3() {
        return this.width;
    }

    public final int component4() {
        return this.height;
    }

    public final String component5() {
        return this.txnId;
    }

    public final Lx1jI copy(int i10, int i11, int i12, int i13, String str) {
        return new Lx1jI(i10, i11, i12, i13, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return this.f450x == lx1jI.f450x && this.f451y == lx1jI.f451y && this.width == lx1jI.width && this.height == lx1jI.height && Intrinsics.areEqual(this.txnId, lx1jI.txnId);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getX() {
        return this.f450x;
    }

    public final int getY() {
        return this.f451y;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.f450x) * 31) + Integer.hashCode(this.f451y)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31;
        String str = this.txnId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "UpiPopupMetricsModel(x=" + this.f450x + ", y=" + this.f451y + ", width=" + this.width + ", height=" + this.height + ", txnId=" + this.txnId + ")";
    }
}
