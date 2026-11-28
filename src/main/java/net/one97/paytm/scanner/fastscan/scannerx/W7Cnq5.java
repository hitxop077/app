package net.one97.paytm.scanner.fastscan.scannerx;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.JQAVH;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.ZKBAd;
import com.google.firebase.perf.metrics.Trace;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.fastscan.LksRT6;
import net.one97.paytm.scanner.fastscan.RkdvoZ;
import net.one97.paytm.scanner.fastscan.UjGBKKw;
import net.one97.paytm.scanner.fastscan.view.CameraPreviewView;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.storefront.utils.SFConstants;
import nuw20tz.QeEV5ji;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J!\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0003J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u001aH\u0016¢\u0006\u0004\b(\u0010\u001dJ\u000f\u0010)\u001a\u00020\u0004H\u0017¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010\u0003R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R!\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Lnet/one97/paytm/scanner/fastscan/scannerx/W7Cnq5;", "Lnet/one97/paytm/scanner/fastscan/RkdvoZ;", "<init>", "()V", "", "zrwc2M8", "uyFebS", "cSdI7", "Lcom/paytm/scannerx/camera/MY3jR;", "ydGOtm8", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "yxMZMDE", "m8HD8Uh", "lZ5kd", "Landroidx/camera/view/PreviewView;", "te3k8", "()Landroidx/camera/view/PreviewView;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "kZTVc", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "closable", "gkH7cc5", "(Z)V", "Landroid/net/Uri;", "uri", "fHcjTPEy", "(Landroid/net/Uri;)V", "onPause", "onDestroy", "dmQvF", "yhHcx", "zDOLcbc", "enable", "bsO5Vo", "onResume", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "LD6/MY3jR;", "pLwVUFgf", "Lkotlin/Lazy;", "wt5kWWR", "()LD6/MY3jR;", "paytmScanner", "Landroidx/lifecycle/ZKBAd;", "x7Pg0Y", "gN3IwJ", "()Landroidx/lifecycle/ZKBAd;", "isTorchOn", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W7Cnq5 extends RkdvoZ {

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public final Lazy paytmScanner = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.scannerx.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return W7Cnq5.hRM5qm3();
        }
    });

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public final Lazy isTorchOn = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.scannerx.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return W7Cnq5.eQJA4mG(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1974AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ QLaNltKD $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ W7Cnq5 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1974AAnYcst(W7Cnq5 w7Cnq5, QLaNltKD qLaNltKD, Continuation<? super C1974AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = w7Cnq5;
                this.$$this$launch = qLaNltKD;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1974AAnYcst c1974AAnYcst = new C1974AAnYcst(this.this$0, this.$$this$launch, continuation);
                c1974AAnYcst.L$0 = obj;
                return c1974AAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(MotionEvent motionEvent, Continuation<? super Unit> continuation) {
                return ((C1974AAnYcst) create(motionEvent, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM429constructorimpl;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MotionEvent motionEvent = (MotionEvent) this.L$0;
                    int action = motionEvent.getAction();
                    if (motionEvent.getPointerCount() > 1) {
                        this.this$0.gkH7cc5(false);
                        W7Cnq5 w7Cnq5 = this.this$0;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            QeEV5ji qeEV5ji = (QeEV5ji) w7Cnq5.wt5kWWR().eszJ2B0a().rJCQt16().getValue();
                            Float fBoxFloat = qeEV5ji != null ? Boxing.boxFloat(qeEV5ji.aXYSYCVY()) : null;
                            if (fBoxFloat != null) {
                                w7Cnq5.qYChtxHu(100, (int) (fBoxFloat.floatValue() * 100));
                            }
                            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                        }
                        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                        if (thM432exceptionOrNullimpl != null) {
                            Ac.HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
                        }
                        Result.m428boximpl(objM429constructorimpl);
                    } else if (action == 1) {
                        this.this$0.s6YWl();
                        this.label = 1;
                        if (VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.this$0.getActivity() != null && YcaGN.rjljd6i(this.$$this$launch)) {
                    this.this$0.gkH7cc5(true);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ W7Cnq5 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(W7Cnq5 w7Cnq5, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = w7Cnq5;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invokeSuspend$lambda$0(JmXmcSi jmXmcSi, View view, MotionEvent motionEvent) {
                Intrinsics.checkNotNull(motionEvent);
                jmXmcSi.eLbhX59K(motionEvent);
                return false;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    final JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                    PreviewView previewViewTe3k8 = this.this$0.te3k8();
                    if (previewViewTe3k8 != null) {
                        previewViewTe3k8.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.scanner.fastscan.scannerx.GU39Hcg
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                return W7Cnq5.AAnYcst.MY3jR.invokeSuspend$lambda$0(jmXmcSi, view, motionEvent);
                            }
                        });
                    }
                    Function0 function0 = new Function0() { // from class: net.one97.paytm.scanner.fastscan.scannerx.HicDZW
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
            public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = W7Cnq5.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = JQAVH.aXYSYCVY(Lx1jI.rjljd6i(new MY3jR(W7Cnq5.this, null)), W7Cnq5.this.getViewLifecycleOwner().getLifecycle(), null, 2, null);
                C1974AAnYcst c1974AAnYcst = new C1974AAnYcst(W7Cnq5.this, qLaNltKD, null);
                this.label = 1;
                if (Lx1jI.qLLw0g(hicDZWAXYSYCVY, c1974AAnYcst, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Uri uri, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new LNd998w(this.$uri, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    D6.MY3jR mY3jRWt5kWWR = W7Cnq5.this.wt5kWWR();
                    Uri uri = this.$uri;
                    M6.LNd998w.RFQ3AA8 rfq3aa8HKDYFgjB = W7Cnq5.this.hKDYFgjB();
                    this.label = 1;
                    obj = mY3jRWt5kWWR.aXYSYCVY(uri, rfq3aa8HKDYFgjB, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                J6.LNd998w lNd998w = (J6.LNd998w) obj;
                if (lNd998w != null) {
                    ScannerXScanViewModel scannerXScanViewModel = (ScannerXScanViewModel) W7Cnq5.this.yx4qN1St();
                    if (scannerXScanViewModel != null) {
                        scannerXScanViewModel.vtWRdB6(lNd998w);
                    }
                } else {
                    ScannerXScanViewModel scannerXScanViewModel2 = (ScannerXScanViewModel) W7Cnq5.this.yx4qN1St();
                    if (scannerXScanViewModel2 != null) {
                        scannerXScanViewModel2.rOicYIrx();
                    }
                }
            } catch (Throwable th2) {
                th2.getMessage();
                Ac.HicDZW.zDWsfFRp(th2);
                ScannerXScanViewModel scannerXScanViewModel3 = (ScannerXScanViewModel) W7Cnq5.this.yx4qN1St();
                if (scannerXScanViewModel3 != null) {
                    scannerXScanViewModel3.rOicYIrx();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1975MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1976MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1976MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1975MY3jR.this.emit(null, this);
                }
            }

            public C1975MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1976MY3jR c1976MY3jR;
                if (continuation instanceof C1976MY3jR) {
                    c1976MY3jR = (C1976MY3jR) continuation;
                    int i10 = c1976MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1976MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1976MY3jR = new C1976MY3jR(continuation);
                    }
                } else {
                    c1976MY3jR = new C1976MY3jR(continuation);
                }
                Object obj2 = c1976MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1976MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    com.paytm.scannerx.camera.MY3jR mY3jR = (com.paytm.scannerx.camera.MY3jR) obj;
                    if ((mY3jR instanceof com.paytm.scannerx.camera.MY3jR.LNd998w) || (mY3jR instanceof com.paytm.scannerx.camera.MY3jR.C1196MY3jR)) {
                        c1976MY3jR.label = 1;
                        if (jqavh.emit(obj, c1976MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C1975MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public N1vNRFSd(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                W7Cnq5 w7Cnq5 = W7Cnq5.this;
                this.label = 1;
                if (w7Cnq5.ydGOtm8(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            W7Cnq5.this.uyFebS();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$W7Cnq5, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1977W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$W7Cnq5$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ W7Cnq5 this$0;

            /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$W7Cnq5$MY3jR$AAnYcst */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
                public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$W7Cnq5$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1978MY3jR implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                    /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$W7Cnq5$MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                    public static final class C1979MY3jR extends ContinuationImpl {
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public C1979MY3jR(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C1978MY3jR.this.emit(null, this);
                        }
                    }

                    public C1978MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                        this.njNibPNp = jqavh;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public final Object emit(Object obj, Continuation continuation) {
                        C1979MY3jR c1979MY3jR;
                        if (continuation instanceof C1979MY3jR) {
                            c1979MY3jR = (C1979MY3jR) continuation;
                            int i10 = c1979MY3jR.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c1979MY3jR.label = i10 - Integer.MIN_VALUE;
                            } else {
                                c1979MY3jR = new C1979MY3jR(continuation);
                            }
                        } else {
                            c1979MY3jR = new C1979MY3jR(continuation);
                        }
                        Object obj2 = c1979MY3jR.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i11 = c1979MY3jR.label;
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                            if (obj instanceof com.paytm.scannerx.camera.MY3jR.RFQ3AA8) {
                                c1979MY3jR.label = 1;
                                if (jqavh.emit(obj, c1979MY3jR) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW) {
                    this.njNibPNp = hicDZW;
                }

                @Override // kotlinx.coroutines.flow.HicDZW
                public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                    Object objCollect = this.njNibPNp.collect(new C1978MY3jR(jqavh), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1980MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public static final C1980MY3jR njNibPNp = new C1980MY3jR();

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(QeEV5ji qeEV5ji, Continuation continuation) {
                    QrScanSessionLogger.getInstance().setZoomCameraX(qeEV5ji.zDWsfFRp());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(W7Cnq5 w7Cnq5, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = w7Cnq5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
            
                if (r5.collect(r1, r4) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r4.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L5e
                L12:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L1a:
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L3d
                L1e:
                    kotlin.ResultKt.throwOnFailure(r5)
                    net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5 r5 = r4.this$0
                    D6.MY3jR r5 = net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5.uzOFe9(r5)
                    com.paytm.scannerx.camera.RFQ3AA8 r5 = r5.eszJ2B0a()
                    kotlinx.coroutines.flow.CWlPQz9u r5 = r5.uTIfLNK0()
                    net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$W7Cnq5$MY3jR$AAnYcst r1 = new net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$W7Cnq5$MY3jR$AAnYcst
                    r1.<init>(r5)
                    r4.label = r3
                    java.lang.Object r5 = kotlinx.coroutines.flow.Lx1jI.mK94T(r1, r4)
                    if (r5 != r0) goto L3d
                    goto L5d
                L3d:
                    net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5 r5 = r4.this$0
                    D6.MY3jR r5 = net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5.uzOFe9(r5)
                    com.paytm.scannerx.camera.RFQ3AA8 r5 = r5.eszJ2B0a()
                    androidx.lifecycle.ZKBAd r5 = r5.rJCQt16()
                    kotlinx.coroutines.flow.HicDZW r5 = androidx.lifecycle.Bv3FS.eszJ2B0a(r5)
                    kotlinx.coroutines.flow.HicDZW r5 = kotlinx.coroutines.flow.Lx1jI.eImdmIyv(r5)
                    net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$W7Cnq5$MY3jR$MY3jR r1 = net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5.C1977W7Cnq5.MY3jR.C1980MY3jR.njNibPNp
                    r4.label = r2
                    java.lang.Object r5 = r5.collect(r1, r4)
                    if (r5 != r0) goto L5e
                L5d:
                    return r0
                L5e:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5.C1977W7Cnq5.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C1977W7Cnq5(Continuation<? super C1977W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new C1977W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                W7Cnq5 w7Cnq5 = W7Cnq5.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.RESUMED;
                MY3jR mY3jR = new MY3jR(w7Cnq5, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(w7Cnq5, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
            return ((C1977W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5$XbU7b$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1981MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C1981MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1981MY3jR c1981MY3jR;
                    if (continuation instanceof C1981MY3jR) {
                        c1981MY3jR = (C1981MY3jR) continuation;
                        int i10 = c1981MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1981MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1981MY3jR = new C1981MY3jR(continuation);
                        }
                    } else {
                        c1981MY3jR = new C1981MY3jR(continuation);
                    }
                    Object obj2 = c1981MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1981MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        if (obj instanceof com.paytm.scannerx.camera.MY3jR.C1196MY3jR) {
                            c1981MY3jR.label = 1;
                            if (jqavh.emit(obj, c1981MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.paytm.scannerx.camera.MY3jR mY3jR, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Objects.toString((com.paytm.scannerx.camera.MY3jR) this.L$0);
                return Unit.INSTANCE;
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W7Cnq5.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AAnYcst aAnYcst = new AAnYcst(Lx1jI.rrOpSI(W7Cnq5.this.wt5kWWR().eszJ2B0a().uTIfLNK0(), new MY3jR(null)));
                this.label = 1;
                obj = Lx1jI.mK94T(aAnYcst, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Throwable thEszJ2B0a = ((com.paytm.scannerx.camera.MY3jR.C1196MY3jR) obj).eszJ2B0a();
            Throwable th2 = thEszJ2B0a instanceof CancellationException ? null : thEszJ2B0a;
            if (th2 != null) {
                W7Cnq5.this.fXhhr6w(th2);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void cSdI7() {
        ZKBAd previewStreamState;
        PreviewView previewViewTe3k8 = te3k8();
        if (previewViewTe3k8 == null || (previewStreamState = previewViewTe3k8.getPreviewStreamState()) == null) {
            return;
        }
        previewStreamState.observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: net.one97.paytm.scanner.fastscan.scannerx.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.fmcFfo9(this.njNibPNp, (PreviewView.XbU7b) obj);
            }
        }));
    }

    public static final ZKBAd eQJA4mG(W7Cnq5 w7Cnq5) {
        return w7Cnq5.wt5kWWR().eszJ2B0a().rtsRj();
    }

    public static final Unit fmcFfo9(W7Cnq5 w7Cnq5, PreviewView.XbU7b xbU7b) {
        ScanViewDelegate scanViewDelegateZLvhw;
        if (xbU7b == PreviewView.XbU7b.STREAMING && (scanViewDelegateZLvhw = w7Cnq5.zLvhw()) != null) {
            scanViewDelegateZLvhw.f4bPf();
        }
        return Unit.INSTANCE;
    }

    private final ZKBAd gN3IwJ() {
        return (ZKBAd) this.isTorchOn.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D6.MY3jR hRM5qm3() {
        return D6.MY3jR.eszJ2B0a.eszJ2B0a();
    }

    public static final Unit izL1tQ93(W7Cnq5 w7Cnq5, Boolean bool) {
        ScanViewDelegate scanViewDelegateZLvhw = w7Cnq5.zLvhw();
        if (scanViewDelegateZLvhw != null) {
            Intrinsics.checkNotNull(bool);
            scanViewDelegateZLvhw.sgXstV(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    private final void lZ5kd() {
        gN3IwJ().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: net.one97.paytm.scanner.fastscan.scannerx.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.izL1tQ93(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    private final void m8HD8Uh() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new AAnYcst(null), 3, null);
    }

    public static final Unit odvXYK9(W7Cnq5 w7Cnq5, Pair pair) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PreviewView te3k8() {
        CameraPreviewView cameraPreviewViewOZ7qYn;
        ScanViewDelegate scanViewDelegateZLvhw = zLvhw();
        if (scanViewDelegateZLvhw == null || (cameraPreviewViewOZ7qYn = scanViewDelegateZLvhw.oZ7qYn()) == null) {
            return null;
        }
        return cameraPreviewViewOZ7qYn.aXYSYCVY(this);
    }

    public static final Unit uwfLmJn(W7Cnq5 w7Cnq5, Boolean bool) {
        w7Cnq5.b4SuACK(bool.booleanValue());
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.rjljd6i(w7Cnq5.oUtADv());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uyFebS() {
        PreviewView previewViewTe3k8 = te3k8();
        if (previewViewTe3k8 != null) {
            ScannerXScanViewModel scannerXScanViewModel = (ScannerXScanViewModel) yx4qN1St();
            if (scannerXScanViewModel != null) {
                scannerXScanViewModel.eGN7m5();
            }
            D6.MY3jR mY3jRWt5kWWR = wt5kWWR();
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            mY3jRWt5kWWR.dUI84(viewLifecycleOwner, previewViewTe3k8);
            Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final D6.MY3jR wt5kWWR() {
        return (D6.MY3jR) this.paytmScanner.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object ydGOtm8(Continuation continuation) {
        return Lx1jI.mK94T(Lx1jI.yxejkub(new MY3jR(wt5kWWR().eszJ2B0a().uTIfLNK0()), 500L), continuation);
    }

    private final void yxMZMDE() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new XbU7b(null), 3, null);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner2), null, null, new C1977W7Cnq5(null), 3, null);
    }

    private final void zrwc2M8() {
        if (wt5kWWR().eszJ2B0a().uTIfLNK0().getValue() instanceof com.paytm.scannerx.camera.MY3jR.LNd998w) {
            uyFebS();
            return;
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(null), 3, null);
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r
    public void bsO5Vo(boolean enable) {
        wt5kWWR().eszJ2B0a().qLLw0g(enable);
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r
    public void dmQvF() {
        if (isResumed() && ((ScannerXScanViewModel) yx4qN1St()) != null) {
            Boolean bool = (Boolean) gN3IwJ().getValue();
            boolean z10 = !(bool != null ? bool.booleanValue() : false);
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.zPJpxWz(z10, oUtADv());
            wt5kWWR().eszJ2B0a().qLLw0g(z10);
        }
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r
    public void fHcjTPEy(Uri uri) {
        if (uri == null) {
            return;
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new LNd998w(uri, null), 3, null);
    }

    public final void gkH7cc5(boolean closable) {
        gPR8wSDL().m9CVKvQy(closable);
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r
    public void kZTVc() {
        Im.RFQ3AA8.eszJ2B0a.zPJpxWz(hKDYFgjB());
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r, net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        D6.MY3jR.C0028MY3jR c0028MY3jR = D6.MY3jR.eszJ2B0a;
        net.one97.paytm.scanner.utils.O5Z56VT6 o5z56vt6 = net.one97.paytm.scanner.utils.O5Z56VT6.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        c0028MY3jR.aXYSYCVY(o5z56vt6.q1ORKN(applicationContext));
        dNJwzjp3((BaseScanViewModel) new KpPYc30(this).eszJ2B0a(ScannerXScanViewModel.class));
        oc8Tbfa();
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E("ScannerXScanFragment_onCreate");
        super.onCreate(savedInstanceState);
        traceOsx7Pl0E.stop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AfGFIA afGFIAZnIff;
        ScannerXScanViewModel scannerXScanViewModel = (ScannerXScanViewModel) yx4qN1St();
        if (scannerXScanViewModel != null && (afGFIAZnIff = scannerXScanViewModel.znIff()) != null) {
            afGFIAZnIff.removeObserver(new N1vNRFSd(new Function1() { // from class: net.one97.paytm.scanner.fastscan.scannerx.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W7Cnq5.odvXYK9(this.njNibPNp, (Pair) obj);
                }
            }));
        }
        LksRT6.eszJ2B0a.aXYSYCVY(false);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        aDOYv();
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.FALSE);
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r, androidx.fragment.app.Fragment
    public void onResume() {
        AfGFIA afGFIAKYt7w;
        Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E("ScannerXScanFragmentV2_onResume");
        super.onResume();
        ScannerXScanViewModel scannerXScanViewModel = (ScannerXScanViewModel) yx4qN1St();
        if (scannerXScanViewModel != null && (afGFIAKYt7w = scannerXScanViewModel.getTorchTurnedOnAutomaticallyDueToLowLight()) != null) {
            afGFIAKYt7w.removeObservers(getViewLifecycleOwner());
            afGFIAKYt7w.observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: net.one97.paytm.scanner.fastscan.scannerx.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W7Cnq5.uwfLmJn(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        ScannerXScanViewModel scannerXScanViewModel2 = (ScannerXScanViewModel) yx4qN1St();
        if (scannerXScanViewModel2 != null) {
            scannerXScanViewModel2.eGN7m5();
        }
        Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.TRUE);
        traceOsx7Pl0E.stop();
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        UjGBKKw qrRepository;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        kZTVc();
        QrScanSessionLogger.getInstance().startCameraPreview();
        zrwc2M8();
        ScannerXScanViewModel scannerXScanViewModel = (ScannerXScanViewModel) yx4qN1St();
        if (scannerXScanViewModel != null && (qrRepository = scannerXScanViewModel.getQrRepository()) != null) {
            qrRepository.egsKh(System.currentTimeMillis());
        }
        m8HD8Uh();
        lZ5kd();
        yxMZMDE();
        cSdI7();
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r
    public void yhHcx() {
        rqdlQdup(8);
        rDW7xvU();
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r
    public void zDOLcbc() {
        try {
            Result.Companion companion = Result.INSTANCE;
            wt5kWWR().eLbhX59K();
            PreviewView previewViewTe3k8 = te3k8();
            if (previewViewTe3k8 != null) {
                previewViewTe3k8.setController(null);
            }
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        super.zDOLcbc();
    }
}
