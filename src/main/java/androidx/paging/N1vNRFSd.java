package androidx.paging;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public final kotlinx.coroutines.flow.AliKj1I aXYSYCVY;
    public final kotlinx.coroutines.flow.Qq2TyU2J eLbhX59K;
    public final U080F eszJ2B0a;
    public final kotlinx.coroutines.flow.HicDZW ivfTYNl;
    public final IDClkQ0 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW $src;
        int label;
        final /* synthetic */ N1vNRFSd this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ N1vNRFSd njNibPNp;

            /* JADX INFO: renamed from: androidx.paging.N1vNRFSd$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0656MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C0656MY3jR(Continuation<? super C0656MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(N1vNRFSd n1vNRFSd) {
                this.njNibPNp = n1vNRFSd;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
            
                if (r7.eLbhX59K(r6, r0) == r1) goto L22;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(kotlin.collections.IndexedValue r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof androidx.paging.N1vNRFSd.AAnYcst.MY3jR.C0656MY3jR
                    if (r0 == 0) goto L13
                    r0 = r7
                    androidx.paging.N1vNRFSd$AAnYcst$MY3jR$MY3jR r0 = (androidx.paging.N1vNRFSd.AAnYcst.MY3jR.C0656MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    androidx.paging.N1vNRFSd$AAnYcst$MY3jR$MY3jR r0 = new androidx.paging.N1vNRFSd$AAnYcst$MY3jR$MY3jR
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L6b
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.L$1
                    kotlin.collections.IndexedValue r6 = (kotlin.collections.IndexedValue) r6
                    java.lang.Object r2 = r0.L$0
                    androidx.paging.N1vNRFSd$AAnYcst$MY3jR r2 = (androidx.paging.N1vNRFSd.AAnYcst.MY3jR) r2
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L57
                L40:
                    kotlin.ResultKt.throwOnFailure(r7)
                    androidx.paging.N1vNRFSd r7 = r5.njNibPNp
                    kotlinx.coroutines.flow.AliKj1I r7 = androidx.paging.N1vNRFSd.aXYSYCVY(r7)
                    r0.L$0 = r5
                    r0.L$1 = r6
                    r0.label = r4
                    java.lang.Object r7 = r7.emit(r6, r0)
                    if (r7 != r1) goto L56
                    goto L6a
                L56:
                    r2 = r5
                L57:
                    androidx.paging.N1vNRFSd r7 = r2.njNibPNp
                    androidx.paging.U080F r7 = androidx.paging.N1vNRFSd.eLbhX59K(r7)
                    r2 = 0
                    r0.L$0 = r2
                    r0.L$1 = r2
                    r0.label = r3
                    java.lang.Object r6 = r7.eLbhX59K(r6, r0)
                    if (r6 != r1) goto L6b
                L6a:
                    return r1
                L6b:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.N1vNRFSd.AAnYcst.MY3jR.emit(kotlin.collections.IndexedValue, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW, N1vNRFSd n1vNRFSd, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$src = hicDZW;
            this.this$0 = n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$src, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWBaBvqf = kotlinx.coroutines.flow.Lx1jI.baBvqf(this.$src);
                MY3jR mY3jR = new MY3jR(this.this$0);
                this.label = 1;
                if (hicDZWBaBvqf.collect(mY3jR, this) == coroutine_suspended) {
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
    public static final class LNd998w extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = N1vNRFSd.this.new LNd998w(continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005c  */
        /* JADX WARN: Code duplicated, block: B:21:0x006e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x0056->B:24:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
        
            if (r5 == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r4.L$1
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r4.L$0
                kotlinx.coroutines.flow.JQAVH r3 = (kotlinx.coroutines.flow.JQAVH) r3
                kotlin.ResultKt.throwOnFailure(r5)
                goto L56
            L1a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L22:
                java.lang.Object r1 = r4.L$0
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                kotlin.ResultKt.throwOnFailure(r5)
                goto L43
            L2a:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.L$0
                r1 = r5
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                androidx.paging.N1vNRFSd r5 = androidx.paging.N1vNRFSd.this
                androidx.paging.U080F r5 = androidx.paging.N1vNRFSd.eLbhX59K(r5)
                r4.L$0 = r1
                r4.label = r3
                java.lang.Object r5 = r5.aXYSYCVY(r4)
                if (r5 != r0) goto L43
                goto L6e
            L43:
                java.util.List r5 = (java.util.List) r5
                androidx.paging.N1vNRFSd r3 = androidx.paging.N1vNRFSd.this
                kotlinx.coroutines.IDClkQ0 r3 = androidx.paging.N1vNRFSd.eszJ2B0a(r3)
                r3.start()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.Iterator r5 = r5.iterator()
                r3 = r1
                r1 = r5
            L56:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L6f
                java.lang.Object r5 = r1.next()
                kotlin.collections.IndexedValue r5 = (kotlin.collections.IndexedValue) r5
                r4.L$0 = r3
                r4.L$1 = r1
                r4.label = r2
                java.lang.Object r5 = r3.emit(r5, r4)
                if (r5 != r0) goto L56
            L6e:
                return r0
            L6f:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.N1vNRFSd.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ Ref.IntRef njNibPNp;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH vo5p9AUA;

            /* JADX INFO: renamed from: androidx.paging.N1vNRFSd$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0657MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C0657MY3jR(Continuation<? super C0657MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return AAnYcst.this.emit(null, this);
                }
            }

            public AAnYcst(Ref.IntRef intRef, kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = intRef;
                this.vo5p9AUA = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(IndexedValue indexedValue, Continuation continuation) {
                C0657MY3jR c0657MY3jR;
                AAnYcst aAnYcst;
                if (continuation instanceof C0657MY3jR) {
                    c0657MY3jR = (C0657MY3jR) continuation;
                    int i10 = c0657MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0657MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0657MY3jR = new C0657MY3jR(continuation);
                    }
                } else {
                    c0657MY3jR = new C0657MY3jR(continuation);
                }
                Object obj = c0657MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0657MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Intrinsics.checkNotNull(indexedValue);
                    if (indexedValue.getIndex() > this.njNibPNp.element) {
                        kotlinx.coroutines.flow.JQAVH jqavh = this.vo5p9AUA;
                        Object value = indexedValue.getValue();
                        c0657MY3jR.L$0 = this;
                        c0657MY3jR.L$1 = indexedValue;
                        c0657MY3jR.label = 1;
                        if (jqavh.emit(value, c0657MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        aAnYcst = this;
                    }
                    return Unit.INSTANCE;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                indexedValue = (IndexedValue) c0657MY3jR.L$1;
                aAnYcst = (AAnYcst) c0657MY3jR.L$0;
                ResultKt.throwOnFailure(obj);
                aAnYcst.njNibPNp.element = indexedValue.getIndex();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: androidx.paging.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0658MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public C0658MY3jR(Continuation<? super C0658MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0658MY3jR c0658MY3jR = new C0658MY3jR(continuation);
                c0658MY3jR.L$0 = obj;
                return c0658MY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(((IndexedValue) this.L$0) != null);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(IndexedValue<? extends RNKsLmd> indexedValue, Continuation<? super Boolean> continuation) {
                return ((C0658MY3jR) create(indexedValue, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = N1vNRFSd.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = Integer.MIN_VALUE;
                kotlinx.coroutines.flow.HicDZW hicDZWHtsFy = kotlinx.coroutines.flow.Lx1jI.htsFy(N1vNRFSd.this.eLbhX59K, new C0658MY3jR(null));
                AAnYcst aAnYcst = new AAnYcst(intRef, jqavh);
                this.label = 1;
                if (hicDZWHtsFy.collect(aAnYcst, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            N1vNRFSd.this.aXYSYCVY.eLbhX59K(null);
        }
    }

    public N1vNRFSd(kotlinx.coroutines.flow.HicDZW src, kotlinx.coroutines.QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = new U080F();
        kotlinx.coroutines.flow.AliKj1I aliKj1IEszJ2B0a = kotlinx.coroutines.flow.RNKsLmd.eszJ2B0a(1, IntCompanionObject.MAX_VALUE, kotlinx.coroutines.channels.MY3jR.SUSPEND);
        this.aXYSYCVY = aliKj1IEszJ2B0a;
        this.eLbhX59K = kotlinx.coroutines.flow.Lx1jI.yiLiUsMh(aliKj1IEszJ2B0a, new LNd998w(null));
        IDClkQ0 iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, null, kotlinx.coroutines.CWlPQz9u.LAZY, new AAnYcst(src, this, null), 1, null);
        iDClkQ0ZDWsfFRp.q1ORKN(new RFQ3AA8());
        this.zDWsfFRp = iDClkQ0ZDWsfFRp;
        this.ivfTYNl = kotlinx.coroutines.flow.Lx1jI.egsKh(new MY3jR(null));
    }

    public final kotlinx.coroutines.flow.HicDZW dUI84() {
        return this.ivfTYNl;
    }

    public final void ivfTYNl() {
        IDClkQ0.MY3jR.eszJ2B0a(this.zDWsfFRp, null, 1, null);
    }

    public final RNKsLmd.AAnYcst osx7Pl0E() {
        return this.eszJ2B0a.eszJ2B0a();
    }
}
