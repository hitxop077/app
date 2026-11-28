package M8;

import android.animation.Animator;
import android.widget.LinearLayout;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.w2;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MF0hzK implements Animator.AnimatorListener {
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView eszJ2B0a;

    public MF0hzK(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView) {
        this.eszJ2B0a = bankPPSMTPpsPrimaryCardView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.eszJ2B0a.getBinding().pz7TsV.setLayerType(0, null);
        BankMTPpsUtils.INSTANCE.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.eszJ2B0a.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.updateRibbonAnimationStatus(w2.ENDED);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.eszJ2B0a.getBinding().egwiL.setText("");
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        LinearLayout relBottom = this.eszJ2B0a.getBinding().gmzPK.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
        bankPpsExtensions.show(relBottom);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
