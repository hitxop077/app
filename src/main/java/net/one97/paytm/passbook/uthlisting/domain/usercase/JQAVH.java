package net.one97.paytm.passbook.uthlisting.domain.usercase;

import Jg.UthSearchFilterMetaDataModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JQAVH {
    public final p325ki.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $customerId;
        final /* synthetic */ boolean $isFilter;
        final /* synthetic */ boolean $isSearch;
        final /* synthetic */ String $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, boolean z11, String str, String str2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$isSearch = z10;
            this.$isFilter = z11;
            this.$token = str;
            this.$customerId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JQAVH.this.new MY3jR(this.$isSearch, this.$isFilter, this.$token, this.$customerId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p325ki.AAnYcst aAnYcst = JQAVH.this.eszJ2B0a;
                boolean z10 = this.$isSearch;
                boolean z11 = this.$isFilter;
                String str = this.$token;
                String str2 = this.$customerId;
                this.label = 1;
                obj = ki.AAnYcst.MY3jR.eszJ2B0a(aAnYcst, z10, z11, str, str2, null, null, this, 48, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return ((p597th.AAnYcst) obj).eszJ2B0a();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super UthSearchFilterMetaDataModel> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public JQAVH(p325ki.AAnYcst repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.eszJ2B0a = repository;
    }

    public final Object aXYSYCVY(boolean z10, boolean z11, String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new MY3jR(z10, z11, str, str2, null), continuation);
    }
}
