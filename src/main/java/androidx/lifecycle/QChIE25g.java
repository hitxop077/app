package androidx.lifecycle;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class QChIE25g {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<kotlinx.coroutines.QLaNltKD, Continuation<Object>, Object> $block;
        final /* synthetic */ VI3TfJlk.AAnYcst $minState;
        final /* synthetic */ VI3TfJlk $this_whenStateAtLeast;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(VI3TfJlk vI3TfJlk, VI3TfJlk.AAnYcst aAnYcst, Function2<? super kotlinx.coroutines.QLaNltKD, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$this_whenStateAtLeast = vI3TfJlk;
            this.$minState = aAnYcst;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$this_whenStateAtLeast, this.$minState, this.$block, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            NUIvmoc nUIvmoc;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                nUIvmoc = (NUIvmoc) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    nUIvmoc.aXYSYCVY();
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    nUIvmoc.aXYSYCVY();
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            IDClkQ0 iDClkQ0 = (IDClkQ0) ((kotlinx.coroutines.QLaNltKD) this.L$0).getCoroutineContext().get(IDClkQ0.eTQUrp);
            if (iDClkQ0 == null) {
                throw new IllegalStateException("when[State] methods should have a parent job");
            }
            UjGBKKw ujGBKKw = new UjGBKKw();
            NUIvmoc nUIvmoc2 = new NUIvmoc(this.$this_whenStateAtLeast, this.$minState, ujGBKKw.vo5p9AUA, iDClkQ0);
            try {
                Function2<kotlinx.coroutines.QLaNltKD, Continuation<Object>, Object> function2 = this.$block;
                this.L$0 = nUIvmoc2;
                this.label = 1;
                obj = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, function2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                nUIvmoc = nUIvmoc2;
                nUIvmoc.aXYSYCVY();
                return obj;
            } catch (Throwable th3) {
                th = th3;
                nUIvmoc = nUIvmoc2;
                nUIvmoc.aXYSYCVY();
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Object aXYSYCVY(VI3TfJlk vI3TfJlk, Function2 function2, Continuation continuation) {
        return zDWsfFRp(vI3TfJlk, VI3TfJlk.AAnYcst.RESUMED, function2, continuation);
    }

    public static final Object eLbhX59K(VI3TfJlk vI3TfJlk, Function2 function2, Continuation continuation) {
        return zDWsfFRp(vI3TfJlk, VI3TfJlk.AAnYcst.STARTED, function2, continuation);
    }

    public static final Object eszJ2B0a(VI3TfJlk vI3TfJlk, Function2 function2, Continuation continuation) {
        return zDWsfFRp(vI3TfJlk, VI3TfJlk.AAnYcst.CREATED, function2, continuation);
    }

    public static final Object zDWsfFRp(VI3TfJlk vI3TfJlk, VI3TfJlk.AAnYcst aAnYcst, Function2 function2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu(), new MY3jR(vI3TfJlk, aAnYcst, function2, null), continuation);
    }
}
