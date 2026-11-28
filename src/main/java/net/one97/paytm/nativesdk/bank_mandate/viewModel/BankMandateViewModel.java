package net.one97.paytm.nativesdk.bank_mandate.viewModel;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AfGFIA;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.BankMandatePTCModel;
import net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SubscriptionDetailsInfo;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankMandateViewModel extends BaseViewModel {
    AfGFIA bankMandatePTCModel;
    public ObservableInt clBankMandateBankFormVisibility;
    public ObservableInt lnrGridBankListVisibility;
    public ObservableInt lnrProceedMandateVisibility;
    private Context mContext;
    public ObservableInt tvBankMandateChangeVisibility;

    public BankMandateViewModel(Context context, MandateViewActionListener mandateViewActionListener) {
        super(context, mandateViewActionListener);
        this.lnrGridBankListVisibility = new ObservableInt(0);
        this.clBankMandateBankFormVisibility = new ObservableInt(8);
        this.tvBankMandateChangeVisibility = new ObservableInt(0);
        this.lnrProceedMandateVisibility = new ObservableInt(8);
        this.mContext = context;
    }

    private String getAccountTypeValue(String str) {
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        if (str == null || str.isEmpty()) {
            return (directPaymentBL == null || directPaymentBL.getCjPayMethodResponse() == null || directPaymentBL.getCjPayMethodResponse().getBody() == null || directPaymentBL.getCjPayMethodResponse().getBody().getMandateAccountDetails() == null) ? BankSharedPrefs.SOURCE_SAVINGS : directPaymentBL.getMandateAccountType(directPaymentBL.getCjPayMethodResponse().getBody().getMandateAccountDetails().getAccountType());
        }
        return directPaymentBL.getMandateAccountType(str);
    }

    private void loadBankMandatePTCModel(String str, String str2, String str3, String str4, String str5, SubscriptionDetailsInfo subscriptionDetailsInfo, PaymentModes paymentModes, String str6) {
        BankMandatePTCModel bankMandatePTCModel = new BankMandatePTCModel();
        bankMandatePTCModel.setAccountNumber(str);
        bankMandatePTCModel.setAccountHolderName(str2);
        bankMandatePTCModel.setUserName(str2);
        bankMandatePTCModel.setAccountType(getAccountTypeValue(str6));
        if (DirectPaymentBL.getInstance().isMandateAuthModeEnabled()) {
            bankMandatePTCModel.setAuthType(str4);
        }
        bankMandatePTCModel.setBankIfsc(str3);
        bankMandatePTCModel.setChannelCode(str5);
        bankMandatePTCModel.setMandateAuthMode(str4);
        bankMandatePTCModel.setPaymentMode(paymentModes.getPaymentMode());
        bankMandatePTCModel.setSubsId(subscriptionDetailsInfo.getSubsId());
        DirectPaymentBL.getInstance().setBankMandatePTCModel(bankMandatePTCModel);
        this.bankMandatePTCModel.postValue(bankMandatePTCModel);
        DirectPaymentBL.getInstance().setBankMandatePTCModel(bankMandatePTCModel);
    }

    public AfGFIA getBankMandatePTCModel(String str, String str2, String str3, String str4, String str5, SubscriptionDetailsInfo subscriptionDetailsInfo, PaymentModes paymentModes, String str6) {
        this.bankMandatePTCModel = new AfGFIA();
        loadBankMandatePTCModel(str, str2, str3, str4, str5, subscriptionDetailsInfo, paymentModes, str6);
        return this.bankMandatePTCModel;
    }

    public void hideAllViews() {
        this.lnrGridBankListVisibility.set(8);
        this.clBankMandateBankFormVisibility.set(8);
        this.lnrProceedMandateVisibility.set(8);
        this.tvBankMandateChangeVisibility.set(8);
    }

    public void hideBankSelectView() {
        this.lnrGridBankListVisibility.set(8);
        this.clBankMandateBankFormVisibility.set(0);
        this.lnrProceedMandateVisibility.set(0);
    }

    public void showBankSelectView() {
        this.lnrGridBankListVisibility.set(0);
        this.clBankMandateBankFormVisibility.set(8);
        this.lnrProceedMandateVisibility.set(8);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
