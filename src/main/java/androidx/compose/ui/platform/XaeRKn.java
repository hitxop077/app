package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.IeqQhX;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XaeRKn implements KpPYc30 {
    public static boolean q1ORKN;
    public final RenderNode aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public final AndroidComposeView eszJ2B0a;
    public int ivfTYNl;
    public IeqQhX oZ7qYn;
    public int osx7Pl0E;
    public boolean rjljd6i;
    public int zDWsfFRp;
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public static final int qLLw0g = 8;
    public static boolean uTIfLNK0 = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public XaeRKn(AndroidComposeView androidComposeView) {
        this.eszJ2B0a = androidComposeView;
        RenderNode renderNodeCreate = RenderNode.create("Compose", androidComposeView);
        this.aXYSYCVY = renderNodeCreate;
        this.eLbhX59K = androidx.compose.ui.graphics.QwG7ExJ.eszJ2B0a.eszJ2B0a();
        if (uTIfLNK0) {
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
            fIz14cTt(renderNodeCreate);
            f4bPf();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            uTIfLNK0 = false;
        }
        if (q1ORKN) {
            throw new NoClassDefFoundError();
        }
    }

    public void aNB31q(int i10) {
        this.ivfTYNl = i10;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int aXYSYCVY() {
        return this.osx7Pl0E;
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
        if (Build.VERSION.SDK_INT >= 28) {
            EzDLb.eszJ2B0a.zDWsfFRp(this.aXYSYCVY, i10);
        }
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
        sgXstV(yxejkub() + i10);
        ydGaB1bU(aXYSYCVY() + i10);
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
        DisplayListCanvas displayListCanvasStart = this.aXYSYCVY.start(getWidth(), getHeight());
        Canvas canvasWtGiK9b = zIAa4n.eszJ2B0a().wtGiK9b();
        zIAa4n.eszJ2B0a().jdF33N((Canvas) displayListCanvasStart);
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
        this.aXYSYCVY.end(displayListCanvasStart);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public float eszJ2B0a() {
        return this.aXYSYCVY.getAlpha();
    }

    public final void f4bPf() {
        ANdw3bYe.eszJ2B0a.eszJ2B0a(this.aXYSYCVY);
    }

    public final void fIz14cTt(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            EzDLb ezDLb = EzDLb.eszJ2B0a;
            ezDLb.eLbhX59K(renderNode, ezDLb.eszJ2B0a(renderNode));
            ezDLb.zDWsfFRp(renderNode, ezDLb.aXYSYCVY(renderNode));
        }
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int fk0tr() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public boolean gA0EO(int i10, int i11, int i12, int i13) {
        sgXstV(i10);
        aNB31q(i11);
        ydGaB1bU(i12);
        myMyVU(i13);
        return this.aXYSYCVY.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int getHeight() {
        return mK94T() - fk0tr();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int getWidth() {
        return aXYSYCVY() - yxejkub();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void ivfTYNl(float f10) {
        this.aXYSYCVY.setCameraDistance(-f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void jAM6dcNA() {
        f4bPf();
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void jdF33N(boolean z10) {
        this.aXYSYCVY.setClipToOutline(z10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int mK94T() {
        return this.dUI84;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public boolean mTWLV() {
        return this.rjljd6i;
    }

    public void myMyVU(int i10) {
        this.dUI84 = i10;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void n84TFkA9(int i10) {
        aNB31q(fk0tr() + i10);
        myMyVU(mK94T() + i10);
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
        return this.aXYSYCVY.isValid();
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
        this.oZ7qYn = ieqQhX;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void rJCQt16(Canvas canvas) {
        Intrinsics.checkNotNull(canvas, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        ((DisplayListCanvas) canvas).drawRenderNode(this.aXYSYCVY);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void rjljd6i(float f10) {
        this.aXYSYCVY.setRotation(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void rtsRj(boolean z10) {
        this.rjljd6i = z10;
        this.aXYSYCVY.setClipToBounds(z10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public boolean sMxPLer(boolean z10) {
        return this.aXYSYCVY.setHasOverlappingRendering(z10);
    }

    public void sgXstV(int i10) {
        this.zDWsfFRp = i10;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void uTIfLNK0(float f10) {
        this.aXYSYCVY.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void uYRSwDm(int i10) {
        androidx.compose.ui.graphics.QwG7ExJ.MY3jR mY3jR = androidx.compose.ui.graphics.QwG7ExJ.eszJ2B0a;
        if (androidx.compose.ui.graphics.QwG7ExJ.ivfTYNl(i10, mY3jR.eLbhX59K())) {
            this.aXYSYCVY.setLayerType(2);
            this.aXYSYCVY.setHasOverlappingRendering(true);
        } else if (androidx.compose.ui.graphics.QwG7ExJ.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            this.aXYSYCVY.setLayerType(0);
            this.aXYSYCVY.setHasOverlappingRendering(false);
        } else {
            this.aXYSYCVY.setLayerType(0);
            this.aXYSYCVY.setHasOverlappingRendering(true);
        }
        this.eLbhX59K = i10;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void wtGiK9b(Outline outline) {
        this.aXYSYCVY.setOutline(outline);
    }

    public void ydGaB1bU(int i10) {
        this.osx7Pl0E = i10;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public int yxejkub() {
        return this.zDWsfFRp;
    }

    @Override // androidx.compose.ui.platform.KpPYc30
    public void z3luKc(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            EzDLb.eszJ2B0a.eLbhX59K(this.aXYSYCVY, i10);
        }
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
