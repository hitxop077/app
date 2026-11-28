package M8;

import android.widget.TextView;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsMandatePrimaryCardView;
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
public final class Rdh1Vb extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsMandatePrimaryCardView f380a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Rdh1Vb(BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView, Continuation continuation) {
        super(2, continuation);
        this.f380a = bankPPSMTPpsMandatePrimaryCardView;
    }

    public static final Unit a(BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView, Boolean bool) {
        TextView tvMandateSubtitle = bankPPSMTPpsMandatePrimaryCardView.getBinding().dNE3s;
        Intrinsics.checkNotNullExpressionValue(tvMandateSubtitle, "tvMandateSubtitle");
        Intrinsics.checkNotNull(bool);
        BankPPSMTPpsMandatePrimaryCardView.q1ORKN(bankPPSMTPpsMandatePrimaryCardView, tvMandateSubtitle, bool.booleanValue());
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Rdh1Vb(this.f380a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Rdh1Vb(this.f380a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SingleEventLiveData<Boolean> bottomSheetStatus;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.f380a.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null && (bottomSheetStatus = bankPPSPostTxnEventSharedViewModelBankPPS.getBottomSheetStatus()) != null) {
            final BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView = this.f380a;
            bottomSheetStatus.observeForever(new LuF0Mbnr(new Function1() { // from class: M8.IeqQhX
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Rdh1Vb.a(bankPPSMTPpsMandatePrimaryCardView, (Boolean) obj2);
                }
            }));
        }
        return Unit.INSTANCE;
    }
}
