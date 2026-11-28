package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BgOcqi implements androidx.compose.runtime.D4KLUvX {
    public final Choreographer njNibPNp;
    public final YcaGN vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Choreographer.FrameCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Choreographer.FrameCallback frameCallback) {
            super(1);
            this.$callback = frameCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            BgOcqi.this.aXYSYCVY().removeFrameCallback(this.$callback);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Choreographer.FrameCallback $callback;
        final /* synthetic */ YcaGN $uiDispatcher;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(YcaGN ycaGN, Choreographer.FrameCallback frameCallback) {
            super(1);
            this.$uiDispatcher = ycaGN;
            this.$callback = frameCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            this.$uiDispatcher.jQ1un5PA(this.$callback);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Choreographer.FrameCallback {
        public final /* synthetic */ Function1 gmzPK;
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;
        public final /* synthetic */ BgOcqi vo5p9AUA;

        public RFQ3AA8(kotlinx.coroutines.SFMiYa sFMiYa, BgOcqi bgOcqi, Function1 function1) {
            this.njNibPNp = sFMiYa;
            this.vo5p9AUA = bgOcqi;
            this.gmzPK = function1;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            Object objM429constructorimpl;
            kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
            Function1 function1 = this.gmzPK;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(function1.invoke(Long.valueOf(j10)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            sFMiYa.resumeWith(objM429constructorimpl);
        }
    }

    public BgOcqi(Choreographer choreographer, YcaGN ycaGN) {
        this.njNibPNp = choreographer;
        this.vo5p9AUA = ycaGN;
    }

    public final Choreographer aXYSYCVY() {
        return this.njNibPNp;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return androidx.compose.runtime.D4KLUvX.MY3jR.eszJ2B0a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return androidx.compose.runtime.D4KLUvX.MY3jR.aXYSYCVY(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return androidx.compose.runtime.D4KLUvX.MY3jR.eLbhX59K(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return androidx.compose.runtime.D4KLUvX.MY3jR.zDWsfFRp(this, coroutineContext);
    }

    @Override // androidx.compose.runtime.D4KLUvX
    public Object qLLw0g(Function1 function1, Continuation continuation) throws Throwable {
        YcaGN ycaGN = this.vo5p9AUA;
        if (ycaGN == null) {
            CoroutineContext.Element element = continuation.get$context().get(ContinuationInterceptor.INSTANCE);
            ycaGN = element instanceof YcaGN ? (YcaGN) element : null;
        }
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(vI3TfJlk, this, function1);
        if (ycaGN == null || !Intrinsics.areEqual(ycaGN.r5PETn(), aXYSYCVY())) {
            aXYSYCVY().postFrameCallback(rfq3aa8);
            vI3TfJlk.wtGiK9b(new AAnYcst(rfq3aa8));
        } else {
            ycaGN.hFmLjv(rfq3aa8);
            vI3TfJlk.wtGiK9b(new MY3jR(ycaGN, rfq3aa8));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
