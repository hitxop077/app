package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class EY5bX implements Wg91SLQ {
    public Rect aXYSYCVY;
    public Rect eLbhX59K;
    public Canvas eszJ2B0a = Qq2TyU2J.eszJ2B0a;

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void aXYSYCVY(float f10, float f11, float f12, float f13, int i10) {
        this.eszJ2B0a.clipRect(f10, f11, f12, f13, gA0EO(i10));
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void bsO5Vo(long j10, long j11, PEHS84h pEHS84h) {
        this.eszJ2B0a.drawLine(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), fu36n3.W7Cnq5.uTIfLNK0(j11), fu36n3.W7Cnq5.uYRSwDm(j11), pEHS84h.bsO5Vo());
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void c1pvtY() {
        this.eszJ2B0a.save();
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void dUI84(ZwLPSrZ zwLPSrZ, long j10, long j11, long j12, long j13, PEHS84h pEHS84h) {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new Rect();
            this.eLbhX59K = new Rect();
        }
        Canvas canvas = this.eszJ2B0a;
        Bitmap bitmapAXYSYCVY = YcaGN.aXYSYCVY(zwLPSrZ);
        Rect rect = this.aXYSYCVY;
        Intrinsics.checkNotNull(rect);
        rect.left = fxz8mb.SFMiYa.zPJpxWz(j10);
        rect.top = fxz8mb.SFMiYa.qLLw0g(j10);
        rect.right = fxz8mb.SFMiYa.zPJpxWz(j10) + fxz8mb.NUIvmoc.dUI84(j11);
        rect.bottom = fxz8mb.SFMiYa.qLLw0g(j10) + fxz8mb.NUIvmoc.osx7Pl0E(j11);
        Unit unit = Unit.INSTANCE;
        Rect rect2 = this.eLbhX59K;
        Intrinsics.checkNotNull(rect2);
        rect2.left = fxz8mb.SFMiYa.zPJpxWz(j12);
        rect2.top = fxz8mb.SFMiYa.qLLw0g(j12);
        rect2.right = fxz8mb.SFMiYa.zPJpxWz(j12) + fxz8mb.NUIvmoc.dUI84(j13);
        rect2.bottom = fxz8mb.SFMiYa.qLLw0g(j12) + fxz8mb.NUIvmoc.osx7Pl0E(j13);
        canvas.drawBitmap(bitmapAXYSYCVY, rect, rect2, pEHS84h.bsO5Vo());
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void eImdmIyv(float[] fArr) {
        if (AM305.eLbhX59K(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        CWlPQz9u.eszJ2B0a(matrix, fArr);
        this.eszJ2B0a.concat(matrix);
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void eLbhX59K(float f10, float f11) {
        this.eszJ2B0a.translate(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void eTQUrp(long j10, float f10, PEHS84h pEHS84h) {
        this.eszJ2B0a.drawCircle(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), f10, pEHS84h.bsO5Vo());
    }

    public final void eszJ2B0a(List list, PEHS84h pEHS84h, int i10) {
        if (list.size() >= 2) {
            Paint paintBsO5Vo = pEHS84h.bsO5Vo();
            int i11 = 0;
            while (i11 < list.size() - 1) {
                long jBsO5Vo = ((fu36n3.W7Cnq5) list.get(i11)).bsO5Vo();
                long jBsO5Vo2 = ((fu36n3.W7Cnq5) list.get(i11 + 1)).bsO5Vo();
                this.eszJ2B0a.drawLine(fu36n3.W7Cnq5.uTIfLNK0(jBsO5Vo), fu36n3.W7Cnq5.uYRSwDm(jBsO5Vo), fu36n3.W7Cnq5.uTIfLNK0(jBsO5Vo2), fu36n3.W7Cnq5.uYRSwDm(jBsO5Vo2), paintBsO5Vo);
                i11 += i10;
            }
        }
    }

    public final Region.Op gA0EO(int i10) {
        return LzHtV.zDWsfFRp(i10, LzHtV.eszJ2B0a.eszJ2B0a()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void ivfTYNl(FjpcyPCD fjpcyPCD, int i10) {
        Canvas canvas = this.eszJ2B0a;
        if (!(fjpcyPCD instanceof Kuh1mAB7)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((Kuh1mAB7) fjpcyPCD).bsO5Vo(), gA0EO(i10));
    }

    public final void jdF33N(Canvas canvas) {
        this.eszJ2B0a = canvas;
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void mK94T(FjpcyPCD fjpcyPCD, PEHS84h pEHS84h) {
        Canvas canvas = this.eszJ2B0a;
        if (!(fjpcyPCD instanceof Kuh1mAB7)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((Kuh1mAB7) fjpcyPCD).bsO5Vo(), pEHS84h.bsO5Vo());
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void nyeBEo(float f10, float f11, float f12, float f13, float f14, float f15, PEHS84h pEHS84h) {
        this.eszJ2B0a.drawRoundRect(f10, f11, f12, f13, f14, f15, pEHS84h.bsO5Vo());
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void oZ7qYn(fu36n3.HicDZW hicDZW, PEHS84h pEHS84h) {
        this.eszJ2B0a.saveLayer(hicDZW.rjljd6i(), hicDZW.q1ORKN(), hicDZW.zPJpxWz(), hicDZW.ivfTYNl(), pEHS84h.bsO5Vo(), 31);
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void osx7Pl0E(int i10, List list, PEHS84h pEHS84h) {
        XyHtCm.MY3jR mY3jR = XyHtCm.eszJ2B0a;
        if (XyHtCm.ivfTYNl(i10, mY3jR.eszJ2B0a())) {
            eszJ2B0a(list, pEHS84h, 2);
        } else if (XyHtCm.ivfTYNl(i10, mY3jR.eLbhX59K())) {
            eszJ2B0a(list, pEHS84h, 1);
        } else if (XyHtCm.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            zDWsfFRp(list, pEHS84h);
        }
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void oyaOvpOs() {
        Ctz0A.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, true);
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void q1ORKN(float f10, float f11, float f12, float f13, PEHS84h pEHS84h) {
        this.eszJ2B0a.drawRect(f10, f11, f12, f13, pEHS84h.bsO5Vo());
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void qLLw0g(float f10, float f11) {
        this.eszJ2B0a.scale(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void rJCQt16() {
        this.eszJ2B0a.restore();
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void rjljd6i(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, PEHS84h pEHS84h) {
        this.eszJ2B0a.drawArc(f10, f11, f12, f13, f14, f15, z10, pEHS84h.bsO5Vo());
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void sMxPLer(float f10) {
        this.eszJ2B0a.rotate(f10);
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void uTIfLNK0(float f10, float f11, float f12, float f13, PEHS84h pEHS84h) {
        this.eszJ2B0a.drawOval(f10, f11, f12, f13, pEHS84h.bsO5Vo());
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void uYRSwDm(ZwLPSrZ zwLPSrZ, long j10, PEHS84h pEHS84h) {
        this.eszJ2B0a.drawBitmap(YcaGN.aXYSYCVY(zwLPSrZ), fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), pEHS84h.bsO5Vo());
    }

    public final Canvas wtGiK9b() {
        return this.eszJ2B0a;
    }

    public final void zDWsfFRp(List list, PEHS84h pEHS84h) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            long jBsO5Vo = ((fu36n3.W7Cnq5) list.get(i10)).bsO5Vo();
            this.eszJ2B0a.drawPoint(fu36n3.W7Cnq5.uTIfLNK0(jBsO5Vo), fu36n3.W7Cnq5.uYRSwDm(jBsO5Vo), pEHS84h.bsO5Vo());
        }
    }

    @Override // androidx.compose.ui.graphics.Wg91SLQ
    public void zPJpxWz() {
        Ctz0A.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, false);
    }
}
