package androidx.compose.ui.text;

import androidx.compose.ui.graphics.FjpcyPCD;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r {
    public final int aXYSYCVY;
    public float dUI84;
    public final int eLbhX59K;
    public final O5Z56VT6 eszJ2B0a;
    public int ivfTYNl;
    public float osx7Pl0E;
    public int zDWsfFRp;

    public AXWzg4r(O5Z56VT6 o5z56vt6, int i10, int i11, int i12, int i13, float f10, float f11) {
        this.eszJ2B0a = o5z56vt6;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = i13;
        this.osx7Pl0E = f10;
        this.dUI84 = f11;
    }

    public static /* synthetic */ long q1ORKN(AXWzg4r aXWzg4r, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aXWzg4r.qLLw0g(j10, z10);
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final int dUI84() {
        return this.zDWsfFRp;
    }

    public final int eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AXWzg4r)) {
            return false;
        }
        AXWzg4r aXWzg4r = (AXWzg4r) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aXWzg4r.eszJ2B0a) && this.aXYSYCVY == aXWzg4r.aXYSYCVY && this.eLbhX59K == aXWzg4r.eLbhX59K && this.zDWsfFRp == aXWzg4r.zDWsfFRp && this.ivfTYNl == aXWzg4r.ivfTYNl && Float.compare(this.osx7Pl0E, aXWzg4r.osx7Pl0E) == 0 && Float.compare(this.dUI84, aXWzg4r.dUI84) == 0;
    }

    public final float eszJ2B0a() {
        return this.dUI84;
    }

    public int hashCode() {
        return (((((((((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31) + Integer.hashCode(this.ivfTYNl)) * 31) + Float.hashCode(this.osx7Pl0E)) * 31) + Float.hashCode(this.dUI84);
    }

    public final O5Z56VT6 ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final int jAM6dcNA(int i10) {
        return RangesKt.coerceIn(i10, this.aXYSYCVY, this.eLbhX59K) - this.aXYSYCVY;
    }

    public final fu36n3.HicDZW mTWLV(fu36n3.HicDZW hicDZW) {
        return hicDZW.oyaOvpOs(fu36n3.GU39Hcg.eszJ2B0a(0.0f, -this.osx7Pl0E));
    }

    public final float oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final int osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final float oyaOvpOs(float f10) {
        return f10 - this.osx7Pl0E;
    }

    public final long qLLw0g(long j10, boolean z10) {
        if (z10) {
            Kuh1mAB7.MY3jR mY3jR = Kuh1mAB7.aXYSYCVY;
            if (Kuh1mAB7.dUI84(j10, mY3jR.eszJ2B0a())) {
                return mY3jR.eszJ2B0a();
            }
        }
        return ECK8f.aXYSYCVY(uTIfLNK0(Kuh1mAB7.uYRSwDm(j10)), uTIfLNK0(Kuh1mAB7.rjljd6i(j10)));
    }

    public final long rJCQt16(long j10) {
        return fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10) - this.osx7Pl0E);
    }

    public final FjpcyPCD rjljd6i(FjpcyPCD fjpcyPCD) {
        fjpcyPCD.rjljd6i(fu36n3.GU39Hcg.eszJ2B0a(0.0f, this.osx7Pl0E));
        return fjpcyPCD;
    }

    public final int rtsRj(int i10) {
        return i10 - this.zDWsfFRp;
    }

    public String toString() {
        return "ParagraphInfo(paragraph=" + this.eszJ2B0a + ", startIndex=" + this.aXYSYCVY + ", endIndex=" + this.eLbhX59K + ", startLineIndex=" + this.zDWsfFRp + ", endLineIndex=" + this.ivfTYNl + ", top=" + this.osx7Pl0E + ", bottom=" + this.dUI84 + ')';
    }

    public final int uTIfLNK0(int i10) {
        return i10 + this.aXYSYCVY;
    }

    public final int uYRSwDm(int i10) {
        return i10 + this.zDWsfFRp;
    }

    public final float yxejkub(float f10) {
        return f10 + this.osx7Pl0E;
    }

    public final int zDWsfFRp() {
        return this.eLbhX59K - this.aXYSYCVY;
    }

    public final fu36n3.HicDZW zPJpxWz(fu36n3.HicDZW hicDZW) {
        return hicDZW.oyaOvpOs(fu36n3.GU39Hcg.eszJ2B0a(0.0f, this.osx7Pl0E));
    }
}
