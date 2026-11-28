package net.one97.paytm.passbook.consolidatedtags.data.repository;

import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.passbook.utility.GTMLoader;
import p170fh.PaginationParams;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR implements p232hh.MY3jR {
    public final net.one97.paytm.passbook.consolidatedtags.data.datasource.local.MY3jR aXYSYCVY;
    public final GTMLoader eLbhX59K;
    public final p110dh.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Map<String, Object>> $filterIdentifiers;
        final /* synthetic */ String $month;
        final /* synthetic */ long $monthEndMillis;
        final /* synthetic */ long $monthStartMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(long j10, long j11, List<? extends Map<String, ? extends Object>> list, String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$monthStartMillis = j10;
            this.$monthEndMillis = j11;
            this.$filterIdentifiers = list;
            this.$month = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new AAnYcst(this.$monthStartMillis, this.$monthEndMillis, this.$filterIdentifiers, this.$month, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        
            if (r11 == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r11)
                r9 = r10
                goto L4d
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1b:
                kotlin.ResultKt.throwOnFailure(r11)
                r9 = r10
                goto L36
            L20:
                kotlin.ResultKt.throwOnFailure(r11)
                r11 = r3
                net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR r3 = net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR.this
                long r4 = r10.$monthStartMillis
                long r6 = r10.$monthEndMillis
                java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r8 = r10.$filterIdentifiers
                r10.label = r11
                r9 = r10
                java.lang.Object r11 = net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR.zDWsfFRp(r3, r4, r6, r8, r9)
                if (r11 != r0) goto L36
                goto L4c
            L36:
                th.AAnYcst r11 = (p597th.AAnYcst) r11
                if (r11 != 0) goto L4f
                net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR r11 = net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR.this
                dh.MY3jR r11 = net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR.eLbhX59K(r11)
                java.lang.String r1 = r9.$month
                java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r3 = r9.$filterIdentifiers
                r9.label = r2
                java.lang.Object r11 = r11.aXYSYCVY(r1, r3, r10)
                if (r11 != r0) goto L4d
            L4c:
                return r0
            L4d:
                th.AAnYcst r11 = (p597th.AAnYcst) r11
            L4f:
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1739MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $month;
        final /* synthetic */ PaginationParams $paginationParams;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1739MY3jR(String str, PaginationParams paginationParams, Continuation<? super C1739MY3jR> continuation) {
            super(2, continuation);
            this.$month = str;
            this.$paginationParams = paginationParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new C1739MY3jR(this.$month, this.$paginationParams, continuation);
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
            p110dh.MY3jR mY3jR = MY3jR.this.eszJ2B0a;
            String str = this.$month;
            PaginationParams paginationParams = this.$paginationParams;
            this.label = 1;
            Object objEszJ2B0a = mY3jR.eszJ2B0a(str, paginationParams, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((C1739MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        long J$0;
        long J$1;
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
            return MY3jR.this.ivfTYNl(0L, 0L, null, this);
        }
    }

    public MY3jR(p110dh.MY3jR remoteDataSource, net.one97.paytm.passbook.consolidatedtags.data.datasource.local.MY3jR localDataSource, GTMLoader gtm) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(gtm, "gtm");
        this.eszJ2B0a = remoteDataSource;
        this.aXYSYCVY = localDataSource;
        this.eLbhX59K = gtm;
    }

    @Override // p232hh.MY3jR
    public Object aXYSYCVY(String str, long j10, long j11, List list, Continuation continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AAnYcst(j10, j11, list, str, null), continuation);
    }

    @Override // p232hh.MY3jR
    public Object eszJ2B0a(String str, PaginationParams paginationParams, Continuation continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C1739MY3jR(str, paginationParams, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
    
        if (r15 == r0) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ivfTYNl(long r10, long r12, java.util.List r14, kotlin.coroutines.Continuation r15) {
        /*
            r9 = this;
            boolean r0 = r15 instanceof net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR.RFQ3AA8
            if (r0 == 0) goto L14
            r0 = r15
            net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR$RFQ3AA8 r0 = (net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR$RFQ3AA8 r0 = new net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR$RFQ3AA8
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r7 = 2
            r2 = 1
            r8 = 0
            if (r1 == 0) goto L4a
            if (r1 == r2) goto L38
            if (r1 != r7) goto L30
            kotlin.ResultKt.throwOnFailure(r15)
            goto L97
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L38:
            long r12 = r6.J$1
            long r10 = r6.J$0
            java.lang.Object r14 = r6.L$1
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r1 = r6.L$0
            net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR r1 = (net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR) r1
            kotlin.ResultKt.throwOnFailure(r15)
            r2 = r10
            r4 = r12
            goto L77
        L4a:
            kotlin.ResultKt.throwOnFailure(r15)
            net.one97.paytm.passbook.utility.GTMLoader r15 = r9.eLbhX59K
            boolean r15 = r15.pOWyalWZ()
            if (r15 != 0) goto L56
            return r8
        L56:
            r3 = 0
            int r15 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r15 <= 0) goto La3
            int r15 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r15 > 0) goto L61
            goto La3
        L61:
            net.one97.paytm.passbook.consolidatedtags.data.datasource.local.MY3jR r1 = r9.aXYSYCVY
            r6.L$0 = r9
            r6.L$1 = r14
            r6.J$0 = r10
            r6.J$1 = r12
            r6.label = r2
            r2 = r10
            r4 = r12
            java.lang.Object r15 = r1.aXYSYCVY(r2, r4, r6)
            if (r15 != r0) goto L76
            goto L96
        L76:
            r1 = r9
        L77:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r10 = r15.booleanValue()
            if (r10 != 0) goto L80
            return r8
        L80:
            net.one97.paytm.passbook.consolidatedtags.data.datasource.local.MY3jR r1 = r1.aXYSYCVY
            if (r14 != 0) goto L88
            java.util.List r14 = kotlin.collections.CollectionsKt.emptyList()
        L88:
            r6.L$0 = r8
            r6.L$1 = r8
            r6.label = r7
            r7 = r6
            r6 = r14
            java.lang.Object r15 = r1.eszJ2B0a(r2, r4, r6, r7)
            if (r15 != r0) goto L97
        L96:
            return r0
        L97:
            fh.LNd998w r15 = (p170fh.UserTagSummaryResponse) r15
            if (r15 != 0) goto L9c
            return r8
        L9c:
            th.AAnYcst$MY3jR r10 = p597th.AAnYcst.zDWsfFRp
            th.AAnYcst r10 = r10.aXYSYCVY(r15)
            return r10
        La3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.consolidatedtags.data.repository.MY3jR.ivfTYNl(long, long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
