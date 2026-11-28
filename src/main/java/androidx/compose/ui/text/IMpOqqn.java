package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IMpOqqn {
    public final long aXYSYCVY;
    public final int eLbhX59K;
    public final long eszJ2B0a;

    public /* synthetic */ IMpOqqn(long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, i10);
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final long eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMpOqqn)) {
            return false;
        }
        IMpOqqn iMpOqqn = (IMpOqqn) obj;
        return fxz8mb.Jg4Z0Io9.ivfTYNl(this.eszJ2B0a, iMpOqqn.eszJ2B0a) && fxz8mb.Jg4Z0Io9.ivfTYNl(this.aXYSYCVY, iMpOqqn.aXYSYCVY) && PGzD6265.rjljd6i(this.eLbhX59K, iMpOqqn.eLbhX59K);
    }

    public final long eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((fxz8mb.Jg4Z0Io9.rjljd6i(this.eszJ2B0a) * 31) + fxz8mb.Jg4Z0Io9.rjljd6i(this.aXYSYCVY)) * 31) + PGzD6265.zPJpxWz(this.eLbhX59K);
    }

    public String toString() {
        return "Placeholder(width=" + ((Object) fxz8mb.Jg4Z0Io9.zPJpxWz(this.eszJ2B0a)) + ", height=" + ((Object) fxz8mb.Jg4Z0Io9.zPJpxWz(this.aXYSYCVY)) + ", placeholderVerticalAlign=" + ((Object) PGzD6265.qLLw0g(this.eLbhX59K)) + ')';
    }

    public IMpOqqn(long j10, long j11, int i10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = i10;
        if (fxz8mb.XR9Xco.zPJpxWz(j10)) {
            throw new IllegalArgumentException("width cannot be TextUnit.Unspecified");
        }
        if (fxz8mb.XR9Xco.zPJpxWz(j11)) {
            throw new IllegalArgumentException("height cannot be TextUnit.Unspecified");
        }
    }
}
