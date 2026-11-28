package androidx.compose.ui.text;

import androidx.compose.ui.graphics.FjpcyPCD;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD {
    public static final int dUI84 = 8;
    public final SFMiYa aXYSYCVY;
    public final long eLbhX59K;
    public final O0DWnU eszJ2B0a;
    public final float ivfTYNl;
    public final List osx7Pl0E;
    public final float zDWsfFRp;

    public /* synthetic */ QLaNltKD(O0DWnU o0DWnU, SFMiYa sFMiYa, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o0DWnU, sFMiYa, j10);
    }

    public static /* synthetic */ QLaNltKD aXYSYCVY(QLaNltKD qLaNltKD, O0DWnU o0DWnU, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            o0DWnU = qLaNltKD.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            j10 = qLaNltKD.eLbhX59K;
        }
        return qLaNltKD.eszJ2B0a(o0DWnU, j10);
    }

    public static /* synthetic */ int mTWLV(QLaNltKD qLaNltKD, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return qLaNltKD.yxejkub(i10, z10);
    }

    public final float bsO5Vo(int i10) {
        return this.aXYSYCVY.oyaOvpOs(i10);
    }

    public final int c1pvtY(long j10) {
        return this.aXYSYCVY.n84TFkA9(j10);
    }

    public final boolean dUI84() {
        return ((float) fxz8mb.NUIvmoc.dUI84(this.eLbhX59K)) < this.aXYSYCVY.eTQUrp();
    }

    public final androidx.compose.ui.text.style.HicDZW eImdmIyv(int i10) {
        return this.aXYSYCVY.bsO5Vo(i10);
    }

    public final androidx.compose.ui.text.style.HicDZW eLbhX59K(int i10) {
        return this.aXYSYCVY.eLbhX59K(i10);
    }

    public final List eTQUrp() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QLaNltKD)) {
            return false;
        }
        QLaNltKD qLaNltKD = (QLaNltKD) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, qLaNltKD.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, qLaNltKD.aXYSYCVY) && fxz8mb.NUIvmoc.ivfTYNl(this.eLbhX59K, qLaNltKD.eLbhX59K) && this.zDWsfFRp == qLaNltKD.zDWsfFRp && this.ivfTYNl == qLaNltKD.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, qLaNltKD.osx7Pl0E);
    }

    public final QLaNltKD eszJ2B0a(O0DWnU o0DWnU, long j10) {
        return new QLaNltKD(o0DWnU, this.aXYSYCVY, j10, null);
    }

    public int hashCode() {
        return (((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + fxz8mb.NUIvmoc.oZ7qYn(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode();
    }

    public final fu36n3.HicDZW ivfTYNl(int i10) {
        return this.aXYSYCVY.ivfTYNl(i10);
    }

    public final int jAM6dcNA(float f10) {
        return this.aXYSYCVY.mTWLV(f10);
    }

    public final boolean jdF33N(int i10) {
        return this.aXYSYCVY.wtGiK9b(i10);
    }

    public final FjpcyPCD mK94T(int i10, int i11) {
        return this.aXYSYCVY.c1pvtY(i10, i11);
    }

    public final int n84TFkA9(int i10) {
        return this.aXYSYCVY.rtsRj(i10);
    }

    public final long nyeBEo() {
        return this.eLbhX59K;
    }

    public final float oZ7qYn() {
        return this.zDWsfFRp;
    }

    public final boolean osx7Pl0E() {
        return this.aXYSYCVY.osx7Pl0E() || ((float) fxz8mb.NUIvmoc.osx7Pl0E(this.eLbhX59K)) < this.aXYSYCVY.oZ7qYn();
    }

    public final float oyaOvpOs(int i10) {
        return this.aXYSYCVY.jAM6dcNA(i10);
    }

    public final O0DWnU q1ORKN() {
        return this.eszJ2B0a;
    }

    public final float qLLw0g() {
        return this.ivfTYNl;
    }

    public final int rJCQt16(int i10) {
        return this.aXYSYCVY.yxejkub(i10);
    }

    public final boolean rjljd6i() {
        return dUI84() || osx7Pl0E();
    }

    public final float rtsRj(int i10) {
        return this.aXYSYCVY.rJCQt16(i10);
    }

    public final SFMiYa sMxPLer() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "TextLayoutResult(layoutInput=" + this.eszJ2B0a + ", multiParagraph=" + this.aXYSYCVY + ", size=" + ((Object) fxz8mb.NUIvmoc.rjljd6i(this.eLbhX59K)) + ", firstBaseline=" + this.zDWsfFRp + ", lastBaseline=" + this.ivfTYNl + ", placeholderRects=" + this.osx7Pl0E + ')';
    }

    public final float uTIfLNK0(int i10) {
        return this.aXYSYCVY.q1ORKN(i10);
    }

    public final int uYRSwDm() {
        return this.aXYSYCVY.uTIfLNK0();
    }

    public final long wtGiK9b(int i10) {
        return this.aXYSYCVY.nyeBEo(i10);
    }

    public final int yxejkub(int i10, boolean z10) {
        return this.aXYSYCVY.uYRSwDm(i10, z10);
    }

    public final fu36n3.HicDZW zDWsfFRp(int i10) {
        return this.aXYSYCVY.zDWsfFRp(i10);
    }

    public final float zPJpxWz(int i10, boolean z10) {
        return this.aXYSYCVY.rjljd6i(i10, z10);
    }

    public QLaNltKD(O0DWnU o0DWnU, SFMiYa sFMiYa, long j10) {
        this.eszJ2B0a = o0DWnU;
        this.aXYSYCVY = sFMiYa;
        this.eLbhX59K = j10;
        this.zDWsfFRp = sFMiYa.dUI84();
        this.ivfTYNl = sFMiYa.qLLw0g();
        this.osx7Pl0E = sFMiYa.eImdmIyv();
    }
}
