package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 implements HicDZW {
    public final Function2 gmzPK;
    public final HicDZW njNibPNp;
    public final Function1 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH {
        public final /* synthetic */ JQAVH gmzPK;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1520MY3jR extends ContinuationImpl {
            int label;
            /* synthetic */ Object result;

            public C1520MY3jR(Continuation<? super C1520MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.emit(null, this);
            }
        }

        public MY3jR(Ref.ObjectRef objectRef, JQAVH jqavh) {
            this.vo5p9AUA = objectRef;
            this.gmzPK = jqavh;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r7v4, types: [T, java.lang.Object] */
        @Override // kotlinx.coroutines.flow.JQAVH
        public final Object emit(Object obj, Continuation continuation) {
            C1520MY3jR c1520MY3jR;
            if (continuation instanceof C1520MY3jR) {
                c1520MY3jR = (C1520MY3jR) continuation;
                int i10 = c1520MY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c1520MY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    c1520MY3jR = new C1520MY3jR(continuation);
                }
            } else {
                c1520MY3jR = new C1520MY3jR(continuation);
            }
            Object obj2 = c1520MY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = c1520MY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj2);
                ?? Invoke = W7Cnq5.this.vo5p9AUA.invoke(obj);
                T t10 = this.vo5p9AUA.element;
                if (t10 != kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a && ((Boolean) W7Cnq5.this.gmzPK.invoke(t10, Invoke)).booleanValue()) {
                    return Unit.INSTANCE;
                }
                this.vo5p9AUA.element = Invoke;
                JQAVH jqavh = this.gmzPK;
                c1520MY3jR.label = 1;
                if (jqavh.emit(obj, c1520MY3jR) == coroutine_suspended) {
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

    public W7Cnq5(HicDZW hicDZW, Function1 function1, Function2 function2) {
        this.njNibPNp = hicDZW;
        this.vo5p9AUA = function1;
        this.gmzPK = function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, ib.EY5bX] */
    @Override // kotlinx.coroutines.flow.HicDZW
    public Object collect(JQAVH jqavh, Continuation continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a;
        Object objCollect = this.njNibPNp.collect(new MY3jR(objectRef, jqavh), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
