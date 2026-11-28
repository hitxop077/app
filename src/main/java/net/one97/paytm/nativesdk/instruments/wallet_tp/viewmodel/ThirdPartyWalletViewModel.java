package net.one97.paytm.nativesdk.instruments.wallet_tp.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ThirdPartyWalletViewModel extends BaseViewModel {
    private PayChannelOptions lastChannelSelected;
    private Context mContext;
    private PaymentModes tpWalletPaymode;

    public ThirdPartyWalletViewModel(Context context, BaseViewActions baseViewActions, PaymentModes paymentModes) {
        super(context, baseViewActions);
        this.mContext = context;
        this.tpWalletPaymode = paymentModes;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        if (getLastChannelSelected() != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(getLastChannelSelected().getChannelCode());
            this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent(PayMethodType.WALLETTP.name(), null, arrayList, null, null, Double.valueOf(getTotalInstantDiscount()), null);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
        setPaySecurelyText();
    }

    public PayChannelOptions getLastChannelSelected() {
        return this.lastChannelSelected;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return PayMethodType.WALLETTP.name();
    }

    public Object getVerifyResponseModel() {
        return ConvenienceFeeController.INSTANCE.getInstance().getVerifyResponseModel(getUpdatedPaymentIntent());
    }

    public void goForTransaction(TransactionProcessor transactionProcessor) {
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.mContext, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()));
        PaytmAssistParams paytmAssistParams = new PaytmAssistParams();
        if (!TextUtils.isEmpty(this.lastChannelSelected.getChannelCode())) {
            paytmAssistParams.setBankCode(this.lastChannelSelected.getChannelCode());
        }
        paytmAssistParams.setPayType(BaseViewModel.PaymentType.WALLETTP);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), strAddAuthDefaultParams, PayUtility.getTPWalletTranscationParam(PayMethodType.WALLETTP.name(), this.lastChannelSelected.getChannelCode(), null));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_WALLETTP);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS_REDIRECTION);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.WALLETTP);
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setAssistParams(paytmAssistParams);
        transactionProcessor.startTransaction();
    }

    public void setLastChannelSelected(PayChannelOptions payChannelOptions) {
        this.lastChannelSelected = payChannelOptions;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
