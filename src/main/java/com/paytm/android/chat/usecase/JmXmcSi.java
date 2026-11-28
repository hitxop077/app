package com.paytm.android.chat.usecase;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi implements AXWzg4r {
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR aXYSYCVY;
    public final com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd eLbhX59K;
    public final com.paytm.android.chat.usecase.messaging.MY3jR eszJ2B0a;
    public final UjGBKKw ivfTYNl;
    public final com.paytm.android.chat.data.MY3jR zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.usecase.JmXmcSi$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes9.dex */
        public static final class C1012AAnYcst extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;

            public C1012AAnYcst(Continuation<? super C1012AAnYcst> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1012AAnYcst c1012AAnYcst = new C1012AAnYcst(continuation);
                c1012AAnYcst.I$0 = ((Number) obj).intValue();
                return c1012AAnYcst;
            }

            public final Object invoke(int i10, Continuation<? super Unit> continuation) {
                return ((C1012AAnYcst) create(Integer.valueOf(i10), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: com.paytm.android.chat.usecase.JmXmcSi$AAnYcst$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1013MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1013MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1013MY3jR c1013MY3jR;
                    if (continuation instanceof C1013MY3jR) {
                        c1013MY3jR = (C1013MY3jR) continuation;
                        int i10 = c1013MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1013MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1013MY3jR = new C1013MY3jR(continuation);
                        }
                    } else {
                        c1013MY3jR = new C1013MY3jR(continuation);
                    }
                    Object obj2 = c1013MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1013MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        Integer numBoxInt = Boxing.boxInt(((Number) obj).intValue() <= 0 ? 0 : 1);
                        c1013MY3jR.label = 1;
                        if (jqavh.emit(numBoxInt, c1013MY3jR) == coroutine_suspended) {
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

            public LNd998w(kotlinx.coroutines.flow.HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes9.dex */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.I$0 = ((Number) obj).intValue();
                return mY3jR;
            }

            public final Object invoke(int i10, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(Integer.valueOf(i10), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ JmXmcSi this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(JmXmcSi jmXmcSi, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.this$0 = jmXmcSi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR = this.this$0.aXYSYCVY;
                this.label = 1;
                Object objOZ7qYn = mY3jR.oZ7qYn(this);
                return objOZ7qYn == coroutine_suspended ? coroutine_suspended : objOZ7qYn;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = JmXmcSi.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00ca, code lost:
        
            if (kotlinx.coroutines.flow.Lx1jI.bsO5Vo(r1, r8, r7) == r0) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.JmXmcSi.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public JmXmcSi(com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs, com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd localDS, com.paytm.android.chat.data.MY3jR configStore, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(localDS, "localDS");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = daakRolloutUseCase;
        this.aXYSYCVY = prefs;
        this.eLbhX59K = localDS;
        this.zDWsfFRp = configStore;
        this.ivfTYNl = ioDispatcher;
    }

    @Override // com.paytm.android.chat.usecase.AXWzg4r
    public kotlinx.coroutines.flow.HicDZW eszJ2B0a() {
        return kotlinx.coroutines.flow.Lx1jI.sgXstV(kotlinx.coroutines.flow.Lx1jI.egsKh(new AAnYcst(null)), this.ivfTYNl);
    }
}
