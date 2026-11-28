package M8;

import android.content.Context;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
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
public final class UpCEL extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView f397b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpCEL(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Continuation continuation) {
        super(2, continuation);
        this.f397b = bankPPSMTPpsPrimaryCardView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UpCEL(this.f397b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new UpCEL(this.f397b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f396a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.f397b;
            Context context = bankPPSMTPpsPrimaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String paymentSuccessAudioFile = BankPPSMtPPSGTMHelper.INSTANCE.getPaymentSuccessAudioFile();
            this.f396a = 1;
            obj = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new CzMj7lJ(paymentSuccessAudioFile, context, bankPPSMTPpsPrimaryCardView, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView2 = this.f397b;
            if (bankPPSMTPpsPrimaryCardView2.ca3iT != null) {
                Context context2 = bankPPSMTPpsPrimaryCardView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                R0.ueK9oLv(context2, this.f397b.zigsCJW);
            }
        }
        return Unit.INSTANCE;
    }
}
