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
public final class ZT9LCB5 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView f436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f438c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZT9LCB5(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f436a = bankPPSMTPpsPrimaryCardView;
        this.f437b = str;
        this.f438c = str2;
    }

    public static final void a(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, String str, Throwable th2) {
        Intrinsics.checkNotNull(th2);
        int i10 = BankPPSMTPpsPrimaryCardView.lw3QOa;
        bankPPSMTPpsPrimaryCardView.n84TFkA9(th2, str);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ZT9LCB5(this.f436a, this.f437b, this.f438c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ZT9LCB5) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.CWlPQz9u showTickAnimation;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.f436a.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null || (showTickAnimation = bankPPSPostTxnEventSharedViewModelBankPPS.getShowTickAnimation()) == null || !((Boolean) showTickAnimation.getValue()).booleanValue()) {
            this.f436a.getBinding().c7YX1WU9.setVisibility(4);
        } else {
            this.f436a.getBinding().c7YX1WU9.setVisibility(0);
        }
        try {
            this.f436a.getBinding().c7YX1WU9.setAnimationFromJson(this.f437b, null);
            this.f436a.getBinding().c7YX1WU9.setRepeatCount(-1);
            LottieAnimationView lottieAnimationView = this.f436a.getBinding().c7YX1WU9;
            final BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.f436a;
            final String str = this.f438c;
            lottieAnimationView.setFailureListener(new com.airbnb.lottie.YcaGN() { // from class: M8.RB7yZ
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj2) {
                    ZT9LCB5.a(bankPPSMTPpsPrimaryCardView, str, (Throwable) obj2);
                }
            });
            this.f436a.getBinding().c7YX1WU9.playAnimation();
        } catch (Exception e10) {
            this.f436a.n84TFkA9(e10, this.f438c);
        }
        return Unit.INSTANCE;
    }
}
