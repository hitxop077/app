package androidx.lifecycle;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r extends O5Z56VT6 implements XR9Xco {
    public final VI3TfJlk njNibPNp;
    public final CoroutineContext vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = AXWzg4r.this.new MY3jR(continuation);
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
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            if (AXWzg4r.this.eszJ2B0a().aXYSYCVY().compareTo(VI3TfJlk.AAnYcst.INITIALIZED) >= 0) {
                AXWzg4r.this.eszJ2B0a().eszJ2B0a(AXWzg4r.this);
            } else {
                HUx1xD.ivfTYNl(qLaNltKD.getCoroutineContext(), null, 1, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AXWzg4r(VI3TfJlk lifecycle, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.njNibPNp = lifecycle;
        this.vo5p9AUA = coroutineContext;
        if (eszJ2B0a().aXYSYCVY() == VI3TfJlk.AAnYcst.DESTROYED) {
            HUx1xD.ivfTYNl(getCoroutineContext(), null, 1, null);
        }
    }

    @Override // androidx.lifecycle.O5Z56VT6
    public VI3TfJlk eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.vo5p9AUA;
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (eszJ2B0a().aXYSYCVY().compareTo(VI3TfJlk.AAnYcst.DESTROYED) <= 0) {
            eszJ2B0a().zDWsfFRp(this);
            HUx1xD.ivfTYNl(getCoroutineContext(), null, 1, null);
        }
    }

    public final void osx7Pl0E() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this, kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu(), null, new MY3jR(null), 2, null);
    }
}
