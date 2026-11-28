package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IY86dI {
    public final long aXYSYCVY;
    public final float eLbhX59K;
    public final long eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final IY86dI ivfTYNl = new IY86dI(0, 0, 0.0f, 7, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IY86dI eszJ2B0a() {
            return IY86dI.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ IY86dI(long j10, long j11, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, f10);
    }

    public final float aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final long eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IY86dI)) {
            return false;
        }
        IY86dI iY86dI = (IY86dI) obj;
        return ANa7XE.yxejkub(this.eszJ2B0a, iY86dI.eszJ2B0a) && fu36n3.W7Cnq5.zPJpxWz(this.aXYSYCVY, iY86dI.aXYSYCVY) && this.eLbhX59K == iY86dI.eLbhX59K;
    }

    public int hashCode() {
        return (((ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + fu36n3.W7Cnq5.yxejkub(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "Shadow(color=" + ((Object) ANa7XE.bsO5Vo(this.eszJ2B0a)) + ", offset=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.aXYSYCVY)) + ", blurRadius=" + this.eLbhX59K + ')';
    }

    public final long zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public IY86dI(long j10, long j11, float f10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = f10;
    }

    public /* synthetic */ IY86dI(long j10, long j11, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? IvVqPzQ.zDWsfFRp(4278190080L) : j10, (i10 & 2) != 0 ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : j11, (i10 & 4) != 0 ? 0.0f : f10, null);
    }
}
