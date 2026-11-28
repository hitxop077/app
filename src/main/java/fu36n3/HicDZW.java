package fu36n3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final HicDZW osx7Pl0E = new HicDZW(0.0f, 0.0f, 0.0f, 0.0f);
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW eszJ2B0a() {
            return HicDZW.osx7Pl0E;
        }

        public MY3jR() {
        }
    }

    public HicDZW(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
    }

    public static /* synthetic */ HicDZW zDWsfFRp(HicDZW hicDZW, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = hicDZW.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            f11 = hicDZW.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            f12 = hicDZW.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            f13 = hicDZW.zDWsfFRp;
        }
        return hicDZW.eLbhX59K(f10, f11, f12, f13);
    }

    public final boolean aXYSYCVY(long j10) {
        return W7Cnq5.uTIfLNK0(j10) >= this.eszJ2B0a && W7Cnq5.uTIfLNK0(j10) < this.eLbhX59K && W7Cnq5.uYRSwDm(j10) >= this.aXYSYCVY && W7Cnq5.uYRSwDm(j10) < this.zDWsfFRp;
    }

    public final long dUI84() {
        return GU39Hcg.eszJ2B0a(this.eszJ2B0a + (uYRSwDm() / 2.0f), this.aXYSYCVY + (oZ7qYn() / 2.0f));
    }

    public final HicDZW eLbhX59K(float f10, float f11, float f12, float f13) {
        return new HicDZW(f10, f11, f12, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Float.compare(this.eszJ2B0a, hicDZW.eszJ2B0a) == 0 && Float.compare(this.aXYSYCVY, hicDZW.aXYSYCVY) == 0 && Float.compare(this.eLbhX59K, hicDZW.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, hicDZW.zDWsfFRp) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp);
    }

    public final float ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final boolean jAM6dcNA(HicDZW hicDZW) {
        return this.eLbhX59K > hicDZW.eszJ2B0a && hicDZW.eLbhX59K > this.eszJ2B0a && this.zDWsfFRp > hicDZW.aXYSYCVY && hicDZW.zDWsfFRp > this.aXYSYCVY;
    }

    public final HicDZW mTWLV(HicDZW hicDZW) {
        return new HicDZW(Math.max(this.eszJ2B0a, hicDZW.eszJ2B0a), Math.max(this.aXYSYCVY, hicDZW.aXYSYCVY), Math.min(this.eLbhX59K, hicDZW.eLbhX59K), Math.min(this.zDWsfFRp, hicDZW.zDWsfFRp));
    }

    public final float oZ7qYn() {
        return this.zDWsfFRp - this.aXYSYCVY;
    }

    public final long osx7Pl0E() {
        return GU39Hcg.eszJ2B0a(this.eLbhX59K, this.zDWsfFRp);
    }

    public final HicDZW oyaOvpOs(long j10) {
        return new HicDZW(this.eszJ2B0a + W7Cnq5.uTIfLNK0(j10), this.aXYSYCVY + W7Cnq5.uYRSwDm(j10), this.eLbhX59K + W7Cnq5.uTIfLNK0(j10), this.zDWsfFRp + W7Cnq5.uYRSwDm(j10));
    }

    public final float q1ORKN() {
        return this.aXYSYCVY;
    }

    public final long qLLw0g() {
        return SFMiYa.eszJ2B0a(uYRSwDm(), oZ7qYn());
    }

    public final boolean rJCQt16() {
        return this.eszJ2B0a >= this.eLbhX59K || this.aXYSYCVY >= this.zDWsfFRp;
    }

    public final float rjljd6i() {
        return this.eszJ2B0a;
    }

    public final HicDZW rtsRj(float f10, float f11) {
        return new HicDZW(this.eszJ2B0a + f10, this.aXYSYCVY + f11, this.eLbhX59K + f10, this.zDWsfFRp + f11);
    }

    public String toString() {
        return "Rect.fromLTRB(" + RFQ3AA8.eszJ2B0a(this.eszJ2B0a, 1) + ", " + RFQ3AA8.eszJ2B0a(this.aXYSYCVY, 1) + ", " + RFQ3AA8.eszJ2B0a(this.eLbhX59K, 1) + ", " + RFQ3AA8.eszJ2B0a(this.zDWsfFRp, 1) + ')';
    }

    public final long uTIfLNK0() {
        return GU39Hcg.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY);
    }

    public final float uYRSwDm() {
        return this.eLbhX59K - this.eszJ2B0a;
    }

    public final HicDZW yxejkub(float f10, float f11, float f12, float f13) {
        return new HicDZW(Math.max(this.eszJ2B0a, f10), Math.max(this.aXYSYCVY, f11), Math.min(this.eLbhX59K, f12), Math.min(this.zDWsfFRp, f13));
    }

    public final float zPJpxWz() {
        return this.eLbhX59K;
    }
}
