package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.CuakH3s9;
import androidx.compose.ui.graphics.IeqQhX;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.ZIAa4n;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements LNd998w {
    public static boolean egsKh;
    public final long aXYSYCVY;
    public long bsO5Vo;
    public float c1pvtY;
    public Paint dUI84;
    public float eImdmIyv;
    public final ZIAa4n eLbhX59K;
    public float eTQUrp;
    public boolean fk0tr;
    public IeqQhX gA0EO;
    public final RenderNode ivfTYNl;
    public float jAM6dcNA;
    public boolean jdF33N;
    public float mK94T;
    public long mTWLV;
    public float n84TFkA9;
    public boolean nyeBEo;
    public Matrix oZ7qYn;
    public long osx7Pl0E;
    public float oyaOvpOs;
    public int q1ORKN;
    public int qLLw0g;
    public float rJCQt16;
    public boolean rjljd6i;
    public float rtsRj;
    public long sMxPLer;
    public CpUzy uTIfLNK0;
    public float uYRSwDm;
    public boolean wtGiK9b;
    public boolean yxejkub;
    public final androidx.compose.ui.graphics.drawscope.MY3jR zDWsfFRp;
    public long zPJpxWz;
    public static final MY3jR z3luKc = new MY3jR(null);
    public static final AtomicBoolean ceTXybVl = new AtomicBoolean(true);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public XbU7b(View view, long j10, ZIAa4n zIAa4n, androidx.compose.ui.graphics.drawscope.MY3jR mY3jR) {
        this.aXYSYCVY = j10;
        this.eLbhX59K = zIAa4n;
        this.zDWsfFRp = mY3jR;
        RenderNode renderNodeCreate = RenderNode.create("Compose", view);
        this.ivfTYNl = renderNodeCreate;
        fxz8mb.NUIvmoc.MY3jR mY3jR2 = fxz8mb.NUIvmoc.aXYSYCVY;
        this.osx7Pl0E = mY3jR2.eszJ2B0a();
        this.zPJpxWz = mY3jR2.eszJ2B0a();
        if (ceTXybVl.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            yiLiUsMh(renderNodeCreate);
            sVizei();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        if (egsKh) {
            throw new NoClassDefFoundError();
        }
        renderNodeCreate.setClipToBounds(false);
        AAnYcst.MY3jR mY3jR3 = AAnYcst.eszJ2B0a;
        fIz14cTt(mY3jR3.eszJ2B0a());
        this.qLLw0g = mY3jR3.eszJ2B0a();
        this.q1ORKN = CuakH3s9.eszJ2B0a.nyeBEo();
        this.uYRSwDm = 1.0f;
        this.mTWLV = fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
        this.rJCQt16 = 1.0f;
        this.jAM6dcNA = 1.0f;
        ANa7XE.MY3jR mY3jR4 = ANa7XE.aXYSYCVY;
        this.bsO5Vo = mY3jR4.eszJ2B0a();
        this.sMxPLer = mY3jR4.eszJ2B0a();
        this.eTQUrp = 8.0f;
        this.fk0tr = true;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void aNB31q(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r, RFQ3AA8 rfq3aa8, Function1 function1) {
        Canvas canvasStart = this.ivfTYNl.start(Math.max(fxz8mb.NUIvmoc.dUI84(this.osx7Pl0E), fxz8mb.NUIvmoc.dUI84(this.zPJpxWz)), Math.max(fxz8mb.NUIvmoc.osx7Pl0E(this.osx7Pl0E), fxz8mb.NUIvmoc.osx7Pl0E(this.zPJpxWz)));
        try {
            ZIAa4n zIAa4n = this.eLbhX59K;
            Canvas canvasWtGiK9b = zIAa4n.eszJ2B0a().wtGiK9b();
            zIAa4n.eszJ2B0a().jdF33N(canvasStart);
            androidx.compose.ui.graphics.EY5bX eY5bXEszJ2B0a = zIAa4n.eszJ2B0a();
            androidx.compose.ui.graphics.drawscope.MY3jR mY3jR = this.zDWsfFRp;
            long jIvfTYNl = fxz8mb.O5Z56VT6.ivfTYNl(this.osx7Pl0E);
            fxz8mb.LNd998w density = mY3jR.oG3PNj().getDensity();
            fxz8mb.AXWzg4r layoutDirection = mY3jR.oG3PNj().getLayoutDirection();
            Wg91SLQ wg91SLQZDWsfFRp = mY3jR.oG3PNj().zDWsfFRp();
            long jEszJ2B0a = mY3jR.oG3PNj().eszJ2B0a();
            RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.oG3PNj().osx7Pl0E();
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = mY3jR.oG3PNj();
            lNd998wOG3PNj.aXYSYCVY(lNd998w);
            lNd998wOG3PNj.eLbhX59K(aXWzg4r);
            lNd998wOG3PNj.rjljd6i(eY5bXEszJ2B0a);
            lNd998wOG3PNj.ivfTYNl(jIvfTYNl);
            lNd998wOG3PNj.oZ7qYn(rfq3aa8);
            eY5bXEszJ2B0a.c1pvtY();
            try {
                function1.invoke(mY3jR);
                eY5bXEszJ2B0a.rJCQt16();
                androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj2 = mY3jR.oG3PNj();
                lNd998wOG3PNj2.aXYSYCVY(density);
                lNd998wOG3PNj2.eLbhX59K(layoutDirection);
                lNd998wOG3PNj2.rjljd6i(wg91SLQZDWsfFRp);
                lNd998wOG3PNj2.ivfTYNl(jEszJ2B0a);
                lNd998wOG3PNj2.oZ7qYn(rfq3aa8Osx7Pl0E);
                zIAa4n.eszJ2B0a().jdF33N(canvasWtGiK9b);
                this.ivfTYNl.end(canvasStart);
                myMyVU(false);
            } catch (Throwable th2) {
                eY5bXEszJ2B0a.rJCQt16();
                androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj3 = mY3jR.oG3PNj();
                lNd998wOG3PNj3.aXYSYCVY(density);
                lNd998wOG3PNj3.eLbhX59K(layoutDirection);
                lNd998wOG3PNj3.rjljd6i(wg91SLQZDWsfFRp);
                lNd998wOG3PNj3.ivfTYNl(jEszJ2B0a);
                lNd998wOG3PNj3.oZ7qYn(rfq3aa8Osx7Pl0E);
                throw th2;
            }
        } catch (Throwable th3) {
            this.ivfTYNl.end(canvasStart);
            throw th3;
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public CpUzy aXYSYCVY() {
        return this.uTIfLNK0;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public Matrix bsO5Vo() {
        Matrix matrix = this.oZ7qYn;
        if (matrix == null) {
            matrix = new Matrix();
            this.oZ7qYn = matrix;
        }
        this.ivfTYNl.getMatrix(matrix);
        return matrix;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float c1pvtY() {
        return this.rtsRj;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float ceTXybVl() {
        return this.c1pvtY;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float d3penA() {
        return this.jAM6dcNA;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void dUI84(float f10) {
        this.c1pvtY = f10;
        this.ivfTYNl.setRotationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void eImdmIyv(Outline outline, long j10) {
        this.zPJpxWz = j10;
        this.ivfTYNl.setOutline(outline);
        this.rjljd6i = outline != null;
        yxejkub();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void eLbhX59K(float f10) {
        this.uYRSwDm = f10;
        this.ivfTYNl.setAlpha(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float eTQUrp() {
        return this.mK94T;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void egsKh(int i10, int i11, long j10) {
        this.ivfTYNl.setLeftTopRightBottom(i10, i11, fxz8mb.NUIvmoc.dUI84(j10) + i10, fxz8mb.NUIvmoc.osx7Pl0E(j10) + i11);
        if (fxz8mb.NUIvmoc.ivfTYNl(this.osx7Pl0E, j10)) {
            return;
        }
        if (this.yxejkub) {
            this.ivfTYNl.setPivotX(fxz8mb.NUIvmoc.dUI84(j10) / 2.0f);
            this.ivfTYNl.setPivotY(fxz8mb.NUIvmoc.osx7Pl0E(j10) / 2.0f);
        }
        this.osx7Pl0E = j10;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float eszJ2B0a() {
        return this.uYRSwDm;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public long f4bPf() {
        return this.bsO5Vo;
    }

    public final void fIz14cTt(int i10) {
        RenderNode renderNode = this.ivfTYNl;
        AAnYcst.MY3jR mY3jR = AAnYcst.eszJ2B0a;
        if (AAnYcst.ivfTYNl(i10, mY3jR.eLbhX59K())) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.dUI84);
            renderNode.setHasOverlappingRendering(true);
        } else if (AAnYcst.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.dUI84);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.dUI84);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public int fk0tr() {
        return this.qLLw0g;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void gA0EO(Wg91SLQ wg91SLQ) {
        DisplayListCanvas displayListCanvasZDWsfFRp = androidx.compose.ui.graphics.Qq2TyU2J.zDWsfFRp(wg91SLQ);
        Intrinsics.checkNotNull(displayListCanvasZDWsfFRp, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasZDWsfFRp.drawRenderNode(this.ivfTYNl);
    }

    public final void hOK23P5() {
        if (rrOpSI()) {
            fIz14cTt(AAnYcst.eszJ2B0a.eLbhX59K());
        } else {
            fIz14cTt(fk0tr());
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void ivfTYNl(float f10) {
        this.eTQUrp = f10;
        this.ivfTYNl.setCameraDistance(-f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void jAM6dcNA() {
        sVizei();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void jdF33N(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.sMxPLer = j10;
            QLaNltKD.eszJ2B0a.zDWsfFRp(this.ivfTYNl, IvVqPzQ.qLLw0g(j10));
        }
    }

    public boolean m7KrVcu() {
        return this.nyeBEo;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float mK94T() {
        return this.eImdmIyv;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float mTWLV() {
        return this.eTQUrp;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void myMyVU(boolean z10) {
        this.fk0tr = z10;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public long n84TFkA9() {
        return this.sMxPLer;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void nyeBEo(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.bsO5Vo = j10;
            QLaNltKD.eszJ2B0a.eLbhX59K(this.ivfTYNl, IvVqPzQ.qLLw0g(j10));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void oZ7qYn(float f10) {
        this.eImdmIyv = f10;
        this.ivfTYNl.setRotationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public boolean osx7Pl0E() {
        return this.ivfTYNl.isValid();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public IeqQhX oyaOvpOs() {
        return this.gA0EO;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void q1ORKN(float f10) {
        this.jAM6dcNA = f10;
        this.ivfTYNl.setScaleY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void qLLw0g(IeqQhX ieqQhX) {
        this.gA0EO = ieqQhX;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void rJCQt16(boolean z10) {
        this.nyeBEo = z10;
        yxejkub();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void rjljd6i(float f10) {
        this.mK94T = f10;
        this.ivfTYNl.setRotation(f10);
    }

    public final boolean rrOpSI() {
        return (!AAnYcst.ivfTYNl(fk0tr(), AAnYcst.eszJ2B0a.eLbhX59K()) && CuakH3s9.gA0EO(uYRSwDm(), CuakH3s9.eszJ2B0a.nyeBEo()) && aXYSYCVY() == null) ? false : true;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void rtsRj(float f10) {
        this.n84TFkA9 = f10;
        this.ivfTYNl.setElevation(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float sMxPLer() {
        return this.oyaOvpOs;
    }

    public final void sVizei() {
        O0DWnU.eszJ2B0a.eszJ2B0a(this.ivfTYNl);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void sgXstV(long j10) {
        this.mTWLV = j10;
        if (fu36n3.GU39Hcg.zDWsfFRp(j10)) {
            this.yxejkub = true;
            this.ivfTYNl.setPivotX(fxz8mb.NUIvmoc.dUI84(this.osx7Pl0E) / 2.0f);
            this.ivfTYNl.setPivotY(fxz8mb.NUIvmoc.osx7Pl0E(this.osx7Pl0E) / 2.0f);
        } else {
            this.yxejkub = false;
            this.ivfTYNl.setPivotX(fu36n3.W7Cnq5.uTIfLNK0(j10));
            this.ivfTYNl.setPivotY(fu36n3.W7Cnq5.uYRSwDm(j10));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void uTIfLNK0(float f10) {
        this.rtsRj = f10;
        this.ivfTYNl.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public int uYRSwDm() {
        return this.q1ORKN;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float wtGiK9b() {
        return this.n84TFkA9;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void ydGaB1bU(int i10) {
        this.qLLw0g = i10;
        hOK23P5();
    }

    public final void yiLiUsMh(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            QLaNltKD qLaNltKD = QLaNltKD.eszJ2B0a;
            qLaNltKD.eLbhX59K(renderNode, qLaNltKD.eszJ2B0a(renderNode));
            qLaNltKD.zDWsfFRp(renderNode, qLaNltKD.aXYSYCVY(renderNode));
        }
    }

    public final void yxejkub() {
        boolean z10 = false;
        boolean z11 = m7KrVcu() && !this.rjljd6i;
        if (m7KrVcu() && this.rjljd6i) {
            z10 = true;
        }
        if (z11 != this.wtGiK9b) {
            this.wtGiK9b = z11;
            this.ivfTYNl.setClipToBounds(z11);
        }
        if (z10 != this.jdF33N) {
            this.jdF33N = z10;
            this.ivfTYNl.setClipToOutline(z10);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float z3luKc() {
        return this.rJCQt16;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void zDWsfFRp(float f10) {
        this.oyaOvpOs = f10;
        this.ivfTYNl.setTranslationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void zPJpxWz(float f10) {
        this.rJCQt16 = f10;
        this.ivfTYNl.setScaleX(f10);
    }

    public /* synthetic */ XbU7b(View view, long j10, ZIAa4n zIAa4n, androidx.compose.ui.graphics.drawscope.MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, j10, (i10 & 4) != 0 ? new ZIAa4n() : zIAa4n, (i10 & 8) != 0 ? new androidx.compose.ui.graphics.drawscope.MY3jR() : mY3jR);
    }
}
