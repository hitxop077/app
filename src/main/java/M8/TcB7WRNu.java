package M8;

import android.content.Context;
import android.os.CountDownTimer;
import android.widget.ImageView;
import com.paytmbank.ppssdk.model.BankPPSTimerAndProgressState;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSCircularProgressBar;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class TcB7WRNu extends CountDownTimer {
    public final /* synthetic */ Context aXYSYCVY;
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TcB7WRNu(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Context context) {
        super(45000L, 1000L);
        this.eszJ2B0a = bankPPSMTPpsPrimaryCardView;
        this.aXYSYCVY = context;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.eszJ2B0a.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.updatePollingTimerStatus(BankPPSTimerAndProgressState.BankPPSTimerFinished.INSTANCE);
        }
        this.eszJ2B0a.getBinding().unpHX.setVisibility(8);
        this.eszJ2B0a.getTimerAnimator().cancel();
        this.eszJ2B0a.getBinding().lw3QOa.setIndeterminate(true);
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        ImageView statusIv = this.eszJ2B0a.getBinding().aunfN;
        Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
        bankPpsExtensions.show(statusIv);
        this.eszJ2B0a.getBinding().lw3QOa.setBackground(null);
        BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.eszJ2B0a;
        bankPPSMTPpsPrimaryCardView.ytgMq = false;
        bankPPSMTPpsPrimaryCardView.getBinding().lw3QOa.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, S9Hj6Bxi.bank_pps_circle_shape_white_pps));
        this.eszJ2B0a.getBinding().lw3QOa.setForegroundStrokeColor(this.eszJ2B0a.getResources().getColor(PxxW8Q1.bank_pps_status_processing_border, null));
        BankPPSCircularProgressBar processPb = this.eszJ2B0a.getBinding().lw3QOa;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        bankPpsExtensions.gone(processPb);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        this.eszJ2B0a.getBinding().unpHX.setText(String.valueOf(j10 / 1000));
    }
}
