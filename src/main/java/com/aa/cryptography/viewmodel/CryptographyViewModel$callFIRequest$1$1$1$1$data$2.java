package com.aa.cryptography.viewmodel;

import com.aa.cryptography.Data;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Ljava/util/ArrayList;", "Lcom/aa/cryptography/Data;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/ArrayList;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel$callFIRequest$1$1$1$1$data$2", f = "CryptographyViewModel.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
public final class CryptographyViewModel$callFIRequest$1$1$1$1$data$2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super ArrayList<Data>>, Object> {
    final /* synthetic */ String $_c;
    final /* synthetic */ String $_session;
    final /* synthetic */ int $dataRangeToFetch;
    final /* synthetic */ QChIE25g $handler;
    final /* synthetic */ String $singleConsentId;
    final /* synthetic */ String $transactionId;
    int label;
    final /* synthetic */ CryptographyViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CryptographyViewModel$callFIRequest$1$1$1$1$data$2(CryptographyViewModel cryptographyViewModel, String str, int i10, String str2, String str3, QChIE25g qChIE25g, String str4, Continuation<? super CryptographyViewModel$callFIRequest$1$1$1$1$data$2> continuation) {
        super(2, continuation);
        this.this$0 = cryptographyViewModel;
        this.$singleConsentId = str;
        this.$dataRangeToFetch = i10;
        this.$_session = str2;
        this.$_c = str3;
        this.$handler = qChIE25g;
        this.$transactionId = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CryptographyViewModel$callFIRequest$1$1$1$1$data$2(this.this$0, this.$singleConsentId, this.$dataRangeToFetch, this.$_session, this.$_c, this.$handler, this.$transactionId, continuation);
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
        CryptographyViewModel cryptographyViewModel = this.this$0;
        String str = this.$singleConsentId;
        int i11 = this.$dataRangeToFetch;
        String str2 = this.$_session;
        String str3 = this.$_c;
        QChIE25g qChIE25g = this.$handler;
        String str4 = this.$transactionId;
        this.label = 1;
        Object objCallRequestAndFetch = cryptographyViewModel.callRequestAndFetch(str, i11, str2, str3, qChIE25g, str4, this);
        return objCallRequestAndFetch == coroutine_suspended ? coroutine_suspended : objCallRequestAndFetch;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ArrayList<Data>> continuation) {
        return ((CryptographyViewModel$callFIRequest$1$1$1$1$data$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
