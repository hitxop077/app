package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet$callCombinationForUpi$1$onResponse$1", f = "BaseInstrumentSheet.kt", i = {}, l = {1032}, m = "invokeSuspend", n = {}, s = {})
public final class BaseInstrumentSheet$callCombinationForUpi$1$onResponse$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseInstrumentSheet this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInstrumentSheet$callCombinationForUpi$1$onResponse$1(BaseInstrumentSheet baseInstrumentSheet, Continuation<? super BaseInstrumentSheet$callCombinationForUpi$1$onResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = baseInstrumentSheet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(BaseInstrumentSheet baseInstrumentSheet) {
        UpiUtils.setLiteAndUpiProfile$default(DirectPaymentBL.getInstance().getUpiProfile(), false, 2, null);
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        Intrinsics.checkNotNullExpressionValue(cjPayMethodResponse, "getCjPayMethodResponse(...)");
        baseInstrumentSheet.sendPulseEventsAndReloadUi(cjPayMethodResponse);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseInstrumentSheet$callCombinationForUpi$1$onResponse$1(this.this$0, continuation);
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
        FragmentActivity activity = this.this$0.getActivity();
        if (activity != null) {
            final BaseInstrumentSheet baseInstrumentSheet = this.this$0;
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    BaseInstrumentSheet$callCombinationForUpi$1$onResponse$1.invokeSuspend$lambda$0(baseInstrumentSheet);
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((BaseInstrumentSheet$callCombinationForUpi$1$onResponse$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
