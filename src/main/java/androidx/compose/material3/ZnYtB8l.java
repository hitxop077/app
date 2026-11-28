package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZnYtB8l {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final long eszJ2B0a;
    public final long zDWsfFRp;

    public /* synthetic */ ZnYtB8l(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    public static /* synthetic */ ZnYtB8l aXYSYCVY(ZnYtB8l znYtB8l, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = znYtB8l.eszJ2B0a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = znYtB8l.aXYSYCVY;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = znYtB8l.eLbhX59K;
        }
        return znYtB8l.eszJ2B0a(j14, j15, j12, (i10 & 8) != 0 ? znYtB8l.zDWsfFRp : j13);
    }

    public final long eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZnYtB8l)) {
            return false;
        }
        ZnYtB8l znYtB8l = (ZnYtB8l) obj;
        return androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eszJ2B0a, znYtB8l.eszJ2B0a) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.aXYSYCVY, znYtB8l.aXYSYCVY) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eLbhX59K, znYtB8l.eLbhX59K) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.zDWsfFRp, znYtB8l.zDWsfFRp);
    }

    public final ZnYtB8l eszJ2B0a(long j10, long j11, long j12, long j13) {
        return new ZnYtB8l(j10 != 16 ? j10 : this.eszJ2B0a, j11 != 16 ? j11 : this.aXYSYCVY, j12 != 16 ? j12 : this.eLbhX59K, j13 != 16 ? j13 : this.zDWsfFRp, null);
    }

    public int hashCode() {
        return (((((androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.aXYSYCVY)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eLbhX59K)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.zDWsfFRp);
    }

    public final long ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final long osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final long zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public ZnYtB8l(long j10, long j11, long j12, long j13) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = j12;
        this.zDWsfFRp = j13;
    }
}
