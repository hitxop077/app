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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.viewmodel.InstrumentSheetViewModel$addPaymentViews$1$deferred$1", f = "InstrumentSheetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class InstrumentSheetViewModel$addPaymentViews$1$deferred$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $addMoneyInstruments;
    int label;
    final /* synthetic */ InstrumentSheetViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentSheetViewModel$addPaymentViews$1$deferred$1(InstrumentSheetViewModel instrumentSheetViewModel, boolean z10, Continuation<? super InstrumentSheetViewModel$addPaymentViews$1$deferred$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentSheetViewModel;
        this.$addMoneyInstruments = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentSheetViewModel$addPaymentViews$1$deferred$1(this.this$0, this.$addMoneyInstruments, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getMInstrumentsList().clear();
        this.this$0.initialize(this.$addMoneyInstruments);
        this.this$0.addMGVInstrument();
        this.this$0.addWalletView();
        this.this$0.addVpas(this.$addMoneyInstruments);
        this.this$0.addUpiWalletView(this.$addMoneyInstruments);
        this.this$0.initializeEmiParameters(this.$addMoneyInstruments);
        this.this$0.addPaymentFlowSpecificViews(this.$addMoneyInstruments);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((InstrumentSheetViewModel$addPaymentViews$1$deferred$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
