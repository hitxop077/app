package com.paytm.scanosaur.camera.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.D4KLUvX;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.O5Z56VT6;
import androidx.lifecycle.ROakya;
import androidx.lifecycle.RkdvoZ;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.storefront.utils.GAUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003BCDB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u000bJ&\u0010\u0011\u001a\u00020\u000e2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010\u001bJ \u0010%\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0082@¢\u0006\u0004\b%\u0010&R\u0018\u0010*\u001a\u00060'R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R.\u0010\u001f\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010\u001bR\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010A\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006E"}, d2 = {"Lcom/paytm/scanosaur/camera/view/CameraPreviewView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Landroid/view/SurfaceView;", "", "Lkotlin/ExtensionFunctionType;", "block", "rjljd6i", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/MotionEvent;", GAUtil.EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/paytm/scanosaur/camera/core/LNd998w;", "controller", "dUI84", "(Lcom/paytm/scanosaur/camera/core/LNd998w;)V", "oZ7qYn", "()V", "ivfTYNl", "cameraController", "osx7Pl0E", "Lcom/paytm/scanosaur/camera/view/CameraPreviewView$MY3jR;", "request", "Lcom/paytm/scanosaur/camera/core/RFQ3AA8;", "cameraManager", "zDWsfFRp", "(Lcom/paytm/scanosaur/camera/view/CameraPreviewView$MY3jR;Lcom/paytm/scanosaur/camera/core/RFQ3AA8;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/scanosaur/camera/view/CameraPreviewView$CameraPreview;", "njNibPNp", "Lcom/paytm/scanosaur/camera/view/CameraPreviewView$CameraPreview;", "cameraPreview", "Landroid/view/ScaleGestureDetector;", "vo5p9AUA", "Landroid/view/ScaleGestureDetector;", "scaleGestureDetector", "Ld7/MY3jR;", "gmzPK", "Ld7/MY3jR;", "logger", "zYD7SXW6", "Lcom/paytm/scanosaur/camera/core/LNd998w;", "getCameraController", "()Lcom/paytm/scanosaur/camera/core/LNd998w;", "setCameraController", "Lkotlinx/coroutines/IDClkQ0;", "xINpNt2d", "Lkotlinx/coroutines/IDClkQ0;", "cameraResolutionJob", "fdmP9GD", "cameraSurfaceJob", "Landroidx/lifecycle/O5Z56VT6;", "getViewLifecycleScope", "()Landroidx/lifecycle/O5Z56VT6;", "viewLifecycleScope", "AAnYcst", "CameraPreview", "MY3jR", "scanosaur_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CameraPreviewView extends FrameLayout {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public IDClkQ0 cameraSurfaceJob;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final p101d7.MY3jR logger;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final CameraPreview cameraPreview;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final ScaleGestureDetector scaleGestureDetector;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public IDClkQ0 cameraResolutionJob;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public com.paytm.scanosaur.camera.core.LNd998w cameraController;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public AAnYcst() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            com.paytm.scanosaur.camera.core.RFQ3AA8 rfq3aa8Osx7Pl0E;
            Intrinsics.checkNotNullParameter(detector, "detector");
            com.paytm.scanosaur.camera.core.LNd998w cameraController = CameraPreviewView.this.getCameraController();
            if (cameraController == null || (rfq3aa8Osx7Pl0E = cameraController.osx7Pl0E()) == null) {
                return true;
            }
            rfq3aa8Osx7Pl0E.f4bPf(detector.getScaleFactor());
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0081\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ/\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\"0&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/paytm/scanosaur/camera/view/CameraPreviewView$CameraPreview;", "Landroid/view/SurfaceView;", "Landroid/view/SurfaceHolder$Callback;", "Landroid/content/Context;", "context", "<init>", "(Lcom/paytm/scanosaur/camera/view/CameraPreviewView;Landroid/content/Context;)V", "Landroid/view/SurfaceHolder;", "holder", "", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "surfaceDestroyed", "", "format", "w", "h", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", SFMiYa.WIDTH, "height", "setAspectRatio", "(II)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", "getAspectRatio$scanosaur_release", "()F", "getAspectRatio", "njNibPNp", "F", "aspectRatio", "Lkotlinx/coroutines/flow/AliKj1I;", "Lcom/paytm/scanosaur/camera/view/CameraPreviewView$MY3jR;", "vo5p9AUA", "Lkotlinx/coroutines/flow/AliKj1I;", "_requestQueue", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "gmzPK", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "getRequestQueue", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "requestQueue", "zYD7SXW6", "Landroid/view/SurfaceHolder;", "mHolder", "scanosaur_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class CameraPreview extends SurfaceView implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
        public final Qq2TyU2J requestQueue;

        /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
        public float aspectRatio;

        /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
        public final AliKj1I _requestQueue;
        public final /* synthetic */ CameraPreviewView xINpNt2d;

        /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
        public final SurfaceHolder mHolder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CameraPreview(CameraPreviewView cameraPreviewView, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.xINpNt2d = cameraPreviewView;
            AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(1, 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 2, null);
            this._requestQueue = aliKj1IAXYSYCVY;
            this.requestQueue = Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
            SurfaceHolder holder = getHolder();
            holder.addCallback(this);
            holder.setType(3);
            Intrinsics.checkNotNullExpressionValue(holder, "apply(...)");
            this.mHolder = holder;
        }

        /* JADX INFO: renamed from: getAspectRatio$scanosaur_release, reason: from getter */
        public final float getAspectRatio() {
            return this.aspectRatio;
        }

        public final Qq2TyU2J getRequestQueue() {
            return this.requestQueue;
        }

        @Override // android.view.SurfaceView, android.view.View
        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            int size = View.MeasureSpec.getSize(widthMeasureSpec);
            int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
            float f10 = this.aspectRatio;
            if (f10 == 0.0f) {
                setMeasuredDimension(size, size2);
                return;
            }
            if (size <= size2) {
                f10 = 1.0f / f10;
            }
            float f11 = size;
            float f12 = size2 * f10;
            if (f11 < f12) {
                size = MathKt.roundToInt(f12);
            } else {
                size2 = MathKt.roundToInt(f11 / f10);
            }
            this.xINpNt2d.logger.aXYSYCVY("Measured dimensions set: " + size + " x " + size2);
            setMeasuredDimension(size, size2);
        }

        public final void setAspectRatio(int width, int height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Size cannot be negative");
            }
            this.aspectRatio = width / height;
            getHolder().setFixedSize(width, height);
            requestLayout();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int format, int w10, int h10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            this._requestQueue.eLbhX59K(new MY3jR.C1221MY3jR(holder));
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            this._requestQueue.eLbhX59K(MY3jR.AAnYcst.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function3 {
        final /* synthetic */ com.paytm.scanosaur.camera.core.LNd998w $cameraController;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(com.paytm.scanosaur.camera.core.LNd998w lNd998w, Continuation<? super LNd998w> continuation) {
            super(3, continuation);
            this.$cameraController = lNd998w;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(T6.MY3jR mY3jR, MY3jR mY3jR2, Continuation<? super Unit> continuation) {
            LNd998w lNd998w = CameraPreviewView.this.new LNd998w(this.$cameraController, continuation);
            lNd998w.L$0 = mY3jR;
            lNd998w.L$1 = mY3jR2;
            return lNd998w.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
        
            if (r7.rjljd6i(r6) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6c
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.L$1
                com.paytm.scanosaur.camera.view.CameraPreviewView$MY3jR r1 = (com.paytm.scanosaur.camera.view.CameraPreviewView.MY3jR) r1
                java.lang.Object r3 = r6.L$0
                T6.MY3jR r3 = (T6.MY3jR) r3
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4b
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                T6.MY3jR r7 = (T6.MY3jR) r7
                java.lang.Object r1 = r6.L$1
                com.paytm.scanosaur.camera.view.CameraPreviewView$MY3jR r1 = (com.paytm.scanosaur.camera.view.CameraPreviewView.MY3jR) r1
                boolean r4 = r7 instanceof T6.MY3jR.LNd998w
                if (r4 == 0) goto L4c
                com.paytm.scanosaur.camera.view.CameraPreviewView r4 = com.paytm.scanosaur.camera.view.CameraPreviewView.this
                com.paytm.scanosaur.camera.core.LNd998w r5 = r6.$cameraController
                com.paytm.scanosaur.camera.core.RFQ3AA8 r5 = r5.osx7Pl0E()
                r6.L$0 = r7
                r6.L$1 = r1
                r6.label = r3
                java.lang.Object r3 = com.paytm.scanosaur.camera.view.CameraPreviewView.eszJ2B0a(r4, r1, r5, r6)
                if (r3 != r0) goto L4a
                goto L6b
            L4a:
                r3 = r7
            L4b:
                r7 = r3
            L4c:
                boolean r7 = r7 instanceof T6.MY3jR.AAnYcst
                if (r7 == 0) goto L6c
                boolean r7 = r1 instanceof com.paytm.scanosaur.camera.view.CameraPreviewView.MY3jR.AAnYcst
                if (r7 != 0) goto L6c
                com.paytm.scanosaur.camera.core.LNd998w r7 = r6.$cameraController
                com.paytm.scanosaur.camera.core.RFQ3AA8 r7 = r7.osx7Pl0E()
                kotlinx.coroutines.ZTkvew3 r7 = r7.myMyVU()
                r1 = 0
                r6.L$0 = r1
                r6.L$1 = r1
                r6.label = r2
                java.lang.Object r7 = r7.rjljd6i(r6)
                if (r7 != r0) goto L6c
            L6b:
                return r0
            L6c:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.scanosaur.camera.view.CameraPreviewView.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements MY3jR {
            public static final AAnYcst eszJ2B0a = new AAnYcst();
        }

        /* JADX INFO: renamed from: com.paytm.scanosaur.camera.view.CameraPreviewView$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1221MY3jR implements MY3jR {
            public final SurfaceHolder eszJ2B0a;

            public C1221MY3jR(SurfaceHolder surfaceHolder) {
                Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
                this.eszJ2B0a = surfaceHolder;
            }

            public final SurfaceHolder eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ com.paytm.scanosaur.camera.core.LNd998w $controller;
        int label;
        final /* synthetic */ CameraPreviewView this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ CameraPreviewView njNibPNp;

            public MY3jR(CameraPreviewView cameraPreviewView) {
                this.njNibPNp = cameraPreviewView;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Size size, Continuation continuation) {
                boolean z10 = this.njNibPNp.getWidth() > this.njNibPNp.getHeight();
                this.njNibPNp.cameraPreview.setAspectRatio(z10 ? size.getHeight() : size.getWidth(), z10 ? size.getWidth() : size.getHeight());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(com.paytm.scanosaur.camera.core.LNd998w lNd998w, CameraPreviewView cameraPreviewView, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$controller = lNd998w;
            this.this$0 = cameraPreviewView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$controller, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HicDZW hicDZWEImdmIyv = Lx1jI.eImdmIyv(this.$controller.osx7Pl0E().eTQUrp());
                MY3jR mY3jR = new MY3jR(this.this$0);
                this.label = 1;
                if (hicDZWEImdmIyv.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPreviewView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.cameraPreview = new CameraPreview(this, context2);
        this.scaleGestureDetector = new ScaleGestureDetector(getContext(), new AAnYcst());
        this.logger = new p101d7.MY3jR(CameraPreviewView.class.getSimpleName());
    }

    private final O5Z56VT6 getViewLifecycleScope() {
        RkdvoZ rkdvoZEszJ2B0a = ROakya.eszJ2B0a(this);
        Intrinsics.checkNotNull(rkdvoZEszJ2B0a);
        return IMpOqqn.eszJ2B0a(rkdvoZEszJ2B0a);
    }

    public final void dUI84(com.paytm.scanosaur.camera.core.LNd998w controller) {
        controller.oZ7qYn(this);
        ivfTYNl(controller);
        osx7Pl0E(controller);
    }

    public final com.paytm.scanosaur.camera.core.LNd998w getCameraController() {
        return this.cameraController;
    }

    public final void ivfTYNl(com.paytm.scanosaur.camera.core.LNd998w controller) {
        Iterator it2 = D4KLUvX.aXYSYCVY(this).iterator();
        while (it2.hasNext()) {
            if (((View) it2.next()) instanceof CameraPreview) {
                return;
            }
        }
        removeAllViews();
        addView(this.cameraPreview);
        IDClkQ0 iDClkQ0 = this.cameraResolutionJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.cameraResolutionJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(getViewLifecycleScope(), null, null, new RFQ3AA8(controller, this, null), 3, null);
    }

    public final void oZ7qYn() {
        this.logger.aXYSYCVY("onCameraControllerDetached");
        IDClkQ0 iDClkQ0 = this.cameraSurfaceJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        IDClkQ0 iDClkQ1 = this.cameraResolutionJob;
        if (iDClkQ1 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.cameraController == null) {
            return super.onTouchEvent(event);
        }
        boolean z10 = event.getPointerCount() == 1;
        boolean z11 = event.getAction() == 1;
        boolean z12 = event.getEventTime() - event.getDownTime() < ((long) ViewConfiguration.getLongPressTimeout());
        if (!z10 || !z11 || !z12) {
            return this.scaleGestureDetector.onTouchEvent(event) || super.onTouchEvent(event);
        }
        performClick();
        return true;
    }

    public final void osx7Pl0E(com.paytm.scanosaur.camera.core.LNd998w cameraController) {
        IDClkQ0 iDClkQ0 = this.cameraSurfaceJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.cameraSurfaceJob = Lx1jI.ydGaB1bU(Lx1jI.q1ORKN(cameraController.osx7Pl0E().gA0EO(), this.cameraPreview.getRequestQueue(), new LNd998w(cameraController, null)), getViewLifecycleScope());
    }

    public final void rjljd6i(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.cameraPreview);
    }

    public final void setCameraController(com.paytm.scanosaur.camera.core.LNd998w lNd998w) {
        if (lNd998w == null || this.cameraController == null) {
            this.cameraController = lNd998w;
            if (lNd998w != null) {
                dUI84(lNd998w);
            } else {
                oZ7qYn();
            }
        }
    }

    public final Object zDWsfFRp(MY3jR mY3jR, com.paytm.scanosaur.camera.core.RFQ3AA8 rfq3aa8, Continuation continuation) {
        if (mY3jR instanceof MY3jR.C1221MY3jR) {
            this.logger.aXYSYCVY("SurfaceRequest: Start");
            Object objRjljd6i = rfq3aa8.pXVfQS(((MY3jR.C1221MY3jR) mY3jR).eszJ2B0a()).rjljd6i(continuation);
            return objRjljd6i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i : Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(mY3jR, MY3jR.AAnYcst.eszJ2B0a)) {
            throw new NoWhenBranchMatchedException();
        }
        this.logger.aXYSYCVY("SurfaceRequest: Stop");
        Object objRjljd6i2 = rfq3aa8.zlPyDfl().rjljd6i(continuation);
        return objRjljd6i2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i2 : Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPreviewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.cameraPreview = new CameraPreview(this, context2);
        this.scaleGestureDetector = new ScaleGestureDetector(getContext(), new AAnYcst());
        this.logger = new p101d7.MY3jR(CameraPreviewView.class.getSimpleName());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPreviewView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.cameraPreview = new CameraPreview(this, context2);
        this.scaleGestureDetector = new ScaleGestureDetector(getContext(), new AAnYcst());
        this.logger = new p101d7.MY3jR(CameraPreviewView.class.getSimpleName());
    }
}
