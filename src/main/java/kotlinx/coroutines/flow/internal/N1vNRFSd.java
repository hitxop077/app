package kotlinx.coroutines.flow.internal;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CWlPQz9u;
import kotlinx.coroutines.FsJiNjAN;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd implements NUIvmoc {
    public final kotlinx.coroutines.channels.MY3jR gmzPK;
    public final CoroutineContext njNibPNp;
    public final int vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = N1vNRFSd.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                this.label = 1;
                if (n1vNRFSd.oZ7qYn(jmXmcSi, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.flow.JQAVH $collector;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ N1vNRFSd this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, N1vNRFSd n1vNRFSd, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$collector = jqavh;
            this.this$0 = n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$collector, this.this$0, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                kotlinx.coroutines.flow.JQAVH jqavh = this.$collector;
                kotlinx.coroutines.channels.XR9Xco xR9XcoUTIfLNK0 = this.this$0.uTIfLNK0(qLaNltKD);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.n84TFkA9(jqavh, xR9XcoUTIfLNK0, this) == coroutine_suspended) {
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

    public N1vNRFSd(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        this.njNibPNp = coroutineContext;
        this.vo5p9AUA = i10;
        this.gmzPK = mY3jR;
    }

    public static /* synthetic */ Object dUI84(N1vNRFSd n1vNRFSd, kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
        Object objDUI84 = YcaGN.dUI84(new MY3jR(jqavh, n1vNRFSd, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.HicDZW
    public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
        return dUI84(this, jqavh, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // kotlinx.coroutines.flow.internal.NUIvmoc
    public kotlinx.coroutines.flow.HicDZW ivfTYNl(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        CoroutineContext coroutineContextPlus = coroutineContext.plus(this.njNibPNp);
        if (mY3jR == kotlinx.coroutines.channels.MY3jR.SUSPEND) {
            int i11 = this.vo5p9AUA;
            if (i11 != -3) {
                if (i10 == -3) {
                    i10 = i11;
                } else if (i11 != -2) {
                    if (i10 == -2) {
                        i10 = i11;
                    } else {
                        i10 += i11;
                        if (i10 < 0) {
                            i10 = IntCompanionObject.MAX_VALUE;
                        }
                    }
                }
            }
            mY3jR = this.gmzPK;
        }
        return (Intrinsics.areEqual(coroutineContextPlus, this.njNibPNp) && i10 == this.vo5p9AUA && mY3jR == this.gmzPK) ? this : rjljd6i(coroutineContextPlus, i10, mY3jR);
    }

    public abstract Object oZ7qYn(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation continuation);

    public String osx7Pl0E() {
        return null;
    }

    public final int q1ORKN() {
        int i10 = this.vo5p9AUA;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    public final Function2 qLLw0g() {
        return new AAnYcst(null);
    }

    public abstract N1vNRFSd rjljd6i(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR);

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strOsx7Pl0E = osx7Pl0E();
        if (strOsx7Pl0E != null) {
            arrayList.add(strOsx7Pl0E);
        }
        if (this.njNibPNp != EmptyCoroutineContext.INSTANCE) {
            arrayList.add("context=" + this.njNibPNp);
        }
        if (this.vo5p9AUA != -3) {
            arrayList.add("capacity=" + this.vo5p9AUA);
        }
        if (this.gmzPK != kotlinx.coroutines.channels.MY3jR.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.gmzPK);
        }
        return FsJiNjAN.eszJ2B0a(this) + '[' + CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }

    public kotlinx.coroutines.channels.XR9Xco uTIfLNK0(QLaNltKD qLaNltKD) {
        return kotlinx.coroutines.channels.O5Z56VT6.oZ7qYn(qLaNltKD, this.njNibPNp, q1ORKN(), this.gmzPK, CWlPQz9u.ATOMIC, null, qLLw0g(), 16, null);
    }

    public kotlinx.coroutines.flow.HicDZW zPJpxWz() {
        return null;
    }
}
