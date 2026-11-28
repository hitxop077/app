package net.one97.paytm.nativesdk.instruments.aoa_wallet.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.aoa_wallet.listeners.AOAWalletClickListeners;
import net.one97.paytm.nativesdk.transcation.PayActivityNew;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class AOAWalletViewModel extends BaseViewModel {
    public JQAVH amount;
    public JQAVH aoaWalletDisplayName;
    private Context context;
    private AOAWalletClickListeners listener;
    public ObservableBoolean radioChecked;
    public ObservableInt vpaInputLayoutVisiblity;

    public AOAWalletViewModel(Context context, AOAWalletClickListeners aOAWalletClickListeners) {
        super(context, null);
        this.radioChecked = new ObservableBoolean(false);
        this.amount = new JQAVH("");
        this.listener = aOAWalletClickListeners;
        this.context = context;
        this.vpaInputLayoutVisiblity = new ObservableInt(8);
        this.aoaWalletDisplayName = new JQAVH(PaymentModeUtils.getConfigurableDisplayName(this.context, DirectPaymentBL.getInstance().getInstrument(PayMethodType.WALLET)));
    }

    private void setAmountIfNeeded() {
        if (DirectPaymentBL.getInstance().isWalletEnabledOnMerchant() && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() && DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
            this.amount.set(this.context.getResources().getString(R.string.pg_nativesdk_amount, DirectPaymentBL.getInstance().getDifferentialAmount()));
        } else {
            this.amount.set("");
        }
    }

    public void aoaWalletClicked(View view) {
        if (DirectPaymentBL.getInstance().lastInsufficuentAmountError != null) {
            DirectPaymentBL.getInstance().lastInsufficuentAmountError.set("");
        }
        if (this.vpaInputLayoutVisiblity.get() == 0) {
            hideBhimUpi();
            this.listener.closeKeyboard();
        } else {
            setAmountIfNeeded();
            this.radioChecked.set(true);
            this.vpaInputLayoutVisiblity.set(0);
            this.listener.showAnimation(false);
            this.listener.changeArrowIcon(true);
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_CLICKED, SDKConstants.AI_KEY_AOA_WALLET, "YES"));
        }
    }

    public void hideBhimUpi() {
        this.amount.set("");
        this.radioChecked.set(false);
        this.vpaInputLayoutVisiblity.set(8);
        this.listener.changeArrowIcon(false);
    }

    public void proceedToPay(View view) {
        if (OfferPromoUtils.shouldShowValidatePromoError()) {
            this.listener.showBankOfferErrorText();
            return;
        }
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()));
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", SDKConstants.AI_KEY_AOA_WALLET));
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && DirectPaymentBL.getInstance().isWalletChecked() && !ValidationUtils.isPaytmOtpValidated(this.context)) {
            return;
        }
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_AOA_WALLET, SDKConstants.GA_KEY_NEW);
        DirectPaymentBL.getInstance().setPromoCodeBankOfferAI("");
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.context;
        HashMap<String, String> aoaWalletParams = PayUtility.getAoaWalletParams(PayMethodType.WALLET.name());
        Intent intent = new Intent(appCompatActivity, (Class<?>) PayActivityNew.class);
        intent.putExtra("Recharge_Payment_info", new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), strAddAuthDefaultParams, aoaWalletParams));
        intent.putExtra(SDKConstants.KEY_PAYMODE, "wallet");
        appCompatActivity.startActivityForResult(intent, InstrumentActivity.PAYACTIVITY_REQUEST_CODE);
    }

    public void refreshLayout() {
        setAmountIfNeeded();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
