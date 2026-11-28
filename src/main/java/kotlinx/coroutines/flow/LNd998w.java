package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.FtzTzIH2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements RFQ3AA8 {
    public final HicDZW njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH {
        public final /* synthetic */ JQAVH njNibPNp;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1514MY3jR extends ContinuationImpl {
            int label;
            /* synthetic */ Object result;

            public C1514MY3jR(Continuation<? super C1514MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.emit(null, this);
            }
        }

        public MY3jR(JQAVH jqavh) {
            this.njNibPNp = jqavh;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.JQAVH
        public final Object emit(Object obj, Continuation continuation) {
            C1514MY3jR c1514MY3jR;
            if (continuation instanceof C1514MY3jR) {
                c1514MY3jR = (C1514MY3jR) continuation;
                int i10 = c1514MY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c1514MY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    c1514MY3jR = new C1514MY3jR(continuation);
                }
            } else {
                c1514MY3jR = new C1514MY3jR(continuation);
            }
            Object obj2 = c1514MY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = c1514MY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj2);
                FtzTzIH2.uTIfLNK0(c1514MY3jR.get$context());
                JQAVH jqavh = this.njNibPNp;
                c1514MY3jR.label = 1;
                if (jqavh.emit(obj, c1514MY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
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

    public LNd998w(HicDZW hicDZW) {
        this.njNibPNp = hicDZW;
    }

    @Override // kotlinx.coroutines.flow.HicDZW
    public Object collect(JQAVH jqavh, Continuation continuation) {
        Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
