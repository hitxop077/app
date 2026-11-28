package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.IeqQhX;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MHwrO implements KpPYc30 {
    public IeqQhX eLbhX59K;
    public final AndroidComposeView eszJ2B0a;
    public final RenderNode aXYSYCVY = androidx.compose.foundation.IMpOqqn.eszJ2B0a("Compose");
    public int zDWsfFRp = androidx.compose.ui.graphics.QwG7ExJ.eszJ2B0a.eszJ2B0a();

    public MHwrO(AndroidComposeView androidComposeView) {
        this.eszJ2B0a = androidComposeView;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int aXYSYCVY() {
        return this.aXYSYCVY.getRight();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public boolean bsO5Vo() {
        return this.aXYSYCVY.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void c1pvtY(Matrix matrix) {
        this.aXYSYCVY.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void ceTXybVl(int i10) {
        this.aXYSYCVY.setSpotShadowColor(i10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public float d3penA() {
        return this.aXYSYCVY.getElevation();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void dUI84(float f10) {
        this.aXYSYCVY.setRotationX(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void eImdmIyv(int i10) {
        this.aXYSYCVY.offsetLeftAndRight(i10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void eLbhX59K(float f10) {
        this.aXYSYCVY.setAlpha(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void eTQUrp(float f10) {
        this.aXYSYCVY.setPivotX(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void egsKh(androidx.compose.ui.graphics.ZIAa4n zIAa4n, FjpcyPCD fjpcyPCD, Function1 function1) {
        RecordingCanvas recordingCanvasBeginRecording = this.aXYSYCVY.beginRecording();
        Canvas canvasWtGiK9b = zIAa4n.eszJ2B0a().wtGiK9b();
        zIAa4n.eszJ2B0a().jdF33N(recordingCanvasBeginRecording);
        androidx.compose.ui.graphics.EY5bX eY5bXEszJ2B0a = zIAa4n.eszJ2B0a();
        if (fjpcyPCD != null) {
            eY5bXEszJ2B0a.c1pvtY();
            androidx.compose.ui.graphics.Wg91SLQ.rtsRj(eY5bXEszJ2B0a, fjpcyPCD, 0, 2, null);
        }
        function1.invoke(eY5bXEszJ2B0a);
        if (fjpcyPCD != null) {
            eY5bXEszJ2B0a.rJCQt16();
        }
        zIAa4n.eszJ2B0a().jdF33N(canvasWtGiK9b);
        this.aXYSYCVY.endRecording();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public float eszJ2B0a() {
        return this.aXYSYCVY.getAlpha();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int fk0tr() {
        return this.aXYSYCVY.getTop();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public boolean gA0EO(int i10, int i11, int i12, int i13) {
        return this.aXYSYCVY.setPosition(i10, i11, i12, i13);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int getHeight() {
        return this.aXYSYCVY.getHeight();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int getWidth() {
        return this.aXYSYCVY.getWidth();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void ivfTYNl(float f10) {
        this.aXYSYCVY.setCameraDistance(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void jAM6dcNA() {
        this.aXYSYCVY.discardDisplayList();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void jdF33N(boolean z10) {
        this.aXYSYCVY.setClipToOutline(z10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int mK94T() {
        return this.aXYSYCVY.getBottom();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public boolean mTWLV() {
        return this.aXYSYCVY.getClipToBounds();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void n84TFkA9(int i10) {
        this.aXYSYCVY.offsetTopAndBottom(i10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void nyeBEo(float f10) {
        this.aXYSYCVY.setPivotY(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void oZ7qYn(float f10) {
        this.aXYSYCVY.setRotationY(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public boolean osx7Pl0E() {
        return this.aXYSYCVY.hasDisplayList();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void oyaOvpOs(float f10) {
        this.aXYSYCVY.setElevation(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void q1ORKN(float f10) {
        this.aXYSYCVY.setScaleY(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void qLLw0g(IeqQhX ieqQhX) {
        this.eLbhX59K = ieqQhX;
        if (Build.VERSION.SDK_INT >= 31) {
            DuA2vx.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, ieqQhX);
        }
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void rJCQt16(Canvas canvas) {
        canvas.drawRenderNode(this.aXYSYCVY);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void rjljd6i(float f10) {
        this.aXYSYCVY.setRotationZ(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void rtsRj(boolean z10) {
        this.aXYSYCVY.setClipToBounds(z10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public boolean sMxPLer(boolean z10) {
        return this.aXYSYCVY.setHasOverlappingRendering(z10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void uTIfLNK0(float f10) {
        this.aXYSYCVY.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void uYRSwDm(int i10) {
        RenderNode renderNode = this.aXYSYCVY;
        androidx.compose.ui.graphics.QwG7ExJ.MY3jR mY3jR = androidx.compose.ui.graphics.QwG7ExJ.eszJ2B0a;
        if (androidx.compose.ui.graphics.QwG7ExJ.ivfTYNl(i10, mY3jR.eLbhX59K())) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (androidx.compose.ui.graphics.QwG7ExJ.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
        this.zDWsfFRp = i10;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void wtGiK9b(Outline outline) {
        this.aXYSYCVY.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int yxejkub() {
        return this.aXYSYCVY.getLeft();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void z3luKc(int i10) {
        this.aXYSYCVY.setAmbientShadowColor(i10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void zDWsfFRp(float f10) {
        this.aXYSYCVY.setTranslationY(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void zPJpxWz(float f10) {
        this.aXYSYCVY.setScaleX(f10);
    }
}
