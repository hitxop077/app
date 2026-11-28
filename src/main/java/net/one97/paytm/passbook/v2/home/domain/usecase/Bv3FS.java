package net.one97.paytm.passbook.v2.home.domain.usecase;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS implements JQAVH {
    public final N1vNRFSd aXYSYCVY;
    public final p567si.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $instrumentOrderingJson;
        final /* synthetic */ String $screenName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$screenName = str;
            this.$instrumentOrderingJson = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Bv3FS.this.new MY3jR(this.$screenName, this.$instrumentOrderingJson, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p567si.AAnYcst aAnYcst = Bv3FS.this.eszJ2B0a;
                String str = this.$screenName;
                String str2 = this.$instrumentOrderingJson;
                this.label = 1;
                obj = aAnYcst.eszJ2B0a(str, str2, this);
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
            N1vNRFSd n1vNRFSd = Bv3FS.this.aXYSYCVY;
            this.label = 2;
            Object objEszJ2B0a = n1vNRFSd.eszJ2B0a((p597th.AAnYcst) obj, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p658vi.N1vNRFSd> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Bv3FS(p567si.AAnYcst passbookAccountRepository, N1vNRFSd handleResponseUseCase) {
        Intrinsics.checkNotNullParameter(passbookAccountRepository, "passbookAccountRepository");
        Intrinsics.checkNotNullParameter(handleResponseUseCase, "handleResponseUseCase");
        this.eszJ2B0a = passbookAccountRepository;
        this.aXYSYCVY = handleResponseUseCase;
    }

    @Override // net.one97.paytm.passbook.v2.home.domain.usecase.JQAVH
    public Object eszJ2B0a(String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new MY3jR(str, str2, null), continuation);
    }
}
