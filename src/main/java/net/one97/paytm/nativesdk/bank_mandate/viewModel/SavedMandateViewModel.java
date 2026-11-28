package net.one97.paytm.nativesdk.bank_mandate.viewModel;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.AfGFIA;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.BankMandatePTCModel;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.SavedMandateBanksItem;
import net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SubscriptionDetailsInfo;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonState;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SavedMandateViewModel extends BaseViewModel {
    AfGFIA bankMandatePTCModel;
    private Context mContext;
    private MandateViewActionListener mListener;
    private String proceedText;

    public SavedMandateViewModel(Context context, MandateViewActionListener mandateViewActionListener) {
        super(context, mandateViewActionListener);
        this.proceedText = "";
        this.mContext = context;
        this.mListener = mandateViewActionListener;
    }

    private void loadBankMandatePTCModel(SavedMandateBanksItem savedMandateBanksItem, String str, SubscriptionDetailsInfo subscriptionDetailsInfo, PaymentModes paymentModes) {
        BankMandatePTCModel bankMandatePTCModel = new BankMandatePTCModel();
        bankMandatePTCModel.setAccountHolderName(savedMandateBanksItem.getAccountHolderName());
        bankMandatePTCModel.setUserName(savedMandateBanksItem.getAccountHolderName());
        bankMandatePTCModel.setAccountType(!TextUtils.isEmpty(savedMandateBanksItem.getAccountType()) ? DirectPaymentBL.getInstance().getMandateAccountType(savedMandateBanksItem.getAccountType()) : BankSharedPrefs.SOURCE_SAVINGS);
        bankMandatePTCModel.setBankIfsc(savedMandateBanksItem.getIfsc());
        bankMandatePTCModel.setChannelCode(savedMandateBanksItem.getChannelCode());
        bankMandatePTCModel.setMandateAuthMode(str);
        bankMandatePTCModel.setPaymentMode(paymentModes.getPaymentMode());
        bankMandatePTCModel.setSubsId(subscriptionDetailsInfo.getSubsId());
        bankMandatePTCModel.setUpiAccRefId(savedMandateBanksItem.getAccRefId());
        this.bankMandatePTCModel.postValue(bankMandatePTCModel);
        DirectPaymentBL.getInstance().setBankMandatePTCModel(bankMandatePTCModel);
    }

    public AfGFIA getBankMandatePTCModel(SavedMandateBanksItem savedMandateBanksItem, String str, SubscriptionDetailsInfo subscriptionDetailsInfo, PaymentModes paymentModes) {
        this.bankMandatePTCModel = new AfGFIA();
        loadBankMandatePTCModel(savedMandateBanksItem, str, subscriptionDetailsInfo, paymentModes);
        return this.bankMandatePTCModel;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void setPaySecurelyText() {
        this.proceedText = SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_PROCEED, this.mContext.getString(R.string.pg_proceed));
        ProceedButtonState proceedButtonState = new ProceedButtonState(false, null, this.proceedText);
        proceedButtonState.setEnableLockDrawable(false);
        this.mListener.updateProceedButtonState(proceedButtonState);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
