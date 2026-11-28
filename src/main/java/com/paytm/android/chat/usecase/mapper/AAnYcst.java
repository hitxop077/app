package com.paytm.android.chat.usecase.mapper;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements com.paytm.android.chat.usecase.mapper.MY3jR {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final UjGBKKw aXYSYCVY;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: renamed from: com.paytm.android.chat.usecase.mapper.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1018AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public C1018AAnYcst(Continuation<? super C1018AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C1018AAnYcst(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
        
            if (r1.oqgjooY(r3, r6) == r0) goto L21;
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
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L76
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.android.chat.usecase.mapper.AAnYcst r7 = com.paytm.android.chat.usecase.mapper.AAnYcst.this
                com.paytm.android.chat.data.repository.RFQ3AA8 r7 = com.paytm.android.chat.usecase.mapper.AAnYcst.aXYSYCVY(r7)
                r6.label = r3
                java.lang.Object r7 = r7.sMxPLer(r6)
                if (r7 != r0) goto L30
                goto L75
            L30:
                java.util.List r7 = (java.util.List) r7
                r7.size()
                r1 = r7
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L76
                com.paytm.android.chat.usecase.mapper.AAnYcst r1 = com.paytm.android.chat.usecase.mapper.AAnYcst.this
                com.paytm.android.chat.data.repository.RFQ3AA8 r1 = com.paytm.android.chat.usecase.mapper.AAnYcst.aXYSYCVY(r1)
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                java.util.ArrayList r3 = new java.util.ArrayList
                r4 = 10
                int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r4)
                r3.<init>(r4)
                java.util.Iterator r7 = r7.iterator()
            L55:
                boolean r4 = r7.hasNext()
                if (r4 == 0) goto L6d
                java.lang.Object r4 = r7.next()
                com.paytm.android.chat.bean.mapper.MapperMessage r4 = (com.paytm.android.chat.bean.mapper.MapperMessage) r4
                long r4 = r4.getMessageId()
                java.lang.Long r4 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r4)
                r3.add(r4)
                goto L55
            L6d:
                r6.label = r2
                java.lang.Object r7 = r1.oqgjooY(r3, r6)
                if (r7 != r0) goto L76
            L75:
                return r0
            L76:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.mapper.AAnYcst.C1018AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1018AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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

    public AAnYcst(com.paytm.android.chat.data.repository.RFQ3AA8 repository, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = ioDispatcher;
    }

    @Override // com.paytm.android.chat.usecase.mapper.MY3jR
    public Object eszJ2B0a(Continuation continuation) {
        Object objDUI84 = HicDZW.dUI84(this.aXYSYCVY, new C1018AAnYcst(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }
}
