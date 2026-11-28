package net.one97.paytm.nativesdk.paymethods.viewmodel;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1$apiCall1$1", f = "LoadingInstrumentSheetViewModel.kt", i = {}, l = {285}, m = "invokeSuspend", n = {}, s = {})
public final class LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1$apiCall1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Object>, Object> {
    int label;
    final /* synthetic */ LoadingInstrumentSheetViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1$apiCall1$1(LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel, Continuation<? super LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1$apiCall1$1> continuation) {
        super(2, continuation);
        this.this$0 = loadingInstrumentSheetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1$apiCall1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super Object> continuation) {
        return invoke2(qLaNltKD, (Continuation<Object>) continuation);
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
        LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel = this.this$0;
        this.label = 1;
        Object objCallCombinationForUpiAsync = loadingInstrumentSheetViewModel.callCombinationForUpiAsync(this);
        return objCallCombinationForUpiAsync == coroutine_suspended ? coroutine_suspended : objCallCombinationForUpiAsync;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
        return ((LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1$apiCall1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
