package kotlinx.coroutines.flow.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CWlPQz9u;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH extends GU39Hcg {
    public final Function3 xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.flow.JQAVH $collector;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1522MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ JQAVH gmzPK;
            public final /* synthetic */ Ref.ObjectRef njNibPNp;
            public final /* synthetic */ QLaNltKD vo5p9AUA;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH zYD7SXW6;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.JQAVH$MY3jR$MY3jR$AAnYcst */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends ContinuationImpl {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                /* synthetic */ Object result;

                public AAnYcst(Continuation<? super AAnYcst> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1522MY3jR.this.emit(null, this);
                }
            }

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.JQAVH$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1523MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ kotlinx.coroutines.flow.JQAVH $collector;
                final /* synthetic */ Object $value;
                int label;
                final /* synthetic */ JQAVH this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1523MY3jR(JQAVH jqavh, kotlinx.coroutines.flow.JQAVH jqavh2, Object obj, Continuation<? super C1523MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = jqavh;
                    this.$collector = jqavh2;
                    this.$value = obj;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1523MY3jR(this.this$0, this.$collector, this.$value, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3 function3 = this.this$0.xINpNt2d;
                        kotlinx.coroutines.flow.JQAVH jqavh = this.$collector;
                        Object obj2 = this.$value;
                        this.label = 1;
                        if (function3.invoke(jqavh, obj2, this) == coroutine_suspended) {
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
                    return ((C1523MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public C1522MY3jR(Ref.ObjectRef objectRef, QLaNltKD qLaNltKD, JQAVH jqavh, kotlinx.coroutines.flow.JQAVH jqavh2) {
                this.njNibPNp = objectRef;
                this.vo5p9AUA = qLaNltKD;
                this.gmzPK = jqavh;
                this.zYD7SXW6 = jqavh2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Type inference failed for: r8v2, types: [T, kotlinx.coroutines.IDClkQ0] */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                AAnYcst aAnYcst;
                C1522MY3jR c1522MY3jR;
                if (continuation instanceof AAnYcst) {
                    aAnYcst = (AAnYcst) continuation;
                    int i10 = aAnYcst.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aAnYcst.label = i10 - Integer.MIN_VALUE;
                    } else {
                        aAnYcst = new AAnYcst(continuation);
                    }
                } else {
                    aAnYcst = new AAnYcst(continuation);
                }
                Object obj2 = aAnYcst.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = aAnYcst.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    IDClkQ0 iDClkQ0 = (IDClkQ0) this.njNibPNp.element;
                    if (iDClkQ0 != null) {
                        iDClkQ0.dUI84(new Bv3FS());
                        aAnYcst.L$0 = this;
                        aAnYcst.L$1 = obj;
                        aAnYcst.L$2 = iDClkQ0;
                        aAnYcst.label = 1;
                        if (iDClkQ0.rrOpSI(aAnYcst) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    c1522MY3jR = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = aAnYcst.L$1;
                    c1522MY3jR = (C1522MY3jR) aAnYcst.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                c1522MY3jR.njNibPNp.element = kotlinx.coroutines.Lx1jI.zDWsfFRp(c1522MY3jR.vo5p9AUA, null, CWlPQz9u.UNDISPATCHED, new C1523MY3jR(c1522MY3jR.gmzPK, c1522MY3jR.zYD7SXW6, obj, null), 1, null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$collector = jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = JQAVH.this.new MY3jR(this.$collector, continuation);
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
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                JQAVH jqavh = JQAVH.this;
                kotlinx.coroutines.flow.HicDZW hicDZW = jqavh.zYD7SXW6;
                C1522MY3jR c1522MY3jR = new C1522MY3jR(objectRef, qLaNltKD, jqavh, this.$collector);
                this.label = 1;
                if (hicDZW.collect(c1522MY3jR, this) == coroutine_suspended) {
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

    public /* synthetic */ JQAVH(Function3 function3, kotlinx.coroutines.flow.HicDZW hicDZW, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, hicDZW, (i11 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i11 & 8) != 0 ? -2 : i10, (i11 & 16) != 0 ? kotlinx.coroutines.channels.MY3jR.SUSPEND : mY3jR);
    }

    @Override // kotlinx.coroutines.flow.internal.GU39Hcg
    public Object rJCQt16(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
        Object objDUI84 = YcaGN.dUI84(new MY3jR(jqavh, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public N1vNRFSd rjljd6i(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return new JQAVH(this.xINpNt2d, this.zYD7SXW6, coroutineContext, i10, mY3jR);
    }

    public JQAVH(Function3 function3, kotlinx.coroutines.flow.HicDZW hicDZW, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        super(hicDZW, coroutineContext, i10, mY3jR);
        this.xINpNt2d = function3;
    }
}
