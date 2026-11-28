package androidx.compose.foundation.text.selection;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public final MY3jR aXYSYCVY;
    public final boolean eLbhX59K;
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final long eLbhX59K;
        public final androidx.compose.ui.text.style.HicDZW eszJ2B0a;

        public MY3jR(androidx.compose.ui.text.style.HicDZW hicDZW, int i10, long j10) {
            this.eszJ2B0a = hicDZW;
            this.aXYSYCVY = i10;
            this.eLbhX59K = j10;
        }

        public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, androidx.compose.ui.text.style.HicDZW hicDZW, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                hicDZW = mY3jR.eszJ2B0a;
            }
            if ((i11 & 2) != 0) {
                i10 = mY3jR.aXYSYCVY;
            }
            if ((i11 & 4) != 0) {
                j10 = mY3jR.eLbhX59K;
            }
            return mY3jR.eszJ2B0a(hicDZW, i10, j10);
        }

        public final int eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K;
        }

        public final MY3jR eszJ2B0a(androidx.compose.ui.text.style.HicDZW hicDZW, int i10, long j10) {
            return new MY3jR(hicDZW, i10, j10);
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "AnchorInfo(direction=" + this.eszJ2B0a + ", offset=" + this.aXYSYCVY + ", selectableId=" + this.eLbhX59K + ')';
        }

        public final long zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    public Lx1jI(MY3jR mY3jR, MY3jR mY3jR2, boolean z10) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = mY3jR2;
        this.eLbhX59K = z10;
    }

    public static /* synthetic */ Lx1jI aXYSYCVY(Lx1jI lx1jI, MY3jR mY3jR, MY3jR mY3jR2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mY3jR = lx1jI.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            mY3jR2 = lx1jI.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z10 = lx1jI.eLbhX59K;
        }
        return lx1jI.eszJ2B0a(mY3jR, mY3jR2, z10);
    }

    public final MY3jR eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY) && this.eLbhX59K == lx1jI.eLbhX59K;
    }

    public final Lx1jI eszJ2B0a(MY3jR mY3jR, MY3jR mY3jR2, boolean z10) {
        return new Lx1jI(mY3jR, mY3jR2, z10);
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public final MY3jR ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "Selection(start=" + this.eszJ2B0a + ", end=" + this.aXYSYCVY + ", handlesCrossed=" + this.eLbhX59K + ')';
    }

    public final boolean zDWsfFRp() {
        return this.eLbhX59K;
    }
}
