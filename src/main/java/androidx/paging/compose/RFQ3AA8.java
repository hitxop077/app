package androidx.paging.compose;

import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.paging.H8UuVVi;
import androidx.paging.LksRT6;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final LksRT6 aXYSYCVY;
    public static final H8UuVVi.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineContext $context;
        final /* synthetic */ androidx.paging.compose.AAnYcst $lazyPagingItems;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.paging.compose.AAnYcst $lazyPagingItems;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.paging.compose.AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$lazyPagingItems = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$lazyPagingItems, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.paging.compose.AAnYcst aAnYcst = this.$lazyPagingItems;
                    this.label = 1;
                    if (aAnYcst.zDWsfFRp(this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CoroutineContext coroutineContext, androidx.paging.compose.AAnYcst aAnYcst, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = coroutineContext;
            this.$lazyPagingItems = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, this.$lazyPagingItems, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        
            if (r6.zDWsfFRp(r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L46
            L1b:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlin.coroutines.CoroutineContext r6 = r5.$context
                kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
                if (r6 == 0) goto L33
                androidx.paging.compose.AAnYcst r6 = r5.$lazyPagingItems
                r5.label = r3
                java.lang.Object r6 = r6.zDWsfFRp(r5)
                if (r6 != r0) goto L46
                goto L45
            L33:
                kotlin.coroutines.CoroutineContext r6 = r5.$context
                androidx.paging.compose.RFQ3AA8$AAnYcst$MY3jR r1 = new androidx.paging.compose.RFQ3AA8$AAnYcst$MY3jR
                androidx.paging.compose.AAnYcst r3 = r5.$lazyPagingItems
                r4 = 0
                r1.<init>(r3, r4)
                r5.label = r2
                java.lang.Object r6 = kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5)
                if (r6 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.compose.RFQ3AA8.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineContext $context;
        final /* synthetic */ androidx.paging.compose.AAnYcst $lazyPagingItems;
        int label;

        /* JADX INFO: renamed from: androidx.paging.compose.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0674MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.paging.compose.AAnYcst $lazyPagingItems;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0674MY3jR(androidx.paging.compose.AAnYcst aAnYcst, Continuation<? super C0674MY3jR> continuation) {
                super(2, continuation);
                this.$lazyPagingItems = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0674MY3jR(this.$lazyPagingItems, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.paging.compose.AAnYcst aAnYcst = this.$lazyPagingItems;
                    this.label = 1;
                    if (aAnYcst.ivfTYNl(this) == coroutine_suspended) {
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
                return ((C0674MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CoroutineContext coroutineContext, androidx.paging.compose.AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = coroutineContext;
            this.$lazyPagingItems = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.$lazyPagingItems, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        
            if (r6.ivfTYNl(r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L46
            L1b:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlin.coroutines.CoroutineContext r6 = r5.$context
                kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
                if (r6 == 0) goto L33
                androidx.paging.compose.AAnYcst r6 = r5.$lazyPagingItems
                r5.label = r3
                java.lang.Object r6 = r6.ivfTYNl(r5)
                if (r6 != r0) goto L46
                goto L45
            L33:
                kotlin.coroutines.CoroutineContext r6 = r5.$context
                androidx.paging.compose.RFQ3AA8$MY3jR$MY3jR r1 = new androidx.paging.compose.RFQ3AA8$MY3jR$MY3jR
                androidx.paging.compose.AAnYcst r3 = r5.$lazyPagingItems
                r4 = 0
                r1.<init>(r3, r4)
                r5.label = r2
                java.lang.Object r6 = kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5)
                if (r6 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.compose.RFQ3AA8.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        H8UuVVi.RFQ3AA8 rfq3aa8 = new H8UuVVi.RFQ3AA8(false);
        eszJ2B0a = rfq3aa8;
        aXYSYCVY = new LksRT6(H8UuVVi.AAnYcst.aXYSYCVY, rfq3aa8, rfq3aa8);
    }

    public static final androidx.paging.compose.AAnYcst aXYSYCVY(HicDZW hicDZW, CoroutineContext coroutineContext, SFMiYa sFMiYa, int i10, int i11) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        sFMiYa.myMyVU(388053246);
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(388053246, i10, -1, "androidx.paging.compose.collectAsLazyPagingItems (LazyPagingItems.kt:264)");
        }
        sFMiYa.myMyVU(1157296644);
        boolean zMTWLV = sFMiYa.mTWLV(hicDZW);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new androidx.paging.compose.AAnYcst(hicDZW);
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.bzHsCEa();
        androidx.paging.compose.AAnYcst aAnYcst = (androidx.paging.compose.AAnYcst) objSgXstV;
        CWlPQz9u.dUI84(aAnYcst, new MY3jR(coroutineContext, aAnYcst, null), sFMiYa, 72);
        CWlPQz9u.dUI84(aAnYcst, new AAnYcst(coroutineContext, aAnYcst, null), sFMiYa, 72);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.bzHsCEa();
        return aAnYcst;
    }
}
