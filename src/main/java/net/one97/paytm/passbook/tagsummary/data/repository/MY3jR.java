package net.one97.paytm.passbook.tagsummary.data.repository;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR implements Wh.MY3jR {
    public final Th.MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.tagsummary.data.repository.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1769MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Double $amount;
        final /* synthetic */ String $month;
        final /* synthetic */ String $tag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1769MY3jR(String str, String str2, Double d10, Continuation<? super C1769MY3jR> continuation) {
            super(2, continuation);
            this.$month = str;
            this.$tag = str2;
            this.$amount = d10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new C1769MY3jR(this.$month, this.$tag, this.$amount, continuation);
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
            Th.MY3jR mY3jR = MY3jR.this.eszJ2B0a;
            String str = this.$month;
            String str2 = this.$tag;
            Double d10 = this.$amount;
            this.label = 1;
            Object objEszJ2B0a = mY3jR.eszJ2B0a(str, str2, d10, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((C1769MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(Th.MY3jR tagSummaryRemoteDataSource) {
        Intrinsics.checkNotNullParameter(tagSummaryRemoteDataSource, "tagSummaryRemoteDataSource");
        this.eszJ2B0a = tagSummaryRemoteDataSource;
    }

    @Override // Wh.MY3jR
    public Object eszJ2B0a(String str, String str2, Double d10, Continuation continuation) {
        return HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new C1769MY3jR(str, str2, d10, null), continuation);
    }
}
