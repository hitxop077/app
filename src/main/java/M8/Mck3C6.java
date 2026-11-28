package M8;

import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Mck3C6 implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView njNibPNp;

    public Mck3C6(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView) {
        this.njNibPNp = bankPPSMTPpsPrimaryCardView;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final Object emit(Object obj, Continuation continuation) {
        if (((Boolean) obj).booleanValue()) {
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            LottieAnimationView successLv = this.njNibPNp.getBinding().c7YX1WU9;
            Intrinsics.checkNotNullExpressionValue(successLv, "successLv");
            bankPpsExtensions.show(successLv);
        }
        return Unit.INSTANCE;
    }
}
