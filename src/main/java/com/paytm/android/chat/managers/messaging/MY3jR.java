package com.paytm.android.chat.managers.messaging;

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
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements com.paytm.android.chat.managers.messaging.RFQ3AA8 {
    public final UjGBKKw aXYSYCVY;
    public final QLaNltKD eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public static final C0986MY3jR zDWsfFRp = new C0986MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.zDWsfFRp(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ U080F $channel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(U080F u080f, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = MY3jR.this.new LNd998w(this.$channel, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MY3jR mY3jR = MY3jR.this;
                    U080F u080f = this.$channel;
                    Result.Companion companion = Result.INSTANCE;
                    this.label = 1;
                    obj = mY3jR.zDWsfFRp(u080f, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.m429constructorimpl(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.managers.messaging.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0986MY3jR {
        public /* synthetic */ C0986MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0986MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eszJ2B0a(null, this);
        }
    }

    public MY3jR(com.paytm.android.chat.data.repository.RFQ3AA8 repository, UjGBKKw defaultDispatcher) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = defaultDispatcher;
        this.eLbhX59K = YcaGN.eszJ2B0a(defaultDispatcher);
    }

    @Override // com.paytm.android.chat.managers.messaging.RFQ3AA8
    public Object aXYSYCVY(U080F u080f, Continuation continuation) {
        return eszJ2B0a(u080f, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r0 == r1) goto L24;
     */
    @Override // com.paytm.android.chat.managers.messaging.RFQ3AA8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object eszJ2B0a(p672w2.U080F r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.paytm.android.chat.managers.messaging.MY3jR.RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r8
            com.paytm.android.chat.managers.messaging.MY3jR$RFQ3AA8 r0 = (com.paytm.android.chat.managers.messaging.MY3jR.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.managers.messaging.MY3jR$RFQ3AA8 r0 = new com.paytm.android.chat.managers.messaging.MY3jR$RFQ3AA8
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.internal.Ref$BooleanRef r7 = (kotlin.jvm.internal.Ref.BooleanRef) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L85
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.internal.Ref$BooleanRef r7 = (kotlin.jvm.internal.Ref.BooleanRef) r7
            java.lang.Object r0 = r0.L$0
            w2.U080F r0 = (p672w2.U080F) r0
            kotlin.ResultKt.throwOnFailure(r8)
            r5 = r8
            r8 = r7
            r7 = r0
            r0 = r5
            goto L65
        L48:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            boolean r2 = r7.oZuW0()
            if (r2 == 0) goto L6d
            com.paytm.android.chat.data.repository.RFQ3AA8 r2 = r6.eszJ2B0a
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r0 = r2.oZuW0(r7, r0)
            if (r0 != r1) goto L65
            goto L81
        L65:
            java.util.List r0 = (java.util.List) r0
            r6.ivfTYNl(r7)
            r8.element = r4
            goto L89
        L6d:
            com.paytm.android.chat.data.repository.RFQ3AA8 r2 = r6.eszJ2B0a
            java.lang.String r4 = r7.sVizei()
            kotlinx.coroutines.flow.HicDZW r7 = r2.baBvqf(r7, r4)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.flow.Lx1jI.nyeBEo(r7, r0)
            if (r7 != r1) goto L82
        L81:
            return r1
        L82:
            r5 = r8
            r8 = r7
            r7 = r5
        L85:
            r0 = r8
            java.util.List r0 = (java.util.List) r0
            r8 = r7
        L89:
            r7 = r0
            java.util.Collection r7 = (java.util.Collection) r7
            if (r7 == 0) goto La1
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L95
            goto La1
        L95:
            kotlin.Pair r7 = new kotlin.Pair
            boolean r8 = r8.element
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            r7.<init>(r8, r0)
            return r7
        La1:
            kotlin.Pair r7 = new kotlin.Pair
            boolean r8 = r8.element
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r7.<init>(r8, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.messaging.MY3jR.eszJ2B0a(w2.U080F, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void ivfTYNl(U080F u080f) {
        Lx1jI.zDWsfFRp(this.eLbhX59K, null, null, new LNd998w(u080f, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zDWsfFRp(U080F u080f, Continuation continuation) {
        AAnYcst aAnYcst;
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
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
            aAnYcst.label = 1;
            Object objZgyCN88q = rfq3aa8.zgyCN88q(u080f, aAnYcst);
            return objZgyCN88q == coroutine_suspended ? coroutine_suspended : objZgyCN88q;
        } catch (Throwable unused) {
            return Unit.INSTANCE;
        }
    }
}
