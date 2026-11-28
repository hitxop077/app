package androidx.room.paging;

import androidx.paging.ECK8f;
import androidx.room.AfGFIA;
import androidx.room.B7egvu;
import androidx.room.CWlPQz9u;
import androidx.room.DrXCNOo9;
import androidx.room.NUIvmoc;
import androidx.room.Qq2TyU2J;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static final ECK8f.AAnYcst.C0639AAnYcst zPJpxWz = new ECK8f.AAnYcst.C0639AAnYcst();
    public final androidx.room.paging.RFQ3AA8 aXYSYCVY;
    public final AtomicBoolean dUI84;
    public final Function3 eLbhX59K;
    public final String[] eszJ2B0a;
    public final CWlPQz9u ivfTYNl;
    public IDClkQ0 oZ7qYn;
    public final AtomicInteger osx7Pl0E;
    public final Qq2TyU2J zDWsfFRp;

    /* JADX INFO: renamed from: androidx.room.paging.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0700AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ ECK8f.MY3jR $params;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.room.paging.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ ECK8f.MY3jR $params;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AAnYcst aAnYcst, ECK8f.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aAnYcst;
                this.$params = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$params, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(DrXCNOo9 drXCNOo9, Continuation<? super ECK8f.AAnYcst> continuation) {
                return ((MY3jR) create(drXCNOo9, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CWlPQz9u cWlPQz9u = this.this$0.ivfTYNl;
                    Qq2TyU2J qq2TyU2J = this.this$0.zDWsfFRp;
                    this.label = 1;
                    obj = androidx.room.paging.util.MY3jR.ivfTYNl(cWlPQz9u, qq2TyU2J, this);
                    if (obj != coroutine_suspended) {
                    }
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                int iIntValue = ((Number) obj).intValue();
                this.this$0.rjljd6i().set(iIntValue);
                ECK8f.MY3jR mY3jR = this.$params;
                CWlPQz9u cWlPQz9u2 = this.this$0.ivfTYNl;
                Function3 function3 = this.this$0.eLbhX59K;
                this.label = 2;
                Object objZDWsfFRp = androidx.room.paging.util.MY3jR.zDWsfFRp(mY3jR, cWlPQz9u2, iIntValue, function3, this);
                return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0700AAnYcst(ECK8f.MY3jR mY3jR, Continuation<? super C0700AAnYcst> continuation) {
            super(2, continuation);
            this.$params = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0700AAnYcst c0700AAnYcst = AAnYcst.this.new C0700AAnYcst(this.$params, continuation);
            c0700AAnYcst.L$0 = obj;
            return c0700AAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B7egvu b7egvu, Continuation<? super ECK8f.AAnYcst> continuation) {
            return ((C0700AAnYcst) create(b7egvu, continuation)).invokeSuspend(Unit.INSTANCE);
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
            B7egvu b7egvu = (B7egvu) this.L$0;
            B7egvu.MY3jR mY3jR = B7egvu.MY3jR.DEFERRED;
            MY3jR mY3jR2 = new MY3jR(AAnYcst.this, this.$params, null);
            this.label = 1;
            Object objELbhX59K = b7egvu.eLbhX59K(mY3jR, mY3jR2, this);
            return objELbhX59K == coroutine_suspended ? coroutine_suspended : objELbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ AAnYcst njNibPNp;

            public MY3jR(AAnYcst aAnYcst) {
                this.njNibPNp = aAnYcst;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Set set, Continuation continuation) {
                if (this.njNibPNp.aXYSYCVY.eszJ2B0a()) {
                    throw new CancellationException("PagingSource is invalid");
                }
                this.njNibPNp.aXYSYCVY.ivfTYNl();
                return Unit.INSTANCE;
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                NUIvmoc invalidationTracker = AAnYcst.this.zDWsfFRp.getInvalidationTracker();
                String[] strArr = AAnYcst.this.eszJ2B0a;
                HicDZW hicDZWQ1ORKN = invalidationTracker.q1ORKN((String[]) Arrays.copyOf(strArr, strArr.length), false);
                MY3jR mY3jR = new MY3jR(AAnYcst.this);
                this.label = 1;
                if (hicDZWQ1ORKN.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.q1ORKN(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.qLLw0g(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                NUIvmoc invalidationTracker = AAnYcst.this.zDWsfFRp.getInvalidationTracker();
                String[] strArr = AAnYcst.this.eszJ2B0a;
                String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
                this.label = 1;
                obj = invalidationTracker.eImdmIyv(strArr2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                AAnYcst.this.aXYSYCVY.ivfTYNl();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(String[] tables, androidx.room.paging.RFQ3AA8 pagingSource, Function3 convertRows) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        Intrinsics.checkNotNullParameter(pagingSource, "pagingSource");
        Intrinsics.checkNotNullParameter(convertRows, "convertRows");
        this.eszJ2B0a = tables;
        this.aXYSYCVY = pagingSource;
        this.eLbhX59K = convertRows;
        this.zDWsfFRp = pagingSource.zPJpxWz();
        this.ivfTYNl = pagingSource.q1ORKN();
        this.osx7Pl0E = new AtomicInteger(-1);
        this.dUI84 = new AtomicBoolean(false);
        pagingSource.dUI84(new Function0() { // from class: androidx.room.paging.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.aXYSYCVY(this.njNibPNp);
            }
        });
    }

    public static final Unit aXYSYCVY(AAnYcst aAnYcst) {
        IDClkQ0 iDClkQ0 = aAnYcst.oZ7qYn;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r8, r2, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object q1ORKN(androidx.paging.ECK8f.MY3jR r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.room.paging.AAnYcst.N1vNRFSd
            if (r0 == 0) goto L13
            r0 = r8
            androidx.room.paging.AAnYcst$N1vNRFSd r0 = (androidx.room.paging.AAnYcst.N1vNRFSd) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.paging.AAnYcst$N1vNRFSd r0 = new androidx.room.paging.AAnYcst$N1vNRFSd
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            androidx.paging.ECK8f$AAnYcst r6 = (androidx.paging.ECK8f.AAnYcst) r6
            java.lang.Object r7 = r0.L$0
            androidx.room.paging.AAnYcst r7 = (androidx.room.paging.AAnYcst) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L78
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            java.lang.Object r6 = r0.L$0
            androidx.room.paging.AAnYcst r6 = (androidx.room.paging.AAnYcst) r6
            kotlin.ResultKt.throwOnFailure(r8)
            r7 = r6
            goto L58
        L45:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.room.CWlPQz9u r8 = r5.ivfTYNl
            kotlin.jvm.functions.Function3 r2 = r5.eLbhX59K
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r8 = androidx.room.paging.util.MY3jR.zDWsfFRp(r6, r8, r7, r2, r0)
            if (r8 != r1) goto L57
            goto L77
        L57:
            r7 = r5
        L58:
            r6 = r8
            androidx.paging.ECK8f$AAnYcst r6 = (androidx.paging.ECK8f.AAnYcst) r6
            androidx.room.Qq2TyU2J r8 = r7.zDWsfFRp
            kotlinx.coroutines.QLaNltKD r8 = r8.getCoroutineScope()
            kotlin.coroutines.CoroutineContext r8 = r8.getCoroutineContext()
            androidx.room.paging.AAnYcst$XbU7b r2 = new androidx.room.paging.AAnYcst$XbU7b
            r4 = 0
            r2.<init>(r4)
            r0.L$0 = r7
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.HicDZW.dUI84(r8, r2, r0)
            if (r8 != r1) goto L78
        L77:
            return r1
        L78:
            androidx.room.paging.RFQ3AA8 r7 = r7.aXYSYCVY
            boolean r7 = r7.eszJ2B0a()
            if (r7 == 0) goto L87
            androidx.paging.ECK8f$AAnYcst$AAnYcst r6 = androidx.room.paging.AAnYcst.zPJpxWz
            java.lang.String r7 = "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Invalid<kotlin.Int, Value of androidx.room.paging.CommonLimitOffsetImpl>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r7)
        L87:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.paging.AAnYcst.q1ORKN(androidx.paging.ECK8f$MY3jR, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        if (r13 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object qLLw0g(androidx.paging.ECK8f.MY3jR r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof androidx.room.paging.AAnYcst.RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r13
            androidx.room.paging.AAnYcst$RFQ3AA8 r0 = (androidx.room.paging.AAnYcst.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.paging.AAnYcst$RFQ3AA8 r0 = new androidx.room.paging.AAnYcst$RFQ3AA8
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> L2c
            goto L7b
        L2c:
            r0 = move-exception
            r12 = r0
            goto L7e
        L2f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L37:
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> L2c
            goto L6f
        L3b:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.concurrent.atomic.AtomicBoolean r13 = r11.dUI84
            r2 = 0
            boolean r13 = r13.compareAndSet(r2, r4)
            if (r13 == 0) goto L5d
            androidx.room.Qq2TyU2J r13 = r11.zDWsfFRp
            kotlinx.coroutines.QLaNltKD r5 = r13.getCoroutineScope()
            androidx.room.paging.AAnYcst$LNd998w r8 = new androidx.room.paging.AAnYcst$LNd998w
            r13 = 0
            r8.<init>(r13)
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            kotlinx.coroutines.IDClkQ0 r13 = kotlinx.coroutines.HicDZW.zDWsfFRp(r5, r6, r7, r8, r9, r10)
            r11.oZ7qYn = r13
        L5d:
            java.util.concurrent.atomic.AtomicInteger r13 = r11.osx7Pl0E
            int r13 = r13.get()
            r2 = -1
            if (r13 != r2) goto L72
            r0.label = r4     // Catch: java.lang.Exception -> L2c
            java.lang.Object r13 = r11.zPJpxWz(r12, r0)     // Catch: java.lang.Exception -> L2c
            if (r13 != r1) goto L6f
            goto L7a
        L6f:
            androidx.paging.ECK8f$AAnYcst r13 = (androidx.paging.ECK8f.AAnYcst) r13     // Catch: java.lang.Exception -> L2c
            return r13
        L72:
            r0.label = r3     // Catch: java.lang.Exception -> L2c
            java.lang.Object r13 = r11.q1ORKN(r12, r13, r0)     // Catch: java.lang.Exception -> L2c
            if (r13 != r1) goto L7b
        L7a:
            return r1
        L7b:
            androidx.paging.ECK8f$AAnYcst r13 = (androidx.paging.ECK8f.AAnYcst) r13     // Catch: java.lang.Exception -> L2c
            return r13
        L7e:
            androidx.paging.ECK8f$AAnYcst$MY3jR r13 = new androidx.paging.ECK8f$AAnYcst$MY3jR
            r13.<init>(r12)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.paging.AAnYcst.qLLw0g(androidx.paging.ECK8f$MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final AtomicInteger rjljd6i() {
        return this.osx7Pl0E;
    }

    public final Object zPJpxWz(ECK8f.MY3jR mY3jR, Continuation continuation) {
        return AfGFIA.eszJ2B0a(this.zDWsfFRp, new C0700AAnYcst(mY3jR, null), continuation);
    }
}
