package com.paytm.android.chat.connectivity;

import V2.LastMessage;
import V2.Sender;
import android.content.Context;
import com.paytm.android.chat.utils.notification.N1vNRFSd;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import p126e3.LNd998w;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final C0926MY3jR uYRSwDm = new C0926MY3jR(null);
    public static final int yxejkub = 8;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 aXYSYCVY;
    public final LNd998w dUI84;
    public final N1vNRFSd eLbhX59K;
    public final Context eszJ2B0a;
    public final com.paytm.android.chat.usecase.eventflux.LNd998w ivfTYNl;
    public final com.paytm.android.chat.data.MY3jR oZ7qYn;
    public final com.paytm.android.chat.usecase.eventflux.MY3jR osx7Pl0E;
    public final p644v3.MY3jR q1ORKN;
    public final com.paytm.android.chat.usecase.messaging.MY3jR qLLw0g;
    public final p157f3.MY3jR rjljd6i;
    public final UjGBKKw uTIfLNK0;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR zDWsfFRp;
    public final com.paytm.android.chat.AAnYcst zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        /* JADX INFO: renamed from: com.paytm.android.chat.connectivity.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0924MY3jR implements JQAVH {
            public final /* synthetic */ JQAVH njNibPNp;
            public final /* synthetic */ MY3jR vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.connectivity.MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes9.dex */
            public static final class C0925MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0925MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0924MY3jR.this.emit(null, this);
                }
            }

            public C0924MY3jR(JQAVH jqavh, MY3jR mY3jR) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = mY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0925MY3jR c0925MY3jR;
                Object objM429constructorimpl;
                if (continuation instanceof C0925MY3jR) {
                    c0925MY3jR = (C0925MY3jR) continuation;
                    int i10 = c0925MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0925MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0925MY3jR = new C0925MY3jR(continuation);
                    }
                } else {
                    c0925MY3jR = new C0925MY3jR(continuation);
                }
                Object obj2 = c0925MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0925MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    JQAVH jqavh = this.njNibPNp;
                    p702x3.RFQ3AA8 rfq3aa8 = (p702x3.RFQ3AA8) obj;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(EMQXMessageClassifierKt.eszJ2B0a(rfq3aa8));
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                    }
                    Result.m432exceptionOrNullimpl(objM429constructorimpl);
                    if (Result.m435isFailureimpl(objM429constructorimpl)) {
                        objM429constructorimpl = null;
                    }
                    if (objM429constructorimpl != null) {
                        c0925MY3jR.label = 1;
                        if (jqavh.emit(objM429constructorimpl, c0925MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        public AAnYcst(HicDZW hicDZW, MY3jR mY3jR) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = mY3jR;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C0924MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.connectivity.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0926MY3jR {
        public /* synthetic */ C0926MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0926MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class RFQ3AA8 implements JQAVH {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes9.dex */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ F2.MY3jR $event;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX INFO: renamed from: com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0927MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ F2.MY3jR $event;
                int label;
                final /* synthetic */ MY3jR this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0927MY3jR(MY3jR mY3jR, F2.MY3jR mY3jR2, Continuation<? super C0927MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = mY3jR;
                    this.$event = mY3jR2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0927MY3jR(this.this$0, this.$event, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        com.paytm.android.chat.usecase.eventflux.MY3jR mY3jR = this.this$0.osx7Pl0E;
                        F2.MY3jR mY3jR2 = this.$event;
                        this.label = 1;
                        if (mY3jR.eszJ2B0a(mY3jR2, "emqx", this) == coroutine_suspended) {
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
                    return ((C0927MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(MY3jR mY3jR, F2.MY3jR mY3jR2, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = mY3jR;
                this.$event = mY3jR2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.this$0, this.$event, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Lx1jI.zDWsfFRp((QLaNltKD) this.L$0, null, null, new C0927MY3jR(this.this$0, this.$event, null), 3, null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes9.dex */
        public static final class C0928MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ F2.MY3jR $event;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX INFO: renamed from: com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0929MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ F2.MY3jR $event;
                private /* synthetic */ Object L$0;
                Object L$1;
                Object L$2;
                int label;
                final /* synthetic */ MY3jR this$0;

                /* JADX INFO: renamed from: com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0930MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ F2.MY3jR $event;
                    int label;
                    final /* synthetic */ MY3jR this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0930MY3jR(MY3jR mY3jR, F2.MY3jR mY3jR2, Continuation<? super C0930MY3jR> continuation) {
                        super(2, continuation);
                        this.this$0 = mY3jR;
                        this.$event = mY3jR2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0930MY3jR(this.this$0, this.$event, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Sender sender;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            String userId = this.this$0.zDWsfFRp.getUserId();
                            LastMessage lastMessage = ((F2.MY3jR.AAnYcst) this.$event).zDWsfFRp().getLastMessage();
                            if (!Intrinsics.areEqual(userId, (lastMessage == null || (sender = lastMessage.getSender()) == null) ? null : sender.getUserId())) {
                                com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR = this.this$0.zDWsfFRp;
                                this.label = 1;
                                if (mY3jR.eLbhX59K(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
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
                        return ((C0930MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0929MY3jR(F2.MY3jR mY3jR, MY3jR mY3jR2, Continuation<? super C0929MY3jR> continuation) {
                    super(2, continuation);
                    this.$event = mY3jR;
                    this.this$0 = mY3jR2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0929MY3jR c0929MY3jR = new C0929MY3jR(this.$event, this.this$0, continuation);
                    c0929MY3jR.L$0 = obj;
                    return c0929MY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM429constructorimpl;
                    QLaNltKD qLaNltKD;
                    F2.MY3jR mY3jR;
                    MY3jR mY3jR2;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    try {
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            QLaNltKD qLaNltKD2 = (QLaNltKD) this.L$0;
                            F2.MY3jR mY3jR3 = this.$event;
                            MY3jR mY3jR4 = this.this$0;
                            Result.Companion companion = Result.INSTANCE;
                            U080F u080fEszJ2B0a = U080F.pXVfQS.eszJ2B0a(((F2.MY3jR.AAnYcst) mY3jR3).zDWsfFRp());
                            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = mY3jR4.aXYSYCVY;
                            this.L$0 = mY3jR3;
                            this.L$1 = mY3jR4;
                            this.L$2 = qLaNltKD2;
                            this.label = 1;
                            if (rfq3aa8.pIeOLUO0(u080fEszJ2B0a, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            qLaNltKD = qLaNltKD2;
                            mY3jR = mY3jR3;
                            mY3jR2 = mY3jR4;
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            QLaNltKD qLaNltKD3 = (QLaNltKD) this.L$2;
                            mY3jR2 = (MY3jR) this.L$1;
                            mY3jR = (F2.MY3jR) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            qLaNltKD = qLaNltKD3;
                        }
                        objM429constructorimpl = Result.m429constructorimpl(Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C0930MY3jR(mY3jR2, mY3jR, null), 3, null));
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                    if (thM432exceptionOrNullimpl != null) {
                        thM432exceptionOrNullimpl.getMessage();
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C0929MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0928MY3jR(F2.MY3jR mY3jR, MY3jR mY3jR2, Continuation<? super C0928MY3jR> continuation) {
                super(2, continuation);
                this.$event = mY3jR;
                this.this$0 = mY3jR2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0928MY3jR c0928MY3jR = new C0928MY3jR(this.$event, this.this$0, continuation);
                c0928MY3jR.L$0 = obj;
                return c0928MY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Lx1jI.zDWsfFRp((QLaNltKD) this.L$0, null, null, new C0929MY3jR(this.$event, this.this$0, null), 3, null);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super IDClkQ0> continuation) {
                return ((C0928MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes9.dex */
        public static final class C0931RFQ3AA8 extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public C0931RFQ3AA8(Continuation<? super C0931RFQ3AA8> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return RFQ3AA8.this.emit(null, this);
            }
        }

        public RFQ3AA8() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
        
            if (kotlinx.coroutines.YcaGN.dUI84(r8, r0) == r1) goto L23;
         */
        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(F2.MY3jR r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.paytm.android.chat.connectivity.MY3jR.RFQ3AA8.C0931RFQ3AA8
                if (r0 == 0) goto L13
                r0 = r8
                com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$RFQ3AA8 r0 = (com.paytm.android.chat.connectivity.MY3jR.RFQ3AA8.C0931RFQ3AA8) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$RFQ3AA8 r0 = new com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$RFQ3AA8
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L3e
                if (r2 == r4) goto L36
                if (r2 != r3) goto L2d
                kotlin.ResultKt.throwOnFailure(r8)
                goto L6c
            L2d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                r8 = 0
                java.lang.String r8 = r0kc3.RR.HKdYpEQOaC.xMSLX
                r7.<init>(r8)
                throw r7
            L36:
                java.lang.Object r7 = r0.L$0
                F2.MY3jR r7 = (F2.MY3jR) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L5a
            L3e:
                kotlin.ResultKt.throwOnFailure(r8)
                java.util.Objects.toString(r7)
                boolean r8 = r7 instanceof F2.MY3jR.AAnYcst
                if (r8 == 0) goto L5a
                com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$MY3jR r8 = new com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$MY3jR
                com.paytm.android.chat.connectivity.MY3jR r2 = com.paytm.android.chat.connectivity.MY3jR.this
                r8.<init>(r7, r2, r5)
                r0.L$0 = r7
                r0.label = r4
                java.lang.Object r8 = kotlinx.coroutines.YcaGN.dUI84(r8, r0)
                if (r8 != r1) goto L5a
                goto L6b
            L5a:
                com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$AAnYcst r8 = new com.paytm.android.chat.connectivity.MY3jR$RFQ3AA8$AAnYcst
                com.paytm.android.chat.connectivity.MY3jR r2 = com.paytm.android.chat.connectivity.MY3jR.this
                r8.<init>(r2, r7, r5)
                r0.L$0 = r5
                r0.label = r3
                java.lang.Object r7 = kotlinx.coroutines.YcaGN.dUI84(r8, r0)
                if (r7 != r1) goto L6c
            L6b:
                return r1
            L6c:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.connectivity.MY3jR.RFQ3AA8.emit(F2.MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public MY3jR(Context context, com.paytm.android.chat.data.repository.RFQ3AA8 repository, N1vNRFSd notificationManager, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs, com.paytm.android.chat.usecase.eventflux.LNd998w publishEventUseCase, com.paytm.android.chat.usecase.eventflux.MY3jR newPublishEventUseCase, LNd998w utility, com.paytm.android.chat.data.MY3jR configStore, p157f3.MY3jR channelUpdateBatcher, com.paytm.android.chat.AAnYcst communicator, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, p644v3.MY3jR emqx, UjGBKKw defaultDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(publishEventUseCase, "publishEventUseCase");
        Intrinsics.checkNotNullParameter(newPublishEventUseCase, "newPublishEventUseCase");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(channelUpdateBatcher, "channelUpdateBatcher");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(emqx, "emqx");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.eszJ2B0a = context;
        this.aXYSYCVY = repository;
        this.eLbhX59K = notificationManager;
        this.zDWsfFRp = prefs;
        this.ivfTYNl = publishEventUseCase;
        this.osx7Pl0E = newPublishEventUseCase;
        this.dUI84 = utility;
        this.oZ7qYn = configStore;
        this.rjljd6i = channelUpdateBatcher;
        this.zPJpxWz = communicator;
        this.qLLw0g = daakRolloutUseCase;
        this.q1ORKN = emqx;
        this.uTIfLNK0 = defaultDispatcher;
    }

    public final Object ivfTYNl(Continuation continuation) {
        Object objCollect = new AAnYcst(this.q1ORKN.q1ORKN(), this).collect(new RFQ3AA8(), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object zDWsfFRp(Continuation continuation) {
        return Unit.INSTANCE;
    }
}
