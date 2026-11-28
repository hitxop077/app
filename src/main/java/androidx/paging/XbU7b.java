package androidx.paging;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope$inlined;
        final /* synthetic */ androidx.paging.RFQ3AA8 $tracker$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Continuation continuation, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.paging.RFQ3AA8 rfq3aa8) {
            super(3, continuation);
            this.$scope$inlined = qLaNltKD;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((kotlinx.coroutines.flow.JQAVH) obj, (CWlPQz9u) obj2, (Continuation<? super Unit>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                AliKj1I aliKj1I = new AliKj1I(this.$scope$inlined, (CWlPQz9u) this.L$1, null);
                this.label = 1;
                if (jqavh.emit(aliKj1I, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, CWlPQz9u cWlPQz9u, Continuation<? super Unit> continuation) {
            AAnYcst aAnYcst = new AAnYcst(continuation, this.$scope$inlined, null);
            aAnYcst.L$0 = jqavh;
            aAnYcst.L$1 = cWlPQz9u;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.paging.RFQ3AA8 $tracker;
        int label;

        public LNd998w(androidx.paging.RFQ3AA8 rfq3aa8, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(null, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0 && i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: renamed from: androidx.paging.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0669MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: androidx.paging.XbU7b$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0670MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0670MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0669MY3jR.this.emit(null, this);
                }
            }

            public C0669MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0670MY3jR c0670MY3jR;
                if (continuation instanceof C0670MY3jR) {
                    c0670MY3jR = (C0670MY3jR) continuation;
                    int i10 = c0670MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0670MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0670MY3jR = new C0670MY3jR(continuation);
                    }
                } else {
                    c0670MY3jR = new C0670MY3jR(continuation);
                }
                Object obj2 = c0670MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0670MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    CWlPQz9u cWlPQz9uAXYSYCVY = ((AliKj1I) obj).aXYSYCVY();
                    c0670MY3jR.label = 1;
                    if (jqavh.emit(cWlPQz9uAXYSYCVY, c0670MY3jR) == coroutine_suspended) {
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

        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C0669MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function3 {
        final /* synthetic */ androidx.paging.RFQ3AA8 $tracker;
        int label;

        public N1vNRFSd(androidx.paging.RFQ3AA8 rfq3aa8, Continuation<? super N1vNRFSd> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0 && i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return new N1vNRFSd(null, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(AliKj1I aliKj1I, AliKj1I aliKj1I2, Continuation<? super AliKj1I> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(continuation);
            rfq3aa8.L$0 = aliKj1I;
            rfq3aa8.L$1 = aliKj1I2;
            return rfq3aa8.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AliKj1I aliKj1I = (AliKj1I) this.L$0;
                ResultKt.throwOnFailure(obj);
                return aliKj1I;
            }
            ResultKt.throwOnFailure(obj);
            AliKj1I aliKj1I2 = (AliKj1I) this.L$0;
            AliKj1I aliKj1I3 = (AliKj1I) this.L$1;
            this.L$0 = aliKj1I3;
            this.label = 1;
            return aliKj1I2.eLbhX59K(this) == coroutine_suspended ? coroutine_suspended : aliKj1I3;
        }
    }

    public static final kotlinx.coroutines.flow.HicDZW aXYSYCVY(kotlinx.coroutines.flow.HicDZW hicDZW, kotlinx.coroutines.QLaNltKD scope, androidx.paging.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return kotlinx.coroutines.flow.Lx1jI.wZvYQ(kotlinx.coroutines.flow.Lx1jI.m7KrVcu(kotlinx.coroutines.flow.Lx1jI.hOK23P5(new MY3jR(Gyx10a.aXYSYCVY(Gyx10a.zDWsfFRp(hicDZW, new AAnYcst(null, scope, rfq3aa8)), new RFQ3AA8(null))), new LNd998w(rfq3aa8, null)), new N1vNRFSd(rfq3aa8, null)), scope, kotlinx.coroutines.flow.UvR31Td.eszJ2B0a.zDWsfFRp(), 1);
    }

    public static final kotlinx.coroutines.flow.HicDZW eszJ2B0a(kotlinx.coroutines.flow.HicDZW hicDZW, kotlinx.coroutines.QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return aXYSYCVY(hicDZW, scope, null);
    }
}
