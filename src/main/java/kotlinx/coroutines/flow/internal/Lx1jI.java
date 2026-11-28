package kotlinx.coroutines.flow.internal;

import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI extends N1vNRFSd {
    public final Iterable zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ IMpOqqn $collector;
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW $flow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW, IMpOqqn iMpOqqn, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$flow = hicDZW;
            this.$collector = iMpOqqn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$flow, this.$collector, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZW = this.$flow;
                IMpOqqn iMpOqqn = this.$collector;
                this.label = 1;
                if (hicDZW.collect(iMpOqqn, this) == coroutine_suspended) {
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
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ Lx1jI(Iterable iterable, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(iterable, (i11 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? kotlinx.coroutines.channels.MY3jR.SUSPEND : mY3jR);
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public Object oZ7qYn(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation continuation) {
        IMpOqqn iMpOqqn = new IMpOqqn(jmXmcSi);
        Iterator it2 = this.zYD7SXW6.iterator();
        while (it2.hasNext()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(jmXmcSi, null, null, new MY3jR((kotlinx.coroutines.flow.HicDZW) it2.next(), iMpOqqn, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public N1vNRFSd rjljd6i(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return new Lx1jI(this.zYD7SXW6, coroutineContext, i10, mY3jR);
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public kotlinx.coroutines.channels.XR9Xco uTIfLNK0(QLaNltKD qLaNltKD) {
        return kotlinx.coroutines.channels.O5Z56VT6.ivfTYNl(qLaNltKD, this.njNibPNp, this.vo5p9AUA, qLLw0g());
    }

    public Lx1jI(Iterable iterable, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        super(coroutineContext, i10, mY3jR);
        this.zYD7SXW6 = iterable;
    }
}
