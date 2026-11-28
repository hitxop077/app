package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract /* synthetic */ class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        final /* synthetic */ HicDZW $this_debounceInternal;
        final /* synthetic */ Function1<Object, Long> $timeoutMillisSelector;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ JQAVH $downstream;
            final /* synthetic */ Ref.ObjectRef<Object> $lastValue;
            /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Ref.ObjectRef<Object> objectRef, JQAVH jqavh, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$lastValue = objectRef;
                this.$downstream = jqavh;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$lastValue, this.$downstream, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m1949invokeWpGqRn0(((kotlinx.coroutines.channels.Lx1jI) obj).qLLw0g(), (Continuation) obj2);
            }

            /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
            public final Object m1949invokeWpGqRn0(Object obj, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(obj), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r7v6, types: [T, ib.EY5bX] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref.ObjectRef<Object> objectRef;
                Ref.ObjectRef<Object> objectRef2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ?? QLLw0g = ((kotlinx.coroutines.channels.Lx1jI) this.L$0).qLLw0g();
                    objectRef = this.$lastValue;
                    boolean z10 = QLLw0g instanceof kotlinx.coroutines.channels.Lx1jI.RFQ3AA8;
                    if (!z10) {
                        objectRef.element = QLLw0g;
                    }
                    JQAVH jqavh = this.$downstream;
                    if (z10) {
                        Throwable thIvfTYNl = kotlinx.coroutines.channels.Lx1jI.ivfTYNl(QLLw0g);
                        if (thIvfTYNl != null) {
                            throw thIvfTYNl;
                        }
                        Object obj2 = objectRef.element;
                        if (obj2 != null) {
                            if (obj2 == kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a) {
                                obj2 = null;
                            }
                            this.L$0 = QLLw0g;
                            this.L$1 = objectRef;
                            this.label = 1;
                            if (jqavh.emit(obj2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef2 = objectRef;
                        }
                        objectRef.element = kotlinx.coroutines.flow.internal.JmXmcSi.eLbhX59K;
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) this.L$1;
                ResultKt.throwOnFailure(obj);
                objectRef = objectRef2;
                objectRef.element = kotlinx.coroutines.flow.internal.JmXmcSi.eLbhX59K;
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.Gyx10a$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1505MY3jR extends SuspendLambda implements Function1 {
            final /* synthetic */ JQAVH $downstream;
            final /* synthetic */ Ref.ObjectRef<Object> $lastValue;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1505MY3jR(JQAVH jqavh, Ref.ObjectRef<Object> objectRef, Continuation<? super C1505MY3jR> continuation) {
                super(1, continuation);
                this.$downstream = jqavh;
                this.$lastValue = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C1505MY3jR(this.$downstream, this.$lastValue, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    JQAVH jqavh = this.$downstream;
                    p257ib.EY5bX eY5bX = kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a;
                    Object obj2 = this.$lastValue.element;
                    if (obj2 == eY5bX) {
                        obj2 = null;
                    }
                    this.label = 1;
                    if (jqavh.emit(obj2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$lastValue.element = null;
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C1505MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ HicDZW $this_debounceInternal;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.Gyx10a$MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1506MY3jR implements JQAVH {
                public final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi njNibPNp;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.Gyx10a$MY3jR$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1507MY3jR extends ContinuationImpl {
                    int label;
                    /* synthetic */ Object result;

                    public C1507MY3jR(Continuation<? super C1507MY3jR> continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C1506MY3jR.this.emit(null, this);
                    }
                }

                public C1506MY3jR(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
                    this.njNibPNp = jmXmcSi;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1507MY3jR c1507MY3jR;
                    if (continuation instanceof C1507MY3jR) {
                        c1507MY3jR = (C1507MY3jR) continuation;
                        int i10 = c1507MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1507MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1507MY3jR = new C1507MY3jR(continuation);
                        }
                    } else {
                        c1507MY3jR = new C1507MY3jR(continuation);
                    }
                    Object obj2 = c1507MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1507MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.channels.JmXmcSi jmXmcSi = this.njNibPNp;
                        if (obj == null) {
                            obj = kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a;
                        }
                        c1507MY3jR.label = 1;
                        if (jmXmcSi.nyeBEo(obj, c1507MY3jR) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(HicDZW hicDZW, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$this_debounceInternal = hicDZW;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$this_debounceInternal, continuation);
                rfq3aa8.L$0 = obj;
                return rfq3aa8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                    HicDZW hicDZW = this.$this_debounceInternal;
                    C1506MY3jR c1506MY3jR = new C1506MY3jR(jmXmcSi);
                    this.label = 1;
                    if (hicDZW.collect(c1506MY3jR, this) == coroutine_suspended) {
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
                return ((RFQ3AA8) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Function1<Object, Long> function1, HicDZW hicDZW, Continuation<? super MY3jR> continuation) {
            super(3, continuation);
            this.$timeoutMillisSelector = function1;
            this.$this_debounceInternal = hicDZW;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0066  */
        /* JADX WARN: Code duplicated, block: B:16:0x006f  */
        /* JADX WARN: Code duplicated, block: B:18:0x0075  */
        /* JADX WARN: Code duplicated, block: B:21:0x0088  */
        /* JADX WARN: Code duplicated, block: B:23:0x008c  */
        /* JADX WARN: Code duplicated, block: B:25:0x0090  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a4 A[PHI: r1 r5 r6 r7
  0x00a4: PHI (r1v3 kotlin.jvm.internal.Ref$LongRef) = (r1v5 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r5v3 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r5v5 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r6v2 kotlinx.coroutines.channels.XR9Xco) = 
  (r6v4 kotlinx.coroutines.channels.XR9Xco)
  (r6v5 kotlinx.coroutines.channels.XR9Xco)
  (r6v5 kotlinx.coroutines.channels.XR9Xco)
 binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r7v2 kotlinx.coroutines.flow.JQAVH) = (r7v4 kotlinx.coroutines.flow.JQAVH), (r7v5 kotlinx.coroutines.flow.JQAVH), (r7v5 kotlinx.coroutines.flow.JQAVH) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
        
            if (r7.emit(r15, r14) == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
        
            if (r7.yxejkub(r14) == r0) goto L38;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e2 -> B:7:0x001e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Gyx10a.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, JQAVH jqavh, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(this.$timeoutMillisSelector, this.$this_debounceInternal, continuation);
            mY3jR.L$0 = qLaNltKD;
            mY3jR.L$1 = jqavh;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final HicDZW aXYSYCVY(HicDZW hicDZW, final long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? hicDZW : ivfTYNl(hicDZW, new Function1() { // from class: kotlinx.coroutines.flow.VI3TfJlk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(Gyx10a.zDWsfFRp(j10, obj));
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    public static final HicDZW eLbhX59K(HicDZW hicDZW, Function1 function1) {
        return ivfTYNl(hicDZW, function1);
    }

    public static final HicDZW ivfTYNl(HicDZW hicDZW, Function1 function1) {
        return kotlinx.coroutines.flow.internal.VI3TfJlk.aXYSYCVY(new MY3jR(function1, hicDZW, null));
    }

    public static final long zDWsfFRp(long j10, Object obj) {
        return j10;
    }
}
