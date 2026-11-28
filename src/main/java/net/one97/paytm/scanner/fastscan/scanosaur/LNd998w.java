package net.one97.paytm.scanner.fastscan.scanosaur;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.JQAVH;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.scanosaur.camera.view.CameraPreviewView;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.fastscan.LksRT6;
import net.one97.paytm.scanner.fastscan.QChIE25g;
import net.one97.paytm.scanner.fastscan.UjGBKKw;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J!\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010\u0003R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lnet/one97/paytm/scanner/fastscan/scanosaur/LNd998w;", "Lnet/one97/paytm/scanner/fastscan/QChIE25g;", "<init>", "()V", "", "te3k8", "eQJA4mG", "izL1tQ93", "LT6/MY3jR;", "uzOFe9", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lZ5kd", "ydGOtm8", "wt5kWWR", "Lcom/paytm/scanosaur/camera/view/CameraPreviewView;", "yxYvjLW", "()Lcom/paytm/scanosaur/camera/view/CameraPreviewView;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "kZTVc", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/net/Uri;", "uri", "fHcjTPEy", "(Landroid/net/Uri;)V", "onPause", "onDestroy", "dmQvF", "yhHcx", "zDOLcbc", "", "enable", "bsO5Vo", "(Z)V", "onResume", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "LR6/AAnYcst;", "pLwVUFgf", "Lkotlin/Lazy;", "v0f69u99", "()LR6/AAnYcst;", "paytmScanner", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LNd998w extends QChIE25g {

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public final Lazy paytmScanner = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.scanosaur.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LNd998w.gN3IwJ();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scanosaur.LNd998w$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1982AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ QLaNltKD $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1982AAnYcst(LNd998w lNd998w, QLaNltKD qLaNltKD, Continuation<? super C1982AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
                this.$$this$launch = qLaNltKD;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1982AAnYcst c1982AAnYcst = new C1982AAnYcst(this.this$0, this.$$this$launch, continuation);
                c1982AAnYcst.L$0 = obj;
                return c1982AAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(MotionEvent motionEvent, Continuation<? super Unit> continuation) {
                return ((C1982AAnYcst) create(motionEvent, continuation)).invokeSuspend(Unit.INSTANCE);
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
                        this.this$0.gPR8wSDL().m9CVKvQy(false);
                        LNd998w lNd998w = this.this$0;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            T6.RFQ3AA8 rfq3aa8 = (T6.RFQ3AA8) lNd998w.v0f69u99().eszJ2B0a().fk0tr().getValue();
                            lNd998w.qYChtxHu(rfq3aa8.eszJ2B0a(), rfq3aa8.aXYSYCVY());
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
                    this.this$0.gPR8wSDL().m9CVKvQy(true);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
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
                    CameraPreviewView cameraPreviewViewYxYvjLW = this.this$0.yxYvjLW();
                    if (cameraPreviewViewYxYvjLW != null) {
                        cameraPreviewViewYxYvjLW.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.scanner.fastscan.scanosaur.N1vNRFSd
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                return LNd998w.AAnYcst.MY3jR.invokeSuspend$lambda$0(jmXmcSi, view, motionEvent);
                            }
                        });
                    }
                    Function0 function0 = new Function0() { // from class: net.one97.paytm.scanner.fastscan.scanosaur.XbU7b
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
            AAnYcst aAnYcst = LNd998w.this.new AAnYcst(continuation);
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
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = JQAVH.aXYSYCVY(Lx1jI.rjljd6i(new MY3jR(LNd998w.this, null)), LNd998w.this.getViewLifecycleOwner().getLifecycle(), null, 2, null);
                C1982AAnYcst c1982AAnYcst = new C1982AAnYcst(LNd998w.this, qLaNltKD, null);
                this.label = 1;
                if (Lx1jI.qLLw0g(hicDZWAXYSYCVY, c1982AAnYcst, this) == coroutine_suspended) {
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
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scanosaur.LNd998w$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1983MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public static final C1983MY3jR njNibPNp = new C1983MY3jR();

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(T6.RFQ3AA8 rfq3aa8, Continuation continuation) {
                    QrScanSessionLogger.getInstance().setZoomCameraX(rfq3aa8.aXYSYCVY());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CWlPQz9u cWlPQz9uFk0tr = this.this$0.v0f69u99().eszJ2B0a().fk0tr();
                    C1983MY3jR c1983MY3jR = C1983MY3jR.njNibPNp;
                    this.label = 1;
                    if (cWlPQz9uFk0tr.collect(c1983MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LNd998w lNd998w = LNd998w.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.RESUMED;
                MY3jR mY3jR = new MY3jR(lNd998w, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(lNd998w, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = LNd998w.this.new HicDZW(continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(T6.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ScanViewDelegate scanViewDelegateZLvhw;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((T6.AAnYcst) this.L$0) == T6.AAnYcst.STREAMING && (scanViewDelegateZLvhw = LNd998w.this.zLvhw()) != null) {
                scanViewDelegateZLvhw.f4bPf();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scanosaur.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1984LNd998w extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public C1984LNd998w(Continuation<? super C1984LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C1984LNd998w c1984LNd998w = LNd998w.this.new C1984LNd998w(continuation);
            c1984LNd998w.Z$0 = ((Boolean) obj).booleanValue();
            return c1984LNd998w;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = this.Z$0;
            ScanViewDelegate scanViewDelegateZLvhw = LNd998w.this.zLvhw();
            if (scanViewDelegateZLvhw != null) {
                scanViewDelegateZLvhw.sgXstV(z10);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
            return ((C1984LNd998w) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scanosaur.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1985MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scanosaur.LNd998w$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1986MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1986MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1985MY3jR.this.emit(null, this);
                }
            }

            public C1985MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1986MY3jR c1986MY3jR;
                if (continuation instanceof C1986MY3jR) {
                    c1986MY3jR = (C1986MY3jR) continuation;
                    int i10 = c1986MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1986MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1986MY3jR = new C1986MY3jR(continuation);
                    }
                } else {
                    c1986MY3jR = new C1986MY3jR(continuation);
                }
                Object obj2 = c1986MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1986MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    T6.MY3jR mY3jR = (T6.MY3jR) obj;
                    if ((mY3jR instanceof T6.MY3jR.XbU7b) || (mY3jR instanceof T6.MY3jR.AAnYcst) || (mY3jR instanceof T6.MY3jR.C0189MY3jR)) {
                        c1986MY3jR.label = 1;
                        if (jqavh.emit(obj, c1986MY3jR) == coroutine_suspended) {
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
            Object objCollect = this.njNibPNp.collect(new C1985MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Uri uri, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new N1vNRFSd(this.$uri, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    R6.AAnYcst aAnYcstV0f69u99 = LNd998w.this.v0f69u99();
                    Uri uri = this.$uri;
                    M6.LNd998w.RFQ3AA8 rfq3aa8HKDYFgjB = LNd998w.this.hKDYFgjB();
                    this.label = 1;
                    obj = aAnYcstV0f69u99.aXYSYCVY(uri, rfq3aa8HKDYFgjB, this);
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
                    ScanosaurScanViewModel scanosaurScanViewModel = (ScanosaurScanViewModel) LNd998w.this.yx4qN1St();
                    if (scanosaurScanViewModel != null) {
                        scanosaurScanViewModel.vtWRdB6(lNd998w);
                    }
                } else {
                    ScanosaurScanViewModel scanosaurScanViewModel2 = (ScanosaurScanViewModel) LNd998w.this.yx4qN1St();
                    if (scanosaurScanViewModel2 != null) {
                        scanosaurScanViewModel2.rOicYIrx();
                    }
                }
            } catch (Throwable th2) {
                th2.getMessage();
                Ac.HicDZW.zDWsfFRp(th2);
                ScanosaurScanViewModel scanosaurScanViewModel3 = (ScanosaurScanViewModel) LNd998w.this.yx4qN1St();
                if (scanosaurScanViewModel3 != null) {
                    scanosaurScanViewModel3.rOicYIrx();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return LNd998w.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LNd998w lNd998w = LNd998w.this;
                this.label = 1;
                if (lNd998w.uzOFe9(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LNd998w.this.eQJA4mG();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scanosaur.LNd998w$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1987MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.scanosaur.LNd998w$W7Cnq5$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1988MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C1988MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C1987MY3jR.this.emit(null, this);
                    }
                }

                public C1987MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1988MY3jR c1988MY3jR;
                    if (continuation instanceof C1988MY3jR) {
                        c1988MY3jR = (C1988MY3jR) continuation;
                        int i10 = c1988MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1988MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1988MY3jR = new C1988MY3jR(continuation);
                        }
                    } else {
                        c1988MY3jR = new C1988MY3jR(continuation);
                    }
                    Object obj2 = c1988MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1988MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        if (obj instanceof T6.MY3jR.C0189MY3jR) {
                            c1988MY3jR.label = 1;
                            if (jqavh.emit(obj, c1988MY3jR) == coroutine_suspended) {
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
                Object objCollect = this.njNibPNp.collect(new C1987MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = new MY3jR(LNd998w.this.v0f69u99().eszJ2B0a().gA0EO());
                this.label = 1;
                obj = Lx1jI.mK94T(mY3jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Throwable thEszJ2B0a = ((T6.MY3jR.C0189MY3jR) obj).eszJ2B0a();
            if (thEszJ2B0a instanceof CancellationException) {
                thEszJ2B0a = null;
            }
            if (thEszJ2B0a != null) {
                LNd998w.this.fXhhr6w(thEszJ2B0a);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public XbU7b(Function1 function) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void eQJA4mG() {
        CameraPreviewView cameraPreviewViewYxYvjLW = yxYvjLW();
        if (cameraPreviewViewYxYvjLW != null) {
            ScanosaurScanViewModel scanosaurScanViewModel = (ScanosaurScanViewModel) yx4qN1St();
            if (scanosaurScanViewModel != null) {
                scanosaurScanViewModel.eGN7m5();
            }
            R6.AAnYcst aAnYcstV0f69u99 = v0f69u99();
            RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            aAnYcstV0f69u99.osx7Pl0E(viewLifecycleOwner, cameraPreviewViewYxYvjLW);
            Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final R6.AAnYcst gN3IwJ() {
        return R6.AAnYcst.eszJ2B0a.eszJ2B0a();
    }

    private final void izL1tQ93() {
        kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = JQAVH.eszJ2B0a(Lx1jI.rrOpSI(v0f69u99().eszJ2B0a().jdF33N(), new HicDZW(null)), getViewLifecycleOwner().getLifecycle(), VI3TfJlk.AAnYcst.RESUMED);
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Lx1jI.ydGaB1bU(hicDZWEszJ2B0a, IMpOqqn.eszJ2B0a(viewLifecycleOwner));
    }

    private final void lZ5kd() {
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new W7Cnq5(null), 3, null);
        RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner2), null, null, new GU39Hcg(null), 3, null);
    }

    public static final Unit m8HD8Uh(LNd998w lNd998w, Pair pair) {
        return Unit.INSTANCE;
    }

    private final void te3k8() {
        if (!(((T6.MY3jR) v0f69u99().eszJ2B0a().gA0EO().getValue()) instanceof T6.MY3jR.LNd998w)) {
            eQJA4mG();
            return;
        }
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object uzOFe9(Continuation continuation) {
        return Lx1jI.mK94T(new MY3jR(v0f69u99().eszJ2B0a().gA0EO()), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final R6.AAnYcst v0f69u99() {
        return (R6.AAnYcst) this.paytmScanner.getValue();
    }

    private final void wt5kWWR() {
        kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = JQAVH.eszJ2B0a(Lx1jI.rrOpSI(v0f69u99().eszJ2B0a().d3penA(), new C1984LNd998w(null)), getViewLifecycleOwner().getLifecycle(), VI3TfJlk.AAnYcst.RESUMED);
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Lx1jI.ydGaB1bU(hicDZWEszJ2B0a, IMpOqqn.eszJ2B0a(viewLifecycleOwner));
    }

    private final void ydGOtm8() {
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new AAnYcst(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CameraPreviewView yxYvjLW() {
        net.one97.paytm.scanner.fastscan.view.CameraPreviewView cameraPreviewViewOZ7qYn;
        ScanViewDelegate scanViewDelegateZLvhw = zLvhw();
        if (scanViewDelegateZLvhw == null || (cameraPreviewViewOZ7qYn = scanViewDelegateZLvhw.oZ7qYn()) == null) {
            return null;
        }
        return cameraPreviewViewOZ7qYn.eszJ2B0a(this);
    }

    public static final Unit zrwc2M8(LNd998w lNd998w, Boolean bool) {
        lNd998w.b4SuACK(bool.booleanValue());
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.rjljd6i(lNd998w.oUtADv());
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r
    public void bsO5Vo(boolean enable) {
        v0f69u99().eszJ2B0a().mK94T(enable);
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r
    public void dmQvF() {
        if (isResumed()) {
            boolean z10 = !((Boolean) v0f69u99().eszJ2B0a().d3penA().getValue()).booleanValue();
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.zPJpxWz(z10, oUtADv());
            v0f69u99().eszJ2B0a().mK94T(z10);
        }
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r
    public void fHcjTPEy(Uri uri) {
        if (uri == null) {
            return;
        }
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new N1vNRFSd(uri, null), 3, null);
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r
    public void kZTVc() {
        Im.RFQ3AA8.eszJ2B0a.zPJpxWz(hKDYFgjB());
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r, net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        R6.AAnYcst.MY3jR mY3jR = R6.AAnYcst.eszJ2B0a;
        if (!mY3jR.eLbhX59K()) {
            net.one97.paytm.scanner.utils.O5Z56VT6 o5z56vt6 = net.one97.paytm.scanner.utils.O5Z56VT6.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            mY3jR.aXYSYCVY(o5z56vt6.uTIfLNK0(applicationContext));
        }
        dNJwzjp3((BaseScanViewModel) new KpPYc30(this).eszJ2B0a(ScanosaurScanViewModel.class));
        oc8Tbfa();
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AfGFIA afGFIAZnIff;
        ScanosaurScanViewModel scanosaurScanViewModel = (ScanosaurScanViewModel) yx4qN1St();
        if (scanosaurScanViewModel != null && (afGFIAZnIff = scanosaurScanViewModel.znIff()) != null) {
            afGFIAZnIff.removeObserver(new XbU7b(new Function1() { // from class: net.one97.paytm.scanner.fastscan.scanosaur.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LNd998w.m8HD8Uh(this.njNibPNp, (Pair) obj);
                }
            }));
        }
        LksRT6.eszJ2B0a.aXYSYCVY(false);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.FALSE);
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r, androidx.fragment.app.Fragment
    public void onResume() {
        AfGFIA afGFIAKYt7w;
        super.onResume();
        ScanosaurScanViewModel scanosaurScanViewModel = (ScanosaurScanViewModel) yx4qN1St();
        if (scanosaurScanViewModel != null && (afGFIAKYt7w = scanosaurScanViewModel.getTorchTurnedOnAutomaticallyDueToLowLight()) != null) {
            afGFIAKYt7w.removeObservers(getViewLifecycleOwner());
            afGFIAKYt7w.observe(getViewLifecycleOwner(), new XbU7b(new Function1() { // from class: net.one97.paytm.scanner.fastscan.scanosaur.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LNd998w.zrwc2M8(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        ScanosaurScanViewModel scanosaurScanViewModel2 = (ScanosaurScanViewModel) yx4qN1St();
        if (scanosaurScanViewModel2 != null) {
            scanosaurScanViewModel2.eGN7m5();
        }
        Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.TRUE);
    }

    @Override // net.one97.paytm.scanner.fastscan.AXWzg4r, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        UjGBKKw qrRepository;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        kZTVc();
        QrScanSessionLogger.getInstance().startCameraPreview();
        te3k8();
        ScanosaurScanViewModel scanosaurScanViewModel = (ScanosaurScanViewModel) yx4qN1St();
        if (scanosaurScanViewModel != null && (qrRepository = scanosaurScanViewModel.getQrRepository()) != null) {
            qrRepository.egsKh(System.currentTimeMillis());
        }
        ydGOtm8();
        wt5kWWR();
        lZ5kd();
        izL1tQ93();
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
            v0f69u99().eLbhX59K();
            CameraPreviewView cameraPreviewViewYxYvjLW = yxYvjLW();
            if (cameraPreviewViewYxYvjLW != null) {
                cameraPreviewViewYxYvjLW.setCameraController(null);
            }
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        super.zDOLcbc();
    }
}
