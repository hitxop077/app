package M8;

import android.widget.TextView;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SbVH8J extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView f383a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SbVH8J(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Continuation continuation) {
        super(2, continuation);
        this.f383a = bankPPSMTPpsPrimaryCardView;
    }

    public static final Unit a(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Boolean bool) {
        TextView orderIdTv = bankPPSMTPpsPrimaryCardView.getBinding().i2VlO;
        Intrinsics.checkNotNullExpressionValue(orderIdTv, "orderIdTv");
        Intrinsics.checkNotNull(bool);
        BankPPSMTPpsPrimaryCardView.rJCQt16(bankPPSMTPpsPrimaryCardView, orderIdTv, bool.booleanValue());
        TextView timestampTv = bankPPSMTPpsPrimaryCardView.getBinding().jac3rpKK;
        Intrinsics.checkNotNullExpressionValue(timestampTv, "timestampTv");
        BankPPSMTPpsPrimaryCardView.rJCQt16(bankPPSMTPpsPrimaryCardView, timestampTv, bool.booleanValue());
        TextView inrOnIntlCurrency = bankPPSMTPpsPrimaryCardView.getBinding().fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
        if (inrOnIntlCurrency.getVisibility() == 0) {
            TextView inrOnIntlCurrency2 = bankPPSMTPpsPrimaryCardView.getBinding().fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency2, "inrOnIntlCurrency");
            BankPPSMTPpsPrimaryCardView.rJCQt16(bankPPSMTPpsPrimaryCardView, inrOnIntlCurrency2, bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SbVH8J(this.f383a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new SbVH8J(this.f383a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS;
        SingleEventLiveData<Boolean> bottomSheetStatus;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.f383a;
        androidx.lifecycle.RkdvoZ rkdvoZ = bankPPSMTPpsPrimaryCardView.bBHqyf;
        if (rkdvoZ != null && (bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSMTPpsPrimaryCardView.i2VlO) != null && (bottomSheetStatus = bankPPSPostTxnEventSharedViewModelBankPPS.getBottomSheetStatus()) != null) {
            bottomSheetStatus.observe(rkdvoZ, new FUFQHvXg(new Function1() { // from class: M8.D04vrp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SbVH8J.a(bankPPSMTPpsPrimaryCardView, (Boolean) obj2);
                }
            }));
        }
        return Unit.INSTANCE;
    }
}
