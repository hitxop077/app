package net.one97.paytm.scannerV2.fastscan.scannerx;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.activity.EY5bX;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.ZKBAd;
import com.google.firebase.perf.metrics.Trace;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.scanner.fastscan.I1KGSb0S;
import net.one97.paytm.scanner.fastscan.LksRT6;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scannerV2.fastscan.BaseCoreScanViewModel;
import net.one97.paytm.scannerV2.fastscan.view.CameraPreviewView;
import net.one97.paytm.scannpay.databinding.FragmentScannerV2Binding;
import net.one97.storefront.utils.SFConstants;
import nuw20tz.AXWzg4r;
import nuw20tz.QeEV5ji;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0003J!\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0015\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u001eH\u0016¢\u0006\u0004\b+\u0010!J\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b-\u0010!J\u0017\u0010.\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001eH\u0014¢\u0006\u0004\b.\u0010!J\u000f\u00100\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020/H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\bH\u0016¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\bH\u0017¢\u0006\u0004\b6\u0010\u0003J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010\u0003J9\u0010C\u001a\u00020\b2\u0006\u0010=\u001a\u00020<2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\b0>2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\b0AH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\bH\u0016¢\u0006\u0004\bE\u0010\u0003J\u000f\u0010F\u001a\u00020\bH\u0016¢\u0006\u0004\bF\u0010\u0003J\u0011\u0010G\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bG\u0010\u0012R\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR!\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001e0N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lnet/one97/paytm/scannerV2/fastscan/scannerx/GU39Hcg;", "Lnet/one97/paytm/scannerV2/fastscan/GU39Hcg;", "<init>", "()V", "Lkotlin/Result;", "", "aI4k8", "()Ljava/lang/Object;", "", "gQPRgpV", "Lcom/paytm/scannerx/camera/MY3jR;", "gqSXcI", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aDOYv", "ot8ywK", "hjl7J", "Landroidx/camera/view/PreviewView;", "k3ZBqHt3", "()Landroidx/camera/view/PreviewView;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "kZTVc", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "oc8Tbfa", "hTBFqFPh", "", "closable", "mCGnzV2j", "(Z)V", "onPause", "onDestroyView", "onDestroy", "qfNLGfG", "onPermissionGranted", "r5PETn", "vvJ24K", "zLvhw", "isTorchOn", "bsO5Vo", "enable", "tsmgBj0M", "kNsovV", "", "y2LsG", "()F", "ratio", "sTQ00MK", "(F)V", "onBackPressed", "onResume", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "Landroid/net/Uri;", "uri", "Lkotlin/Function1;", "LAm/MY3jR;", "onQrFound", "Lkotlin/Function0;", "onQrNotFound", "jAMNa31d", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "pI1P8L2", "zqnm7T", "qxaeMne0", "LD6/MY3jR;", "unpHX", "Lkotlin/Lazy;", "oUtADv", "()LD6/MY3jR;", "paytmScanner", "Landroidx/lifecycle/ZKBAd;", "jac3rpKK", "m4NIP", "()Landroidx/lifecycle/ZKBAd;", "egwiL", "Z", "hasStartedScanning", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GU39Hcg extends net.one97.paytm.scannerV2.fastscan.GU39Hcg {

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public boolean hasStartedScanning;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy paytmScanner = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scannerV2.fastscan.scannerx.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GU39Hcg.fHcjTPEy();
        }
    });

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final Lazy isTorchOn = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scannerV2.fastscan.scannerx.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GU39Hcg.xpUQKT(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1994AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ QLaNltKD $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1994AAnYcst(GU39Hcg gU39Hcg, QLaNltKD qLaNltKD, Continuation<? super C1994AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
                this.$$this$launch = qLaNltKD;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1994AAnYcst c1994AAnYcst = new C1994AAnYcst(this.this$0, this.$$this$launch, continuation);
                c1994AAnYcst.L$0 = obj;
                return c1994AAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(MotionEvent motionEvent, Continuation<? super Unit> continuation) {
                return ((C1994AAnYcst) create(motionEvent, continuation)).invokeSuspend(Unit.INSTANCE);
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
                    if (this.this$0.iQdQxA() && this.this$0.oTNo2() != null) {
                        this.this$0.bPMWP(motionEvent);
                        return Unit.INSTANCE;
                    }
                    if (motionEvent.getPointerCount() > 1) {
                        if (!this.this$0.iQdQxA()) {
                            return Unit.INSTANCE;
                        }
                        this.this$0.mCGnzV2j(false);
                        GU39Hcg gU39Hcg = this.this$0;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            QeEV5ji qeEV5ji = (QeEV5ji) gU39Hcg.oUtADv().eszJ2B0a().rJCQt16().getValue();
                            Float fBoxFloat = qeEV5ji != null ? Boxing.boxFloat(qeEV5ji.aXYSYCVY()) : null;
                            QrScanSessionLogger.getInstance().getCameraZoomValue();
                            QeEV5ji qeEV5ji2 = (QeEV5ji) gU39Hcg.oUtADv().eszJ2B0a().rJCQt16().getValue();
                            if (qeEV5ji2 != null) {
                                Boxing.boxFloat(qeEV5ji2.zDWsfFRp());
                            }
                            if (fBoxFloat != null) {
                                float fFloatValue = fBoxFloat.floatValue() * 100;
                                QeEV5ji qeEV5ji3 = (QeEV5ji) gU39Hcg.oUtADv().eszJ2B0a().rJCQt16().getValue();
                                if (qeEV5ji3 != null) {
                                    float fZDWsfFRp = qeEV5ji3.zDWsfFRp();
                                    Am.RFQ3AA8 rfq3aa8DtqdTx = gU39Hcg.dtqdTx();
                                    if (rfq3aa8DtqdTx != null) {
                                        rfq3aa8DtqdTx.eLbhX59K(new Am.GU39Hcg(fZDWsfFRp, fFloatValue));
                                    }
                                }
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
                    this.this$0.mCGnzV2j(true);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invokeSuspend$lambda$0(GU39Hcg gU39Hcg, JmXmcSi jmXmcSi, View view, MotionEvent motionEvent) {
                AliKj1I aliKj1IOsx7Pl0E;
                Objects.toString(motionEvent);
                Am.RFQ3AA8 rfq3aa8DtqdTx = gU39Hcg.dtqdTx();
                if (rfq3aa8DtqdTx != null && (aliKj1IOsx7Pl0E = rfq3aa8DtqdTx.osx7Pl0E()) != null) {
                    Intrinsics.checkNotNull(motionEvent);
                    aliKj1IOsx7Pl0E.eLbhX59K(motionEvent);
                }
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
                    PreviewView previewViewK3ZBqHt3 = this.this$0.k3ZBqHt3();
                    if (previewViewK3ZBqHt3 != null) {
                        final GU39Hcg gU39Hcg = this.this$0;
                        previewViewK3ZBqHt3.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.scannerV2.fastscan.scannerx.HicDZW
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                return GU39Hcg.AAnYcst.MY3jR.invokeSuspend$lambda$0(gU39Hcg, jmXmcSi, view, motionEvent);
                            }
                        });
                    }
                    Function0 function0 = new Function0() { // from class: net.one97.paytm.scannerV2.fastscan.scannerx.JQAVH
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
            AAnYcst aAnYcst = GU39Hcg.this.new AAnYcst(continuation);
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
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = androidx.lifecycle.JQAVH.aXYSYCVY(Lx1jI.rjljd6i(new MY3jR(GU39Hcg.this, null)), GU39Hcg.this.getViewLifecycleOwner().getLifecycle(), null, 2, null);
                C1994AAnYcst c1994AAnYcst = new C1994AAnYcst(GU39Hcg.this, qLaNltKD, null);
                this.label = 1;
                if (Lx1jI.qLLw0g(hicDZWAXYSYCVY, c1994AAnYcst, this) == coroutine_suspended) {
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
    /* JADX INFO: loaded from: classes3.dex */
    public static final class LNd998w implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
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
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1995MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1996MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1996MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1995MY3jR.this.emit(null, this);
                }
            }

            public C1995MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1996MY3jR c1996MY3jR;
                if (continuation instanceof C1996MY3jR) {
                    c1996MY3jR = (C1996MY3jR) continuation;
                    int i10 = c1996MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1996MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1996MY3jR = new C1996MY3jR(continuation);
                    }
                } else {
                    c1996MY3jR = new C1996MY3jR(continuation);
                }
                Object obj2 = c1996MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1996MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    com.paytm.scannerx.camera.MY3jR mY3jR = (com.paytm.scannerx.camera.MY3jR) obj;
                    if ((mY3jR instanceof com.paytm.scannerx.camera.MY3jR.LNd998w) || (mY3jR instanceof com.paytm.scannerx.camera.MY3jR.C1196MY3jR)) {
                        c1996MY3jR.label = 1;
                        if (jqavh.emit(obj, c1996MY3jR) == coroutine_suspended) {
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
            Object objCollect = this.njNibPNp.collect(new C1995MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Am.MY3jR, Unit> $onQrFound;
        final /* synthetic */ Function0<Unit> $onQrNotFound;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Uri uri, Function1<? super Am.MY3jR, Unit> function1, Function0<Unit> function0, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$onQrFound = function1;
            this.$onQrNotFound = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new N1vNRFSd(this.$uri, this.$onQrFound, this.$onQrNotFound, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            net.one97.paytm.scannerV2.fastscan.Lx1jI lx1jII8UtiT;
            net.one97.paytm.scannerV2.fastscan.Lx1jI lx1jII8UtiT2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    D6.MY3jR mY3jROUtADv = GU39Hcg.this.oUtADv();
                    Uri uri = this.$uri;
                    M6.LNd998w.RFQ3AA8 rfq3aa8L67YuttP = GU39Hcg.this.l67YuttP();
                    this.label = 1;
                    obj = mY3jROUtADv.aXYSYCVY(uri, rfq3aa8L67YuttP, this);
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
                    Iterator it2 = lNd998w.aXYSYCVY().iterator();
                    while (it2.hasNext()) {
                        ((J6.MY3jR) it2.next()).aXYSYCVY();
                    }
                    ScannerXCoreScanViewModel scannerXCoreScanViewModel = (ScannerXCoreScanViewModel) GU39Hcg.this.zHXKq7();
                    if (scannerXCoreScanViewModel != null) {
                        scannerXCoreScanViewModel.pYrsb(lNd998w, false, this.$onQrFound, this.$onQrNotFound);
                    }
                } else {
                    this.$onQrNotFound.invoke();
                    ScannerXCoreScanViewModel scannerXCoreScanViewModel2 = (ScannerXCoreScanViewModel) GU39Hcg.this.zHXKq7();
                    if (scannerXCoreScanViewModel2 != null && (lx1jII8UtiT2 = scannerXCoreScanViewModel2.getRepository()) != null) {
                        lx1jII8UtiT2.wtGiK9b();
                    }
                }
            } catch (Throwable th2) {
                th2.getMessage();
                Ac.HicDZW.zDWsfFRp(th2);
                this.$onQrNotFound.invoke();
                ScannerXCoreScanViewModel scannerXCoreScanViewModel3 = (ScannerXCoreScanViewModel) GU39Hcg.this.zHXKq7();
                if (scannerXCoreScanViewModel3 != null && (lx1jII8UtiT = scannerXCoreScanViewModel3.getRepository()) != null) {
                    lx1jII8UtiT.wtGiK9b();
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
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39Hcg = GU39Hcg.this;
                this.label = 1;
                if (gU39Hcg.gqSXcI(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GU39Hcg.this.oc8Tbfa();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
                public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg$W7Cnq5$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1997MY3jR implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                    /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg$W7Cnq5$MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                    public static final class C1998MY3jR extends ContinuationImpl {
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public C1998MY3jR(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C1997MY3jR.this.emit(null, this);
                        }
                    }

                    public C1997MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                        this.njNibPNp = jqavh;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public final Object emit(Object obj, Continuation continuation) {
                        C1998MY3jR c1998MY3jR;
                        if (continuation instanceof C1998MY3jR) {
                            c1998MY3jR = (C1998MY3jR) continuation;
                            int i10 = c1998MY3jR.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c1998MY3jR.label = i10 - Integer.MIN_VALUE;
                            } else {
                                c1998MY3jR = new C1998MY3jR(continuation);
                            }
                        } else {
                            c1998MY3jR = new C1998MY3jR(continuation);
                        }
                        Object obj2 = c1998MY3jR.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i11 = c1998MY3jR.label;
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                            if (obj instanceof com.paytm.scannerx.camera.MY3jR.RFQ3AA8) {
                                c1998MY3jR.label = 1;
                                if (jqavh.emit(obj, c1998MY3jR) == coroutine_suspended) {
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
                    Object objCollect = this.njNibPNp.collect(new C1997MY3jR(jqavh), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1999MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public static final C1999MY3jR njNibPNp = new C1999MY3jR();

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(QeEV5ji qeEV5ji, Continuation continuation) {
                    qeEV5ji.zDWsfFRp();
                    QrScanSessionLogger.getInstance().setZoomCameraX(qeEV5ji.zDWsfFRp());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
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
                    net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg r5 = r4.this$0
                    D6.MY3jR r5 = net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg.hYBrF(r5)
                    com.paytm.scannerx.camera.RFQ3AA8 r5 = r5.eszJ2B0a()
                    kotlinx.coroutines.flow.CWlPQz9u r5 = r5.uTIfLNK0()
                    net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg$W7Cnq5$MY3jR$AAnYcst r1 = new net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg$W7Cnq5$MY3jR$AAnYcst
                    r1.<init>(r5)
                    r4.label = r3
                    java.lang.Object r5 = kotlinx.coroutines.flow.Lx1jI.mK94T(r1, r4)
                    if (r5 != r0) goto L3d
                    goto L5d
                L3d:
                    net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg r5 = r4.this$0
                    D6.MY3jR r5 = net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg.hYBrF(r5)
                    com.paytm.scannerx.camera.RFQ3AA8 r5 = r5.eszJ2B0a()
                    androidx.lifecycle.ZKBAd r5 = r5.rJCQt16()
                    kotlinx.coroutines.flow.HicDZW r5 = androidx.lifecycle.Bv3FS.eszJ2B0a(r5)
                    kotlinx.coroutines.flow.HicDZW r5 = kotlinx.coroutines.flow.Lx1jI.eImdmIyv(r5)
                    net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg$W7Cnq5$MY3jR$MY3jR r1 = net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg.W7Cnq5.MY3jR.C1999MY3jR.njNibPNp
                    r4.label = r2
                    java.lang.Object r5 = r5.collect(r1, r4)
                    if (r5 != r0) goto L5e
                L5d:
                    return r0
                L5e:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg.W7Cnq5.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39Hcg = GU39Hcg.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.RESUMED;
                MY3jR mY3jR = new MY3jR(gU39Hcg, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(gU39Hcg, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg$XbU7b$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C2000MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C2000MY3jR(Continuation continuation) {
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
                    C2000MY3jR c2000MY3jR;
                    if (continuation instanceof C2000MY3jR) {
                        c2000MY3jR = (C2000MY3jR) continuation;
                        int i10 = c2000MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c2000MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c2000MY3jR = new C2000MY3jR(continuation);
                        }
                    } else {
                        c2000MY3jR = new C2000MY3jR(continuation);
                    }
                    Object obj2 = c2000MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c2000MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        if (obj instanceof com.paytm.scannerx.camera.MY3jR.C1196MY3jR) {
                            c2000MY3jR.label = 1;
                            if (jqavh.emit(obj, c2000MY3jR) == coroutine_suspended) {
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
                com.paytm.scannerx.camera.MY3jR mY3jR = (com.paytm.scannerx.camera.MY3jR) this.L$0;
                Objects.toString(mY3jR);
                Objects.toString(mY3jR);
                return Unit.INSTANCE;
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AAnYcst aAnYcst = new AAnYcst(Lx1jI.rrOpSI(GU39Hcg.this.oUtADv().eszJ2B0a().uTIfLNK0(), new MY3jR(null)));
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
                GU39Hcg gU39Hcg = GU39Hcg.this;
                th2.toString();
                gU39Hcg.zqnm7T();
                gU39Hcg.egPsQi(th2);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void bdisc7a(PreviewView previewView, GU39Hcg gU39Hcg) {
        gU39Hcg.oUtADv().osx7Pl0E(previewView.getWidth(), previewView.getHeight());
    }

    public static final D6.MY3jR fHcjTPEy() {
        return D6.MY3jR.eszJ2B0a.eszJ2B0a();
    }

    public static final Unit fXhhr6w(GU39Hcg gU39Hcg, Boolean bool) {
        Am.RFQ3AA8 rfq3aa8DtqdTx = gU39Hcg.dtqdTx();
        if (rfq3aa8DtqdTx != null) {
            Intrinsics.checkNotNull(bool);
            rfq3aa8DtqdTx.dUI84(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static final Unit gVPJ4(GU39Hcg gU39Hcg, Boolean bool) {
        Am.N1vNRFSd n1vNRFSdHk3cm;
        Boolean boolOsx7Pl0E;
        ScannerXCoreScanViewModel scannerXCoreScanViewModel = (ScannerXCoreScanViewModel) gU39Hcg.zHXKq7();
        if (scannerXCoreScanViewModel != null && (n1vNRFSdHk3cm = scannerXCoreScanViewModel.getScanConfigData()) != null && (boolOsx7Pl0E = n1vNRFSdHk3cm.osx7Pl0E()) != null) {
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.rjljd6i(boolOsx7Pl0E.booleanValue());
        }
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.ivfTYNl();
        return Unit.INSTANCE;
    }

    public static final Unit uwVTjyq(PreviewView.XbU7b xbU7b) {
        Objects.toString(xbU7b);
        PreviewView.XbU7b xbU7b2 = PreviewView.XbU7b.IDLE;
        return Unit.INSTANCE;
    }

    public static final ZKBAd xpUQKT(GU39Hcg gU39Hcg) {
        return gU39Hcg.oUtADv().eszJ2B0a().rtsRj();
    }

    public static final Unit yhHcx(GU39Hcg gU39Hcg, I1KGSb0S i1KGSb0S) {
        return Unit.INSTANCE;
    }

    public final void aDOYv() {
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new XbU7b(null), 3, null);
        RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner2), null, null, new W7Cnq5(null), 3, null);
    }

    public final Object aI4k8() {
        Object objZDWsfFRp;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (oUtADv().eszJ2B0a().uTIfLNK0().getValue() instanceof com.paytm.scannerx.camera.MY3jR.LNd998w) {
                oc8Tbfa();
                objZDWsfFRp = Unit.INSTANCE;
            } else {
                RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                objZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(null), 3, null);
            }
            return Result.m429constructorimpl(objZDWsfFRp);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    @Override // Om.MY3jR
    public void bsO5Vo(boolean isTorchOn) {
        oUtADv().eszJ2B0a().qLLw0g(isTorchOn);
    }

    public final void gQPRgpV() {
        ZKBAd previewStreamState;
        PreviewView previewViewK3ZBqHt3 = k3ZBqHt3();
        if (previewViewK3ZBqHt3 == null || (previewStreamState = previewViewK3ZBqHt3.getPreviewStreamState()) == null) {
            return;
        }
        previewStreamState.observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.scannerx.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.uwVTjyq((PreviewView.XbU7b) obj);
            }
        }));
    }

    public final Object gqSXcI(Continuation continuation) {
        return Lx1jI.mK94T(Lx1jI.yxejkub(new MY3jR(oUtADv().eszJ2B0a().uTIfLNK0()), 500L), continuation);
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w
    public void hTBFqFPh() {
        super.hTBFqFPh();
        if (!this.hasStartedScanning) {
            this.hasStartedScanning = true;
            aI4k8();
        }
        ScannerXCoreScanViewModel scannerXCoreScanViewModel = (ScannerXCoreScanViewModel) zHXKq7();
        if (scannerXCoreScanViewModel != null) {
            scannerXCoreScanViewModel.xaBTL6e();
        }
    }

    public final void hjl7J() {
        m4NIP().observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.scannerx.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.fXhhr6w(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    @Override // Am.LNd998w
    public void jAMNa31d(Uri uri, Function1 onQrFound, Function0 onQrNotFound) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(onQrFound, "onQrFound");
        Intrinsics.checkNotNullParameter(onQrNotFound, "onQrNotFound");
        Objects.toString(uri);
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new N1vNRFSd(uri, onQrFound, onQrNotFound, null), 3, null);
    }

    public final PreviewView k3ZBqHt3() {
        CameraPreviewView cameraPreviewView;
        FragmentScannerV2Binding fragmentScannerV2BindingRVUZ0kT = rVUZ0kT();
        if (fragmentScannerV2BindingRVUZ0kT == null || (cameraPreviewView = fragmentScannerV2BindingRVUZ0kT.scannerV2Preview) == null) {
            return null;
        }
        return cameraPreviewView.aXYSYCVY(this);
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w
    public void kNsovV(boolean enable) {
        oUtADv().eszJ2B0a().eImdmIyv(enable && oTNo2() == null);
    }

    @Override // Om.MY3jR
    public void kZTVc() {
        Im.RFQ3AA8.eszJ2B0a.zPJpxWz(l67YuttP());
    }

    public final ZKBAd m4NIP() {
        return (ZKBAd) this.isTorchOn.getValue();
    }

    public final D6.MY3jR oUtADv() {
        return (D6.MY3jR) this.paytmScanner.getValue();
    }

    public final void oc8Tbfa() {
        PreviewView previewViewK3ZBqHt3 = k3ZBqHt3();
        if (previewViewK3ZBqHt3 != null) {
            ScannerXCoreScanViewModel scannerXCoreScanViewModel = (ScannerXCoreScanViewModel) zHXKq7();
            if (scannerXCoreScanViewModel != null) {
                scannerXCoreScanViewModel.xaBTL6e();
            }
            D6.MY3jR mY3jROUtADv = oUtADv();
            RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            mY3jROUtADv.dUI84(viewLifecycleOwner, previewViewK3ZBqHt3);
            Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.TRUE);
        }
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        D6.MY3jR.C0028MY3jR c0028MY3jR = D6.MY3jR.eszJ2B0a;
        net.one97.paytm.scanner.utils.O5Z56VT6 o5z56vt6 = net.one97.paytm.scanner.utils.O5Z56VT6.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        c0028MY3jR.aXYSYCVY(o5z56vt6.q1ORKN(applicationContext));
        hKDYFgjB((BaseCoreScanViewModel) new KpPYc30(this).eszJ2B0a(ScannerXCoreScanViewModel.class));
        b2Rm3GCi();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, Am.LNd998w
    public void onBackPressed() {
        EY5bX onBackPressedDispatcher;
        super.onBackPressed();
        aIDER(null);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.q1ORKN();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E("ScannerXScanFragment_onCreate");
        super.onCreate(savedInstanceState);
        traceOsx7Pl0E.stop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AfGFIA afGFIAVY04b;
        ScannerXCoreScanViewModel scannerXCoreScanViewModel = (ScannerXCoreScanViewModel) zHXKq7();
        if (scannerXCoreScanViewModel != null && (afGFIAVY04b = scannerXCoreScanViewModel.getQrOperationsLiveData()) != null) {
            afGFIAVY04b.removeObserver(new LNd998w(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.scannerx.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GU39Hcg.yhHcx(this.njNibPNp, (I1KGSb0S) obj);
                }
            }));
        }
        LksRT6.eszJ2B0a.aXYSYCVY(false);
        super.onDestroy();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.hasStartedScanning = false;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        bbm3Ae8Q();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.FALSE);
    }

    @Override // Am.LNd998w
    public void onPermissionGranted() {
        rVUZ0kT();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, androidx.fragment.app.Fragment
    public void onResume() {
        AfGFIA afGFIAFxjjp3L;
        Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E("ScannerXScanFragmentV2_onResume");
        super.onResume();
        ScannerXCoreScanViewModel scannerXCoreScanViewModel = (ScannerXCoreScanViewModel) zHXKq7();
        if (scannerXCoreScanViewModel != null && (afGFIAFxjjp3L = scannerXCoreScanViewModel.getTorchTurnedOnAutomaticallyDueToLowLight()) != null) {
            afGFIAFxjjp3L.removeObservers(getViewLifecycleOwner());
            afGFIAFxjjp3L.observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.scannerx.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GU39Hcg.gVPJ4(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        ScannerXCoreScanViewModel scannerXCoreScanViewModel2 = (ScannerXCoreScanViewModel) zHXKq7();
        if (scannerXCoreScanViewModel2 != null) {
            scannerXCoreScanViewModel2.xaBTL6e();
        }
        Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.TRUE);
        traceOsx7Pl0E.stop();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        net.one97.paytm.scannerV2.fastscan.Lx1jI lx1jII8UtiT;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        kZTVc();
        QrScanSessionLogger.getInstance().startCameraPreview();
        ScannerXCoreScanViewModel scannerXCoreScanViewModel = (ScannerXCoreScanViewModel) zHXKq7();
        if (scannerXCoreScanViewModel != null && (lx1jII8UtiT = scannerXCoreScanViewModel.getRepository()) != null) {
            lx1jII8UtiT.ydGaB1bU(System.currentTimeMillis());
        }
        ot8ywK();
        hjl7J();
        aDOYv();
        gQPRgpV();
        final PreviewView previewViewK3ZBqHt3 = k3ZBqHt3();
        if (previewViewK3ZBqHt3 != null) {
            previewViewK3ZBqHt3.post(new Runnable() { // from class: net.one97.paytm.scannerV2.fastscan.scannerx.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    GU39Hcg.bdisc7a(previewViewK3ZBqHt3, this);
                }
            });
        }
    }

    public final void ot8ywK() {
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new AAnYcst(null), 3, null);
    }

    public void pI1P8L2() {
        oUtADv().eszJ2B0a().qLLw0g(false);
        try {
            Result.Companion companion = Result.INSTANCE;
            oUtADv().eLbhX59K();
            PreviewView previewView = (PreviewView) verQq();
            if (previewView != null) {
                previewView.setController(null);
            }
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        this.hasStartedScanning = false;
    }

    @Override // Am.LNd998w
    public void qfNLGfG() {
        Am.N1vNRFSd n1vNRFSdHk3cm;
        Boolean boolOsx7Pl0E;
        if (isResumed() && ((ScannerXCoreScanViewModel) zHXKq7()) != null) {
            Boolean bool = (Boolean) m4NIP().getValue();
            boolean z10 = !(bool != null ? bool.booleanValue() : false);
            oUtADv().eszJ2B0a().qLLw0g(z10);
            ScannerXCoreScanViewModel scannerXCoreScanViewModel = (ScannerXCoreScanViewModel) zHXKq7();
            if (scannerXCoreScanViewModel == null || (n1vNRFSdHk3cm = scannerXCoreScanViewModel.getScanConfigData()) == null || (boolOsx7Pl0E = n1vNRFSdHk3cm.osx7Pl0E()) == null) {
                return;
            }
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.zPJpxWz(z10, boolOsx7Pl0E.booleanValue());
        }
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w
    /* JADX INFO: renamed from: qxaeMne0, reason: merged with bridge method [inline-methods] */
    public PreviewView aDAs2Wj() {
        return k3ZBqHt3();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, Am.LNd998w
    public void sTQ00MK(float ratio) {
        ZKBAd zKBAdUYRSwDm;
        AXWzg4r aXWzg4rYxejkub = oUtADv().eszJ2B0a().yxejkub();
        QeEV5ji qeEV5ji = (aXWzg4rYxejkub == null || (zKBAdUYRSwDm = aXWzg4rYxejkub.uYRSwDm()) == null) ? null : (QeEV5ji) zKBAdUYRSwDm.getValue();
        if (qeEV5ji == null) {
            return;
        }
        float fCoerceIn = RangesKt.coerceIn(ratio, qeEV5ji.eLbhX59K(), qeEV5ji.eszJ2B0a());
        gPR8wSDL(fCoerceIn);
        oUtADv().eszJ2B0a().mK94T(new M6.MY3jR.RFQ3AA8.C0120MY3jR(fCoerceIn));
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, Am.LNd998w
    public void tsmgBj0M(boolean enable) {
        super.tsmgBj0M(enable);
        kNsovV(enable);
    }

    @Override // Am.LNd998w
    public void vvJ24K() {
        yuVF0a(true);
        zLvhw();
        aIDER(null);
        l9JoL();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w
    public float y2LsG() {
        ZKBAd zKBAdUYRSwDm;
        QeEV5ji qeEV5ji;
        AXWzg4r aXWzg4rYxejkub = oUtADv().eszJ2B0a().yxejkub();
        return (aXWzg4rYxejkub == null || (zKBAdUYRSwDm = aXWzg4rYxejkub.uYRSwDm()) == null || (qeEV5ji = (QeEV5ji) zKBAdUYRSwDm.getValue()) == null) ? super.y2LsG() : qeEV5ji.eszJ2B0a();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w
    public void zLvhw() {
        try {
            Result.Companion companion = Result.INSTANCE;
            oUtADv().eLbhX59K();
            PreviewView previewViewK3ZBqHt3 = k3ZBqHt3();
            Unit unit = null;
            if (previewViewK3ZBqHt3 != null) {
                previewViewK3ZBqHt3.setController(null);
            }
            Am.RFQ3AA8 rfq3aa8DtqdTx = dtqdTx();
            if (rfq3aa8DtqdTx != null) {
                rfq3aa8DtqdTx.oZ7qYn();
                unit = Unit.INSTANCE;
            }
            Result.m429constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        super.zLvhw();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w
    public void zqnm7T() {
        super.zqnm7T();
        pI1P8L2();
    }

    @Override // Am.LNd998w
    public void r5PETn() {
    }

    public final void mCGnzV2j(boolean closable) {
    }
}
