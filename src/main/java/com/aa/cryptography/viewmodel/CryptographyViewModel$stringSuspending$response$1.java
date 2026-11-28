package com.aa.cryptography.viewmodel;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel$stringSuspending$response$1", f = "CryptographyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class CryptographyViewModel$stringSuspending$response$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super String>, Object> {
    final /* synthetic */ ResponseBody $this_stringSuspending;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CryptographyViewModel$stringSuspending$response$1(ResponseBody responseBody, Continuation<? super CryptographyViewModel$stringSuspending$response$1> continuation) {
        super(2, continuation);
        this.$this_stringSuspending = responseBody;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CryptographyViewModel$stringSuspending$response$1(this.$this_stringSuspending, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$this_stringSuspending.string();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
        return ((CryptographyViewModel$stringSuspending$response$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
