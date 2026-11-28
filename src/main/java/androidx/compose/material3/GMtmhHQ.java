package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final long eszJ2B0a;
    public final long zDWsfFRp;

    public /* synthetic */ GMtmhHQ(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    public static /* synthetic */ GMtmhHQ zDWsfFRp(GMtmhHQ gMtmhHQ, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = gMtmhHQ.eszJ2B0a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = gMtmhHQ.aXYSYCVY;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = gMtmhHQ.eLbhX59K;
        }
        return gMtmhHQ.eLbhX59K(j14, j15, j12, (i10 & 8) != 0 ? gMtmhHQ.zDWsfFRp : j13);
    }

    public final long aXYSYCVY(boolean z10) {
        return z10 ? this.aXYSYCVY : this.zDWsfFRp;
    }

    public final GMtmhHQ eLbhX59K(long j10, long j11, long j12, long j13) {
        return new GMtmhHQ(j10 != 16 ? j10 : this.eszJ2B0a, j11 != 16 ? j11 : this.aXYSYCVY, j12 != 16 ? j12 : this.eLbhX59K, j13 != 16 ? j13 : this.zDWsfFRp, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GMtmhHQ)) {
            return false;
        }
        GMtmhHQ gMtmhHQ = (GMtmhHQ) obj;
        return androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eszJ2B0a, gMtmhHQ.eszJ2B0a) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.aXYSYCVY, gMtmhHQ.aXYSYCVY) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eLbhX59K, gMtmhHQ.eLbhX59K) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.zDWsfFRp, gMtmhHQ.zDWsfFRp);
    }

    public final long eszJ2B0a(boolean z10) {
        return z10 ? this.eszJ2B0a : this.eLbhX59K;
    }

    public int hashCode() {
        return (((((androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.aXYSYCVY)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eLbhX59K)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.zDWsfFRp);
    }

    public final long ivfTYNl() {
        return this.aXYSYCVY;
    }

    public GMtmhHQ(long j10, long j11, long j12, long j13) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = j12;
        this.zDWsfFRp = j13;
    }
}
