package kotlinx.coroutines.flow.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class VI3TfJlk {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function3<QLaNltKD, kotlinx.coroutines.flow.JQAVH, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ kotlinx.coroutines.flow.JQAVH $this_flow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function3<? super QLaNltKD, ? super kotlinx.coroutines.flow.JQAVH, ? super Continuation<? super Unit>, ? extends Object> function3, kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$block = function3;
            this.$this_flow = jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$block, this.$this_flow, continuation);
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
                Function3<QLaNltKD, kotlinx.coroutines.flow.JQAVH, Continuation<? super Unit>, Object> function3 = this.$block;
                kotlinx.coroutines.flow.JQAVH jqavh = this.$this_flow;
                this.label = 1;
                if (function3.invoke(qLaNltKD, jqavh, this) == coroutine_suspended) {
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
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ Function3 njNibPNp;

        public MY3jR(Function3 function3) {
            this.njNibPNp = function3;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objEszJ2B0a = VI3TfJlk.eszJ2B0a(new AAnYcst(this.njNibPNp, jqavh, null), continuation);
            return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
        }
    }

    public static final kotlinx.coroutines.flow.HicDZW aXYSYCVY(Function3 function3) {
        return new MY3jR(function3);
    }

    public static final Object eszJ2B0a(Function2 function2, Continuation continuation) {
        U080F u080f = new U080F(continuation.get$context(), continuation);
        Object objZDWsfFRp = p287jb.AAnYcst.zDWsfFRp(u080f, u080f, function2);
        if (objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objZDWsfFRp;
    }
}
