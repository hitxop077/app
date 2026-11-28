package net.one97.paytm.passbook.hideunhidetxn.domain.usecase;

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
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst implements net.one97.paytm.passbook.hideunhidetxn.domain.usecase.MY3jR {
    public final p476ph.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $custId;
        final /* synthetic */ JsonObject $requestObj;
        final /* synthetic */ String $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(JsonObject jsonObject, String str, String str2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$requestObj = jsonObject;
            this.$token = str;
            this.$custId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new MY3jR(this.$requestObj, this.$token, this.$custId, continuation);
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
            p476ph.MY3jR mY3jRAXYSYCVY = AAnYcst.this.aXYSYCVY();
            JsonObject jsonObject = this.$requestObj;
            String str = this.$token;
            String str2 = this.$custId;
            this.label = 1;
            Object objEszJ2B0a = p476ph.MY3jR.C2188MY3jR.eszJ2B0a(mY3jRAXYSYCVY, jsonObject, str, str2, null, null, this, 24, null);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(p476ph.MY3jR hideTxnRepo) {
        Intrinsics.checkNotNullParameter(hideTxnRepo, "hideTxnRepo");
        this.eszJ2B0a = hideTxnRepo;
    }

    public final p476ph.MY3jR aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // net.one97.paytm.passbook.hideunhidetxn.domain.usecase.MY3jR
    public Object eszJ2B0a(JsonObject jsonObject, String str, String str2, Continuation continuation) {
        return HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new MY3jR(jsonObject, str, str2, null), continuation);
    }
}
