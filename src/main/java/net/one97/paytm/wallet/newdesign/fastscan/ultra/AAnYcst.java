package net.one97.paytm.wallet.newdesign.fastscan.ultra;

import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import android.view.LayoutInflater;
import android.view.View;
import androidx.camera.view.PreviewView;
import com.paytm.scanosaur.camera.view.CameraPreviewView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.scanner.utils.H8UuVVi;
import net.one97.paytm.scanner.utils.O5Z56VT6;
import net.one97.paytm.scannpay.databinding.UltraScanViewBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst {
    public static UltraScanViewBinding aXYSYCVY;
    public static View eLbhX59K;
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.wallet.newdesign.fastscan.ultra.AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2113AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2113AAnYcst(Context context, Continuation<? super C2113AAnYcst> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2113AAnYcst(this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.$context);
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                AAnYcst.aXYSYCVY = aAnYcst.osx7Pl0E(layoutInflaterFrom);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C2113AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.wallet.newdesign.fastscan.ultra.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2114MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2114MY3jR(Context context, Continuation<? super C2114MY3jR> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2114MY3jR(this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                O5Z56VT6.eszJ2B0a.zDWsfFRp(this.$context);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C2114MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(Context context, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AAnYcst.eLbhX59K = AAnYcst.eszJ2B0a.dUI84(this.$context);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$context, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C2114MY3jR(this.$context, null), 3, null);
            Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C2113AAnYcst(this.$context, null), 3, null);
            Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new RFQ3AA8(this.$context, null), 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final net.one97.paytm.wallet.newdesign.fastscan.ultra.MY3jR ivfTYNl(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return null;
    }

    public final View dUI84(Context context) {
        View cameraPreviewView;
        Trace.beginSection("Ultra-SCViewInit");
        if (H8UuVVi.aXYSYCVY()) {
            PreviewView previewView = new PreviewView(context);
            previewView.setImplementationMode(PreviewView.RFQ3AA8.PERFORMANCE);
            previewView.setScaleType(PreviewView.N1vNRFSd.FILL_CENTER);
            cameraPreviewView = previewView;
        } else {
            cameraPreviewView = new CameraPreviewView(context);
        }
        Trace.endSection();
        return cameraPreviewView;
    }

    public final UltraScanViewBinding oZ7qYn(LayoutInflater layoutInflater) {
        Trace.beginSection("Ultra-InitView");
        UltraScanViewBinding ultraScanViewBindingInflate = UltraScanViewBinding.inflate(p454op.AAnYcst.q1ORKN(layoutInflater));
        Intrinsics.checkNotNullExpressionValue(ultraScanViewBindingInflate, "inflate(...)");
        Trace.endSection();
        return ultraScanViewBindingInflate;
    }

    public final UltraScanViewBinding osx7Pl0E(LayoutInflater inflater) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        try {
            Result.Companion companion = Result.INSTANCE;
            UltraScanViewBinding ultraScanViewBinding = aXYSYCVY;
            if (ultraScanViewBinding == null) {
                ultraScanViewBinding = null;
            }
            objM429constructorimpl = Result.m429constructorimpl(ultraScanViewBinding);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        UltraScanViewBinding ultraScanViewBinding2 = (UltraScanViewBinding) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        return ultraScanViewBinding2 == null ? oZ7qYn(inflater) : ultraScanViewBinding2;
    }

    public final void rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new MY3jR(context, null), 2, null);
    }

    public final void zDWsfFRp() {
        aXYSYCVY = null;
        eLbhX59K = null;
    }
}
