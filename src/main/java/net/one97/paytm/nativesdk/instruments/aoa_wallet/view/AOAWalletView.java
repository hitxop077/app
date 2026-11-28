package net.one97.paytm.nativesdk.instruments.aoa_wallet.view;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.databinding.AoaWalletLayoutBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.aoa_wallet.listeners.AOAWalletClickListeners;
import net.one97.paytm.nativesdk.instruments.aoa_wallet.viewmodel.AOAWalletViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class AOAWalletView extends PaytmBaseView implements AOAWalletClickListeners {
    private AOAWalletViewModel AOAWalletViewModel;
    private AoaWalletLayoutBinding aoaWalletLayoutBinding;

    public AOAWalletView(Context context, Instruments instruments) {
        super(instruments);
        this.context = context;
    }

    @Override // net.one97.paytm.nativesdk.instruments.aoa_wallet.listeners.AOAWalletClickListeners
    public void changeArrowIcon(boolean z10) {
        if (!z10) {
            this.aoaWalletLayoutBinding.ivRightArrow.setImageResource(R.drawable.chevron_down);
            this.aoaWalletLayoutBinding.tvCod.setTypeface(null, 0);
            DirectPaymentBL.getInstance().setPaytmBaseView(null);
        } else {
            this.aoaWalletLayoutBinding.ivRightArrow.setImageResource(R.drawable.chevron_down);
            this.aoaWalletLayoutBinding.tvCod.setTypeface(null, 1);
            DirectPaymentBL.getInstance().closeOpnedView();
            DirectPaymentBL.getInstance().setPaytmBaseView(this);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.aoa_wallet.listeners.AOAWalletClickListeners
    public void closeKeyboard() {
        try {
            if (ViewKeyboardUtils.hideKeyboard((Activity) this.context)) {
                return;
            }
            ViewKeyboardUtils.hideKeyboard(this.aoaWalletLayoutBinding.btnProceed, this.context);
        } catch (Exception unused) {
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        this.AOAWalletViewModel.hideBhimUpi();
        this.aoaWalletLayoutBinding.ivRightArrow.setImageResource(R.drawable.chevron_right);
        this.aoaWalletLayoutBinding.tvCod.setTypeface(null, 0);
        closeKeyboard();
    }

    public PaytmBaseView getAoaWalletView() {
        this.aoaWalletLayoutBinding = (AoaWalletLayoutBinding) W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.aoa_wallet_layout, null, false);
        AOAWalletViewModel aOAWalletViewModel = new AOAWalletViewModel(this.context, this);
        this.AOAWalletViewModel = aOAWalletViewModel;
        this.aoaWalletLayoutBinding.setAoaWalletViewModel(aOAWalletViewModel);
        this.view = this.aoaWalletLayoutBinding.getRoot();
        this.aoaWalletLayoutBinding.paysecurely.setText(PaymentCalcUtils.getActualPaySecurelyText(this.context));
        this.aoaWalletLayoutBinding.btnProceed.setContentDescription(PaymentCalcUtils.getActualPaySecurelyText(this.context));
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        this.AOAWalletViewModel.aoaWalletClicked(null);
        PaytmBaseView.isOnceClicked = true;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        this.AOAWalletViewModel.refreshLayout();
    }

    @Override // net.one97.paytm.nativesdk.instruments.aoa_wallet.listeners.AOAWalletClickListeners
    public void showAnimation(boolean z10) {
        if (z10 || !PaytmBaseView.isOnceClicked) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.aoa_wallet.view.AOAWalletView.1
            @Override // java.lang.Runnable
            public void run() {
                ObjectAnimator.ofInt(((PaytmBaseView) AOAWalletView.this).instruments.getScrollView(), "scrollY", (int) AOAWalletView.this.getView().getY()).setDuration(500L).start();
            }
        }, 1000L);
    }

    @Override // net.one97.paytm.nativesdk.instruments.aoa_wallet.listeners.AOAWalletClickListeners
    public void showBankOfferErrorText() {
        this.aoaWalletLayoutBinding.tvBankOfferError.setVisibility(0);
    }
}
