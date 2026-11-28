package kotlinx.coroutines.flow;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QLaNltKD implements UvR31Td {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ CWlPQz9u $subscriptionCount;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.QLaNltKD$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1516MY3jR implements JQAVH {
            public final /* synthetic */ Ref.BooleanRef njNibPNp;
            public final /* synthetic */ JQAVH vo5p9AUA;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.QLaNltKD$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1517MY3jR extends ContinuationImpl {
                int label;
                /* synthetic */ Object result;

                public C1517MY3jR(Continuation<? super C1517MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1516MY3jR.this.eszJ2B0a(0, this);
                }
            }

            public C1516MY3jR(Ref.BooleanRef booleanRef, JQAVH jqavh) {
                this.njNibPNp = booleanRef;
                this.vo5p9AUA = jqavh;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Number) obj).intValue(), continuation);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object eszJ2B0a(int i10, Continuation continuation) {
                C1517MY3jR c1517MY3jR;
                if (continuation instanceof C1517MY3jR) {
                    c1517MY3jR = (C1517MY3jR) continuation;
                    int i11 = c1517MY3jR.label;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c1517MY3jR.label = i11 - Integer.MIN_VALUE;
                    } else {
                        c1517MY3jR = new C1517MY3jR(continuation);
                    }
                } else {
                    c1517MY3jR = new C1517MY3jR(continuation);
                }
                Object obj = c1517MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i12 = c1517MY3jR.label;
                if (i12 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (i10 > 0) {
                        Ref.BooleanRef booleanRef = this.njNibPNp;
                        if (!booleanRef.element) {
                            booleanRef.element = true;
                            JQAVH jqavh = this.vo5p9AUA;
                            UjGBKKw ujGBKKw = UjGBKKw.START;
                            c1517MY3jR.label = 1;
                            if (jqavh.emit(ujGBKKw, c1517MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CWlPQz9u cWlPQz9u, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$subscriptionCount = cWlPQz9u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$subscriptionCount, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JQAVH jqavh = (JQAVH) this.L$0;
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                CWlPQz9u cWlPQz9u = this.$subscriptionCount;
                C1516MY3jR c1516MY3jR = new C1516MY3jR(booleanRef, jqavh);
                this.label = 1;
                if (cWlPQz9u.collect(c1516MY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlinx.coroutines.flow.UvR31Td
    public HicDZW eszJ2B0a(CWlPQz9u cWlPQz9u) {
        return Lx1jI.egsKh(new MY3jR(cWlPQz9u, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
