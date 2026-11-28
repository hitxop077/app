package net.one97.paytm.nativesdk.paymethods.viewmodel;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper;
import net.one97.paytm.nativesdk.common.model.UpiCombinationResponse;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$callCombinationForUpi$1$onResponse$1", f = "LoadingInstrumentSheetViewModel.kt", i = {}, l = {SFMiYa.PP_GOLD_PAYMENT_REQUEST_CODE}, m = "invokeSuspend", n = {}, s = {})
public final class LoadingInstrumentSheetViewModel$callCombinationForUpi$1$onResponse$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ Continuation<Object> $continuation;
    final /* synthetic */ UpiCombinationResponse $response;
    int label;
    final /* synthetic */ LoadingInstrumentSheetViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingInstrumentSheetViewModel$callCombinationForUpi$1$onResponse$1(LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel, Continuation<Object> continuation, UpiCombinationResponse upiCombinationResponse, Continuation<? super LoadingInstrumentSheetViewModel$callCombinationForUpi$1$onResponse$1> continuation2) {
        super(2, continuation2);
        this.this$0 = loadingInstrumentSheetViewModel;
        this.$continuation = continuation;
        this.$response = upiCombinationResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoadingInstrumentSheetViewModel$callCombinationForUpi$1$onResponse$1(this.this$0, this.$continuation, this.$response, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            UpiPostpaidEligibilityHelper upiPostpaidEligibilityHelper = UpiPostpaidEligibilityHelper.INSTANCE;
            Context context = this.this$0.getContext();
            this.label = 1;
            if (upiPostpaidEligibilityHelper.fetchPostpaidEligibilityAsync(context, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Continuation<Object> continuation = this.$continuation;
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m429constructorimpl(this.$response));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((LoadingInstrumentSheetViewModel$callCombinationForUpi$1$onResponse$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
