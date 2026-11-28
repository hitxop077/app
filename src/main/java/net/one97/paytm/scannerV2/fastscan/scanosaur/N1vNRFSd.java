package net.one97.paytm.scannerV2.fastscan.scanosaur;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import androidx.activity.EY5bX;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.YcaGN;
import com.paytm.scanosaur.camera.view.CameraPreviewView;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.scanner.fastscan.I1KGSb0S;
import net.one97.paytm.scanner.fastscan.LksRT6;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scannerV2.fastscan.BaseCoreScanViewModel;
import net.one97.paytm.scannpay.databinding.FragmentScannerV2Binding;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ^2\u00020\u0001:\u0001_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J!\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020)H\u0016¢\u0006\u0004\b.\u0010,J\u0017\u0010/\u001a\u00020\u00042\u0006\u0010-\u001a\u00020)H\u0014¢\u0006\u0004\b/\u0010,J\u0017\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u0010\u0003J9\u0010<\u001a\u00020\u00042\u0006\u00106\u001a\u0002052\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u0004072\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\u0004H\u0016¢\u0006\u0004\bC\u0010\u0003J\u0011\u0010D\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bD\u0010\u0013R\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0016\u0010Y\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010LR\u0016\u0010[\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010LR\u0016\u0010]\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010P¨\u0006`"}, d2 = {"Lnet/one97/paytm/scannerV2/fastscan/scanosaur/N1vNRFSd;", "Lnet/one97/paytm/scannerV2/fastscan/Bv3FS;", "<init>", "()V", "", "bdisc7a", "ot8ywK", "oc8Tbfa", "m4NIP", "gqSXcI", "LT6/MY3jR;", "ag50RLn1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mCGnzV2j", "qxaeMne0", "gVPJ4", "aI4k8", "Lcom/paytm/scanosaur/camera/view/CameraPreviewView;", "pI1P8L2", "()Lcom/paytm/scanosaur/camera/view/CameraPreviewView;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "kZTVc", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "fHcjTPEy", "hTBFqFPh", "onPause", "onResume", "onDestroyView", "onDestroy", "qfNLGfG", "onPermissionGranted", "r5PETn", "vvJ24K", "zLvhw", "zqnm7T", "", "isTorchOn", "bsO5Vo", "(Z)V", "enable", "tsmgBj0M", "kNsovV", "", "ratio", "sTQ00MK", "(F)V", "onBackPressed", "Landroid/net/Uri;", "uri", "Lkotlin/Function1;", "LAm/MY3jR;", "onQrFound", "Lkotlin/Function0;", "onQrNotFound", "jAMNa31d", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "s6YWl", "oUtADv", "LR6/AAnYcst;", "unpHX", "Lkotlin/Lazy;", "k3ZBqHt3", "()LR6/AAnYcst;", "paytmScanner", "jac3rpKK", "Z", "hasStartedScanning", "", "egwiL", "J", "mySessionId", "Lkotlinx/coroutines/IDClkQ0;", "hPPIn", "Lkotlinx/coroutines/IDClkQ0;", "restartWhenClosedJob", "tEbMphw", "boundarySetupJob", "vzUOf", "isPreviewFrozen", "tsE7SX", "hasBeenPaused", "rNBr2J6", "perfSessionStart", "gWHlGdCk", "MY3jR", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends net.one97.paytm.scannerV2.fastscan.Bv3FS {
    public static volatile long mmRtg;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public long mySessionId;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public IDClkQ0 restartWhenClosedJob;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean hasStartedScanning;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public long perfSessionStart;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public IDClkQ0 boundarySetupJob;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public boolean hasBeenPaused;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy paytmScanner = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scannerV2.fastscan.scanosaur.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.yhHcx();
        }
    });

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public boolean isPreviewFrozen;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scanosaur.N1vNRFSd$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C2001MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C2001MY3jR(Continuation continuation) {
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
                C2001MY3jR c2001MY3jR;
                if (continuation instanceof C2001MY3jR) {
                    c2001MY3jR = (C2001MY3jR) continuation;
                    int i10 = c2001MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c2001MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c2001MY3jR = new C2001MY3jR(continuation);
                    }
                } else {
                    c2001MY3jR = new C2001MY3jR(continuation);
                }
                Object obj2 = c2001MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c2001MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    T6.MY3jR mY3jR = (T6.MY3jR) obj;
                    if ((mY3jR instanceof T6.MY3jR.XbU7b) || (mY3jR instanceof T6.MY3jR.AAnYcst) || (mY3jR instanceof T6.MY3jR.C0189MY3jR)) {
                        c2001MY3jR.label = 1;
                        if (jqavh.emit(obj, c2001MY3jR) == coroutine_suspended) {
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
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Bv3FS bv3FS = N1vNRFSd.this.new Bv3FS(continuation);
            bv3FS.L$0 = obj;
            return bv3FS;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(T6.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CameraPreviewView cameraPreviewViewPI1P8L2;
            ScanosaurCoreScanViewModel scanosaurCoreScanViewModel;
            net.one97.paytm.scannerV2.fastscan.Lx1jI lx1jII8UtiT;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((T6.AAnYcst) this.L$0) == T6.AAnYcst.STREAMING) {
                if (N1vNRFSd.this.perfSessionStart > 0) {
                    System.currentTimeMillis();
                    long unused = N1vNRFSd.this.perfSessionStart;
                }
                if (N1vNRFSd.this.k3ZBqHt3().ivfTYNl() && (cameraPreviewViewPI1P8L2 = N1vNRFSd.this.pI1P8L2()) != null) {
                    N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                    int measuredWidth = cameraPreviewViewPI1P8L2.getMeasuredWidth();
                    int measuredHeight = cameraPreviewViewPI1P8L2.getMeasuredHeight();
                    if (measuredWidth > 0 && measuredHeight > 0 && (scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) n1vNRFSd.zHXKq7()) != null && (lx1jII8UtiT = scanosaurCoreScanViewModel.getRepository()) != null) {
                        lx1jII8UtiT.m7KrVcu(measuredWidth, measuredHeight);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(N1vNRFSd n1vNRFSd, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = n1vNRFSd;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$2$lambda$1(final CameraPreviewView cameraPreviewView, final Size size, final N1vNRFSd n1vNRFSd, final SurfaceView surfaceView) {
                cameraPreviewView.post(new Runnable() { // from class: net.one97.paytm.scannerV2.fastscan.scanosaur.GU39Hcg
                    @Override // java.lang.Runnable
                    public final void run() {
                        N1vNRFSd.GU39Hcg.MY3jR.invokeSuspend$lambda$2$lambda$1$lambda$0(surfaceView, size, cameraPreviewView, n1vNRFSd);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$2$lambda$1$lambda$0(SurfaceView surfaceView, Size size, CameraPreviewView cameraPreviewView, N1vNRFSd n1vNRFSd) {
                net.one97.paytm.scannerV2.fastscan.Lx1jI lx1jII8UtiT;
                int measuredWidth = surfaceView.getMeasuredWidth();
                int measuredHeight = surfaceView.getMeasuredHeight();
                size.getWidth();
                size.getHeight();
                cameraPreviewView.getWidth();
                cameraPreviewView.getHeight();
                if (measuredWidth <= 0 || measuredHeight <= 0) {
                    return;
                }
                ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) n1vNRFSd.zHXKq7();
                if (scanosaurCoreScanViewModel != null && (lx1jII8UtiT = scanosaurCoreScanViewModel.getRepository()) != null) {
                    lx1jII8UtiT.m7KrVcu(measuredWidth, measuredHeight);
                }
                if (n1vNRFSd.perfSessionStart > 0) {
                    System.currentTimeMillis();
                    long unused = n1vNRFSd.perfSessionStart;
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (this.this$0.perfSessionStart > 0) {
                            System.currentTimeMillis();
                            long unused = this.this$0.perfSessionStart;
                        }
                        kotlinx.coroutines.flow.HicDZW hicDZWEImdmIyv = kotlinx.coroutines.flow.Lx1jI.eImdmIyv(R6.AAnYcst.eszJ2B0a.eszJ2B0a().eszJ2B0a().eTQUrp());
                        this.label = 1;
                        obj = kotlinx.coroutines.flow.Lx1jI.mK94T(hicDZWEImdmIyv, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    final Size size = (Size) obj;
                    if (this.this$0.perfSessionStart > 0) {
                        size.getWidth();
                        size.getHeight();
                        System.currentTimeMillis();
                        long unused2 = this.this$0.perfSessionStart;
                    }
                    final CameraPreviewView cameraPreviewViewPI1P8L2 = this.this$0.pI1P8L2();
                    if (cameraPreviewViewPI1P8L2 != null) {
                        final N1vNRFSd n1vNRFSd = this.this$0;
                        cameraPreviewViewPI1P8L2.rjljd6i(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.scanosaur.HicDZW
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return N1vNRFSd.GU39Hcg.MY3jR.invokeSuspend$lambda$2$lambda$1(cameraPreviewViewPI1P8L2, size, n1vNRFSd, (SurfaceView) obj2);
                            }
                        });
                    }
                } catch (Exception e10) {
                    if (!(e10 instanceof CancellationException)) {
                        e10.getMessage();
                        Ac.HicDZW.zDWsfFRp(e10);
                    }
                }
                return Unit.INSTANCE;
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
            return N1vNRFSd.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                RkdvoZ viewLifecycleOwner = N1vNRFSd.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.RESUMED;
                MY3jR mY3jR = new MY3jR(N1vNRFSd.this, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(viewLifecycleOwner, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scanosaur.N1vNRFSd$HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C2002MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scanosaur.N1vNRFSd$HicDZW$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C2003MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C2003MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C2002MY3jR.this.emit(null, this);
                    }
                }

                public C2002MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C2003MY3jR c2003MY3jR;
                    if (continuation instanceof C2003MY3jR) {
                        c2003MY3jR = (C2003MY3jR) continuation;
                        int i10 = c2003MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c2003MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c2003MY3jR = new C2003MY3jR(continuation);
                        }
                    } else {
                        c2003MY3jR = new C2003MY3jR(continuation);
                    }
                    Object obj2 = c2003MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c2003MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        if (obj instanceof T6.MY3jR.AAnYcst) {
                            c2003MY3jR.label = 1;
                            if (jqavh.emit(obj, c2003MY3jR) == coroutine_suspended) {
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
                Object objCollect = this.njNibPNp.collect(new C2002MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = new MY3jR(N1vNRFSd.this.k3ZBqHt3().eszJ2B0a().gA0EO());
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.mK94T(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!N1vNRFSd.this.isResumed()) {
                return Unit.INSTANCE;
            }
            N1vNRFSd.this.fHcjTPEy();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scanosaur.N1vNRFSd$JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C2004MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scanosaur.N1vNRFSd$JQAVH$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C2005MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C2005MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C2004MY3jR.this.emit(null, this);
                    }
                }

                public C2004MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C2005MY3jR c2005MY3jR;
                    if (continuation instanceof C2005MY3jR) {
                        c2005MY3jR = (C2005MY3jR) continuation;
                        int i10 = c2005MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c2005MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c2005MY3jR = new C2005MY3jR(continuation);
                        }
                    } else {
                        c2005MY3jR = new C2005MY3jR(continuation);
                    }
                    Object obj2 = c2005MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c2005MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        if (obj instanceof T6.MY3jR.C0189MY3jR) {
                            c2005MY3jR.label = 1;
                            if (jqavh.emit(obj, c2005MY3jR) == coroutine_suspended) {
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
                Object objCollect = this.njNibPNp.collect(new C2004MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = new MY3jR(N1vNRFSd.this.k3ZBqHt3().eszJ2B0a().gA0EO());
                this.label = 1;
                obj = kotlinx.coroutines.flow.Lx1jI.mK94T(mY3jR, this);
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
                N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                n1vNRFSd.zqnm7T();
                n1vNRFSd.egPsQi(thEszJ2B0a);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                this.label = 1;
                if (n1vNRFSd.ag50RLn1(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            N1vNRFSd.this.fHcjTPEy();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scanosaur.N1vNRFSd$Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C2006MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public static final C2006MY3jR njNibPNp = new C2006MY3jR();

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(T6.RFQ3AA8 rfq3aa8, Continuation continuation) {
                    rfq3aa8.aXYSYCVY();
                    QrScanSessionLogger.getInstance().setZoomCameraX(rfq3aa8.aXYSYCVY());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(N1vNRFSd n1vNRFSd, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = n1vNRFSd;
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
                    CWlPQz9u cWlPQz9uFk0tr = this.this$0.k3ZBqHt3().eszJ2B0a().fk0tr();
                    C2006MY3jR c2006MY3jR = C2006MY3jR.njNibPNp;
                    this.label = 1;
                    if (cWlPQz9uFk0tr.collect(c2006MY3jR, this) == coroutine_suspended) {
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

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.RESUMED;
                MY3jR mY3jR = new MY3jR(n1vNRFSd, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(n1vNRFSd, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.scanosaur.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2007N1vNRFSd extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public C2007N1vNRFSd(Continuation<? super C2007N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2007N1vNRFSd c2007N1vNRFSd = N1vNRFSd.this.new C2007N1vNRFSd(continuation);
            c2007N1vNRFSd.Z$0 = ((Boolean) obj).booleanValue();
            return c2007N1vNRFSd;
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
            Am.RFQ3AA8 rfq3aa8DtqdTx = N1vNRFSd.this.dtqdTx();
            if (rfq3aa8DtqdTx != null) {
                rfq3aa8DtqdTx.dUI84(z10);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
            return ((C2007N1vNRFSd) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ QLaNltKD $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(N1vNRFSd n1vNRFSd, QLaNltKD qLaNltKD, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = n1vNRFSd;
                this.$$this$launch = qLaNltKD;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.this$0, this.$$this$launch, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(MotionEvent motionEvent, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(motionEvent, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM429constructorimpl;
                Unit unit;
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
                        N1vNRFSd n1vNRFSd = this.this$0;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            T6.RFQ3AA8 rfq3aa8 = (T6.RFQ3AA8) n1vNRFSd.k3ZBqHt3().eszJ2B0a().fk0tr().getValue();
                            rfq3aa8.aXYSYCVY();
                            rfq3aa8.eszJ2B0a();
                            QrScanSessionLogger.getInstance().getCameraZoomValue();
                            ((T6.RFQ3AA8) n1vNRFSd.k3ZBqHt3().eszJ2B0a().fk0tr().getValue()).aXYSYCVY();
                            Am.RFQ3AA8 rfq3aa8DtqdTx = n1vNRFSd.dtqdTx();
                            if (rfq3aa8DtqdTx != null) {
                                rfq3aa8DtqdTx.eLbhX59K(new Am.GU39Hcg(((T6.RFQ3AA8) n1vNRFSd.k3ZBqHt3().eszJ2B0a().fk0tr().getValue()).aXYSYCVY(), rfq3aa8.eszJ2B0a()));
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            objM429constructorimpl = Result.m429constructorimpl(unit);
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
                if (this.this$0.getActivity() != null) {
                    kotlinx.coroutines.YcaGN.rjljd6i(this.$$this$launch);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(N1vNRFSd n1vNRFSd, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = n1vNRFSd;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invokeSuspend$lambda$0(N1vNRFSd n1vNRFSd, JmXmcSi jmXmcSi, View view, MotionEvent motionEvent) {
                AliKj1I aliKj1IOsx7Pl0E;
                Objects.toString(motionEvent);
                Am.RFQ3AA8 rfq3aa8DtqdTx = n1vNRFSd.dtqdTx();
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
                    CameraPreviewView cameraPreviewViewPI1P8L2 = this.this$0.pI1P8L2();
                    if (cameraPreviewViewPI1P8L2 != null) {
                        final N1vNRFSd n1vNRFSd = this.this$0;
                        cameraPreviewViewPI1P8L2.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.scannerV2.fastscan.scanosaur.XbU7b
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                return N1vNRFSd.RFQ3AA8.MY3jR.invokeSuspend$lambda$0(n1vNRFSd, jmXmcSi, view, motionEvent);
                            }
                        });
                    }
                    Function0 function0 = new Function0() { // from class: net.one97.paytm.scannerV2.fastscan.scanosaur.W7Cnq5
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

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = N1vNRFSd.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = androidx.lifecycle.JQAVH.aXYSYCVY(kotlinx.coroutines.flow.Lx1jI.rjljd6i(new MY3jR(N1vNRFSd.this, null)), N1vNRFSd.this.getViewLifecycleOwner().getLifecycle(), null, 2, null);
                AAnYcst aAnYcst = new AAnYcst(N1vNRFSd.this, qLaNltKD, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWAXYSYCVY, aAnYcst, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Am.MY3jR, Unit> $onQrFound;
        final /* synthetic */ Function0<Unit> $onQrNotFound;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public W7Cnq5(Uri uri, Function1<? super Am.MY3jR, Unit> function1, Function0<Unit> function0, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$onQrFound = function1;
            this.$onQrNotFound = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new W7Cnq5(this.$uri, this.$onQrFound, this.$onQrNotFound, continuation);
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
                    R6.AAnYcst aAnYcstK3ZBqHt3 = N1vNRFSd.this.k3ZBqHt3();
                    Uri uri = this.$uri;
                    M6.LNd998w.RFQ3AA8 rfq3aa8L67YuttP = N1vNRFSd.this.l67YuttP();
                    this.label = 1;
                    obj = aAnYcstK3ZBqHt3.aXYSYCVY(uri, rfq3aa8L67YuttP, this);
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
                    ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) N1vNRFSd.this.zHXKq7();
                    if (scanosaurCoreScanViewModel != null) {
                        scanosaurCoreScanViewModel.pYrsb(lNd998w, true, this.$onQrFound, this.$onQrNotFound);
                    }
                } else {
                    this.$onQrNotFound.invoke();
                    ScanosaurCoreScanViewModel scanosaurCoreScanViewModel2 = (ScanosaurCoreScanViewModel) N1vNRFSd.this.zHXKq7();
                    if (scanosaurCoreScanViewModel2 != null && (lx1jII8UtiT2 = scanosaurCoreScanViewModel2.getRepository()) != null) {
                        lx1jII8UtiT2.wtGiK9b();
                    }
                }
            } catch (Throwable th2) {
                th2.getMessage();
                Ac.HicDZW.zDWsfFRp(th2);
                this.$onQrNotFound.invoke();
                ScanosaurCoreScanViewModel scanosaurCoreScanViewModel3 = (ScanosaurCoreScanViewModel) N1vNRFSd.this.zHXKq7();
                if (scanosaurCoreScanViewModel3 != null && (lx1jII8UtiT = scanosaurCoreScanViewModel3.getRepository()) != null) {
                    lx1jII8UtiT.wtGiK9b();
                }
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

    private final void aI4k8() {
        kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = androidx.lifecycle.JQAVH.eszJ2B0a(kotlinx.coroutines.flow.Lx1jI.rrOpSI(k3ZBqHt3().eszJ2B0a().d3penA(), new C2007N1vNRFSd(null)), getViewLifecycleOwner().getLifecycle(), VI3TfJlk.AAnYcst.RESUMED);
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(hicDZWEszJ2B0a, IMpOqqn.eszJ2B0a(viewLifecycleOwner));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object ag50RLn1(Continuation continuation) {
        return kotlinx.coroutines.flow.Lx1jI.mK94T(new AAnYcst(k3ZBqHt3().eszJ2B0a().gA0EO()), continuation);
    }

    public static final Unit fXhhr6w(N1vNRFSd n1vNRFSd, Boolean bool) {
        Am.N1vNRFSd n1vNRFSdHk3cm;
        Boolean boolOsx7Pl0E;
        ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) n1vNRFSd.zHXKq7();
        if (scanosaurCoreScanViewModel != null && (n1vNRFSdHk3cm = scanosaurCoreScanViewModel.getScanConfigData()) != null && (boolOsx7Pl0E = n1vNRFSdHk3cm.osx7Pl0E()) != null) {
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.rjljd6i(boolOsx7Pl0E.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static final Unit hjl7J(N1vNRFSd n1vNRFSd, I1KGSb0S i1KGSb0S) {
        return Unit.INSTANCE;
    }

    private final void mCGnzV2j() {
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new JQAVH(null), 3, null);
        RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner2), null, null, new Lx1jI(null), 3, null);
    }

    private final void oc8Tbfa() {
        kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = androidx.lifecycle.JQAVH.eszJ2B0a(kotlinx.coroutines.flow.Lx1jI.rrOpSI(k3ZBqHt3().eszJ2B0a().jdF33N(), new Bv3FS(null)), getViewLifecycleOwner().getLifecycle(), VI3TfJlk.AAnYcst.RESUMED);
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(hicDZWEszJ2B0a, IMpOqqn.eszJ2B0a(viewLifecycleOwner));
    }

    private final void qxaeMne0() {
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(null), 3, null);
    }

    public static final Unit xpUQKT(N1vNRFSd n1vNRFSd, I1KGSb0S i1KGSb0S) {
        String strIvfTYNl;
        if (i1KGSb0S != null && n1vNRFSd.perfSessionStart > 0) {
            System.currentTimeMillis();
        }
        if (i1KGSb0S != null && (strIvfTYNl = i1KGSb0S.ivfTYNl()) != null) {
            StringsKt.take(strIvfTYNl, 50);
        }
        boolean z10 = n1vNRFSd.isPreviewFrozen;
        if (i1KGSb0S != null && !n1vNRFSd.isPreviewFrozen) {
            T6.MY3jR mY3jR = (T6.MY3jR) n1vNRFSd.k3ZBqHt3().eszJ2B0a().gA0EO().getValue();
            T6.AAnYcst aAnYcst = (T6.AAnYcst) n1vNRFSd.k3ZBqHt3().eszJ2B0a().jdF33N().getValue();
            boolean z11 = mY3jR instanceof T6.MY3jR.LNd998w;
            Objects.toString(mY3jR);
            Objects.toString(aAnYcst);
            if (z11) {
                n1vNRFSd.gqSXcI();
            }
        }
        return Unit.INSTANCE;
    }

    public static final R6.AAnYcst yhHcx() {
        return R6.AAnYcst.eszJ2B0a.eszJ2B0a();
    }

    public final void bdisc7a() {
        IDClkQ0 iDClkQ0 = this.boundarySetupJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.boundarySetupJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new GU39Hcg(null), 3, null);
    }

    @Override // Om.MY3jR
    public void bsO5Vo(boolean isTorchOn) {
        k3ZBqHt3().eszJ2B0a().mK94T(isTorchOn);
    }

    public final void fHcjTPEy() {
        T6.MY3jR mY3jR = (T6.MY3jR) k3ZBqHt3().eszJ2B0a().gA0EO().getValue();
        if ((mY3jR instanceof T6.MY3jR.N1vNRFSd) || (mY3jR instanceof T6.MY3jR.LNd998w) || (mY3jR instanceof T6.MY3jR.RFQ3AA8)) {
            Objects.toString(mY3jR);
            IDClkQ0 iDClkQ0 = this.restartWhenClosedJob;
            if (iDClkQ0 == null || !iDClkQ0.isActive()) {
                RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                this.restartWhenClosedJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new HicDZW(null), 3, null);
                return;
            }
            return;
        }
        CameraPreviewView cameraPreviewViewPI1P8L2 = pI1P8L2();
        if (cameraPreviewViewPI1P8L2 != null) {
            if (this.perfSessionStart > 0) {
                System.currentTimeMillis();
            }
            mmRtg++;
            this.mySessionId = mmRtg;
            ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) zHXKq7();
            if (scanosaurCoreScanViewModel != null) {
                scanosaurCoreScanViewModel.xaBTL6e();
            }
            R6.AAnYcst aAnYcstK3ZBqHt3 = k3ZBqHt3();
            RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            aAnYcstK3ZBqHt3.osx7Pl0E(viewLifecycleOwner2, cameraPreviewViewPI1P8L2);
            Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.TRUE);
        }
    }

    public final void gVPJ4() {
        if (this.mySessionId != mmRtg) {
            return;
        }
        k3ZBqHt3().eLbhX59K();
    }

    public final void gqSXcI() {
        try {
            k3ZBqHt3().eszJ2B0a().sgXstV();
            this.isPreviewFrozen = true;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w
    public void hTBFqFPh() {
        super.hTBFqFPh();
        if (!this.hasStartedScanning) {
            this.hasStartedScanning = true;
            ot8ywK();
        } else if (((T6.MY3jR) k3ZBqHt3().eszJ2B0a().gA0EO().getValue()) instanceof T6.MY3jR.AAnYcst) {
            fHcjTPEy();
        }
        ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) zHXKq7();
        if (scanosaurCoreScanViewModel != null) {
            scanosaurCoreScanViewModel.xaBTL6e();
        }
    }

    @Override // Am.LNd998w
    public void jAMNa31d(Uri uri, Function1 onQrFound, Function0 onQrNotFound) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(onQrFound, "onQrFound");
        Intrinsics.checkNotNullParameter(onQrNotFound, "onQrNotFound");
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new W7Cnq5(uri, onQrFound, onQrNotFound, null), 3, null);
    }

    public final R6.AAnYcst k3ZBqHt3() {
        return (R6.AAnYcst) this.paytmScanner.getValue();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w
    public void kNsovV(boolean enable) {
        k3ZBqHt3().eszJ2B0a().bzHsCEa(enable && oTNo2() == null);
    }

    @Override // Om.MY3jR
    public void kZTVc() {
        Im.RFQ3AA8.eszJ2B0a.zPJpxWz(l67YuttP());
    }

    public final void m4NIP() {
        AfGFIA afGFIAVY04b;
        ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) zHXKq7();
        if (scanosaurCoreScanViewModel == null || (afGFIAVY04b = scanosaurCoreScanViewModel.getQrOperationsLiveData()) == null) {
            return;
        }
        afGFIAVY04b.observe(getViewLifecycleOwner(), new XbU7b(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.scanosaur.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.xpUQKT(this.njNibPNp, (I1KGSb0S) obj);
            }
        }));
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w
    /* JADX INFO: renamed from: oUtADv, reason: merged with bridge method [inline-methods] */
    public CameraPreviewView aDAs2Wj() {
        return pI1P8L2();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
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
        hKDYFgjB((BaseCoreScanViewModel) new KpPYc30(this).eszJ2B0a(ScanosaurCoreScanViewModel.class));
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
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AfGFIA afGFIAVY04b;
        ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) zHXKq7();
        if (scanosaurCoreScanViewModel != null && (afGFIAVY04b = scanosaurCoreScanViewModel.getQrOperationsLiveData()) != null) {
            afGFIAVY04b.removeObserver(new XbU7b(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.scanosaur.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return N1vNRFSd.hjl7J(this.njNibPNp, (I1KGSb0S) obj);
                }
            }));
        }
        LksRT6.eszJ2B0a.aXYSYCVY(false);
        super.onDestroy();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.perfSessionStart = 0L;
        IDClkQ0 iDClkQ0 = this.restartWhenClosedJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.restartWhenClosedJob = null;
        IDClkQ0 iDClkQ1 = this.boundarySetupJob;
        if (iDClkQ1 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        }
        this.boundarySetupJob = null;
        this.isPreviewFrozen = false;
        this.hasBeenPaused = false;
        try {
            Result.Companion companion = Result.INSTANCE;
            gVPJ4();
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        this.hasStartedScanning = false;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, androidx.fragment.app.Fragment
    public void onPause() {
        AfGFIA afGFIAVY04b;
        AfGFIA afGFIAVY04b2;
        AfGFIA afGFIAVY04b3;
        super.onPause();
        Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.FALSE);
        this.hasBeenPaused = true;
        ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) zHXKq7();
        if (scanosaurCoreScanViewModel != null && (afGFIAVY04b3 = scanosaurCoreScanViewModel.getQrOperationsLiveData()) != null) {
        }
        I1KGSb0S i1KGSb0S = null;
        if (k3ZBqHt3().ivfTYNl()) {
            this.isPreviewFrozen = false;
            ScanosaurCoreScanViewModel scanosaurCoreScanViewModel2 = (ScanosaurCoreScanViewModel) zHXKq7();
            if (scanosaurCoreScanViewModel2 != null && (afGFIAVY04b2 = scanosaurCoreScanViewModel2.getQrOperationsLiveData()) != null) {
                afGFIAVY04b2.setValue(null);
            }
        }
        ScanosaurCoreScanViewModel scanosaurCoreScanViewModel3 = (ScanosaurCoreScanViewModel) zHXKq7();
        if (scanosaurCoreScanViewModel3 != null && (afGFIAVY04b = scanosaurCoreScanViewModel3.getQrOperationsLiveData()) != null) {
            i1KGSb0S = (I1KGSb0S) afGFIAVY04b.getValue();
        }
        Objects.toString(i1KGSb0S);
    }

    @Override // Am.LNd998w
    public void onPermissionGranted() {
        rVUZ0kT();
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, androidx.fragment.app.Fragment
    public void onResume() {
        AfGFIA afGFIAFxjjp3L;
        super.onResume();
        Objects.toString(k3ZBqHt3().eszJ2B0a().gA0EO().getValue());
        Objects.toString(k3ZBqHt3().eszJ2B0a().jdF33N().getValue());
        if (this.hasBeenPaused && k3ZBqHt3().ivfTYNl()) {
            k3ZBqHt3().eszJ2B0a().m7KrVcu();
            this.isPreviewFrozen = false;
        }
        ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) zHXKq7();
        if (scanosaurCoreScanViewModel != null && (afGFIAFxjjp3L = scanosaurCoreScanViewModel.getTorchTurnedOnAutomaticallyDueToLowLight()) != null) {
            afGFIAFxjjp3L.removeObservers(getViewLifecycleOwner());
            afGFIAFxjjp3L.observe(getViewLifecycleOwner(), new XbU7b(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.scanosaur.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return N1vNRFSd.fXhhr6w(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        ScanosaurCoreScanViewModel scanosaurCoreScanViewModel2 = (ScanosaurCoreScanViewModel) zHXKq7();
        if (scanosaurCoreScanViewModel2 != null) {
            scanosaurCoreScanViewModel2.xaBTL6e();
        }
        Im.RFQ3AA8.eszJ2B0a.oZ7qYn().setValue(Boolean.TRUE);
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        net.one97.paytm.scannerV2.fastscan.Lx1jI lx1jII8UtiT;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.perfSessionStart = System.currentTimeMillis();
        kZTVc();
        QrScanSessionLogger.getInstance().startCameraPreview();
        ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) zHXKq7();
        if (scanosaurCoreScanViewModel != null && (lx1jII8UtiT = scanosaurCoreScanViewModel.getRepository()) != null) {
            lx1jII8UtiT.ydGaB1bU(System.currentTimeMillis());
        }
        qxaeMne0();
        aI4k8();
        mCGnzV2j();
        k3ZBqHt3().oZ7qYn(true);
        oc8Tbfa();
        if (k3ZBqHt3().ivfTYNl()) {
            bdisc7a();
            m4NIP();
        }
        if (this.perfSessionStart > 0) {
            System.currentTimeMillis();
        }
    }

    public final void ot8ywK() {
        if (!(((T6.MY3jR) k3ZBqHt3().eszJ2B0a().gA0EO().getValue()) instanceof T6.MY3jR.LNd998w)) {
            fHcjTPEy();
            return;
        }
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new LNd998w(null), 3, null);
    }

    public final CameraPreviewView pI1P8L2() {
        net.one97.paytm.scannerV2.fastscan.view.CameraPreviewView cameraPreviewView;
        FragmentScannerV2Binding fragmentScannerV2BindingRVUZ0kT = rVUZ0kT();
        if (fragmentScannerV2BindingRVUZ0kT == null || (cameraPreviewView = fragmentScannerV2BindingRVUZ0kT.scannerV2Preview) == null) {
            return null;
        }
        return cameraPreviewView.eszJ2B0a(this);
    }

    @Override // Am.LNd998w
    public void qfNLGfG() {
        Am.N1vNRFSd n1vNRFSdHk3cm;
        Boolean boolOsx7Pl0E;
        if (isResumed()) {
            boolean z10 = !((Boolean) k3ZBqHt3().eszJ2B0a().d3penA().getValue()).booleanValue();
            k3ZBqHt3().eszJ2B0a().mK94T(z10);
            ScanosaurCoreScanViewModel scanosaurCoreScanViewModel = (ScanosaurCoreScanViewModel) zHXKq7();
            if (scanosaurCoreScanViewModel != null && (n1vNRFSdHk3cm = scanosaurCoreScanViewModel.getScanConfigData()) != null && (boolOsx7Pl0E = n1vNRFSdHk3cm.osx7Pl0E()) != null) {
                net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.zPJpxWz(z10, boolOsx7Pl0E.booleanValue());
            }
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.ivfTYNl();
        }
    }

    public void s6YWl() {
        k3ZBqHt3().eszJ2B0a().mK94T(false);
        gVPJ4();
        this.hasStartedScanning = false;
        this.isPreviewFrozen = false;
    }

    @Override // net.one97.paytm.scannerV2.fastscan.LNd998w, Am.LNd998w
    public void sTQ00MK(float ratio) {
        gPR8wSDL(ratio);
        com.paytm.scanosaur.camera.core.RFQ3AA8.oqgjooY(k3ZBqHt3().eszJ2B0a(), ratio, null, 2, null);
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
    public void zLvhw() {
        try {
            Result.Companion companion = Result.INSTANCE;
            gVPJ4();
            CameraPreviewView cameraPreviewViewPI1P8L2 = pI1P8L2();
            Unit unit = null;
            if (cameraPreviewViewPI1P8L2 != null) {
                cameraPreviewViewPI1P8L2.setCameraController(null);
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
        if (((T6.MY3jR) k3ZBqHt3().eszJ2B0a().gA0EO().getValue()) instanceof T6.MY3jR.N1vNRFSd) {
            this.hasStartedScanning = false;
            this.isPreviewFrozen = false;
            IDClkQ0 iDClkQ0 = this.restartWhenClosedJob;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            this.restartWhenClosedJob = null;
        }
        super.zqnm7T();
        s6YWl();
    }

    @Override // Am.LNd998w
    public void r5PETn() {
    }
}
