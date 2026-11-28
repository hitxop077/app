package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.paymethods.model.ToolbarEvent;
import net.one97.paytm.nativesdk.paymethods.viewmodel.PaymentHeaderSummaryViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsSheet$setupComposeToolbar$1$1$1", f = "InstrumentsSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class InstrumentsSheet$setupComposeToolbar$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ InstrumentsSheet this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentsSheet$setupComposeToolbar$1$1$1(InstrumentsSheet instrumentsSheet, Continuation<? super InstrumentsSheet$setupComposeToolbar$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentsSheet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(InstrumentsSheet instrumentsSheet, ToolbarEvent toolbarEvent) {
        if (Intrinsics.areEqual(toolbarEvent, ToolbarEvent.BackClicked.INSTANCE)) {
            FragmentActivity activity = instrumentsSheet.getActivity();
            InstrumentActivity instrumentActivity = activity instanceof InstrumentActivity ? (InstrumentActivity) activity : null;
            if (instrumentActivity != null) {
                instrumentActivity.onBackPressed();
            }
        } else if (toolbarEvent instanceof ToolbarEvent.FeeInfoClicked) {
            Context context = instrumentsSheet.getContext();
            if (context != null) {
                ToolbarEvent.FeeInfoClicked feeInfoClicked = (ToolbarEvent.FeeInfoClicked) toolbarEvent;
                VerticalFeeUtility.INSTANCE.showChargesInfoDetailBottomSheet(context, feeInfoClicked.isConveinienceFeeEnable(), feeInfoClicked.getCf(), feeInfoClicked.getPf());
            }
        } else if (Intrinsics.areEqual(toolbarEvent, ToolbarEvent.SubscriptionInfoClicked.INSTANCE)) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams("Select Subs Details_cashier", SDKConstants.GA_SUBS_SELECT_SUBS_DETAILS, "subs_details"));
            if (PaytmSDK.isSubsDetailAvailable()) {
                instrumentsSheet.openSubsDetailInfoBottomSheet();
            }
        } else if (!Intrinsics.areEqual(toolbarEvent, ToolbarEvent.feeDisplayedForFirstTime.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentsSheet$setupComposeToolbar$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel = this.this$0.toolbarViewModel;
        if (paymentHeaderSummaryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarViewModel");
            paymentHeaderSummaryViewModel = null;
        }
        androidx.lifecycle.ZKBAd events = paymentHeaderSummaryViewModel.getEvents();
        final InstrumentsSheet instrumentsSheet = this.this$0;
        events.observeForever(new InstrumentsSheet$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.AfGFIA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return InstrumentsSheet$setupComposeToolbar$1$1$1.invokeSuspend$lambda$1(instrumentsSheet, (ToolbarEvent) obj2);
            }
        }));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((InstrumentsSheet$setupComposeToolbar$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
