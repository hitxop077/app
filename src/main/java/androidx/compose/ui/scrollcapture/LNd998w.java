package androidx.compose.ui.scrollcapture;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import androidx.compose.runtime.FtRxP0tp;
import androidx.compose.ui.graphics.Qq2TyU2J;
import androidx.compose.ui.graphics.TeLT1;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.node.DrXCNOo9;
import androidx.compose.ui.semantics.Gyx10a;
import fxz8mb.VI3TfJlk;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.coroutines.F2eIDhA8;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements ScrollCaptureCallback {
    public final VI3TfJlk aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final androidx.compose.ui.semantics.SFMiYa eszJ2B0a;
    public final GU39Hcg ivfTYNl;
    public int osx7Pl0E;
    public final QLaNltKD zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $onReady;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Runnable runnable, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$onReady = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new AAnYcst(this.$onReady, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39Hcg = LNd998w.this.ivfTYNl;
                this.label = 1;
                if (gU39Hcg.dUI84(0.0f, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LNd998w.this.eLbhX59K.eszJ2B0a();
            this.$onReady.run();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.scrollcapture.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0538LNd998w extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C0538LNd998w(Continuation<? super C0538LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.ivfTYNl(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY();

        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Rect $captureArea;
        final /* synthetic */ Consumer<Rect> $onComplete;
        final /* synthetic */ ScrollCaptureSession $session;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer<Rect> consumer, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$session = scrollCaptureSession;
            this.$captureArea = rect;
            this.$onComplete = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new RFQ3AA8(this.$session, this.$captureArea, this.$onComplete, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LNd998w lNd998w = LNd998w.this;
                ScrollCaptureSession scrollCaptureSession = this.$session;
                VI3TfJlk vI3TfJlkZDWsfFRp = TeLT1.zDWsfFRp(this.$captureArea);
                this.label = 1;
                obj = lNd998w.ivfTYNl(scrollCaptureSession, vI3TfJlkZDWsfFRp, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$onComplete.accept(TeLT1.aXYSYCVY((VI3TfJlk) obj));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        /* synthetic */ float F$0;
        boolean Z$0;
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = LNd998w.this.new XbU7b(continuation);
            xbU7b.F$0 = ((Number) obj).floatValue();
            return xbU7b;
        }

        public final Object invoke(float f10, Continuation<? super Float> continuation) {
            return ((XbU7b) create(Float.valueOf(f10), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                float f10 = this.F$0;
                Function2 function2ELbhX59K = SFMiYa.eLbhX59K(LNd998w.this.eszJ2B0a);
                if (function2ELbhX59K == null) {
                    hery3p.MY3jR.eLbhX59K("Required value was null.");
                    throw new KotlinNothingValueException();
                }
                boolean zAXYSYCVY = ((androidx.compose.ui.semantics.GU39Hcg) LNd998w.this.eszJ2B0a.sMxPLer().yxejkub(Gyx10a.eszJ2B0a.ceTXybVl())).aXYSYCVY();
                if (zAXYSYCVY) {
                    f10 = -f10;
                }
                fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp = fu36n3.W7Cnq5.zDWsfFRp(fu36n3.GU39Hcg.eszJ2B0a(0.0f, f10));
                this.Z$0 = zAXYSYCVY;
                this.label = 1;
                obj = function2ELbhX59K.invoke(w7Cnq5ZDWsfFRp, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z10 = zAXYSYCVY;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.Z$0;
                ResultKt.throwOnFailure(obj);
            }
            float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(((fu36n3.W7Cnq5) obj).bsO5Vo());
            if (z10) {
                fUYRSwDm = -fUYRSwDm;
            }
            return Boxing.boxFloat(fUYRSwDm);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).floatValue(), (Continuation<? super Float>) obj2);
        }
    }

    public LNd998w(androidx.compose.ui.semantics.SFMiYa sFMiYa, VI3TfJlk vI3TfJlk, QLaNltKD qLaNltKD, MY3jR mY3jR) {
        this.eszJ2B0a = sFMiYa;
        this.aXYSYCVY = vI3TfJlk;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = YcaGN.zPJpxWz(qLaNltKD, W7Cnq5.njNibPNp);
        this.ivfTYNl = new GU39Hcg(vI3TfJlk.ivfTYNl(), new XbU7b(null));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x0108  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ivfTYNl(ScrollCaptureSession scrollCaptureSession, VI3TfJlk vI3TfJlk, Continuation continuation) {
        C0538LNd998w c0538LNd998w;
        int iRjljd6i;
        int iZDWsfFRp;
        LNd998w lNd998w;
        VI3TfJlk vI3TfJlk2;
        int i10;
        LNd998w lNd998w2;
        ScrollCaptureSession scrollCaptureSession2;
        int i11;
        int iELbhX59K;
        int iELbhX59K2;
        VI3TfJlk vI3TfJlkELbhX59K;
        DrXCNOo9 drXCNOo9IvfTYNl;
        Canvas canvasLockHardwareCanvas;
        if (continuation instanceof C0538LNd998w) {
            c0538LNd998w = (C0538LNd998w) continuation;
            int i12 = c0538LNd998w.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c0538LNd998w.label = i12 - Integer.MIN_VALUE;
            } else {
                c0538LNd998w = new C0538LNd998w(continuation);
            }
        } else {
            c0538LNd998w = new C0538LNd998w(continuation);
        }
        Object obj = c0538LNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = c0538LNd998w.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(obj);
            iRjljd6i = vI3TfJlk.rjljd6i();
            iZDWsfFRp = vI3TfJlk.zDWsfFRp();
            GU39Hcg gU39Hcg = this.ivfTYNl;
            c0538LNd998w.L$0 = this;
            c0538LNd998w.L$1 = scrollCaptureSession;
            c0538LNd998w.L$2 = vI3TfJlk;
            c0538LNd998w.I$0 = iRjljd6i;
            c0538LNd998w.I$1 = iZDWsfFRp;
            c0538LNd998w.label = 1;
            if (gU39Hcg.osx7Pl0E(iRjljd6i, iZDWsfFRp, c0538LNd998w) != coroutine_suspended) {
                lNd998w = this;
            }
            return coroutine_suspended;
        }
        if (i13 == 1) {
            int i14 = c0538LNd998w.I$1;
            int i15 = c0538LNd998w.I$0;
            VI3TfJlk vI3TfJlk3 = (VI3TfJlk) c0538LNd998w.L$2;
            ScrollCaptureSession scrollCaptureSessionEszJ2B0a = androidx.compose.ui.scrollcapture.MY3jR.eszJ2B0a(c0538LNd998w.L$1);
            lNd998w = (LNd998w) c0538LNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            iRjljd6i = i15;
            vI3TfJlk = vI3TfJlk3;
            iZDWsfFRp = i14;
            scrollCaptureSession = scrollCaptureSessionEszJ2B0a;
        } else {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = c0538LNd998w.I$1;
            i10 = c0538LNd998w.I$0;
            vI3TfJlk2 = (VI3TfJlk) c0538LNd998w.L$2;
            ScrollCaptureSession scrollCaptureSessionEszJ2B0a2 = androidx.compose.ui.scrollcapture.MY3jR.eszJ2B0a(c0538LNd998w.L$1);
            lNd998w2 = (LNd998w) c0538LNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            scrollCaptureSession2 = scrollCaptureSessionEszJ2B0a2;
        }
        iELbhX59K = lNd998w2.ivfTYNl.eLbhX59K(i10);
        iELbhX59K2 = lNd998w2.ivfTYNl.eLbhX59K(i11);
        vI3TfJlkELbhX59K = VI3TfJlk.eLbhX59K(vI3TfJlk2, 0, iELbhX59K, 0, iELbhX59K2, 5, null);
        if (iELbhX59K == iELbhX59K2) {
            return VI3TfJlk.ivfTYNl.eszJ2B0a();
        }
        drXCNOo9IvfTYNl = lNd998w2.eszJ2B0a.ivfTYNl();
        if (drXCNOo9IvfTYNl != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.");
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
            Wg91SLQ wg91SLQAXYSYCVY = Qq2TyU2J.aXYSYCVY(canvasLockHardwareCanvas);
            wg91SLQAXYSYCVY.eLbhX59K(-vI3TfJlkELbhX59K.osx7Pl0E(), -vI3TfJlkELbhX59K.rjljd6i());
            drXCNOo9IvfTYNl.jcL6PiUV(wg91SLQAXYSYCVY, null);
            return vI3TfJlkELbhX59K.uTIfLNK0(0, MathKt.roundToInt(lNd998w2.ivfTYNl.aXYSYCVY()));
        } finally {
            scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        N1vNRFSd n1vNRFSd = N1vNRFSd.INSTANCE;
        c0538LNd998w.L$0 = lNd998w;
        c0538LNd998w.L$1 = scrollCaptureSession;
        c0538LNd998w.L$2 = vI3TfJlk;
        c0538LNd998w.I$0 = iRjljd6i;
        c0538LNd998w.I$1 = iZDWsfFRp;
        c0538LNd998w.label = 2;
        if (FtRxP0tp.eLbhX59K(n1vNRFSd, c0538LNd998w) != coroutine_suspended) {
            vI3TfJlk2 = vI3TfJlk;
            i10 = iRjljd6i;
            lNd998w2 = lNd998w;
            scrollCaptureSession2 = scrollCaptureSession;
            i11 = iZDWsfFRp;
            iELbhX59K = lNd998w2.ivfTYNl.eLbhX59K(i10);
            iELbhX59K2 = lNd998w2.ivfTYNl.eLbhX59K(i11);
            vI3TfJlkELbhX59K = VI3TfJlk.eLbhX59K(vI3TfJlk2, 0, iELbhX59K, 0, iELbhX59K2, 5, null);
            if (iELbhX59K == iELbhX59K2) {
                return VI3TfJlk.ivfTYNl.eszJ2B0a();
            }
            drXCNOo9IvfTYNl = lNd998w2.eszJ2B0a.ivfTYNl();
            if (drXCNOo9IvfTYNl != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.");
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
            Wg91SLQ wg91SLQAXYSYCVY2 = Qq2TyU2J.aXYSYCVY(canvasLockHardwareCanvas);
            wg91SLQAXYSYCVY2.eLbhX59K(-vI3TfJlkELbhX59K.osx7Pl0E(), -vI3TfJlkELbhX59K.rjljd6i());
            drXCNOo9IvfTYNl.jcL6PiUV(wg91SLQAXYSYCVY2, null);
            return vI3TfJlkELbhX59K.uTIfLNK0(0, MathKt.roundToInt(lNd998w2.ivfTYNl.aXYSYCVY()));
        }
        return coroutine_suspended;
    }

    public void onScrollCaptureEnd(Runnable runnable) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.zDWsfFRp, F2eIDhA8.njNibPNp, null, new AAnYcst(runnable, null), 2, null);
    }

    public void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        androidx.compose.ui.scrollcapture.XbU7b.eLbhX59K(this.zDWsfFRp, cancellationSignal, new RFQ3AA8(scrollCaptureSession, rect, consumer, null));
    }

    public void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(TeLT1.aXYSYCVY(this.aXYSYCVY));
    }

    public void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.ivfTYNl.zDWsfFRp();
        this.osx7Pl0E = 0;
        this.eLbhX59K.aXYSYCVY();
        runnable.run();
    }
}
