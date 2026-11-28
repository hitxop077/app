package androidx.compose.ui.graphics;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kuh1mAB7 implements FjpcyPCD {
    public final Path aXYSYCVY;
    public RectF eLbhX59K;
    public Matrix ivfTYNl;
    public float[] zDWsfFRp;

    public Kuh1mAB7(Path path) {
        this.aXYSYCVY = path;
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void aXYSYCVY(float f10, float f11) {
        this.aXYSYCVY.lineTo(f10, f11);
    }

    public final Path bsO5Vo() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void close() {
        this.aXYSYCVY.close();
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void dUI84(fu36n3.HicDZW hicDZW, FjpcyPCD.AAnYcst aAnYcst) {
        sMxPLer(hicDZW);
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new RectF();
        }
        RectF rectF = this.eLbhX59K;
        Intrinsics.checkNotNull(rectF);
        rectF.set(hicDZW.rjljd6i(), hicDZW.q1ORKN(), hicDZW.zPJpxWz(), hicDZW.ivfTYNl());
        Path path = this.aXYSYCVY;
        RectF rectF2 = this.eLbhX59K;
        Intrinsics.checkNotNull(rectF2);
        path.addRect(rectF2, VX4rr.ivfTYNl(aAnYcst));
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void eLbhX59K(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.aXYSYCVY.cubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void eszJ2B0a(float f10, float f11) {
        this.aXYSYCVY.moveTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public fu36n3.HicDZW getBounds() {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new RectF();
        }
        RectF rectF = this.eLbhX59K;
        Intrinsics.checkNotNull(rectF);
        this.aXYSYCVY.computeBounds(rectF, true);
        return new fu36n3.HicDZW(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public boolean isEmpty() {
        return this.aXYSYCVY.isEmpty();
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void ivfTYNl(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.aXYSYCVY.rCubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void jAM6dcNA(float f10, float f11, float f12, float f13) {
        this.aXYSYCVY.quadTo(f10, f11, f12, f13);
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public boolean mTWLV() {
        return this.aXYSYCVY.isConvex();
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void n84TFkA9(float f10, float f11) {
        this.aXYSYCVY.rLineTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void oZ7qYn() {
        this.aXYSYCVY.rewind();
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void osx7Pl0E(fu36n3.Lx1jI lx1jI, FjpcyPCD.AAnYcst aAnYcst) {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new RectF();
        }
        RectF rectF = this.eLbhX59K;
        Intrinsics.checkNotNull(rectF);
        rectF.set(lx1jI.ivfTYNl(), lx1jI.dUI84(), lx1jI.osx7Pl0E(), lx1jI.eszJ2B0a());
        if (this.zDWsfFRp == null) {
            this.zDWsfFRp = new float[8];
        }
        float[] fArr = this.zDWsfFRp;
        Intrinsics.checkNotNull(fArr);
        fArr[0] = fu36n3.MY3jR.zDWsfFRp(lx1jI.oZ7qYn());
        fArr[1] = fu36n3.MY3jR.ivfTYNl(lx1jI.oZ7qYn());
        fArr[2] = fu36n3.MY3jR.zDWsfFRp(lx1jI.rjljd6i());
        fArr[3] = fu36n3.MY3jR.ivfTYNl(lx1jI.rjljd6i());
        fArr[4] = fu36n3.MY3jR.zDWsfFRp(lx1jI.eLbhX59K());
        fArr[5] = fu36n3.MY3jR.ivfTYNl(lx1jI.eLbhX59K());
        fArr[6] = fu36n3.MY3jR.zDWsfFRp(lx1jI.aXYSYCVY());
        fArr[7] = fu36n3.MY3jR.ivfTYNl(lx1jI.aXYSYCVY());
        Path path = this.aXYSYCVY;
        RectF rectF2 = this.eLbhX59K;
        Intrinsics.checkNotNull(rectF2);
        float[] fArr2 = this.zDWsfFRp;
        Intrinsics.checkNotNull(fArr2);
        path.addRoundRect(rectF2, fArr2, VX4rr.ivfTYNl(aAnYcst));
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public boolean oyaOvpOs(FjpcyPCD fjpcyPCD, FjpcyPCD fjpcyPCD2, int i10) {
        Path.Op op2;
        ZzUok5.MY3jR mY3jR = ZzUok5.eszJ2B0a;
        if (ZzUok5.osx7Pl0E(i10, mY3jR.eszJ2B0a())) {
            op2 = Path.Op.DIFFERENCE;
        } else if (ZzUok5.osx7Pl0E(i10, mY3jR.aXYSYCVY())) {
            op2 = Path.Op.INTERSECT;
        } else if (ZzUok5.osx7Pl0E(i10, mY3jR.eLbhX59K())) {
            op2 = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op2 = ZzUok5.osx7Pl0E(i10, mY3jR.zDWsfFRp()) ? Path.Op.UNION : Path.Op.XOR;
        }
        Path path = this.aXYSYCVY;
        if (!(fjpcyPCD instanceof Kuh1mAB7)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path pathBsO5Vo = ((Kuh1mAB7) fjpcyPCD).bsO5Vo();
        if (fjpcyPCD2 instanceof Kuh1mAB7) {
            return path.op(pathBsO5Vo, ((Kuh1mAB7) fjpcyPCD2).bsO5Vo(), op2);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public int q1ORKN() {
        return this.aXYSYCVY.getFillType() == Path.FillType.EVEN_ODD ? QKCGraM.eszJ2B0a.eszJ2B0a() : QKCGraM.eszJ2B0a.aXYSYCVY();
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void rJCQt16(int i10) {
        this.aXYSYCVY.setFillType(QKCGraM.zDWsfFRp(i10, QKCGraM.eszJ2B0a.eszJ2B0a()) ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void reset() {
        this.aXYSYCVY.reset();
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void rjljd6i(long j10) {
        Matrix matrix = this.ivfTYNl;
        if (matrix == null) {
            this.ivfTYNl = new Matrix();
        } else {
            Intrinsics.checkNotNull(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.ivfTYNl;
        Intrinsics.checkNotNull(matrix2);
        matrix2.setTranslate(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10));
        Path path = this.aXYSYCVY;
        Matrix matrix3 = this.ivfTYNl;
        Intrinsics.checkNotNull(matrix3);
        path.transform(matrix3);
    }

    public final void sMxPLer(fu36n3.HicDZW hicDZW) {
        if (Float.isNaN(hicDZW.rjljd6i()) || Float.isNaN(hicDZW.q1ORKN()) || Float.isNaN(hicDZW.zPJpxWz()) || Float.isNaN(hicDZW.ivfTYNl())) {
            VX4rr.zDWsfFRp("Invalid rectangle, make sure no value is NaN");
        }
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void uYRSwDm(fu36n3.HicDZW hicDZW, float f10, float f11, boolean z10) {
        float fRjljd6i = hicDZW.rjljd6i();
        float fQ1ORKN = hicDZW.q1ORKN();
        float fZPJpxWz = hicDZW.zPJpxWz();
        float fIvfTYNl = hicDZW.ivfTYNl();
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new RectF();
        }
        RectF rectF = this.eLbhX59K;
        Intrinsics.checkNotNull(rectF);
        rectF.set(fRjljd6i, fQ1ORKN, fZPJpxWz, fIvfTYNl);
        Path path = this.aXYSYCVY;
        RectF rectF2 = this.eLbhX59K;
        Intrinsics.checkNotNull(rectF2);
        path.arcTo(rectF2, f10, f11, z10);
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void yxejkub(FjpcyPCD fjpcyPCD, long j10) {
        Path path = this.aXYSYCVY;
        if (!(fjpcyPCD instanceof Kuh1mAB7)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path.addPath(((Kuh1mAB7) fjpcyPCD).bsO5Vo(), fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10));
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void zDWsfFRp(float f10, float f11) {
        this.aXYSYCVY.rMoveTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.FjpcyPCD
    public void zPJpxWz(float f10, float f11, float f12, float f13) {
        this.aXYSYCVY.rQuadTo(f10, f11, f12, f13);
    }

    public /* synthetic */ Kuh1mAB7(Path path, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Path() : path);
    }
}
