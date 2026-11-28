package M8;

import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Eu8HaRy extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView f291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f292b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Eu8HaRy(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, String str, Continuation continuation) {
        super(2, continuation);
        this.f291a = bankPPSMTPpsPrimaryCardView;
        this.f292b = str;
    }

    public static final void a(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Throwable th2) {
        Intrinsics.checkNotNull(th2);
        int i10 = BankPPSMTPpsPrimaryCardView.lw3QOa;
        bankPPSMTPpsPrimaryCardView.n84TFkA9(th2, "bank_pps_payment_success_green_bg.json");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Eu8HaRy(this.f291a, this.f292b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Eu8HaRy(this.f291a, this.f292b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.CWlPQz9u showTickAnimation;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.f291a.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null || (showTickAnimation = bankPPSPostTxnEventSharedViewModelBankPPS.getShowTickAnimation()) == null || !((Boolean) showTickAnimation.getValue()).booleanValue()) {
            this.f291a.getBinding().c7YX1WU9.setVisibility(4);
        } else {
            this.f291a.getBinding().c7YX1WU9.setVisibility(0);
        }
        try {
            this.f291a.getBinding().c7YX1WU9.setAnimationFromJson(this.f292b, null);
            this.f291a.getBinding().c7YX1WU9.setRepeatCount(-1);
            LottieAnimationView lottieAnimationView = this.f291a.getBinding().c7YX1WU9;
            final BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.f291a;
            lottieAnimationView.setFailureListener(new com.airbnb.lottie.YcaGN() { // from class: M8.GXDtP
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj2) {
                    Eu8HaRy.a(bankPPSMTPpsPrimaryCardView, (Throwable) obj2);
                }
            });
            this.f291a.getBinding().c7YX1WU9.playAnimation();
        } catch (Exception e10) {
            this.f291a.n84TFkA9(e10, "bank_pps_payment_success_green_bg.json");
        }
        return Unit.INSTANCE;
    }
}
