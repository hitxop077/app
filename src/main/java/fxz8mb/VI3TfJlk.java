package fxz8mb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final VI3TfJlk osx7Pl0E = new VI3TfJlk(0, 0, 0, 0);
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VI3TfJlk eszJ2B0a() {
            return VI3TfJlk.osx7Pl0E;
        }

        public MY3jR() {
        }
    }

    public VI3TfJlk(int i10, int i11, int i12, int i13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
    }

    public static /* synthetic */ VI3TfJlk eLbhX59K(VI3TfJlk vI3TfJlk, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = vI3TfJlk.eszJ2B0a;
        }
        if ((i14 & 2) != 0) {
            i11 = vI3TfJlk.aXYSYCVY;
        }
        if ((i14 & 4) != 0) {
            i12 = vI3TfJlk.eLbhX59K;
        }
        if ((i14 & 8) != 0) {
            i13 = vI3TfJlk.zDWsfFRp;
        }
        return vI3TfJlk.aXYSYCVY(i10, i11, i12, i13);
    }

    public final VI3TfJlk aXYSYCVY(int i10, int i11, int i12, int i13) {
        return new VI3TfJlk(i10, i11, i12, i13);
    }

    public final int dUI84() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return this.eszJ2B0a == vI3TfJlk.eszJ2B0a && this.aXYSYCVY == vI3TfJlk.aXYSYCVY && this.eLbhX59K == vI3TfJlk.eLbhX59K && this.zDWsfFRp == vI3TfJlk.zDWsfFRp;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp);
    }

    public final int ivfTYNl() {
        return this.zDWsfFRp - this.aXYSYCVY;
    }

    public final long oZ7qYn() {
        return O5Z56VT6.eszJ2B0a(qLLw0g(), ivfTYNl());
    }

    public final int osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final boolean q1ORKN() {
        return this.eszJ2B0a >= this.eLbhX59K || this.aXYSYCVY >= this.zDWsfFRp;
    }

    public final int qLLw0g() {
        return this.eLbhX59K - this.eszJ2B0a;
    }

    public final int rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "IntRect.fromLTRB(" + this.eszJ2B0a + ", " + this.aXYSYCVY + ", " + this.eLbhX59K + ", " + this.zDWsfFRp + ')';
    }

    public final VI3TfJlk uTIfLNK0(int i10, int i11) {
        return new VI3TfJlk(this.eszJ2B0a + i10, this.aXYSYCVY + i11, this.eLbhX59K + i10, this.zDWsfFRp + i11);
    }

    public final int zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final long zPJpxWz() {
        return U080F.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY);
    }
}
