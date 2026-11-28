package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.CuakH3s9;
import androidx.compose.ui.graphics.IeqQhX;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.ZIAa4n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ItX6BnZf implements LNd998w {
    public final long aXYSYCVY;
    public float bsO5Vo;
    public float c1pvtY;
    public Paint dUI84;
    public boolean eImdmIyv;
    public final ZIAa4n eLbhX59K;
    public boolean eTQUrp;
    public final RenderNode ivfTYNl;
    public float jAM6dcNA;
    public boolean jdF33N;
    public boolean mK94T;
    public float mTWLV;
    public float n84TFkA9;
    public IeqQhX nyeBEo;
    public Matrix oZ7qYn;
    public long osx7Pl0E;
    public long oyaOvpOs;
    public CpUzy q1ORKN;
    public int qLLw0g;
    public float rJCQt16;
    public boolean rjljd6i;
    public long rtsRj;
    public float sMxPLer;
    public long uTIfLNK0;
    public float uYRSwDm;
    public int wtGiK9b;
    public float yxejkub;
    public final androidx.compose.ui.graphics.drawscope.MY3jR zDWsfFRp;
    public float zPJpxWz;

    public ItX6BnZf(long j10, ZIAa4n zIAa4n, androidx.compose.ui.graphics.drawscope.MY3jR mY3jR) {
        this.aXYSYCVY = j10;
        this.eLbhX59K = zIAa4n;
        this.zDWsfFRp = mY3jR;
        RenderNode renderNodeEszJ2B0a = androidx.compose.foundation.IMpOqqn.eszJ2B0a("graphicsLayer");
        this.ivfTYNl = renderNodeEszJ2B0a;
        this.osx7Pl0E = fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY();
        renderNodeEszJ2B0a.setClipToBounds(false);
        AAnYcst.MY3jR mY3jR2 = AAnYcst.eszJ2B0a;
        fIz14cTt(renderNodeEszJ2B0a, mY3jR2.eszJ2B0a());
        this.zPJpxWz = 1.0f;
        this.qLLw0g = CuakH3s9.eszJ2B0a.nyeBEo();
        this.uTIfLNK0 = fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
        this.uYRSwDm = 1.0f;
        this.yxejkub = 1.0f;
        ANa7XE.MY3jR mY3jR3 = ANa7XE.aXYSYCVY;
        this.rtsRj = mY3jR3.eszJ2B0a();
        this.oyaOvpOs = mY3jR3.eszJ2B0a();
        this.c1pvtY = 8.0f;
        this.wtGiK9b = mY3jR2.eszJ2B0a();
        this.jdF33N = true;
    }

    private final void hOK23P5() {
        if (m7KrVcu()) {
            fIz14cTt(this.ivfTYNl, AAnYcst.eszJ2B0a.eLbhX59K());
        } else {
            fIz14cTt(this.ivfTYNl, fk0tr());
        }
    }

    private final boolean m7KrVcu() {
        return AAnYcst.ivfTYNl(fk0tr(), AAnYcst.eszJ2B0a.eLbhX59K()) || rrOpSI() || oyaOvpOs() != null;
    }

    private final void yxejkub() {
        boolean z10 = false;
        boolean z11 = sVizei() && !this.rjljd6i;
        if (sVizei() && this.rjljd6i) {
            z10 = true;
        }
        if (z11 != this.mK94T) {
            this.mK94T = z11;
            this.ivfTYNl.setClipToBounds(z11);
        }
        if (z10 != this.eTQUrp) {
            this.eTQUrp = z10;
            this.ivfTYNl.setClipToOutline(z10);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void aNB31q(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r, RFQ3AA8 rfq3aa8, Function1 function1) {
        RecordingCanvas recordingCanvasBeginRecording = this.ivfTYNl.beginRecording();
        try {
            ZIAa4n zIAa4n = this.eLbhX59K;
            Canvas canvasWtGiK9b = zIAa4n.eszJ2B0a().wtGiK9b();
            zIAa4n.eszJ2B0a().jdF33N(recordingCanvasBeginRecording);
            androidx.compose.ui.graphics.EY5bX eY5bXEszJ2B0a = zIAa4n.eszJ2B0a();
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = this.zDWsfFRp.oG3PNj();
            lNd998wOG3PNj.aXYSYCVY(lNd998w);
            lNd998wOG3PNj.eLbhX59K(aXWzg4r);
            lNd998wOG3PNj.oZ7qYn(rfq3aa8);
            lNd998wOG3PNj.ivfTYNl(this.osx7Pl0E);
            lNd998wOG3PNj.rjljd6i(eY5bXEszJ2B0a);
            function1.invoke(this.zDWsfFRp);
            zIAa4n.eszJ2B0a().jdF33N(canvasWtGiK9b);
            this.ivfTYNl.endRecording();
            myMyVU(false);
        } catch (Throwable th2) {
            this.ivfTYNl.endRecording();
            throw th2;
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public CpUzy aXYSYCVY() {
        return this.q1ORKN;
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
        return this.mTWLV;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float ceTXybVl() {
        return this.n84TFkA9;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float d3penA() {
        return this.yxejkub;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void dUI84(float f10) {
        this.n84TFkA9 = f10;
        this.ivfTYNl.setRotationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void eImdmIyv(Outline outline, long j10) {
        this.ivfTYNl.setOutline(outline);
        this.rjljd6i = outline != null;
        yxejkub();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void eLbhX59K(float f10) {
        this.zPJpxWz = f10;
        this.ivfTYNl.setAlpha(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float eTQUrp() {
        return this.sMxPLer;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void egsKh(int i10, int i11, long j10) {
        this.ivfTYNl.setPosition(i10, i11, fxz8mb.NUIvmoc.dUI84(j10) + i10, fxz8mb.NUIvmoc.osx7Pl0E(j10) + i11);
        this.osx7Pl0E = fxz8mb.O5Z56VT6.ivfTYNl(j10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float eszJ2B0a() {
        return this.zPJpxWz;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public long f4bPf() {
        return this.rtsRj;
    }

    public final void fIz14cTt(RenderNode renderNode, int i10) {
        AAnYcst.MY3jR mY3jR = AAnYcst.eszJ2B0a;
        if (AAnYcst.ivfTYNl(i10, mY3jR.eLbhX59K())) {
            renderNode.setUseCompositingLayer(true, this.dUI84);
            renderNode.setHasOverlappingRendering(true);
        } else if (AAnYcst.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            renderNode.setUseCompositingLayer(false, this.dUI84);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.dUI84);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public int fk0tr() {
        return this.wtGiK9b;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void gA0EO(Wg91SLQ wg91SLQ) {
        androidx.compose.ui.graphics.Qq2TyU2J.zDWsfFRp(wg91SLQ).drawRenderNode(this.ivfTYNl);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void ivfTYNl(float f10) {
        this.c1pvtY = f10;
        this.ivfTYNl.setCameraDistance(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void jAM6dcNA() {
        this.ivfTYNl.discardDisplayList();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void jdF33N(long j10) {
        this.oyaOvpOs = j10;
        this.ivfTYNl.setSpotShadowColor(IvVqPzQ.qLLw0g(j10));
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float mK94T() {
        return this.bsO5Vo;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float mTWLV() {
        return this.c1pvtY;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void myMyVU(boolean z10) {
        this.jdF33N = z10;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public long n84TFkA9() {
        return this.oyaOvpOs;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void nyeBEo(long j10) {
        this.rtsRj = j10;
        this.ivfTYNl.setAmbientShadowColor(IvVqPzQ.qLLw0g(j10));
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void oZ7qYn(float f10) {
        this.bsO5Vo = f10;
        this.ivfTYNl.setRotationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public boolean osx7Pl0E() {
        return this.ivfTYNl.hasDisplayList();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public IeqQhX oyaOvpOs() {
        return this.nyeBEo;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void q1ORKN(float f10) {
        this.yxejkub = f10;
        this.ivfTYNl.setScaleY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void qLLw0g(IeqQhX ieqQhX) {
        this.nyeBEo = ieqQhX;
        if (Build.VERSION.SDK_INT >= 31) {
            YcaGN.eszJ2B0a.eszJ2B0a(this.ivfTYNl, ieqQhX);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void rJCQt16(boolean z10) {
        this.eImdmIyv = z10;
        yxejkub();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void rjljd6i(float f10) {
        this.sMxPLer = f10;
        this.ivfTYNl.setRotationZ(f10);
    }

    public final boolean rrOpSI() {
        return (CuakH3s9.gA0EO(uYRSwDm(), CuakH3s9.eszJ2B0a.nyeBEo()) && aXYSYCVY() == null) ? false : true;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void rtsRj(float f10) {
        this.jAM6dcNA = f10;
        this.ivfTYNl.setElevation(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float sMxPLer() {
        return this.rJCQt16;
    }

    public boolean sVizei() {
        return this.eImdmIyv;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void sgXstV(long j10) {
        this.uTIfLNK0 = j10;
        if (fu36n3.GU39Hcg.zDWsfFRp(j10)) {
            this.ivfTYNl.resetPivot();
        } else {
            this.ivfTYNl.setPivotX(fu36n3.W7Cnq5.uTIfLNK0(j10));
            this.ivfTYNl.setPivotY(fu36n3.W7Cnq5.uYRSwDm(j10));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void uTIfLNK0(float f10) {
        this.mTWLV = f10;
        this.ivfTYNl.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public int uYRSwDm() {
        return this.qLLw0g;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float wtGiK9b() {
        return this.jAM6dcNA;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void ydGaB1bU(int i10) {
        this.wtGiK9b = i10;
        hOK23P5();
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public float z3luKc() {
        return this.uYRSwDm;
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void zDWsfFRp(float f10) {
        this.rJCQt16 = f10;
        this.ivfTYNl.setTranslationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.LNd998w
    public void zPJpxWz(float f10) {
        this.uYRSwDm = f10;
        this.ivfTYNl.setScaleX(f10);
    }

    public /* synthetic */ ItX6BnZf(long j10, ZIAa4n zIAa4n, androidx.compose.ui.graphics.drawscope.MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? new ZIAa4n() : zIAa4n, (i10 & 4) != 0 ? new androidx.compose.ui.graphics.drawscope.MY3jR() : mY3jR);
    }
}
