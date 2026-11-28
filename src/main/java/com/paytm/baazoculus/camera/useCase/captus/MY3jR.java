package com.paytm.baazoculus.camera.useCase.captus;

import android.net.Uri;
import androidx.camera.view.PreviewView;
import androidx.camera.view.SFMiYa;
import androidx.lifecycle.RkdvoZ;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.B7egvu;
import nuw20tz.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final com.paytm.baazoculus.camera.core.internal.MY3jR aXYSYCVY;
    public WeakReference eLbhX59K;
    public final Executor eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<M4.RFQ3AA8.MY3jR, Unit> $config;
        final /* synthetic */ PreviewView $previewView;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super M4.RFQ3AA8.MY3jR, Unit> function1, PreviewView previewView, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$config = function1;
            this.$previewView = previewView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = MY3jR.this.new AAnYcst(this.$config, this.$previewView, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SFMiYa sFMiYa, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(sFMiYa, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFMiYa sFMiYa = (SFMiYa) this.L$0;
            MY3jR.this.eLbhX59K = new WeakReference(sFMiYa);
            sFMiYa.ydGaB1bU(1);
            MY3jR mY3jR = MY3jR.this;
            Function1<M4.RFQ3AA8.MY3jR, Unit> function1 = this.$config;
            M4.RFQ3AA8.MY3jR mY3jR2 = new M4.RFQ3AA8.MY3jR();
            function1.invoke(mY3jR2);
            mY3jR.zDWsfFRp(mY3jR2.eszJ2B0a());
            this.$previewView.setController(sFMiYa);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.baazoculus.camera.useCase.captus.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1167MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[M4.AAnYcst.values().length];
            try {
                iArr[M4.AAnYcst.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[M4.AAnYcst.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[M4.AAnYcst.OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[M4.MY3jR.values().length];
            try {
                iArr2[M4.MY3jR.MIN_LATENCY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[M4.MY3jR.MAX_QUALITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[M4.MY3jR.ZERO_SHUTTER_LAG.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7egvu.W7Cnq5 {
        public final /* synthetic */ Continuation eszJ2B0a;

        public RFQ3AA8(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // nuw20tz.B7egvu.W7Cnq5
        public void ivfTYNl(TPlO3 exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(exception)));
        }

        @Override // nuw20tz.B7egvu.W7Cnq5
        public void zDWsfFRp(B7egvu.HicDZW outputFileResults) {
            Intrinsics.checkNotNullParameter(outputFileResults, "outputFileResults");
            Uri uriEszJ2B0a = outputFileResults.eszJ2B0a();
            if (uriEszJ2B0a != null) {
                this.eszJ2B0a.resumeWith(Result.m429constructorimpl(uriEszJ2B0a));
                return;
            }
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new IllegalStateException("Image capture failed."))));
        }
    }

    public MY3jR(Executor executor, com.paytm.baazoculus.camera.core.internal.MY3jR cameraManager) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        this.eszJ2B0a = executor;
        this.aXYSYCVY = cameraManager;
    }

    public final void dUI84(M4.AAnYcst flashMode) {
        SFMiYa sFMiYa;
        Intrinsics.checkNotNullParameter(flashMode, "flashMode");
        WeakReference weakReference = this.eLbhX59K;
        if (weakReference == null || (sFMiYa = (SFMiYa) weakReference.get()) == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(sFMiYa, "get()");
        int i10 = C1167MY3jR.eszJ2B0a[flashMode.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = 2;
        }
        sFMiYa.sVizei(i11);
    }

    public final Object eLbhX59K(File file, Continuation continuation) {
        B7egvu.GU39Hcg gU39HcgEszJ2B0a = new B7egvu.GU39Hcg.MY3jR(file).eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(gU39HcgEszJ2B0a, "Builder(file).build()");
        return q1ORKN(gU39HcgEszJ2B0a, continuation);
    }

    public K4.MY3jR ivfTYNl() {
        return this.aXYSYCVY.rjljd6i();
    }

    public final void oZ7qYn(K4.AAnYcst aAnYcst) {
        SFMiYa sFMiYa;
        WeakReference weakReference = this.eLbhX59K;
        if (weakReference == null || (sFMiYa = (SFMiYa) weakReference.get()) == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(sFMiYa, "get()");
        sFMiYa.rrOpSI(aAnYcst != null ? K4.RFQ3AA8.eszJ2B0a(aAnYcst) : null);
    }

    public final void osx7Pl0E(M4.MY3jR mode) {
        SFMiYa sFMiYa;
        Intrinsics.checkNotNullParameter(mode, "mode");
        WeakReference weakReference = this.eLbhX59K;
        if (weakReference == null || (sFMiYa = (SFMiYa) weakReference.get()) == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(sFMiYa, "get()");
        int i10 = C1167MY3jR.aXYSYCVY[mode.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 == 2) {
                i11 = 0;
            } else if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        sFMiYa.m7KrVcu(i11);
    }

    public final Object q1ORKN(B7egvu.GU39Hcg gU39Hcg, Continuation continuation) {
        SFMiYa sFMiYa;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        WeakReference weakReference = this.eLbhX59K;
        if (weakReference == null || (sFMiYa = (SFMiYa) weakReference.get()) == null) {
            Result.Companion companion = Result.INSTANCE;
            safeContinuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new IllegalStateException("Camera not bound."))));
        } else {
            Intrinsics.checkNotNullExpressionValue(sFMiYa, "currentCameraController?…uspendCoroutine\n        }");
            sFMiYa.zlPyDfl(gU39Hcg, this.eszJ2B0a, new RFQ3AA8(safeContinuation));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void qLLw0g(RkdvoZ lifecycleOwner, PreviewView previewView, Function1 config) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.aXYSYCVY.dUI84(lifecycleOwner, new AAnYcst(config, previewView, null));
    }

    public void rjljd6i(K4.MY3jR facing) {
        Intrinsics.checkNotNullParameter(facing, "facing");
        this.aXYSYCVY.uTIfLNK0(facing);
    }

    public final void zDWsfFRp(M4.RFQ3AA8 rfq3aa8) {
        rfq3aa8.ivfTYNl();
        zPJpxWz(null);
        rfq3aa8.eLbhX59K();
        oZ7qYn(null);
        rjljd6i(rfq3aa8.zDWsfFRp());
        dUI84(rfq3aa8.aXYSYCVY());
        osx7Pl0E(rfq3aa8.eszJ2B0a());
    }

    public void zPJpxWz(K4.AAnYcst aAnYcst) {
        this.aXYSYCVY.uYRSwDm(aAnYcst);
    }
}
