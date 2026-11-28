package net.one97.paytm.passbook.tagsummary.data.repository;

import Th.RFQ3AA8;
import com.google.gson.JsonObject;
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
public final class AAnYcst implements Wh.AAnYcst {
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $extendedInfo;
        final /* synthetic */ String $openSource;
        final /* synthetic */ JsonObject $requestBody;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(JsonObject jsonObject, JsonObject jsonObject2, String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$requestBody = jsonObject;
            this.$extendedInfo = jsonObject2;
            this.$openSource = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new MY3jR(this.$requestBody, this.$extendedInfo, this.$openSource, continuation);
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
            RFQ3AA8 rfq3aa8 = AAnYcst.this.eszJ2B0a;
            JsonObject jsonObject = this.$requestBody;
            JsonObject jsonObject2 = this.$extendedInfo;
            String str = this.$openSource;
            this.label = 1;
            Object objEszJ2B0a = rfq3aa8.eszJ2B0a(jsonObject, jsonObject2, str, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(RFQ3AA8 transactionsRemoteDataSource) {
        Intrinsics.checkNotNullParameter(transactionsRemoteDataSource, "transactionsRemoteDataSource");
        this.eszJ2B0a = transactionsRemoteDataSource;
    }

    @Override // Wh.AAnYcst
    public Object eszJ2B0a(JsonObject jsonObject, JsonObject jsonObject2, String str, Continuation continuation) {
        return HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new MY3jR(jsonObject, jsonObject2, str, null), continuation);
    }
}
