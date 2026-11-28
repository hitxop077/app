package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final long eszJ2B0a;
    public final long zDWsfFRp;

    public /* synthetic */ HicDZW(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    public static /* synthetic */ HicDZW zDWsfFRp(HicDZW hicDZW, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = hicDZW.eszJ2B0a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = hicDZW.aXYSYCVY;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = hicDZW.eLbhX59K;
        }
        return hicDZW.eLbhX59K(j14, j15, j12, (i10 & 8) != 0 ? hicDZW.zDWsfFRp : j13);
    }

    public final long aXYSYCVY(boolean z10) {
        return z10 ? this.aXYSYCVY : this.zDWsfFRp;
    }

    public final HicDZW eLbhX59K(long j10, long j11, long j12, long j13) {
        return new HicDZW(j10 != 16 ? j10 : this.eszJ2B0a, j11 != 16 ? j11 : this.aXYSYCVY, j12 != 16 ? j12 : this.eLbhX59K, j13 != 16 ? j13 : this.zDWsfFRp, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eszJ2B0a, hicDZW.eszJ2B0a) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.aXYSYCVY, hicDZW.aXYSYCVY) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eLbhX59K, hicDZW.eLbhX59K) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.zDWsfFRp, hicDZW.zDWsfFRp);
    }

    public final long eszJ2B0a(boolean z10) {
        return z10 ? this.eszJ2B0a : this.eLbhX59K;
    }

    public int hashCode() {
        return (((((androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.aXYSYCVY)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eLbhX59K)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.zDWsfFRp);
    }

    public HicDZW(long j10, long j11, long j12, long j13) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = j12;
        this.zDWsfFRp = j13;
    }
}
