package androidx.paging;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw {
    public final ECK8f aXYSYCVY;
    public final Function0 dUI84;
    public final YcaGN eLbhX59K;
    public final Object eszJ2B0a;
    public final DrXCNOo9 ivfTYNl;
    public final O5Z56VT6 oZ7qYn;
    public final ZTkvew3 osx7Pl0E;
    public final kotlinx.coroutines.IMpOqqn q1ORKN;
    public final UvR31Td.MY3jR qLLw0g;
    public final AtomicBoolean rjljd6i;
    public final kotlinx.coroutines.flow.HicDZW uTIfLNK0;
    public final kotlinx.coroutines.flow.HicDZW zDWsfFRp;
    public final kotlinx.coroutines.channels.W7Cnq5 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ RkdvoZ $loadType$inlined;
        int I$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ UjGBKKw this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Continuation continuation, UjGBKKw ujGBKKw, RkdvoZ rkdvoZ) {
            super(3, continuation);
            this.this$0 = ujGBKKw;
            this.$loadType$inlined = rkdvoZ;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((kotlinx.coroutines.flow.JQAVH) obj, (Integer) obj2, (Continuation<? super Unit>) obj3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00c5, code lost:
        
            if (kotlinx.coroutines.flow.Lx1jI.bsO5Vo(r7, r12, r11) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.UjGBKKw.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Integer num, Continuation<? super Unit> continuation) {
            AAnYcst aAnYcst = new AAnYcst(continuation, this.this$0, this.$loadType$inlined);
            aAnYcst.L$0 = jqavh;
            aAnYcst.L$1 = num;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UjGBKKw.this.new Bv3FS(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            if (r1.rJCQt16(r7, r3, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.L$2
                androidx.paging.UjGBKKw r1 = (androidx.paging.UjGBKKw) r1
                java.lang.Object r3 = r6.L$1
                lb.MY3jR r3 = (p349lb.MY3jR) r3
                java.lang.Object r5 = r6.L$0
                androidx.paging.UvR31Td$MY3jR r5 = (androidx.paging.UvR31Td.MY3jR) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L48
            L2b:
                kotlin.ResultKt.throwOnFailure(r7)
                androidx.paging.UjGBKKw r1 = androidx.paging.UjGBKKw.this
                androidx.paging.UvR31Td$MY3jR r5 = androidx.paging.UjGBKKw.qLLw0g(r1)
                lb.MY3jR r7 = androidx.paging.UvR31Td.MY3jR.eszJ2B0a(r5)
                r6.L$0 = r5
                r6.L$1 = r7
                r6.L$2 = r1
                r6.label = r3
                java.lang.Object r3 = r7.osx7Pl0E(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                androidx.paging.UvR31Td r7 = androidx.paging.UvR31Td.MY3jR.aXYSYCVY(r5)     // Catch: java.lang.Throwable -> L67
                kotlinx.coroutines.flow.HicDZW r7 = r7.osx7Pl0E()     // Catch: java.lang.Throwable -> L67
                r3.dUI84(r4)
                androidx.paging.RkdvoZ r3 = androidx.paging.RkdvoZ.PREPEND
                r6.L$0 = r4
                r6.L$1 = r4
                r6.L$2 = r4
                r6.label = r2
                java.lang.Object r7 = androidx.paging.UjGBKKw.eszJ2B0a(r1, r7, r3, r6)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L67:
                r7 = move-exception
                r3.dUI84(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.UjGBKKw.Bv3FS.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UjGBKKw.this.oyaOvpOs(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $retryChannel;
            int label;
            final /* synthetic */ UjGBKKw this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 njNibPNp;

                public MY3jR(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5) {
                    this.njNibPNp = w7Cnq5;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Unit unit, Continuation continuation) {
                    this.njNibPNp.eLbhX59K(unit);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(UjGBKKw ujGBKKw, kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = ujGBKKw;
                this.$retryChannel = w7Cnq5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$retryChannel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZW = this.this$0.zDWsfFRp;
                    MY3jR mY3jR = new MY3jR(this.$retryChannel);
                    this.label = 1;
                    if (hicDZW.collect(mY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Q5YIo $$this$cancelableChannelFlow;
            int label;
            final /* synthetic */ UjGBKKw this$0;

            /* JADX INFO: renamed from: androidx.paging.UjGBKKw$HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0664MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ Q5YIo njNibPNp;

                /* JADX INFO: renamed from: androidx.paging.UjGBKKw$HicDZW$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0665MY3jR extends ContinuationImpl {
                    int label;
                    /* synthetic */ Object result;

                    public C0665MY3jR(Continuation<? super C0665MY3jR> continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C0664MY3jR.this.emit(null, this);
                    }
                }

                public C0664MY3jR(Q5YIo q5YIo) {
                    this.njNibPNp = q5YIo;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(RNKsLmd rNKsLmd, Continuation continuation) {
                    C0665MY3jR c0665MY3jR;
                    if (continuation instanceof C0665MY3jR) {
                        c0665MY3jR = (C0665MY3jR) continuation;
                        int i10 = c0665MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0665MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c0665MY3jR = new C0665MY3jR(continuation);
                        }
                    } else {
                        c0665MY3jR = new C0665MY3jR(continuation);
                    }
                    Object obj = c0665MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c0665MY3jR.label;
                    try {
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj);
                            Q5YIo q5YIo = this.njNibPNp;
                            c0665MY3jR.label = 1;
                            if (q5YIo.nyeBEo(rNKsLmd, c0665MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    } catch (kotlinx.coroutines.channels.VI3TfJlk unused) {
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UjGBKKw ujGBKKw, Q5YIo q5YIo, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = ujGBKKw;
                this.$$this$cancelableChannelFlow = q5YIo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$$this$cancelableChannelFlow, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZWUYRSwDm = kotlinx.coroutines.flow.Lx1jI.uYRSwDm(this.this$0.zPJpxWz);
                    C0664MY3jR c0664MY3jR = new C0664MY3jR(this.$$this$cancelableChannelFlow);
                    this.label = 1;
                    if (hicDZWUYRSwDm.collect(c0664MY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $retryChannel;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ UjGBKKw this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ UjGBKKw njNibPNp;
                public final /* synthetic */ kotlinx.coroutines.QLaNltKD vo5p9AUA;

                /* JADX INFO: compiled from: Obfuscated */
                public static final class AAnYcst extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    int label;
                    /* synthetic */ Object result;

                    public AAnYcst(Continuation<? super AAnYcst> continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                /* JADX INFO: renamed from: androidx.paging.UjGBKKw$HicDZW$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public /* synthetic */ class C0666MY3jR {
                    public static final /* synthetic */ int[] eszJ2B0a;

                    static {
                        int[] iArr = new int[RkdvoZ.values().length];
                        try {
                            iArr[RkdvoZ.REFRESH.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        eszJ2B0a = iArr;
                    }
                }

                public MY3jR(UjGBKKw ujGBKKw, kotlinx.coroutines.QLaNltKD qLaNltKD) {
                    this.njNibPNp = ujGBKKw;
                    this.vo5p9AUA = qLaNltKD;
                }

                /* JADX WARN: Code duplicated, block: B:104:0x037f  */
                /* JADX WARN: Code duplicated, block: B:107:0x038d  */
                /* JADX WARN: Code duplicated, block: B:108:0x0391  */
                /* JADX WARN: Code duplicated, block: B:111:0x03b5  */
                /* JADX WARN: Code duplicated, block: B:117:0x03e8  */
                /* JADX WARN: Code duplicated, block: B:120:0x03f0  */
                /* JADX WARN: Code duplicated, block: B:127:0x0426 A[PHI: r5 r6 r7
  0x0426: PHI (r5v52 kotlinx.coroutines.QLaNltKD) = (r5v47 kotlinx.coroutines.QLaNltKD), (r5v53 kotlinx.coroutines.QLaNltKD), (r5v53 kotlinx.coroutines.QLaNltKD) binds: [B:119:0x03ee, B:125:0x0421, B:126:0x0423] A[DONT_GENERATE, DONT_INLINE]
  0x0426: PHI (r6v54 androidx.paging.UjGBKKw) = (r6v48 androidx.paging.UjGBKKw), (r6v55 androidx.paging.UjGBKKw), (r6v55 androidx.paging.UjGBKKw) binds: [B:119:0x03ee, B:125:0x0421, B:126:0x0423] A[DONT_GENERATE, DONT_INLINE]
  0x0426: PHI (r7v38 androidx.paging.LksRT6) = (r7v33 androidx.paging.LksRT6), (r7v39 androidx.paging.LksRT6), (r7v39 androidx.paging.LksRT6) binds: [B:119:0x03ee, B:125:0x0421, B:126:0x0423] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:134:0x0434 A[PHI: r1 r4 r14
  0x0434: PHI (r1v53 androidx.paging.LksRT6) = (r1v28 androidx.paging.LksRT6), (r1v60 androidx.paging.LksRT6) binds: [B:89:0x0328, B:127:0x0426] A[DONT_GENERATE, DONT_INLINE]
  0x0434: PHI (r4v52 kotlinx.coroutines.QLaNltKD) = (r4v26 kotlinx.coroutines.QLaNltKD), (r4v55 kotlinx.coroutines.QLaNltKD) binds: [B:89:0x0328, B:127:0x0426] A[DONT_GENERATE, DONT_INLINE]
  0x0434: PHI (r14v51 androidx.paging.UjGBKKw) = (r14v28 androidx.paging.UjGBKKw), (r14v52 androidx.paging.UjGBKKw) binds: [B:89:0x0328, B:127:0x0426] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:136:0x043e  */
                /* JADX WARN: Code duplicated, block: B:138:0x0442  */
                /* JADX WARN: Code duplicated, block: B:141:0x0460  */
                /* JADX WARN: Code duplicated, block: B:144:0x047c  */
                /* JADX WARN: Code duplicated, block: B:145:0x047e  */
                /* JADX WARN: Code duplicated, block: B:150:0x048d  */
                /* JADX WARN: Code duplicated, block: B:153:0x049a  */
                /* JADX WARN: Code duplicated, block: B:154:0x049e  */
                /* JADX WARN: Code duplicated, block: B:157:0x04bf  */
                /* JADX WARN: Code duplicated, block: B:163:0x04f1  */
                /* JADX WARN: Code duplicated, block: B:166:0x04f6  */
                /* JADX WARN: Code duplicated, block: B:169:0x0511  */
                /* JADX WARN: Code duplicated, block: B:173:0x0529  */
                /* JADX WARN: Code duplicated, block: B:55:0x025b  */
                /* JADX WARN: Code duplicated, block: B:58:0x026e  */
                /* JADX WARN: Code duplicated, block: B:61:0x027c  */
                /* JADX WARN: Code duplicated, block: B:62:0x0280  */
                /* JADX WARN: Code duplicated, block: B:65:0x02a3  */
                /* JADX WARN: Code duplicated, block: B:71:0x02d5  */
                /* JADX WARN: Code duplicated, block: B:74:0x02dd  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code duplicated, block: B:81:0x0312 A[PHI: r5 r6 r7
  0x0312: PHI (r5v27 kotlinx.coroutines.QLaNltKD) = (r5v22 kotlinx.coroutines.QLaNltKD), (r5v28 kotlinx.coroutines.QLaNltKD), (r5v28 kotlinx.coroutines.QLaNltKD) binds: [B:73:0x02db, B:79:0x030d, B:80:0x030f] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r6v29 androidx.paging.UjGBKKw) = (r6v20 androidx.paging.UjGBKKw), (r6v30 androidx.paging.UjGBKKw), (r6v30 androidx.paging.UjGBKKw) binds: [B:73:0x02db, B:79:0x030d, B:80:0x030f] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r7v16 androidx.paging.LksRT6) = (r7v12 androidx.paging.LksRT6), (r7v17 androidx.paging.LksRT6), (r7v17 androidx.paging.LksRT6) binds: [B:73:0x02db, B:79:0x030d, B:80:0x030f] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:88:0x0320 A[PHI: r1 r4 r14
  0x0320: PHI (r1v28 androidx.paging.LksRT6) = (r1v7 androidx.paging.LksRT6), (r1v31 androidx.paging.LksRT6) binds: [B:57:0x026c, B:81:0x0312] A[DONT_GENERATE, DONT_INLINE]
  0x0320: PHI (r4v26 kotlinx.coroutines.QLaNltKD) = (r4v6 kotlinx.coroutines.QLaNltKD), (r4v29 kotlinx.coroutines.QLaNltKD) binds: [B:57:0x026c, B:81:0x0312] A[DONT_GENERATE, DONT_INLINE]
  0x0320: PHI (r14v28 androidx.paging.UjGBKKw) = (r14v9 androidx.paging.UjGBKKw), (r14v29 androidx.paging.UjGBKKw) binds: [B:57:0x026c, B:81:0x0312] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:90:0x032a  */
                /* JADX WARN: Code duplicated, block: B:92:0x032e  */
                /* JADX WARN: Code duplicated, block: B:95:0x034d  */
                /* JADX WARN: Code duplicated, block: B:98:0x036d  */
                /* JADX WARN: Code duplicated, block: B:99:0x036f  */
                /* JADX WARN: Code restructure failed: missing block: B:121:0x040a, code lost:
                
                    if (r1.osx7Pl0E(null, r13) == r0) goto L168;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:75:0x02f6, code lost:
                
                    if (r1.osx7Pl0E(null, r13) == r0) goto L168;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0, types: [int] */
                /* JADX WARN: Type inference failed for: r1v1, types: [lb.MY3jR] */
                /* JADX WARN: Type inference failed for: r1v14, types: [lb.MY3jR] */
                /* JADX WARN: Type inference failed for: r1v2, types: [lb.MY3jR] */
                /* JADX WARN: Type inference failed for: r1v3, types: [lb.MY3jR] */
                /* JADX WARN: Type inference failed for: r1v39, types: [lb.MY3jR] */
                /* JADX WARN: Type inference failed for: r1v68, types: [lb.MY3jR] */
                /* JADX WARN: Type inference failed for: r1v86 */
                /* JADX WARN: Type inference failed for: r1v87 */
                /* JADX WARN: Type inference failed for: r1v89 */
                /* JADX WARN: Type inference failed for: r1v90 */
                /* JADX WARN: Type inference failed for: r1v92 */
                /* JADX WARN: Type inference failed for: r1v93 */
                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(kotlin.Unit r13, kotlin.coroutines.Continuation r14) {
                    /*
                        Method dump skipped, instruction units count: 1382
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.UjGBKKw.HicDZW.RFQ3AA8.MY3jR.emit(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, UjGBKKw ujGBKKw, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$retryChannel = w7Cnq5;
                this.this$0 = ujGBKKw;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$retryChannel, this.this$0, continuation);
                rfq3aa8.L$0 = obj;
                return rfq3aa8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    kotlinx.coroutines.flow.HicDZW hicDZWUYRSwDm = kotlinx.coroutines.flow.Lx1jI.uYRSwDm(this.$retryChannel);
                    MY3jR mY3jR = new MY3jR(this.this$0, qLaNltKD);
                    this.label = 1;
                    if (hicDZWUYRSwDm.collect(mY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = UjGBKKw.this.new HicDZW(continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Q5YIo q5YIo, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(q5YIo, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00de  */
        /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:39:0x010f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Q5YIo q5YIo;
            DrXCNOo9 drXCNOo9SMxPLer;
            ZTkvew3 zTkvew3;
            UvR31Td.MY3jR mY3jR;
            p349lb.MY3jR mY3jR2;
            Q5YIo q5YIo2;
            DrXCNOo9 drXCNOo9;
            UjGBKKw ujGBKKw;
            Q5YIo q5YIo3;
            UvR31Td.MY3jR mY3jR3;
            p349lb.MY3jR mY3jR4;
            Q5YIo q5YIo4;
            UvR31Td.MY3jR mY3jR5;
            H8UuVVi h8UuVViEszJ2B0a;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        mY3jR2 = (p349lb.MY3jR) this.L$3;
                        mY3jR = (UvR31Td.MY3jR) this.L$2;
                        drXCNOo9 = (DrXCNOo9) this.L$1;
                        q5YIo2 = (Q5YIo) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i10 == 2) {
                            q5YIo3 = (Q5YIo) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            mY3jR3 = UjGBKKw.this.qLLw0g;
                            mY3jR4 = mY3jR3.aXYSYCVY;
                            this.L$0 = q5YIo3;
                            this.L$1 = mY3jR3;
                            this.L$2 = mY3jR4;
                            this.label = 3;
                            if (mY3jR4.osx7Pl0E(null, this) != coroutine_suspended) {
                                q5YIo4 = q5YIo3;
                                mY3jR5 = mY3jR3;
                            }
                            return coroutine_suspended;
                        }
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p349lb.MY3jR mY3jR6 = (p349lb.MY3jR) this.L$2;
                        mY3jR5 = (UvR31Td.MY3jR) this.L$1;
                        q5YIo4 = (Q5YIo) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        mY3jR4 = mY3jR6;
                    }
                    try {
                        h8UuVViEszJ2B0a = mY3jR5.eLbhX59K.mTWLV().eszJ2B0a(RkdvoZ.REFRESH);
                        mY3jR4.dUI84(null);
                        if (!(h8UuVViEszJ2B0a instanceof H8UuVVi.MY3jR)) {
                            UjGBKKw.this.gA0EO(q5YIo4);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        mY3jR4.dUI84(null);
                        throw th2;
                    }
                }
                ResultKt.throwOnFailure(obj);
                q5YIo = (Q5YIo) this.L$0;
                if (!UjGBKKw.this.rjljd6i.compareAndSet(false, true)) {
                    throw new IllegalStateException("Attempt to collect twice from pageEventFlow, which is an illegal operation. Did you forget to call Flow<PagingData<*>>.cachedIn(coroutineScope)?");
                }
                kotlinx.coroutines.Lx1jI.zDWsfFRp(q5YIo, null, null, new MY3jR(UjGBKKw.this, q5YIo, null), 3, null);
                kotlinx.coroutines.channels.W7Cnq5 w7Cnq5AXYSYCVY = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(0, null, null, 6, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(q5YIo, null, null, new AAnYcst(UjGBKKw.this, w7Cnq5AXYSYCVY, null), 3, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(q5YIo, null, null, new RFQ3AA8(w7Cnq5AXYSYCVY, UjGBKKw.this, null), 3, null);
                drXCNOo9SMxPLer = UjGBKKw.this.sMxPLer();
                if (drXCNOo9SMxPLer == null) {
                    ujGBKKw = UjGBKKw.this;
                    this.L$0 = q5YIo;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 2;
                    if (ujGBKKw.rtsRj(this) != coroutine_suspended) {
                        q5YIo3 = q5YIo;
                        mY3jR3 = UjGBKKw.this.qLLw0g;
                        mY3jR4 = mY3jR3.aXYSYCVY;
                        this.L$0 = q5YIo3;
                        this.L$1 = mY3jR3;
                        this.L$2 = mY3jR4;
                        this.label = 3;
                        if (mY3jR4.osx7Pl0E(null, this) != coroutine_suspended) {
                            q5YIo4 = q5YIo3;
                            mY3jR5 = mY3jR3;
                            h8UuVViEszJ2B0a = mY3jR5.eLbhX59K.mTWLV().eszJ2B0a(RkdvoZ.REFRESH);
                            mY3jR4.dUI84(null);
                            if (!(h8UuVViEszJ2B0a instanceof H8UuVVi.MY3jR)) {
                                UjGBKKw.this.gA0EO(q5YIo4);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    UjGBKKw ujGBKKw2 = UjGBKKw.this;
                    zTkvew3 = ujGBKKw2.osx7Pl0E;
                    if (zTkvew3 == null) {
                        UvR31Td.MY3jR mY3jR7 = ujGBKKw2.qLLw0g;
                        p349lb.MY3jR mY3jR8 = mY3jR7.aXYSYCVY;
                        this.L$0 = q5YIo;
                        this.L$1 = drXCNOo9SMxPLer;
                        this.L$2 = mY3jR7;
                        this.L$3 = mY3jR8;
                        this.label = 1;
                        if (mY3jR8.osx7Pl0E(null, this) != coroutine_suspended) {
                            mY3jR = mY3jR7;
                            mY3jR2 = mY3jR8;
                            q5YIo2 = q5YIo;
                            drXCNOo9 = drXCNOo9SMxPLer;
                        }
                    } else {
                        drXCNOo9SMxPLer.zDWsfFRp(zTkvew3);
                        ujGBKKw = UjGBKKw.this;
                        this.L$0 = q5YIo;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 2;
                        if (ujGBKKw.rtsRj(this) != coroutine_suspended) {
                            q5YIo3 = q5YIo;
                            mY3jR3 = UjGBKKw.this.qLLw0g;
                            mY3jR4 = mY3jR3.aXYSYCVY;
                            this.L$0 = q5YIo3;
                            this.L$1 = mY3jR3;
                            this.L$2 = mY3jR4;
                            this.label = 3;
                            if (mY3jR4.osx7Pl0E(null, this) != coroutine_suspended) {
                                q5YIo4 = q5YIo3;
                                mY3jR5 = mY3jR3;
                                h8UuVViEszJ2B0a = mY3jR5.eLbhX59K.mTWLV().eszJ2B0a(RkdvoZ.REFRESH);
                                mY3jR4.dUI84(null);
                                if (!(h8UuVViEszJ2B0a instanceof H8UuVVi.MY3jR)) {
                                    UjGBKKw.this.gA0EO(q5YIo4);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }
                }
                return coroutine_suspended;
                ZTkvew3 zTkvew3DUI84 = mY3jR.eLbhX59K.dUI84(null);
                mY3jR2.dUI84(null);
                Q5YIo q5YIo5 = q5YIo2;
                zTkvew3 = zTkvew3DUI84;
                drXCNOo9SMxPLer = drXCNOo9;
                q5YIo = q5YIo5;
                drXCNOo9SMxPLer.zDWsfFRp(zTkvew3);
                ujGBKKw = UjGBKKw.this;
                this.L$0 = q5YIo;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                if (ujGBKKw.rtsRj(this) != coroutine_suspended) {
                    q5YIo3 = q5YIo;
                    mY3jR3 = UjGBKKw.this.qLLw0g;
                    mY3jR4 = mY3jR3.aXYSYCVY;
                    this.L$0 = q5YIo3;
                    this.L$1 = mY3jR3;
                    this.L$2 = mY3jR4;
                    this.label = 3;
                    if (mY3jR4.osx7Pl0E(null, this) != coroutine_suspended) {
                        q5YIo4 = q5YIo3;
                        mY3jR5 = mY3jR3;
                        h8UuVViEszJ2B0a = mY3jR5.eLbhX59K.mTWLV().eszJ2B0a(RkdvoZ.REFRESH);
                        mY3jR4.dUI84(null);
                        if (!(h8UuVViEszJ2B0a instanceof H8UuVVi.MY3jR)) {
                            UjGBKKw.this.gA0EO(q5YIo4);
                        }
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                mY3jR2.dUI84(null);
                throw th3;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = UjGBKKw.this.new JQAVH(continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x006d, code lost:
        
            if (r1.emit(r2, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L70
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.L$2
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                java.lang.Object r2 = r6.L$1
                lb.MY3jR r2 = (p349lb.MY3jR) r2
                java.lang.Object r5 = r6.L$0
                androidx.paging.UvR31Td$MY3jR r5 = (androidx.paging.UvR31Td.MY3jR) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4d
            L2b:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                androidx.paging.UjGBKKw r7 = androidx.paging.UjGBKKw.this
                androidx.paging.UvR31Td$MY3jR r5 = androidx.paging.UjGBKKw.qLLw0g(r7)
                lb.MY3jR r7 = androidx.paging.UvR31Td.MY3jR.eszJ2B0a(r5)
                r6.L$0 = r5
                r6.L$1 = r7
                r6.L$2 = r1
                r6.label = r2
                java.lang.Object r2 = r7.osx7Pl0E(r4, r6)
                if (r2 != r0) goto L4c
                goto L6f
            L4c:
                r2 = r7
            L4d:
                androidx.paging.UvR31Td r7 = androidx.paging.UvR31Td.MY3jR.aXYSYCVY(r5)     // Catch: java.lang.Throwable -> L73
                androidx.paging.GMtmhHQ r7 = r7.mTWLV()     // Catch: java.lang.Throwable -> L73
                androidx.paging.LksRT6 r7 = r7.zDWsfFRp()     // Catch: java.lang.Throwable -> L73
                r2.dUI84(r4)
                androidx.paging.RNKsLmd$RFQ3AA8 r2 = new androidx.paging.RNKsLmd$RFQ3AA8
                r2.<init>(r7, r4, r3, r4)
                r6.L$0 = r4
                r6.L$1 = r4
                r6.L$2 = r4
                r6.label = r3
                java.lang.Object r7 = r1.emit(r2, r6)
                if (r7 != r0) goto L70
            L6f:
                return r0
            L70:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L73:
                r7 = move-exception
                r2.dUI84(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.UjGBKKw.JQAVH.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ RkdvoZ vo5p9AUA;

        public LNd998w(RkdvoZ rkdvoZ) {
            this.vo5p9AUA = rkdvoZ;
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(NUIvmoc nUIvmoc, Continuation continuation) throws Throwable {
            Object objOyaOvpOs = UjGBKKw.this.oyaOvpOs(this.vo5p9AUA, nUIvmoc, continuation);
            return objOyaOvpOs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOyaOvpOs : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ UjGBKKw this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UjGBKKw ujGBKKw, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = ujGBKKw;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ROakya rOakya, Continuation<? super Boolean> continuation) {
                return ((MY3jR) create(rOakya, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ROakya rOakya = (ROakya) this.L$0;
                return Boxing.boxBoolean(rOakya.zDWsfFRp() * (-1) > this.this$0.eLbhX59K.osx7Pl0E || rOakya.eLbhX59K() * (-1) > this.this$0.eLbhX59K.osx7Pl0E);
            }
        }

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UjGBKKw.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWSVizei = kotlinx.coroutines.flow.Lx1jI.sVizei(UjGBKKw.this.oZ7qYn.eLbhX59K(RkdvoZ.APPEND), UjGBKKw.this.oZ7qYn.eLbhX59K(RkdvoZ.PREPEND));
                MY3jR mY3jR = new MY3jR(UjGBKKw.this, null);
                this.label = 1;
                obj = kotlinx.coroutines.flow.Lx1jI.wtGiK9b(hicDZWSVizei, mY3jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ROakya rOakya = (ROakya) obj;
            if (rOakya != null) {
                UjGBKKw ujGBKKw = UjGBKKw.this;
                IMpOqqn iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
                if (iMpOqqnEszJ2B0a != null && iMpOqqnEszJ2B0a.isLoggable(3)) {
                    iMpOqqnEszJ2B0a.eszJ2B0a(3, "Jump triggered on PagingSource " + ujGBKKw.bsO5Vo() + " by " + rOakya, null);
                }
                UjGBKKw.this.dUI84.invoke();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RkdvoZ.values().length];
            try {
                iArr[RkdvoZ.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RkdvoZ.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RkdvoZ.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ int vo5p9AUA;

            /* JADX INFO: renamed from: androidx.paging.UjGBKKw$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0667MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0667MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, int i10) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = i10;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0667MY3jR c0667MY3jR;
                if (continuation instanceof C0667MY3jR) {
                    c0667MY3jR = (C0667MY3jR) continuation;
                    int i10 = c0667MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0667MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0667MY3jR = new C0667MY3jR(continuation);
                    }
                } else {
                    c0667MY3jR = new C0667MY3jR(continuation);
                }
                Object obj2 = c0667MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0667MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    NUIvmoc nUIvmoc = new NUIvmoc(this.vo5p9AUA, (ROakya) obj);
                    c0667MY3jR.label = 1;
                    if (jqavh.emit(nUIvmoc, c0667MY3jR) == coroutine_suspended) {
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

        public N1vNRFSd(kotlinx.coroutines.flow.HicDZW hicDZW, int i10) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = i10;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
        final /* synthetic */ RkdvoZ $loadType;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(RkdvoZ rkdvoZ, Continuation<? super RFQ3AA8> continuation) {
            super(3, continuation);
            this.$loadType = rkdvoZ;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, Continuation<? super NUIvmoc> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$loadType, continuation);
            rfq3aa8.L$0 = nUIvmoc;
            rfq3aa8.L$1 = nUIvmoc2;
            return rfq3aa8.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NUIvmoc nUIvmoc = (NUIvmoc) this.L$0;
            NUIvmoc nUIvmoc2 = (NUIvmoc) this.L$1;
            return QChIE25g.eszJ2B0a(nUIvmoc2, nUIvmoc, this.$loadType) ? nUIvmoc2 : nUIvmoc;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UjGBKKw.this.new VVpVRy(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            if (r1.rJCQt16(r7, r3, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.L$2
                androidx.paging.UjGBKKw r1 = (androidx.paging.UjGBKKw) r1
                java.lang.Object r3 = r6.L$1
                lb.MY3jR r3 = (p349lb.MY3jR) r3
                java.lang.Object r5 = r6.L$0
                androidx.paging.UvR31Td$MY3jR r5 = (androidx.paging.UvR31Td.MY3jR) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L48
            L2b:
                kotlin.ResultKt.throwOnFailure(r7)
                androidx.paging.UjGBKKw r1 = androidx.paging.UjGBKKw.this
                androidx.paging.UvR31Td$MY3jR r5 = androidx.paging.UjGBKKw.qLLw0g(r1)
                lb.MY3jR r7 = androidx.paging.UvR31Td.MY3jR.eszJ2B0a(r5)
                r6.L$0 = r5
                r6.L$1 = r7
                r6.L$2 = r1
                r6.label = r3
                java.lang.Object r3 = r7.osx7Pl0E(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                androidx.paging.UvR31Td r7 = androidx.paging.UvR31Td.MY3jR.aXYSYCVY(r5)     // Catch: java.lang.Throwable -> L67
                kotlinx.coroutines.flow.HicDZW r7 = r7.ivfTYNl()     // Catch: java.lang.Throwable -> L67
                r3.dUI84(r4)
                androidx.paging.RkdvoZ r3 = androidx.paging.RkdvoZ.APPEND
                r6.L$0 = r4
                r6.L$1 = r4
                r6.L$2 = r4
                r6.label = r2
                java.lang.Object r7 = androidx.paging.UjGBKKw.eszJ2B0a(r1, r7, r3, r6)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L67:
                r7 = move-exception
                r3.dUI84(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.UjGBKKw.VVpVRy.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UjGBKKw.this.rtsRj(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UjGBKKw.this.jAM6dcNA(this);
        }
    }

    public UjGBKKw(Object obj, ECK8f pagingSource, YcaGN config, kotlinx.coroutines.flow.HicDZW retryFlow, DrXCNOo9 drXCNOo9, ZTkvew3 zTkvew3, Function0 jumpCallback) {
        Intrinsics.checkNotNullParameter(pagingSource, "pagingSource");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(retryFlow, "retryFlow");
        Intrinsics.checkNotNullParameter(jumpCallback, "jumpCallback");
        this.eszJ2B0a = obj;
        this.aXYSYCVY = pagingSource;
        this.eLbhX59K = config;
        this.zDWsfFRp = retryFlow;
        this.ivfTYNl = drXCNOo9;
        this.osx7Pl0E = zTkvew3;
        this.dUI84 = jumpCallback;
        if (config.osx7Pl0E != Integer.MIN_VALUE && !pagingSource.aXYSYCVY()) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.");
        }
        this.oZ7qYn = new O5Z56VT6();
        this.rjljd6i = new AtomicBoolean(false);
        this.zPJpxWz = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(-2, null, null, 6, null);
        this.qLLw0g = new UvR31Td.MY3jR(config);
        kotlinx.coroutines.IMpOqqn iMpOqqnAXYSYCVY = HUx1xD.aXYSYCVY(null, 1, null);
        this.q1ORKN = iMpOqqnAXYSYCVY;
        this.uTIfLNK0 = kotlinx.coroutines.flow.Lx1jI.hOK23P5(androidx.paging.W7Cnq5.eszJ2B0a(iMpOqqnAXYSYCVY, new HicDZW(null)), new JQAVH(null));
    }

    public final ECK8f bsO5Vo() {
        return this.aXYSYCVY;
    }

    public final ECK8f.MY3jR c1pvtY(RkdvoZ rkdvoZ, Object obj) {
        return ECK8f.MY3jR.eLbhX59K.eszJ2B0a(rkdvoZ, obj, rkdvoZ == RkdvoZ.REFRESH ? this.eLbhX59K.zDWsfFRp : this.eLbhX59K.eszJ2B0a, this.eLbhX59K.eLbhX59K);
    }

    public final String eImdmIyv(RkdvoZ rkdvoZ, Object obj, ECK8f.AAnYcst aAnYcst) {
        if (aAnYcst == null) {
            return "End " + rkdvoZ + " with loadkey " + obj + ". Load CANCELLED.";
        }
        return "End " + rkdvoZ + " with loadKey " + obj + ". Returned " + aAnYcst;
    }

    public final void eTQUrp() {
        mTWLV();
        this.aXYSYCVY.ivfTYNl();
    }

    public final void gA0EO(kotlinx.coroutines.QLaNltKD qLaNltKD) {
        if (this.eLbhX59K.osx7Pl0E != Integer.MIN_VALUE) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new Lx1jI(null), 3, null);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new Bv3FS(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new VVpVRy(null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object jAM6dcNA(Continuation continuation) {
        XbU7b xbU7b;
        UvR31Td.MY3jR mY3jR;
        UjGBKKw ujGBKKw;
        p349lb.MY3jR mY3jR2;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object obj = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR = this.qLLw0g;
            p349lb.MY3jR mY3jR3 = mY3jR.aXYSYCVY;
            xbU7b.L$0 = this;
            xbU7b.L$1 = mY3jR;
            xbU7b.L$2 = mY3jR3;
            xbU7b.label = 1;
            if (mY3jR3.osx7Pl0E(null, xbU7b) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ujGBKKw = this;
            mY3jR2 = mY3jR3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR2 = (p349lb.MY3jR) xbU7b.L$2;
            mY3jR = (UvR31Td.MY3jR) xbU7b.L$1;
            ujGBKKw = (UjGBKKw) xbU7b.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            return mY3jR.eLbhX59K.dUI84(ujGBKKw.oZ7qYn.aXYSYCVY());
        } finally {
            mY3jR2.dUI84(null);
        }
    }

    public final Object jdF33N(UvR31Td uvR31Td, RkdvoZ rkdvoZ, Continuation continuation) {
        H8UuVVi h8UuVViEszJ2B0a = uvR31Td.mTWLV().eszJ2B0a(rkdvoZ);
        H8UuVVi.AAnYcst aAnYcst = H8UuVVi.AAnYcst.aXYSYCVY;
        if (Intrinsics.areEqual(h8UuVViEszJ2B0a, aAnYcst)) {
            return Unit.INSTANCE;
        }
        uvR31Td.mTWLV().eLbhX59K(rkdvoZ, aAnYcst);
        Object objNyeBEo = this.zPJpxWz.nyeBEo(new RNKsLmd.RFQ3AA8(uvR31Td.mTWLV().zDWsfFRp(), null), continuation);
        return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
    }

    public final Object mK94T(UvR31Td uvR31Td, RkdvoZ rkdvoZ, int i10, int i11) {
        if (i10 == uvR31Td.zPJpxWz(rkdvoZ) && !(uvR31Td.mTWLV().eszJ2B0a(rkdvoZ) instanceof H8UuVVi.MY3jR) && i11 < this.eLbhX59K.aXYSYCVY) {
            return rkdvoZ == RkdvoZ.PREPEND ? ((ECK8f.AAnYcst.RFQ3AA8) CollectionsKt.first(uvR31Td.uTIfLNK0())).q1ORKN() : ((ECK8f.AAnYcst.RFQ3AA8) CollectionsKt.last(uvR31Td.uTIfLNK0())).qLLw0g();
        }
        return null;
    }

    public final void mTWLV() {
        IDClkQ0.MY3jR.eszJ2B0a(this.q1ORKN, null, 1, null);
    }

    public final kotlinx.coroutines.flow.HicDZW n84TFkA9() {
        return this.uTIfLNK0;
    }

    public final Object nyeBEo(RkdvoZ rkdvoZ, ROakya rOakya, Continuation continuation) throws Throwable {
        if (MY3jR.eszJ2B0a[rkdvoZ.ordinal()] == 1) {
            Object objRtsRj = rtsRj(continuation);
            return objRtsRj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRtsRj : Unit.INSTANCE;
        }
        if (rOakya == null) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        }
        this.oZ7qYn.eszJ2B0a(rkdvoZ, rOakya);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:173:0x0562  */
    /* JADX WARN: Code duplicated, block: B:175:0x0566  */
    /* JADX WARN: Code duplicated, block: B:177:0x056c  */
    /* JADX WARN: Code duplicated, block: B:184:0x058e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0591  */
    /* JADX WARN: Code duplicated, block: B:189:0x05be  */
    /* JADX WARN: Code duplicated, block: B:192:0x05d8 A[Catch: all -> 0x0614, TRY_LEAVE, TryCatch #2 {all -> 0x0614, blocks: (B:190:0x05ca, B:192:0x05d8), top: B:261:0x05ca }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0600  */
    /* JADX WARN: Code duplicated, block: B:202:0x0632 A[Catch: all -> 0x0096, TryCatch #3 {all -> 0x0096, blocks: (B:196:0x060a, B:200:0x061b, B:202:0x0632, B:204:0x063e, B:206:0x0646, B:208:0x0653, B:207:0x064d, B:209:0x0656, B:213:0x0687, B:14:0x0087, B:19:0x00c2), top: B:263:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0646 A[Catch: all -> 0x0096, TryCatch #3 {all -> 0x0096, blocks: (B:196:0x060a, B:200:0x061b, B:202:0x0632, B:204:0x063e, B:206:0x0646, B:208:0x0653, B:207:0x064d, B:209:0x0656, B:213:0x0687, B:14:0x0087, B:19:0x00c2), top: B:263:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x064d A[Catch: all -> 0x0096, TryCatch #3 {all -> 0x0096, blocks: (B:196:0x060a, B:200:0x061b, B:202:0x0632, B:204:0x063e, B:206:0x0646, B:208:0x0653, B:207:0x064d, B:209:0x0656, B:213:0x0687, B:14:0x0087, B:19:0x00c2), top: B:263:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0680  */
    /* JADX WARN: Code duplicated, block: B:212:0x0681  */
    /* JADX WARN: Code duplicated, block: B:216:0x0691  */
    /* JADX WARN: Code duplicated, block: B:219:0x069c  */
    /* JADX WARN: Code duplicated, block: B:222:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:225:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:228:0x06b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x0710  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:87:0x0362  */
    /* JADX WARN: Code duplicated, block: B:89:0x036c  */
    /* JADX WARN: Code duplicated, block: B:95:0x03be  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10, types: [T] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r6v36, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r6v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:233:0x06dc -> B:270:0x06e1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object oyaOvpOs(androidx.paging.RkdvoZ r19, androidx.paging.NUIvmoc r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1872
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.UjGBKKw.oyaOvpOs(androidx.paging.RkdvoZ, androidx.paging.NUIvmoc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object rJCQt16(kotlinx.coroutines.flow.HicDZW hicDZW, RkdvoZ rkdvoZ, Continuation continuation) {
        Object objCollect = kotlinx.coroutines.flow.Lx1jI.uTIfLNK0(Gyx10a.aXYSYCVY(Gyx10a.zDWsfFRp(hicDZW, new AAnYcst(null, this, rkdvoZ)), new RFQ3AA8(rkdvoZ, null))).collect(new LNd998w(rkdvoZ), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x027b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0288  */
    /* JADX WARN: Code duplicated, block: B:112:0x029a  */
    /* JADX WARN: Code duplicated, block: B:114:0x029e  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:134:0x0305  */
    /* JADX WARN: Code duplicated, block: B:136:0x0309  */
    /* JADX WARN: Code duplicated, block: B:138:0x030f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    /* JADX WARN: Code duplicated, block: B:44:0x0114  */
    /* JADX WARN: Code duplicated, block: B:50:0x014a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0151  */
    /* JADX WARN: Code duplicated, block: B:56:0x016a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0191 A[Catch: all -> 0x019f, TryCatch #4 {all -> 0x019f, blocks: (B:57:0x016d, B:59:0x0191, B:62:0x01a2, B:64:0x01ab), top: B:153:0x016d }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01ab A[Catch: all -> 0x019f, TRY_LEAVE, TryCatch #4 {all -> 0x019f, blocks: (B:57:0x016d, B:59:0x0191, B:62:0x01a2, B:64:0x01ab), top: B:153:0x016d }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:78:0x020e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0210  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:84:0x021c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0222  */
    /* JADX WARN: Code duplicated, block: B:92:0x0238  */
    /* JADX WARN: Code duplicated, block: B:94:0x0241  */
    /* JADX WARN: Code duplicated, block: B:99:0x0260  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r4v2, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r4v35, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v8, types: [lb.MY3jR] */
    public final Object rtsRj(Continuation continuation) throws Throwable {
        W7Cnq5 w7Cnq5;
        UvR31Td.MY3jR mY3jR;
        p349lb.MY3jR mY3jR2;
        UjGBKKw ujGBKKw;
        UvR31Td uvR31Td;
        RkdvoZ rkdvoZ;
        UjGBKKw ujGBKKw2;
        IMpOqqn iMpOqqnEszJ2B0a;
        UjGBKKw ujGBKKw3;
        ECK8f.AAnYcst aAnYcst;
        IMpOqqn iMpOqqnEszJ2B0a2;
        IMpOqqn iMpOqqnEszJ2B0a3;
        UvR31Td.MY3jR mY3jR3;
        p349lb.MY3jR mY3jR4;
        UjGBKKw ujGBKKw4;
        p349lb.MY3jR mY3jR5;
        ECK8f.AAnYcst aAnYcst2;
        UvR31Td.MY3jR mY3jR6;
        p349lb.MY3jR mY3jR7;
        UjGBKKw ujGBKKw5;
        p349lb.MY3jR mY3jR8;
        ECK8f.AAnYcst aAnYcst3;
        UvR31Td uvR31Td2;
        RkdvoZ rkdvoZ2;
        boolean zJAM6dcNA;
        H8UuVVi.RFQ3AA8.MY3jR mY3jR9;
        IMpOqqn iMpOqqnEszJ2B0a4;
        ECK8f.AAnYcst aAnYcst4;
        UjGBKKw ujGBKKw6;
        IMpOqqn iMpOqqnEszJ2B0a5;
        UvR31Td.MY3jR mY3jR10;
        p349lb.MY3jR mY3jR11;
        p349lb.MY3jR mY3jR12;
        ECK8f.AAnYcst aAnYcst5;
        UjGBKKw ujGBKKw7;
        kotlinx.coroutines.channels.W7Cnq5 w7Cnq6;
        RNKsLmd rNKsLmdN84TFkA9;
        ECK8f.AAnYcst.RFQ3AA8 rfq3aa8;
        UvR31Td.MY3jR mY3jR13;
        p349lb.MY3jR mY3jR14;
        p349lb.MY3jR mY3jR15;
        UjGBKKw ujGBKKw8;
        ZTkvew3 zTkvew3DUI84;
        ECK8f.AAnYcst.RFQ3AA8 rfq3aa9;
        p349lb.MY3jR mY3jR16;
        UvR31Td uvR31Td3;
        H8UuVVi.MY3jR mY3jR17;
        RkdvoZ rkdvoZ3;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object objOsx7Pl0E = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r10 = w7Cnq5.label;
        try {
            try {
                switch (r10) {
                    case 0:
                        ResultKt.throwOnFailure(objOsx7Pl0E);
                        mY3jR = this.qLLw0g;
                        p349lb.MY3jR mY3jR18 = mY3jR.aXYSYCVY;
                        w7Cnq5.L$0 = this;
                        w7Cnq5.L$1 = mY3jR;
                        w7Cnq5.L$2 = mY3jR18;
                        w7Cnq5.label = 1;
                        if (mY3jR18.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                            mY3jR2 = mY3jR18;
                            ujGBKKw = this;
                            uvR31Td = mY3jR.eLbhX59K;
                            rkdvoZ = RkdvoZ.REFRESH;
                            w7Cnq5.L$0 = ujGBKKw;
                            w7Cnq5.L$1 = mY3jR2;
                            w7Cnq5.L$2 = null;
                            w7Cnq5.label = 2;
                            if (ujGBKKw.jdF33N(uvR31Td, rkdvoZ, w7Cnq5) == coroutine_suspended) {
                                ujGBKKw2 = ujGBKKw;
                                r10 = mY3jR2;
                                Unit unit = Unit.INSTANCE;
                                r10.dUI84(null);
                                ECK8f.MY3jR mY3jRC1pvtY = ujGBKKw2.c1pvtY(RkdvoZ.REFRESH, ujGBKKw2.eszJ2B0a);
                                iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
                                if (iMpOqqnEszJ2B0a != null && iMpOqqnEszJ2B0a.isLoggable(3)) {
                                    iMpOqqnEszJ2B0a.eszJ2B0a(3, "Start REFRESH with loadKey " + ujGBKKw2.eszJ2B0a + " on " + ujGBKKw2.aXYSYCVY, null);
                                }
                                ECK8f eCK8f = ujGBKKw2.aXYSYCVY;
                                w7Cnq5.L$0 = ujGBKKw2;
                                w7Cnq5.L$1 = null;
                                w7Cnq5.label = 3;
                                objOsx7Pl0E = eCK8f.osx7Pl0E(mY3jRC1pvtY, w7Cnq5);
                                if (objOsx7Pl0E != coroutine_suspended) {
                                    ujGBKKw3 = ujGBKKw2;
                                    aAnYcst = (ECK8f.AAnYcst) objOsx7Pl0E;
                                    if (aAnYcst instanceof ECK8f.AAnYcst.RFQ3AA8) {
                                        mY3jR6 = ujGBKKw3.qLLw0g;
                                        mY3jR7 = mY3jR6.aXYSYCVY;
                                        w7Cnq5.L$0 = ujGBKKw3;
                                        w7Cnq5.L$1 = aAnYcst;
                                        w7Cnq5.L$2 = mY3jR6;
                                        w7Cnq5.L$3 = mY3jR7;
                                        w7Cnq5.label = 4;
                                        if (mY3jR7.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                            ujGBKKw5 = ujGBKKw3;
                                            mY3jR8 = mY3jR7;
                                            aAnYcst3 = aAnYcst;
                                            try {
                                                uvR31Td2 = mY3jR6.eLbhX59K;
                                                rkdvoZ2 = RkdvoZ.REFRESH;
                                                zJAM6dcNA = uvR31Td2.jAM6dcNA(0, rkdvoZ2, (ECK8f.AAnYcst.RFQ3AA8) aAnYcst3);
                                                GMtmhHQ gMtmhHQMTWLV = uvR31Td2.mTWLV();
                                                mY3jR9 = H8UuVVi.RFQ3AA8.aXYSYCVY;
                                                gMtmhHQMTWLV.eLbhX59K(rkdvoZ2, mY3jR9.aXYSYCVY());
                                                if (((ECK8f.AAnYcst.RFQ3AA8) aAnYcst3).q1ORKN() == null) {
                                                    uvR31Td2.mTWLV().eLbhX59K(RkdvoZ.PREPEND, mY3jR9.eszJ2B0a());
                                                }
                                                if (((ECK8f.AAnYcst.RFQ3AA8) aAnYcst3).qLLw0g() == null) {
                                                    uvR31Td2.mTWLV().eLbhX59K(RkdvoZ.APPEND, mY3jR9.eszJ2B0a());
                                                }
                                                mY3jR8.dUI84(null);
                                                if (!zJAM6dcNA) {
                                                    iMpOqqnEszJ2B0a4 = PGzD6265.eszJ2B0a();
                                                    if (iMpOqqnEszJ2B0a4 != null && iMpOqqnEszJ2B0a4.isLoggable(2)) {
                                                        iMpOqqnEszJ2B0a4.eszJ2B0a(2, ujGBKKw5.eImdmIyv(rkdvoZ2, ujGBKKw5.eszJ2B0a, null), null);
                                                    }
                                                    aAnYcst4 = aAnYcst3;
                                                    ujGBKKw6 = ujGBKKw5;
                                                    if (ujGBKKw6.ivfTYNl != null) {
                                                        rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                        if (rfq3aa8.q1ORKN() != null) {
                                                        }
                                                        mY3jR13 = ujGBKKw6.qLLw0g;
                                                        mY3jR14 = mY3jR13.aXYSYCVY;
                                                        w7Cnq5.L$0 = ujGBKKw6;
                                                        w7Cnq5.L$1 = aAnYcst4;
                                                        w7Cnq5.L$2 = mY3jR13;
                                                        w7Cnq5.L$3 = mY3jR14;
                                                        w7Cnq5.label = 7;
                                                        if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                                            mY3jR15 = mY3jR14;
                                                            ujGBKKw8 = ujGBKKw6;
                                                            zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                                            mY3jR15.dUI84(null);
                                                            rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                            if (rfq3aa9.q1ORKN() == null) {
                                                                ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                                            }
                                                            if (rfq3aa9.qLLw0g() == null) {
                                                                ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                                            }
                                                        }
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                                iMpOqqnEszJ2B0a5 = PGzD6265.eszJ2B0a();
                                                if (iMpOqqnEszJ2B0a5 != null && iMpOqqnEszJ2B0a5.isLoggable(3)) {
                                                    iMpOqqnEszJ2B0a5.eszJ2B0a(3, ujGBKKw5.eImdmIyv(rkdvoZ2, ujGBKKw5.eszJ2B0a, aAnYcst3), null);
                                                }
                                                mY3jR10 = ujGBKKw5.qLLw0g;
                                                mY3jR11 = mY3jR10.aXYSYCVY;
                                                w7Cnq5.L$0 = ujGBKKw5;
                                                w7Cnq5.L$1 = aAnYcst3;
                                                w7Cnq5.L$2 = mY3jR10;
                                                w7Cnq5.L$3 = mY3jR11;
                                                w7Cnq5.label = 5;
                                                if (mY3jR11.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                                    mY3jR12 = mY3jR11;
                                                    aAnYcst5 = aAnYcst3;
                                                    ujGBKKw7 = ujGBKKw5;
                                                    UvR31Td uvR31Td4 = mY3jR10.eLbhX59K;
                                                    w7Cnq6 = ujGBKKw7.zPJpxWz;
                                                    rNKsLmdN84TFkA9 = uvR31Td4.n84TFkA9((ECK8f.AAnYcst.RFQ3AA8) aAnYcst5, RkdvoZ.REFRESH);
                                                    w7Cnq5.L$0 = ujGBKKw7;
                                                    w7Cnq5.L$1 = aAnYcst5;
                                                    w7Cnq5.L$2 = mY3jR12;
                                                    w7Cnq5.L$3 = null;
                                                    w7Cnq5.label = 6;
                                                    if (w7Cnq6.nyeBEo(rNKsLmdN84TFkA9, w7Cnq5) == coroutine_suspended) {
                                                        aAnYcst4 = aAnYcst5;
                                                        ujGBKKw6 = ujGBKKw7;
                                                        r10 = mY3jR12;
                                                        Unit unit2 = Unit.INSTANCE;
                                                        r10.dUI84(null);
                                                        if (ujGBKKw6.ivfTYNl != null) {
                                                            rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                            if (rfq3aa8.q1ORKN() != null || rfq3aa8.qLLw0g() == null) {
                                                                mY3jR13 = ujGBKKw6.qLLw0g;
                                                                mY3jR14 = mY3jR13.aXYSYCVY;
                                                                w7Cnq5.L$0 = ujGBKKw6;
                                                                w7Cnq5.L$1 = aAnYcst4;
                                                                w7Cnq5.L$2 = mY3jR13;
                                                                w7Cnq5.L$3 = mY3jR14;
                                                                w7Cnq5.label = 7;
                                                                if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                                                    mY3jR15 = mY3jR14;
                                                                    ujGBKKw8 = ujGBKKw6;
                                                                    try {
                                                                        zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                                                        mY3jR15.dUI84(null);
                                                                        rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                                        if (rfq3aa9.q1ORKN() == null) {
                                                                            ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                                                        }
                                                                        if (rfq3aa9.qLLw0g() == null) {
                                                                            ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        mY3jR15.dUI84(null);
                                                                        throw th2;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                mY3jR8.dUI84(null);
                                                throw th3;
                                            }
                                        }
                                        break;
                                    } else {
                                        if (aAnYcst instanceof ECK8f.AAnYcst.MY3jR) {
                                            if (aAnYcst instanceof ECK8f.AAnYcst.C0639AAnYcst) {
                                                iMpOqqnEszJ2B0a2 = PGzD6265.eszJ2B0a();
                                                if (iMpOqqnEszJ2B0a2 != null && iMpOqqnEszJ2B0a2.isLoggable(2)) {
                                                    iMpOqqnEszJ2B0a2.eszJ2B0a(2, ujGBKKw3.eImdmIyv(RkdvoZ.REFRESH, ujGBKKw3.eszJ2B0a, aAnYcst), null);
                                                }
                                                ujGBKKw3.eTQUrp();
                                            }
                                            return Unit.INSTANCE;
                                        }
                                        iMpOqqnEszJ2B0a3 = PGzD6265.eszJ2B0a();
                                        if (iMpOqqnEszJ2B0a3 != null && iMpOqqnEszJ2B0a3.isLoggable(2)) {
                                            iMpOqqnEszJ2B0a3.eszJ2B0a(2, ujGBKKw3.eImdmIyv(RkdvoZ.REFRESH, ujGBKKw3.eszJ2B0a, aAnYcst), null);
                                        }
                                        mY3jR3 = ujGBKKw3.qLLw0g;
                                        mY3jR4 = mY3jR3.aXYSYCVY;
                                        w7Cnq5.L$0 = ujGBKKw3;
                                        w7Cnq5.L$1 = aAnYcst;
                                        w7Cnq5.L$2 = mY3jR3;
                                        w7Cnq5.L$3 = mY3jR4;
                                        w7Cnq5.label = 8;
                                        if (mY3jR4.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                            ujGBKKw4 = ujGBKKw3;
                                            mY3jR5 = mY3jR4;
                                            aAnYcst2 = aAnYcst;
                                            try {
                                                uvR31Td3 = mY3jR3.eLbhX59K;
                                                mY3jR17 = new H8UuVVi.MY3jR(((ECK8f.AAnYcst.MY3jR) aAnYcst2).eLbhX59K());
                                                rkdvoZ3 = RkdvoZ.REFRESH;
                                                w7Cnq5.L$0 = mY3jR5;
                                                w7Cnq5.L$1 = null;
                                                w7Cnq5.L$2 = null;
                                                w7Cnq5.L$3 = null;
                                                w7Cnq5.label = 9;
                                                if (ujGBKKw4.wtGiK9b(uvR31Td3, rkdvoZ3, mY3jR17, w7Cnq5) != coroutine_suspended) {
                                                    mY3jR16 = mY3jR5;
                                                    Unit unit3 = Unit.INSTANCE;
                                                    mY3jR16.dUI84(null);
                                                    return Unit.INSTANCE;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                mY3jR16 = mY3jR5;
                                                mY3jR16.dUI84(null);
                                                throw th;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        p349lb.MY3jR mY3jR19 = (p349lb.MY3jR) w7Cnq5.L$2;
                        mY3jR = (UvR31Td.MY3jR) w7Cnq5.L$1;
                        ujGBKKw = (UjGBKKw) w7Cnq5.L$0;
                        ResultKt.throwOnFailure(objOsx7Pl0E);
                        mY3jR2 = mY3jR19;
                        uvR31Td = mY3jR.eLbhX59K;
                        rkdvoZ = RkdvoZ.REFRESH;
                        w7Cnq5.L$0 = ujGBKKw;
                        w7Cnq5.L$1 = mY3jR2;
                        w7Cnq5.L$2 = null;
                        w7Cnq5.label = 2;
                        if (ujGBKKw.jdF33N(uvR31Td, rkdvoZ, w7Cnq5) == coroutine_suspended) {
                            ujGBKKw2 = ujGBKKw;
                            r10 = mY3jR2;
                            Unit unit4 = Unit.INSTANCE;
                            r10.dUI84(null);
                            ECK8f.MY3jR mY3jRC1pvtY2 = ujGBKKw2.c1pvtY(RkdvoZ.REFRESH, ujGBKKw2.eszJ2B0a);
                            iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
                            if (iMpOqqnEszJ2B0a != null) {
                                iMpOqqnEszJ2B0a.eszJ2B0a(3, "Start REFRESH with loadKey " + ujGBKKw2.eszJ2B0a + " on " + ujGBKKw2.aXYSYCVY, null);
                            }
                            ECK8f eCK8f2 = ujGBKKw2.aXYSYCVY;
                            w7Cnq5.L$0 = ujGBKKw2;
                            w7Cnq5.L$1 = null;
                            w7Cnq5.label = 3;
                            objOsx7Pl0E = eCK8f2.osx7Pl0E(mY3jRC1pvtY2, w7Cnq5);
                            if (objOsx7Pl0E != coroutine_suspended) {
                                ujGBKKw3 = ujGBKKw2;
                                aAnYcst = (ECK8f.AAnYcst) objOsx7Pl0E;
                                if (aAnYcst instanceof ECK8f.AAnYcst.RFQ3AA8) {
                                    mY3jR6 = ujGBKKw3.qLLw0g;
                                    mY3jR7 = mY3jR6.aXYSYCVY;
                                    w7Cnq5.L$0 = ujGBKKw3;
                                    w7Cnq5.L$1 = aAnYcst;
                                    w7Cnq5.L$2 = mY3jR6;
                                    w7Cnq5.L$3 = mY3jR7;
                                    w7Cnq5.label = 4;
                                    if (mY3jR7.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                        ujGBKKw5 = ujGBKKw3;
                                        mY3jR8 = mY3jR7;
                                        aAnYcst3 = aAnYcst;
                                        uvR31Td2 = mY3jR6.eLbhX59K;
                                        rkdvoZ2 = RkdvoZ.REFRESH;
                                        zJAM6dcNA = uvR31Td2.jAM6dcNA(0, rkdvoZ2, (ECK8f.AAnYcst.RFQ3AA8) aAnYcst3);
                                        GMtmhHQ gMtmhHQMTWLV2 = uvR31Td2.mTWLV();
                                        mY3jR9 = H8UuVVi.RFQ3AA8.aXYSYCVY;
                                        gMtmhHQMTWLV2.eLbhX59K(rkdvoZ2, mY3jR9.aXYSYCVY());
                                        if (((ECK8f.AAnYcst.RFQ3AA8) aAnYcst3).q1ORKN() == null) {
                                            uvR31Td2.mTWLV().eLbhX59K(RkdvoZ.PREPEND, mY3jR9.eszJ2B0a());
                                        }
                                        if (((ECK8f.AAnYcst.RFQ3AA8) aAnYcst3).qLLw0g() == null) {
                                            uvR31Td2.mTWLV().eLbhX59K(RkdvoZ.APPEND, mY3jR9.eszJ2B0a());
                                        }
                                        mY3jR8.dUI84(null);
                                        if (!zJAM6dcNA) {
                                            iMpOqqnEszJ2B0a4 = PGzD6265.eszJ2B0a();
                                            if (iMpOqqnEszJ2B0a4 != null) {
                                                iMpOqqnEszJ2B0a4.eszJ2B0a(2, ujGBKKw5.eImdmIyv(rkdvoZ2, ujGBKKw5.eszJ2B0a, null), null);
                                            }
                                            aAnYcst4 = aAnYcst3;
                                            ujGBKKw6 = ujGBKKw5;
                                            if (ujGBKKw6.ivfTYNl != null) {
                                                rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                if (rfq3aa8.q1ORKN() != null) {
                                                }
                                                mY3jR13 = ujGBKKw6.qLLw0g;
                                                mY3jR14 = mY3jR13.aXYSYCVY;
                                                w7Cnq5.L$0 = ujGBKKw6;
                                                w7Cnq5.L$1 = aAnYcst4;
                                                w7Cnq5.L$2 = mY3jR13;
                                                w7Cnq5.L$3 = mY3jR14;
                                                w7Cnq5.label = 7;
                                                if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                                    mY3jR15 = mY3jR14;
                                                    ujGBKKw8 = ujGBKKw6;
                                                    zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                                    mY3jR15.dUI84(null);
                                                    rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                    if (rfq3aa9.q1ORKN() == null) {
                                                        ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                                    }
                                                    if (rfq3aa9.qLLw0g() == null) {
                                                        ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                                    }
                                                }
                                                break;
                                            }
                                            return Unit.INSTANCE;
                                        }
                                        iMpOqqnEszJ2B0a5 = PGzD6265.eszJ2B0a();
                                        if (iMpOqqnEszJ2B0a5 != null) {
                                            iMpOqqnEszJ2B0a5.eszJ2B0a(3, ujGBKKw5.eImdmIyv(rkdvoZ2, ujGBKKw5.eszJ2B0a, aAnYcst3), null);
                                        }
                                        mY3jR10 = ujGBKKw5.qLLw0g;
                                        mY3jR11 = mY3jR10.aXYSYCVY;
                                        w7Cnq5.L$0 = ujGBKKw5;
                                        w7Cnq5.L$1 = aAnYcst3;
                                        w7Cnq5.L$2 = mY3jR10;
                                        w7Cnq5.L$3 = mY3jR11;
                                        w7Cnq5.label = 5;
                                        if (mY3jR11.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                            mY3jR12 = mY3jR11;
                                            aAnYcst5 = aAnYcst3;
                                            ujGBKKw7 = ujGBKKw5;
                                            UvR31Td uvR31Td5 = mY3jR10.eLbhX59K;
                                            w7Cnq6 = ujGBKKw7.zPJpxWz;
                                            rNKsLmdN84TFkA9 = uvR31Td5.n84TFkA9((ECK8f.AAnYcst.RFQ3AA8) aAnYcst5, RkdvoZ.REFRESH);
                                            w7Cnq5.L$0 = ujGBKKw7;
                                            w7Cnq5.L$1 = aAnYcst5;
                                            w7Cnq5.L$2 = mY3jR12;
                                            w7Cnq5.L$3 = null;
                                            w7Cnq5.label = 6;
                                            if (w7Cnq6.nyeBEo(rNKsLmdN84TFkA9, w7Cnq5) == coroutine_suspended) {
                                                aAnYcst4 = aAnYcst5;
                                                ujGBKKw6 = ujGBKKw7;
                                                r10 = mY3jR12;
                                                Unit unit5 = Unit.INSTANCE;
                                                r10.dUI84(null);
                                                if (ujGBKKw6.ivfTYNl != null) {
                                                    rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                    if (rfq3aa8.q1ORKN() != null) {
                                                    }
                                                    mY3jR13 = ujGBKKw6.qLLw0g;
                                                    mY3jR14 = mY3jR13.aXYSYCVY;
                                                    w7Cnq5.L$0 = ujGBKKw6;
                                                    w7Cnq5.L$1 = aAnYcst4;
                                                    w7Cnq5.L$2 = mY3jR13;
                                                    w7Cnq5.L$3 = mY3jR14;
                                                    w7Cnq5.label = 7;
                                                    if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                                        mY3jR15 = mY3jR14;
                                                        ujGBKKw8 = ujGBKKw6;
                                                        zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                                        mY3jR15.dUI84(null);
                                                        rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                        if (rfq3aa9.q1ORKN() == null) {
                                                            ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                                        }
                                                        if (rfq3aa9.qLLw0g() == null) {
                                                            ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                                        }
                                                    }
                                                    break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }
                                } else {
                                    if (aAnYcst instanceof ECK8f.AAnYcst.MY3jR) {
                                        if (aAnYcst instanceof ECK8f.AAnYcst.C0639AAnYcst) {
                                            iMpOqqnEszJ2B0a2 = PGzD6265.eszJ2B0a();
                                            if (iMpOqqnEszJ2B0a2 != null) {
                                                iMpOqqnEszJ2B0a2.eszJ2B0a(2, ujGBKKw3.eImdmIyv(RkdvoZ.REFRESH, ujGBKKw3.eszJ2B0a, aAnYcst), null);
                                            }
                                            ujGBKKw3.eTQUrp();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    iMpOqqnEszJ2B0a3 = PGzD6265.eszJ2B0a();
                                    if (iMpOqqnEszJ2B0a3 != null) {
                                        iMpOqqnEszJ2B0a3.eszJ2B0a(2, ujGBKKw3.eImdmIyv(RkdvoZ.REFRESH, ujGBKKw3.eszJ2B0a, aAnYcst), null);
                                    }
                                    mY3jR3 = ujGBKKw3.qLLw0g;
                                    mY3jR4 = mY3jR3.aXYSYCVY;
                                    w7Cnq5.L$0 = ujGBKKw3;
                                    w7Cnq5.L$1 = aAnYcst;
                                    w7Cnq5.L$2 = mY3jR3;
                                    w7Cnq5.L$3 = mY3jR4;
                                    w7Cnq5.label = 8;
                                    if (mY3jR4.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                        ujGBKKw4 = ujGBKKw3;
                                        mY3jR5 = mY3jR4;
                                        aAnYcst2 = aAnYcst;
                                        uvR31Td3 = mY3jR3.eLbhX59K;
                                        mY3jR17 = new H8UuVVi.MY3jR(((ECK8f.AAnYcst.MY3jR) aAnYcst2).eLbhX59K());
                                        rkdvoZ3 = RkdvoZ.REFRESH;
                                        w7Cnq5.L$0 = mY3jR5;
                                        w7Cnq5.L$1 = null;
                                        w7Cnq5.L$2 = null;
                                        w7Cnq5.L$3 = null;
                                        w7Cnq5.label = 9;
                                        if (ujGBKKw4.wtGiK9b(uvR31Td3, rkdvoZ3, mY3jR17, w7Cnq5) != coroutine_suspended) {
                                            mY3jR16 = mY3jR5;
                                            Unit unit6 = Unit.INSTANCE;
                                            mY3jR16.dUI84(null);
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        return coroutine_suspended;
                    case 2:
                        p349lb.MY3jR mY3jR20 = (p349lb.MY3jR) w7Cnq5.L$1;
                        ujGBKKw2 = (UjGBKKw) w7Cnq5.L$0;
                        ResultKt.throwOnFailure(objOsx7Pl0E);
                        r10 = mY3jR20;
                        Unit unit7 = Unit.INSTANCE;
                        r10.dUI84(null);
                        ECK8f.MY3jR mY3jRC1pvtY3 = ujGBKKw2.c1pvtY(RkdvoZ.REFRESH, ujGBKKw2.eszJ2B0a);
                        iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
                        if (iMpOqqnEszJ2B0a != null) {
                            iMpOqqnEszJ2B0a.eszJ2B0a(3, "Start REFRESH with loadKey " + ujGBKKw2.eszJ2B0a + " on " + ujGBKKw2.aXYSYCVY, null);
                        }
                        ECK8f eCK8f3 = ujGBKKw2.aXYSYCVY;
                        w7Cnq5.L$0 = ujGBKKw2;
                        w7Cnq5.L$1 = null;
                        w7Cnq5.label = 3;
                        objOsx7Pl0E = eCK8f3.osx7Pl0E(mY3jRC1pvtY3, w7Cnq5);
                        if (objOsx7Pl0E != coroutine_suspended) {
                            ujGBKKw3 = ujGBKKw2;
                            aAnYcst = (ECK8f.AAnYcst) objOsx7Pl0E;
                            if (aAnYcst instanceof ECK8f.AAnYcst.RFQ3AA8) {
                                mY3jR6 = ujGBKKw3.qLLw0g;
                                mY3jR7 = mY3jR6.aXYSYCVY;
                                w7Cnq5.L$0 = ujGBKKw3;
                                w7Cnq5.L$1 = aAnYcst;
                                w7Cnq5.L$2 = mY3jR6;
                                w7Cnq5.L$3 = mY3jR7;
                                w7Cnq5.label = 4;
                                if (mY3jR7.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                    ujGBKKw5 = ujGBKKw3;
                                    mY3jR8 = mY3jR7;
                                    aAnYcst3 = aAnYcst;
                                    uvR31Td2 = mY3jR6.eLbhX59K;
                                    rkdvoZ2 = RkdvoZ.REFRESH;
                                    zJAM6dcNA = uvR31Td2.jAM6dcNA(0, rkdvoZ2, (ECK8f.AAnYcst.RFQ3AA8) aAnYcst3);
                                    GMtmhHQ gMtmhHQMTWLV3 = uvR31Td2.mTWLV();
                                    mY3jR9 = H8UuVVi.RFQ3AA8.aXYSYCVY;
                                    gMtmhHQMTWLV3.eLbhX59K(rkdvoZ2, mY3jR9.aXYSYCVY());
                                    if (((ECK8f.AAnYcst.RFQ3AA8) aAnYcst3).q1ORKN() == null) {
                                        uvR31Td2.mTWLV().eLbhX59K(RkdvoZ.PREPEND, mY3jR9.eszJ2B0a());
                                    }
                                    if (((ECK8f.AAnYcst.RFQ3AA8) aAnYcst3).qLLw0g() == null) {
                                        uvR31Td2.mTWLV().eLbhX59K(RkdvoZ.APPEND, mY3jR9.eszJ2B0a());
                                    }
                                    mY3jR8.dUI84(null);
                                    if (!zJAM6dcNA) {
                                        iMpOqqnEszJ2B0a4 = PGzD6265.eszJ2B0a();
                                        if (iMpOqqnEszJ2B0a4 != null) {
                                            iMpOqqnEszJ2B0a4.eszJ2B0a(2, ujGBKKw5.eImdmIyv(rkdvoZ2, ujGBKKw5.eszJ2B0a, null), null);
                                        }
                                        aAnYcst4 = aAnYcst3;
                                        ujGBKKw6 = ujGBKKw5;
                                        if (ujGBKKw6.ivfTYNl != null) {
                                            rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                            if (rfq3aa8.q1ORKN() != null) {
                                            }
                                            mY3jR13 = ujGBKKw6.qLLw0g;
                                            mY3jR14 = mY3jR13.aXYSYCVY;
                                            w7Cnq5.L$0 = ujGBKKw6;
                                            w7Cnq5.L$1 = aAnYcst4;
                                            w7Cnq5.L$2 = mY3jR13;
                                            w7Cnq5.L$3 = mY3jR14;
                                            w7Cnq5.label = 7;
                                            if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                                mY3jR15 = mY3jR14;
                                                ujGBKKw8 = ujGBKKw6;
                                                zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                                mY3jR15.dUI84(null);
                                                rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                if (rfq3aa9.q1ORKN() == null) {
                                                    ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                                }
                                                if (rfq3aa9.qLLw0g() == null) {
                                                    ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                                }
                                            }
                                            break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    iMpOqqnEszJ2B0a5 = PGzD6265.eszJ2B0a();
                                    if (iMpOqqnEszJ2B0a5 != null) {
                                        iMpOqqnEszJ2B0a5.eszJ2B0a(3, ujGBKKw5.eImdmIyv(rkdvoZ2, ujGBKKw5.eszJ2B0a, aAnYcst3), null);
                                    }
                                    mY3jR10 = ujGBKKw5.qLLw0g;
                                    mY3jR11 = mY3jR10.aXYSYCVY;
                                    w7Cnq5.L$0 = ujGBKKw5;
                                    w7Cnq5.L$1 = aAnYcst3;
                                    w7Cnq5.L$2 = mY3jR10;
                                    w7Cnq5.L$3 = mY3jR11;
                                    w7Cnq5.label = 5;
                                    if (mY3jR11.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                        mY3jR12 = mY3jR11;
                                        aAnYcst5 = aAnYcst3;
                                        ujGBKKw7 = ujGBKKw5;
                                        UvR31Td uvR31Td6 = mY3jR10.eLbhX59K;
                                        w7Cnq6 = ujGBKKw7.zPJpxWz;
                                        rNKsLmdN84TFkA9 = uvR31Td6.n84TFkA9((ECK8f.AAnYcst.RFQ3AA8) aAnYcst5, RkdvoZ.REFRESH);
                                        w7Cnq5.L$0 = ujGBKKw7;
                                        w7Cnq5.L$1 = aAnYcst5;
                                        w7Cnq5.L$2 = mY3jR12;
                                        w7Cnq5.L$3 = null;
                                        w7Cnq5.label = 6;
                                        if (w7Cnq6.nyeBEo(rNKsLmdN84TFkA9, w7Cnq5) == coroutine_suspended) {
                                            aAnYcst4 = aAnYcst5;
                                            ujGBKKw6 = ujGBKKw7;
                                            r10 = mY3jR12;
                                            Unit unit8 = Unit.INSTANCE;
                                            r10.dUI84(null);
                                            if (ujGBKKw6.ivfTYNl != null) {
                                                rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                if (rfq3aa8.q1ORKN() != null) {
                                                }
                                                mY3jR13 = ujGBKKw6.qLLw0g;
                                                mY3jR14 = mY3jR13.aXYSYCVY;
                                                w7Cnq5.L$0 = ujGBKKw6;
                                                w7Cnq5.L$1 = aAnYcst4;
                                                w7Cnq5.L$2 = mY3jR13;
                                                w7Cnq5.L$3 = mY3jR14;
                                                w7Cnq5.label = 7;
                                                if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                                    mY3jR15 = mY3jR14;
                                                    ujGBKKw8 = ujGBKKw6;
                                                    zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                                    mY3jR15.dUI84(null);
                                                    rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                    if (rfq3aa9.q1ORKN() == null) {
                                                        ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                                    }
                                                    if (rfq3aa9.qLLw0g() == null) {
                                                        ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                                    }
                                                }
                                                break;
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            } else {
                                if (aAnYcst instanceof ECK8f.AAnYcst.MY3jR) {
                                    if (aAnYcst instanceof ECK8f.AAnYcst.C0639AAnYcst) {
                                        iMpOqqnEszJ2B0a2 = PGzD6265.eszJ2B0a();
                                        if (iMpOqqnEszJ2B0a2 != null) {
                                            iMpOqqnEszJ2B0a2.eszJ2B0a(2, ujGBKKw3.eImdmIyv(RkdvoZ.REFRESH, ujGBKKw3.eszJ2B0a, aAnYcst), null);
                                        }
                                        ujGBKKw3.eTQUrp();
                                    }
                                    return Unit.INSTANCE;
                                }
                                iMpOqqnEszJ2B0a3 = PGzD6265.eszJ2B0a();
                                if (iMpOqqnEszJ2B0a3 != null) {
                                    iMpOqqnEszJ2B0a3.eszJ2B0a(2, ujGBKKw3.eImdmIyv(RkdvoZ.REFRESH, ujGBKKw3.eszJ2B0a, aAnYcst), null);
                                }
                                mY3jR3 = ujGBKKw3.qLLw0g;
                                mY3jR4 = mY3jR3.aXYSYCVY;
                                w7Cnq5.L$0 = ujGBKKw3;
                                w7Cnq5.L$1 = aAnYcst;
                                w7Cnq5.L$2 = mY3jR3;
                                w7Cnq5.L$3 = mY3jR4;
                                w7Cnq5.label = 8;
                                if (mY3jR4.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                    ujGBKKw4 = ujGBKKw3;
                                    mY3jR5 = mY3jR4;
                                    aAnYcst2 = aAnYcst;
                                    uvR31Td3 = mY3jR3.eLbhX59K;
                                    mY3jR17 = new H8UuVVi.MY3jR(((ECK8f.AAnYcst.MY3jR) aAnYcst2).eLbhX59K());
                                    rkdvoZ3 = RkdvoZ.REFRESH;
                                    w7Cnq5.L$0 = mY3jR5;
                                    w7Cnq5.L$1 = null;
                                    w7Cnq5.L$2 = null;
                                    w7Cnq5.L$3 = null;
                                    w7Cnq5.label = 9;
                                    if (ujGBKKw4.wtGiK9b(uvR31Td3, rkdvoZ3, mY3jR17, w7Cnq5) != coroutine_suspended) {
                                        mY3jR16 = mY3jR5;
                                        Unit unit9 = Unit.INSTANCE;
                                        mY3jR16.dUI84(null);
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 3:
                        ujGBKKw3 = (UjGBKKw) w7Cnq5.L$0;
                        ResultKt.throwOnFailure(objOsx7Pl0E);
                        aAnYcst = (ECK8f.AAnYcst) objOsx7Pl0E;
                        if (aAnYcst instanceof ECK8f.AAnYcst.RFQ3AA8) {
                            mY3jR6 = ujGBKKw3.qLLw0g;
                            mY3jR7 = mY3jR6.aXYSYCVY;
                            w7Cnq5.L$0 = ujGBKKw3;
                            w7Cnq5.L$1 = aAnYcst;
                            w7Cnq5.L$2 = mY3jR6;
                            w7Cnq5.L$3 = mY3jR7;
                            w7Cnq5.label = 4;
                            if (mY3jR7.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                ujGBKKw5 = ujGBKKw3;
                                mY3jR8 = mY3jR7;
                                aAnYcst3 = aAnYcst;
                                uvR31Td2 = mY3jR6.eLbhX59K;
                                rkdvoZ2 = RkdvoZ.REFRESH;
                                zJAM6dcNA = uvR31Td2.jAM6dcNA(0, rkdvoZ2, (ECK8f.AAnYcst.RFQ3AA8) aAnYcst3);
                                GMtmhHQ gMtmhHQMTWLV4 = uvR31Td2.mTWLV();
                                mY3jR9 = H8UuVVi.RFQ3AA8.aXYSYCVY;
                                gMtmhHQMTWLV4.eLbhX59K(rkdvoZ2, mY3jR9.aXYSYCVY());
                                if (((ECK8f.AAnYcst.RFQ3AA8) aAnYcst3).q1ORKN() == null) {
                                    uvR31Td2.mTWLV().eLbhX59K(RkdvoZ.PREPEND, mY3jR9.eszJ2B0a());
                                }
                                if (((ECK8f.AAnYcst.RFQ3AA8) aAnYcst3).qLLw0g() == null) {
                                    uvR31Td2.mTWLV().eLbhX59K(RkdvoZ.APPEND, mY3jR9.eszJ2B0a());
                                }
                                mY3jR8.dUI84(null);
                                if (!zJAM6dcNA) {
                                    iMpOqqnEszJ2B0a4 = PGzD6265.eszJ2B0a();
                                    if (iMpOqqnEszJ2B0a4 != null) {
                                        iMpOqqnEszJ2B0a4.eszJ2B0a(2, ujGBKKw5.eImdmIyv(rkdvoZ2, ujGBKKw5.eszJ2B0a, null), null);
                                    }
                                    aAnYcst4 = aAnYcst3;
                                    ujGBKKw6 = ujGBKKw5;
                                    if (ujGBKKw6.ivfTYNl != null) {
                                        rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                        if (rfq3aa8.q1ORKN() != null) {
                                        }
                                        mY3jR13 = ujGBKKw6.qLLw0g;
                                        mY3jR14 = mY3jR13.aXYSYCVY;
                                        w7Cnq5.L$0 = ujGBKKw6;
                                        w7Cnq5.L$1 = aAnYcst4;
                                        w7Cnq5.L$2 = mY3jR13;
                                        w7Cnq5.L$3 = mY3jR14;
                                        w7Cnq5.label = 7;
                                        if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                            mY3jR15 = mY3jR14;
                                            ujGBKKw8 = ujGBKKw6;
                                            zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                            mY3jR15.dUI84(null);
                                            rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                            if (rfq3aa9.q1ORKN() == null) {
                                                ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                            }
                                            if (rfq3aa9.qLLw0g() == null) {
                                                ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                            }
                                        }
                                        break;
                                    }
                                    return Unit.INSTANCE;
                                }
                                iMpOqqnEszJ2B0a5 = PGzD6265.eszJ2B0a();
                                if (iMpOqqnEszJ2B0a5 != null) {
                                    iMpOqqnEszJ2B0a5.eszJ2B0a(3, ujGBKKw5.eImdmIyv(rkdvoZ2, ujGBKKw5.eszJ2B0a, aAnYcst3), null);
                                }
                                mY3jR10 = ujGBKKw5.qLLw0g;
                                mY3jR11 = mY3jR10.aXYSYCVY;
                                w7Cnq5.L$0 = ujGBKKw5;
                                w7Cnq5.L$1 = aAnYcst3;
                                w7Cnq5.L$2 = mY3jR10;
                                w7Cnq5.L$3 = mY3jR11;
                                w7Cnq5.label = 5;
                                if (mY3jR11.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                    mY3jR12 = mY3jR11;
                                    aAnYcst5 = aAnYcst3;
                                    ujGBKKw7 = ujGBKKw5;
                                    UvR31Td uvR31Td7 = mY3jR10.eLbhX59K;
                                    w7Cnq6 = ujGBKKw7.zPJpxWz;
                                    rNKsLmdN84TFkA9 = uvR31Td7.n84TFkA9((ECK8f.AAnYcst.RFQ3AA8) aAnYcst5, RkdvoZ.REFRESH);
                                    w7Cnq5.L$0 = ujGBKKw7;
                                    w7Cnq5.L$1 = aAnYcst5;
                                    w7Cnq5.L$2 = mY3jR12;
                                    w7Cnq5.L$3 = null;
                                    w7Cnq5.label = 6;
                                    if (w7Cnq6.nyeBEo(rNKsLmdN84TFkA9, w7Cnq5) == coroutine_suspended) {
                                        aAnYcst4 = aAnYcst5;
                                        ujGBKKw6 = ujGBKKw7;
                                        r10 = mY3jR12;
                                        Unit unit10 = Unit.INSTANCE;
                                        r10.dUI84(null);
                                        if (ujGBKKw6.ivfTYNl != null) {
                                            rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                            if (rfq3aa8.q1ORKN() != null) {
                                            }
                                            mY3jR13 = ujGBKKw6.qLLw0g;
                                            mY3jR14 = mY3jR13.aXYSYCVY;
                                            w7Cnq5.L$0 = ujGBKKw6;
                                            w7Cnq5.L$1 = aAnYcst4;
                                            w7Cnq5.L$2 = mY3jR13;
                                            w7Cnq5.L$3 = mY3jR14;
                                            w7Cnq5.label = 7;
                                            if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                                mY3jR15 = mY3jR14;
                                                ujGBKKw8 = ujGBKKw6;
                                                zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                                mY3jR15.dUI84(null);
                                                rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                                if (rfq3aa9.q1ORKN() == null) {
                                                    ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                                }
                                                if (rfq3aa9.qLLw0g() == null) {
                                                    ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                                }
                                            }
                                            break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                            break;
                        } else {
                            if (aAnYcst instanceof ECK8f.AAnYcst.MY3jR) {
                                if (aAnYcst instanceof ECK8f.AAnYcst.C0639AAnYcst) {
                                    iMpOqqnEszJ2B0a2 = PGzD6265.eszJ2B0a();
                                    if (iMpOqqnEszJ2B0a2 != null) {
                                        iMpOqqnEszJ2B0a2.eszJ2B0a(2, ujGBKKw3.eImdmIyv(RkdvoZ.REFRESH, ujGBKKw3.eszJ2B0a, aAnYcst), null);
                                    }
                                    ujGBKKw3.eTQUrp();
                                }
                                return Unit.INSTANCE;
                            }
                            iMpOqqnEszJ2B0a3 = PGzD6265.eszJ2B0a();
                            if (iMpOqqnEszJ2B0a3 != null) {
                                iMpOqqnEszJ2B0a3.eszJ2B0a(2, ujGBKKw3.eImdmIyv(RkdvoZ.REFRESH, ujGBKKw3.eszJ2B0a, aAnYcst), null);
                            }
                            mY3jR3 = ujGBKKw3.qLLw0g;
                            mY3jR4 = mY3jR3.aXYSYCVY;
                            w7Cnq5.L$0 = ujGBKKw3;
                            w7Cnq5.L$1 = aAnYcst;
                            w7Cnq5.L$2 = mY3jR3;
                            w7Cnq5.L$3 = mY3jR4;
                            w7Cnq5.label = 8;
                            if (mY3jR4.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                ujGBKKw4 = ujGBKKw3;
                                mY3jR5 = mY3jR4;
                                aAnYcst2 = aAnYcst;
                                uvR31Td3 = mY3jR3.eLbhX59K;
                                mY3jR17 = new H8UuVVi.MY3jR(((ECK8f.AAnYcst.MY3jR) aAnYcst2).eLbhX59K());
                                rkdvoZ3 = RkdvoZ.REFRESH;
                                w7Cnq5.L$0 = mY3jR5;
                                w7Cnq5.L$1 = null;
                                w7Cnq5.L$2 = null;
                                w7Cnq5.L$3 = null;
                                w7Cnq5.label = 9;
                                if (ujGBKKw4.wtGiK9b(uvR31Td3, rkdvoZ3, mY3jR17, w7Cnq5) != coroutine_suspended) {
                                    mY3jR16 = mY3jR5;
                                    Unit unit11 = Unit.INSTANCE;
                                    mY3jR16.dUI84(null);
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 4:
                        mY3jR8 = (p349lb.MY3jR) w7Cnq5.L$3;
                        mY3jR6 = (UvR31Td.MY3jR) w7Cnq5.L$2;
                        aAnYcst3 = (ECK8f.AAnYcst) w7Cnq5.L$1;
                        ujGBKKw5 = (UjGBKKw) w7Cnq5.L$0;
                        ResultKt.throwOnFailure(objOsx7Pl0E);
                        uvR31Td2 = mY3jR6.eLbhX59K;
                        rkdvoZ2 = RkdvoZ.REFRESH;
                        zJAM6dcNA = uvR31Td2.jAM6dcNA(0, rkdvoZ2, (ECK8f.AAnYcst.RFQ3AA8) aAnYcst3);
                        GMtmhHQ gMtmhHQMTWLV5 = uvR31Td2.mTWLV();
                        mY3jR9 = H8UuVVi.RFQ3AA8.aXYSYCVY;
                        gMtmhHQMTWLV5.eLbhX59K(rkdvoZ2, mY3jR9.aXYSYCVY());
                        if (((ECK8f.AAnYcst.RFQ3AA8) aAnYcst3).q1ORKN() == null) {
                            uvR31Td2.mTWLV().eLbhX59K(RkdvoZ.PREPEND, mY3jR9.eszJ2B0a());
                        }
                        if (((ECK8f.AAnYcst.RFQ3AA8) aAnYcst3).qLLw0g() == null) {
                            uvR31Td2.mTWLV().eLbhX59K(RkdvoZ.APPEND, mY3jR9.eszJ2B0a());
                            break;
                        }
                        mY3jR8.dUI84(null);
                        if (!zJAM6dcNA) {
                            iMpOqqnEszJ2B0a4 = PGzD6265.eszJ2B0a();
                            if (iMpOqqnEszJ2B0a4 != null) {
                                iMpOqqnEszJ2B0a4.eszJ2B0a(2, ujGBKKw5.eImdmIyv(rkdvoZ2, ujGBKKw5.eszJ2B0a, null), null);
                            }
                            aAnYcst4 = aAnYcst3;
                            ujGBKKw6 = ujGBKKw5;
                            if (ujGBKKw6.ivfTYNl != null) {
                                rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                if (rfq3aa8.q1ORKN() != null) {
                                }
                                mY3jR13 = ujGBKKw6.qLLw0g;
                                mY3jR14 = mY3jR13.aXYSYCVY;
                                w7Cnq5.L$0 = ujGBKKw6;
                                w7Cnq5.L$1 = aAnYcst4;
                                w7Cnq5.L$2 = mY3jR13;
                                w7Cnq5.L$3 = mY3jR14;
                                w7Cnq5.label = 7;
                                if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                    mY3jR15 = mY3jR14;
                                    ujGBKKw8 = ujGBKKw6;
                                    zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                    mY3jR15.dUI84(null);
                                    rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                    if (rfq3aa9.q1ORKN() == null) {
                                        ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                    }
                                    if (rfq3aa9.qLLw0g() == null) {
                                        ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                    }
                                }
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                        iMpOqqnEszJ2B0a5 = PGzD6265.eszJ2B0a();
                        if (iMpOqqnEszJ2B0a5 != null) {
                            iMpOqqnEszJ2B0a5.eszJ2B0a(3, ujGBKKw5.eImdmIyv(rkdvoZ2, ujGBKKw5.eszJ2B0a, aAnYcst3), null);
                        }
                        mY3jR10 = ujGBKKw5.qLLw0g;
                        mY3jR11 = mY3jR10.aXYSYCVY;
                        w7Cnq5.L$0 = ujGBKKw5;
                        w7Cnq5.L$1 = aAnYcst3;
                        w7Cnq5.L$2 = mY3jR10;
                        w7Cnq5.L$3 = mY3jR11;
                        w7Cnq5.label = 5;
                        if (mY3jR11.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                            mY3jR12 = mY3jR11;
                            aAnYcst5 = aAnYcst3;
                            ujGBKKw7 = ujGBKKw5;
                            UvR31Td uvR31Td8 = mY3jR10.eLbhX59K;
                            w7Cnq6 = ujGBKKw7.zPJpxWz;
                            rNKsLmdN84TFkA9 = uvR31Td8.n84TFkA9((ECK8f.AAnYcst.RFQ3AA8) aAnYcst5, RkdvoZ.REFRESH);
                            w7Cnq5.L$0 = ujGBKKw7;
                            w7Cnq5.L$1 = aAnYcst5;
                            w7Cnq5.L$2 = mY3jR12;
                            w7Cnq5.L$3 = null;
                            w7Cnq5.label = 6;
                            if (w7Cnq6.nyeBEo(rNKsLmdN84TFkA9, w7Cnq5) == coroutine_suspended) {
                                aAnYcst4 = aAnYcst5;
                                ujGBKKw6 = ujGBKKw7;
                                r10 = mY3jR12;
                                Unit unit12 = Unit.INSTANCE;
                                r10.dUI84(null);
                                if (ujGBKKw6.ivfTYNl != null) {
                                    rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                    if (rfq3aa8.q1ORKN() != null) {
                                    }
                                    mY3jR13 = ujGBKKw6.qLLw0g;
                                    mY3jR14 = mY3jR13.aXYSYCVY;
                                    w7Cnq5.L$0 = ujGBKKw6;
                                    w7Cnq5.L$1 = aAnYcst4;
                                    w7Cnq5.L$2 = mY3jR13;
                                    w7Cnq5.L$3 = mY3jR14;
                                    w7Cnq5.label = 7;
                                    if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                        mY3jR15 = mY3jR14;
                                        ujGBKKw8 = ujGBKKw6;
                                        zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                        mY3jR15.dUI84(null);
                                        rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                        if (rfq3aa9.q1ORKN() == null) {
                                            ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                        }
                                        if (rfq3aa9.qLLw0g() == null) {
                                            ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                        }
                                    }
                                    break;
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    case 5:
                        p349lb.MY3jR mY3jR21 = (p349lb.MY3jR) w7Cnq5.L$3;
                        mY3jR10 = (UvR31Td.MY3jR) w7Cnq5.L$2;
                        aAnYcst5 = (ECK8f.AAnYcst) w7Cnq5.L$1;
                        ujGBKKw7 = (UjGBKKw) w7Cnq5.L$0;
                        ResultKt.throwOnFailure(objOsx7Pl0E);
                        mY3jR12 = mY3jR21;
                        UvR31Td uvR31Td9 = mY3jR10.eLbhX59K;
                        w7Cnq6 = ujGBKKw7.zPJpxWz;
                        rNKsLmdN84TFkA9 = uvR31Td9.n84TFkA9((ECK8f.AAnYcst.RFQ3AA8) aAnYcst5, RkdvoZ.REFRESH);
                        w7Cnq5.L$0 = ujGBKKw7;
                        w7Cnq5.L$1 = aAnYcst5;
                        w7Cnq5.L$2 = mY3jR12;
                        w7Cnq5.L$3 = null;
                        w7Cnq5.label = 6;
                        if (w7Cnq6.nyeBEo(rNKsLmdN84TFkA9, w7Cnq5) == coroutine_suspended) {
                            aAnYcst4 = aAnYcst5;
                            ujGBKKw6 = ujGBKKw7;
                            r10 = mY3jR12;
                            Unit unit13 = Unit.INSTANCE;
                            r10.dUI84(null);
                            if (ujGBKKw6.ivfTYNl != null) {
                                rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                if (rfq3aa8.q1ORKN() != null) {
                                }
                                mY3jR13 = ujGBKKw6.qLLw0g;
                                mY3jR14 = mY3jR13.aXYSYCVY;
                                w7Cnq5.L$0 = ujGBKKw6;
                                w7Cnq5.L$1 = aAnYcst4;
                                w7Cnq5.L$2 = mY3jR13;
                                w7Cnq5.L$3 = mY3jR14;
                                w7Cnq5.label = 7;
                                if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                    mY3jR15 = mY3jR14;
                                    ujGBKKw8 = ujGBKKw6;
                                    zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                    mY3jR15.dUI84(null);
                                    rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                    if (rfq3aa9.q1ORKN() == null) {
                                        ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                    }
                                    if (rfq3aa9.qLLw0g() == null) {
                                        ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                    }
                                }
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 6:
                        p349lb.MY3jR mY3jR22 = (p349lb.MY3jR) w7Cnq5.L$2;
                        aAnYcst4 = (ECK8f.AAnYcst) w7Cnq5.L$1;
                        ujGBKKw6 = (UjGBKKw) w7Cnq5.L$0;
                        ResultKt.throwOnFailure(objOsx7Pl0E);
                        r10 = mY3jR22;
                        Unit unit14 = Unit.INSTANCE;
                        r10.dUI84(null);
                        if (ujGBKKw6.ivfTYNl != null) {
                            rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                            if (rfq3aa8.q1ORKN() != null) {
                                break;
                            }
                            mY3jR13 = ujGBKKw6.qLLw0g;
                            mY3jR14 = mY3jR13.aXYSYCVY;
                            w7Cnq5.L$0 = ujGBKKw6;
                            w7Cnq5.L$1 = aAnYcst4;
                            w7Cnq5.L$2 = mY3jR13;
                            w7Cnq5.L$3 = mY3jR14;
                            w7Cnq5.label = 7;
                            if (mY3jR14.osx7Pl0E(null, w7Cnq5) != coroutine_suspended) {
                                mY3jR15 = mY3jR14;
                                ujGBKKw8 = ujGBKKw6;
                                zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                                mY3jR15.dUI84(null);
                                rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                                if (rfq3aa9.q1ORKN() == null) {
                                    ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                                }
                                if (rfq3aa9.qLLw0g() == null) {
                                    ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                                }
                            }
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 7:
                        mY3jR15 = (p349lb.MY3jR) w7Cnq5.L$3;
                        mY3jR13 = (UvR31Td.MY3jR) w7Cnq5.L$2;
                        aAnYcst4 = (ECK8f.AAnYcst) w7Cnq5.L$1;
                        ujGBKKw8 = (UjGBKKw) w7Cnq5.L$0;
                        ResultKt.throwOnFailure(objOsx7Pl0E);
                        zTkvew3DUI84 = mY3jR13.eLbhX59K.dUI84(ujGBKKw8.oZ7qYn.aXYSYCVY());
                        mY3jR15.dUI84(null);
                        rfq3aa9 = (ECK8f.AAnYcst.RFQ3AA8) aAnYcst4;
                        if (rfq3aa9.q1ORKN() == null) {
                            ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.PREPEND, zTkvew3DUI84);
                        }
                        if (rfq3aa9.qLLw0g() == null) {
                            ujGBKKw8.ivfTYNl.ivfTYNl(RkdvoZ.APPEND, zTkvew3DUI84);
                        }
                        return Unit.INSTANCE;
                    case 8:
                        mY3jR5 = (p349lb.MY3jR) w7Cnq5.L$3;
                        mY3jR3 = (UvR31Td.MY3jR) w7Cnq5.L$2;
                        aAnYcst2 = (ECK8f.AAnYcst) w7Cnq5.L$1;
                        ujGBKKw4 = (UjGBKKw) w7Cnq5.L$0;
                        ResultKt.throwOnFailure(objOsx7Pl0E);
                        uvR31Td3 = mY3jR3.eLbhX59K;
                        mY3jR17 = new H8UuVVi.MY3jR(((ECK8f.AAnYcst.MY3jR) aAnYcst2).eLbhX59K());
                        rkdvoZ3 = RkdvoZ.REFRESH;
                        w7Cnq5.L$0 = mY3jR5;
                        w7Cnq5.L$1 = null;
                        w7Cnq5.L$2 = null;
                        w7Cnq5.L$3 = null;
                        w7Cnq5.label = 9;
                        if (ujGBKKw4.wtGiK9b(uvR31Td3, rkdvoZ3, mY3jR17, w7Cnq5) != coroutine_suspended) {
                            mY3jR16 = mY3jR5;
                            Unit unit15 = Unit.INSTANCE;
                            mY3jR16.dUI84(null);
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 9:
                        mY3jR16 = (p349lb.MY3jR) w7Cnq5.L$0;
                        try {
                            ResultKt.throwOnFailure(objOsx7Pl0E);
                            Unit unit16 = Unit.INSTANCE;
                            mY3jR16.dUI84(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th5) {
                            th = th5;
                            mY3jR16.dUI84(null);
                            throw th;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th6) {
                r10.dUI84(null);
                throw th6;
            }
        } catch (Throwable th7) {
            r10.dUI84(null);
            throw th7;
        }
    }

    public final DrXCNOo9 sMxPLer() {
        return this.ivfTYNl;
    }

    public final Object wtGiK9b(UvR31Td uvR31Td, RkdvoZ rkdvoZ, H8UuVVi.MY3jR mY3jR, Continuation continuation) {
        if (Intrinsics.areEqual(uvR31Td.mTWLV().eszJ2B0a(rkdvoZ), mY3jR)) {
            return Unit.INSTANCE;
        }
        uvR31Td.mTWLV().eLbhX59K(rkdvoZ, mY3jR);
        Object objNyeBEo = this.zPJpxWz.nyeBEo(new RNKsLmd.RFQ3AA8(uvR31Td.mTWLV().zDWsfFRp(), null), continuation);
        return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
    }

    public final void yxejkub(ROakya viewportHint) {
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        this.oZ7qYn.zDWsfFRp(viewportHint);
    }
}
