package androidx.compose.ui.graphics.layer;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.CuakH3s9;
import androidx.compose.ui.graphics.IeqQhX;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.ZIAa4n;
import androidx.compose.ui.graphics.layer.view.DrawChildContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ implements LNd998w {
    public static final AAnYcst f4bPf = new AAnYcst(null);
    public static final boolean myMyVU = !CWlPQz9u.eszJ2B0a.eszJ2B0a();
    public static final Canvas sgXstV = new MY3jR();
    public final DrawChildContainer aXYSYCVY;
    public int bsO5Vo;
    public boolean c1pvtY;
    public float ceTXybVl;
    public IeqQhX d3penA;
    public final Rect dUI84;
    public long eImdmIyv;
    public final long eLbhX59K;
    public float eTQUrp;
    public float egsKh;
    public long fk0tr;
    public long gA0EO;
    public final ViewLayer ivfTYNl;
    public boolean jAM6dcNA;
    public float jdF33N;
    public float mK94T;
    public boolean mTWLV;
    public CpUzy n84TFkA9;
    public float nyeBEo;
    public Paint oZ7qYn;
    public final Resources osx7Pl0E;
    public int oyaOvpOs;
    public int q1ORKN;
    public final ZIAa4n qLLw0g;
    public boolean rJCQt16;
    public final Picture rjljd6i;
    public final long rtsRj;
    public float sMxPLer;
    public int uTIfLNK0;
    public long uYRSwDm;
    public float wtGiK9b;
    public boolean yxejkub;
    public float z3luKc;
    public final ZIAa4n zDWsfFRp;
    public final androidx.compose.ui.graphics.drawscope.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Canvas {
        @Override // android.graphics.Canvas
        public boolean isHardwareAccelerated() {
            return true;
        }
    }

    public GMtmhHQ(DrawChildContainer drawChildContainer, long j10, ZIAa4n zIAa4n, androidx.compose.ui.graphics.drawscope.MY3jR mY3jR) {
        this.aXYSYCVY = drawChildContainer;
        this.eLbhX59K = j10;
        this.zDWsfFRp = zIAa4n;
        ViewLayer viewLayer = new ViewLayer(drawChildContainer, zIAa4n, mY3jR);
        this.ivfTYNl = viewLayer;
        this.osx7Pl0E = drawChildContainer.getResources();
        this.dUI84 = new Rect();
        boolean z10 = myMyVU;
        this.rjljd6i = z10 ? new Picture() : null;
        this.zPJpxWz = z10 ? new androidx.compose.ui.graphics.drawscope.MY3jR() : null;
        this.qLLw0g = z10 ? new ZIAa4n() : null;
        drawChildContainer.addView(viewLayer);
        viewLayer.setClipBounds(null);
        this.uYRSwDm = fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
        this.mTWLV = true;
        this.rtsRj = View.generateViewId();
        this.oyaOvpOs = CuakH3s9.eszJ2B0a.nyeBEo();
        this.bsO5Vo = androidx.compose.ui.graphics.layer.AAnYcst.eszJ2B0a.eszJ2B0a();
        this.sMxPLer = 1.0f;
        this.eImdmIyv = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        this.mK94T = 1.0f;
        this.eTQUrp = 1.0f;
        ANa7XE.MY3jR mY3jR2 = ANa7XE.aXYSYCVY;
        this.gA0EO = mY3jR2.eszJ2B0a();
        this.fk0tr = mY3jR2.eszJ2B0a();
    }

    private final boolean m7KrVcu() {
        return androidx.compose.ui.graphics.layer.AAnYcst.ivfTYNl(fk0tr(), androidx.compose.ui.graphics.layer.AAnYcst.eszJ2B0a.eLbhX59K()) || rrOpSI();
    }

    private final boolean rrOpSI() {
        return (CuakH3s9.gA0EO(uYRSwDm(), CuakH3s9.eszJ2B0a.nyeBEo()) && aXYSYCVY() == null) ? false : true;
    }

    private final void yiLiUsMh() {
        if (m7KrVcu()) {
            yxejkub(androidx.compose.ui.graphics.layer.AAnYcst.eszJ2B0a.eLbhX59K());
        } else {
            yxejkub(fk0tr());
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void aNB31q(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r, RFQ3AA8 rfq3aa8, Function1 function1) {
        if (this.ivfTYNl.getParent() == null) {
            this.aXYSYCVY.addView(this.ivfTYNl);
        }
        this.ivfTYNl.setDrawParams(lNd998w, aXWzg4r, rfq3aa8, function1);
        if (this.ivfTYNl.isAttachedToWindow()) {
            this.ivfTYNl.setVisibility(4);
            this.ivfTYNl.setVisibility(0);
            sVizei();
            Picture picture = this.rjljd6i;
            if (picture != null) {
                Canvas canvasBeginRecording = picture.beginRecording(fxz8mb.NUIvmoc.dUI84(this.uYRSwDm), fxz8mb.NUIvmoc.osx7Pl0E(this.uYRSwDm));
                try {
                    ZIAa4n zIAa4n = this.qLLw0g;
                    if (zIAa4n != null) {
                        Canvas canvasWtGiK9b = zIAa4n.eszJ2B0a().wtGiK9b();
                        zIAa4n.eszJ2B0a().jdF33N(canvasBeginRecording);
                        androidx.compose.ui.graphics.EY5bX eY5bXEszJ2B0a = zIAa4n.eszJ2B0a();
                        androidx.compose.ui.graphics.drawscope.MY3jR mY3jR = this.zPJpxWz;
                        if (mY3jR != null) {
                            long jIvfTYNl = fxz8mb.O5Z56VT6.ivfTYNl(this.uYRSwDm);
                            androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr = mY3jR.fk0tr();
                            fxz8mb.LNd998w lNd998wEszJ2B0a = c0508MY3jRFk0tr.eszJ2B0a();
                            fxz8mb.AXWzg4r aXWzg4rAXYSYCVY = c0508MY3jRFk0tr.aXYSYCVY();
                            Wg91SLQ wg91SLQELbhX59K = c0508MY3jRFk0tr.eLbhX59K();
                            long jZDWsfFRp = c0508MY3jRFk0tr.zDWsfFRp();
                            androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr2 = mY3jR.fk0tr();
                            c0508MY3jRFk0tr2.zPJpxWz(lNd998w);
                            c0508MY3jRFk0tr2.qLLw0g(aXWzg4r);
                            c0508MY3jRFk0tr2.rjljd6i(eY5bXEszJ2B0a);
                            c0508MY3jRFk0tr2.q1ORKN(jIvfTYNl);
                            eY5bXEszJ2B0a.c1pvtY();
                            function1.invoke(mY3jR);
                            eY5bXEszJ2B0a.rJCQt16();
                            androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr3 = mY3jR.fk0tr();
                            c0508MY3jRFk0tr3.zPJpxWz(lNd998wEszJ2B0a);
                            c0508MY3jRFk0tr3.qLLw0g(aXWzg4rAXYSYCVY);
                            c0508MY3jRFk0tr3.rjljd6i(wg91SLQELbhX59K);
                            c0508MY3jRFk0tr3.q1ORKN(jZDWsfFRp);
                        }
                        zIAa4n.eszJ2B0a().jdF33N(canvasWtGiK9b);
                        Unit unit = Unit.INSTANCE;
                    }
                } finally {
                    picture.endRecording();
                }
            }
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public CpUzy aXYSYCVY() {
        return this.n84TFkA9;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public Matrix bsO5Vo() {
        return this.ivfTYNl.getMatrix();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float c1pvtY() {
        return this.nyeBEo;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float ceTXybVl() {
        return this.z3luKc;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float d3penA() {
        return this.eTQUrp;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void dUI84(float f10) {
        this.z3luKc = f10;
        this.ivfTYNl.setRotationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void eImdmIyv(Outline outline, long j10) {
        boolean zELbhX59K = this.ivfTYNl.eLbhX59K(outline);
        if (fIz14cTt() && outline != null) {
            this.ivfTYNl.setClipToOutline(true);
            if (this.jAM6dcNA) {
                this.jAM6dcNA = false;
                this.yxejkub = true;
            }
        }
        this.rJCQt16 = outline != null;
        if (zELbhX59K) {
            return;
        }
        this.ivfTYNl.invalidate();
        sVizei();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void eLbhX59K(float f10) {
        this.sMxPLer = f10;
        this.ivfTYNl.setAlpha(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float eTQUrp() {
        return this.ceTXybVl;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void egsKh(int i10, int i11, long j10) {
        if (fxz8mb.NUIvmoc.ivfTYNl(this.uYRSwDm, j10)) {
            int i12 = this.q1ORKN;
            if (i12 != i10) {
                this.ivfTYNl.offsetLeftAndRight(i10 - i12);
            }
            int i13 = this.uTIfLNK0;
            if (i13 != i11) {
                this.ivfTYNl.offsetTopAndBottom(i11 - i13);
            }
        } else {
            if (fIz14cTt()) {
                this.yxejkub = true;
            }
            this.ivfTYNl.layout(i10, i11, fxz8mb.NUIvmoc.dUI84(j10) + i10, fxz8mb.NUIvmoc.osx7Pl0E(j10) + i11);
            this.uYRSwDm = j10;
            if (this.c1pvtY) {
                this.ivfTYNl.setPivotX(fxz8mb.NUIvmoc.dUI84(j10) / 2.0f);
                this.ivfTYNl.setPivotY(fxz8mb.NUIvmoc.osx7Pl0E(j10) / 2.0f);
            }
        }
        this.q1ORKN = i10;
        this.uTIfLNK0 = i11;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float eszJ2B0a() {
        return this.sMxPLer;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public long f4bPf() {
        return this.gA0EO;
    }

    public boolean fIz14cTt() {
        return this.jAM6dcNA || this.ivfTYNl.getClipToOutline();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public int fk0tr() {
        return this.bsO5Vo;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void gA0EO(Wg91SLQ wg91SLQ) {
        hOK23P5();
        Canvas canvasZDWsfFRp = androidx.compose.ui.graphics.Qq2TyU2J.zDWsfFRp(wg91SLQ);
        if (canvasZDWsfFRp.isHardwareAccelerated()) {
            DrawChildContainer drawChildContainer = this.aXYSYCVY;
            ViewLayer viewLayer = this.ivfTYNl;
            drawChildContainer.eszJ2B0a(wg91SLQ, viewLayer, viewLayer.getDrawingTime());
        } else {
            Picture picture = this.rjljd6i;
            if (picture != null) {
                canvasZDWsfFRp.drawPicture(picture);
            }
        }
    }

    public final void hOK23P5() {
        Rect rect;
        if (this.yxejkub) {
            ViewLayer viewLayer = this.ivfTYNl;
            if (!fIz14cTt() || this.rJCQt16) {
                rect = null;
            } else {
                rect = this.dUI84;
                rect.left = 0;
                rect.top = 0;
                rect.right = this.ivfTYNl.getWidth();
                rect.bottom = this.ivfTYNl.getHeight();
            }
            viewLayer.setClipBounds(rect);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void ivfTYNl(float f10) {
        this.ivfTYNl.setCameraDistance(f10 * this.osx7Pl0E.getDisplayMetrics().densityDpi);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void jAM6dcNA() {
        this.aXYSYCVY.removeViewInLayout(this.ivfTYNl);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void jdF33N(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.fk0tr = j10;
            ECK8f.eszJ2B0a.eLbhX59K(this.ivfTYNl, IvVqPzQ.qLLw0g(j10));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float mK94T() {
        return this.egsKh;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float mTWLV() {
        return this.ivfTYNl.getCameraDistance() / this.osx7Pl0E.getDisplayMetrics().densityDpi;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void myMyVU(boolean z10) {
        this.mTWLV = z10;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public long n84TFkA9() {
        return this.fk0tr;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void nyeBEo(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.gA0EO = j10;
            ECK8f.eszJ2B0a.aXYSYCVY(this.ivfTYNl, IvVqPzQ.qLLw0g(j10));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void oZ7qYn(float f10) {
        this.egsKh = f10;
        this.ivfTYNl.setRotationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public IeqQhX oyaOvpOs() {
        return this.d3penA;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void q1ORKN(float f10) {
        this.eTQUrp = f10;
        this.ivfTYNl.setScaleY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void qLLw0g(IeqQhX ieqQhX) {
        this.d3penA = ieqQhX;
        if (Build.VERSION.SDK_INT >= 31) {
            ZQB7k.eszJ2B0a.eszJ2B0a(this.ivfTYNl, ieqQhX);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void rJCQt16(boolean z10) {
        boolean z11 = false;
        this.jAM6dcNA = z10 && !this.rJCQt16;
        this.yxejkub = true;
        ViewLayer viewLayer = this.ivfTYNl;
        if (z10 && this.rJCQt16) {
            z11 = true;
        }
        viewLayer.setClipToOutline(z11);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void rjljd6i(float f10) {
        this.ceTXybVl = f10;
        this.ivfTYNl.setRotation(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void rtsRj(float f10) {
        this.jdF33N = f10;
        this.ivfTYNl.setElevation(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float sMxPLer() {
        return this.wtGiK9b;
    }

    public final void sVizei() {
        try {
            ZIAa4n zIAa4n = this.zDWsfFRp;
            Canvas canvas = sgXstV;
            Canvas canvasWtGiK9b = zIAa4n.eszJ2B0a().wtGiK9b();
            zIAa4n.eszJ2B0a().jdF33N(canvas);
            androidx.compose.ui.graphics.EY5bX eY5bXEszJ2B0a = zIAa4n.eszJ2B0a();
            DrawChildContainer drawChildContainer = this.aXYSYCVY;
            ViewLayer viewLayer = this.ivfTYNl;
            drawChildContainer.eszJ2B0a(eY5bXEszJ2B0a, viewLayer, viewLayer.getDrawingTime());
            zIAa4n.eszJ2B0a().jdF33N(canvasWtGiK9b);
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void sgXstV(long j10) {
        this.eImdmIyv = j10;
        if (!fu36n3.GU39Hcg.zDWsfFRp(j10)) {
            this.c1pvtY = false;
            this.ivfTYNl.setPivotX(fu36n3.W7Cnq5.uTIfLNK0(j10));
            this.ivfTYNl.setPivotY(fu36n3.W7Cnq5.uYRSwDm(j10));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                ECK8f.eszJ2B0a.eszJ2B0a(this.ivfTYNl);
                return;
            }
            this.c1pvtY = true;
            this.ivfTYNl.setPivotX(fxz8mb.NUIvmoc.dUI84(this.uYRSwDm) / 2.0f);
            this.ivfTYNl.setPivotY(fxz8mb.NUIvmoc.osx7Pl0E(this.uYRSwDm) / 2.0f);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void uTIfLNK0(float f10) {
        this.nyeBEo = f10;
        this.ivfTYNl.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public int uYRSwDm() {
        return this.oyaOvpOs;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float wtGiK9b() {
        return this.jdF33N;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void ydGaB1bU(int i10) {
        this.bsO5Vo = i10;
        yiLiUsMh();
    }

    public final void yxejkub(int i10) {
        ViewLayer viewLayer = this.ivfTYNl;
        androidx.compose.ui.graphics.layer.AAnYcst.MY3jR mY3jR = androidx.compose.ui.graphics.layer.AAnYcst.eszJ2B0a;
        boolean z10 = true;
        if (androidx.compose.ui.graphics.layer.AAnYcst.ivfTYNl(i10, mY3jR.eLbhX59K())) {
            this.ivfTYNl.setLayerType(2, this.oZ7qYn);
        } else if (androidx.compose.ui.graphics.layer.AAnYcst.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            this.ivfTYNl.setLayerType(0, this.oZ7qYn);
            z10 = false;
        } else {
            this.ivfTYNl.setLayerType(0, this.oZ7qYn);
        }
        viewLayer.setCanUseCompositingLayer$ui_graphics_release(z10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float z3luKc() {
        return this.mK94T;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void zDWsfFRp(float f10) {
        this.wtGiK9b = f10;
        this.ivfTYNl.setTranslationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void zPJpxWz(float f10) {
        this.mK94T = f10;
        this.ivfTYNl.setScaleX(f10);
    }

    public /* synthetic */ GMtmhHQ(DrawChildContainer drawChildContainer, long j10, ZIAa4n zIAa4n, androidx.compose.ui.graphics.drawscope.MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawChildContainer, j10, (i10 & 4) != 0 ? new ZIAa4n() : zIAa4n, (i10 & 8) != 0 ? new androidx.compose.ui.graphics.drawscope.MY3jR() : mY3jR);
    }
}
