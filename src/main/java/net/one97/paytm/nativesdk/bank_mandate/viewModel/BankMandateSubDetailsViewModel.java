package net.one97.paytm.nativesdk.bank_mandate.viewModel;

import Ac.RFQ3AA8;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.DateFormatUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.MandateAccountDetails;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.SubscriptionDetailsInfo;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankMandateSubDetailsViewModel extends BaseViewModel {
    private static final String DEBIT_CARD = "DEBIT_CARD";
    private static final String NET_BANKING = "NET_BANKING";
    public JQAVH acType;
    public JQAVH amountTobePaidText;
    public JQAVH amountVaryText;
    public ObservableInt amountVaryTextVisibility;
    public JQAVH authText;
    public JQAVH authTextDesc;
    public JQAVH bankAcNo;
    public JQAVH confirmButtonText;
    public JQAVH confirmButtonTextDesc;
    public JQAVH confirmDrawable;
    public JQAVH deductedTextHeader;
    public ObservableInt deductedTextVisibility;
    public JQAVH frequency;
    public JQAVH frequencyHeader;
    public JQAVH ifscCode;
    private Context mContext;
    public JQAVH mNextPayment;
    private MandateAccountDetails mandateAccountDetails;
    public JQAVH merchantName;
    public JQAVH nextPaymentHeader;
    public JQAVH recurringAmount;
    public JQAVH recurringAmountDesc;
    public JQAVH recurringAmountTitle;
    public JQAVH subsDetailHeading;
    private SubscriptionDetailsInfo subscriptionDetailsInfo;
    public JQAVH toBePaidAmount;
    public JQAVH toBePaidAmountDesc;
    public JQAVH validity;
    public JQAVH validityDesc;
    public JQAVH validityHeader;

    public BankMandateSubDetailsViewModel(Context context, MandateAccountDetails mandateAccountDetails, BaseViewActions baseViewActions) {
        super(context, baseViewActions);
        this.merchantName = new JQAVH();
        this.frequency = new JQAVH();
        this.toBePaidAmount = new JQAVH();
        this.toBePaidAmountDesc = new JQAVH();
        this.recurringAmount = new JQAVH();
        this.recurringAmountDesc = new JQAVH();
        this.recurringAmountTitle = new JQAVH();
        this.validity = new JQAVH();
        this.validityDesc = new JQAVH();
        this.bankAcNo = new JQAVH();
        this.ifscCode = new JQAVH();
        this.acType = new JQAVH();
        this.authText = new JQAVH();
        this.authTextDesc = new JQAVH();
        this.mNextPayment = new JQAVH();
        this.confirmButtonText = new JQAVH();
        this.confirmButtonTextDesc = new JQAVH();
        this.deductedTextVisibility = new ObservableInt(8);
        this.amountVaryTextVisibility = new ObservableInt(8);
        this.confirmDrawable = new JQAVH();
        this.frequencyHeader = new JQAVH();
        this.validityHeader = new JQAVH();
        this.nextPaymentHeader = new JQAVH();
        this.subsDetailHeading = new JQAVH();
        this.deductedTextHeader = new JQAVH();
        this.amountTobePaidText = new JQAVH();
        this.amountVaryText = new JQAVH();
        this.mContext = context;
        this.mandateAccountDetails = mandateAccountDetails;
        if (mandateAccountDetails != null) {
            setSubscriptionDetailsData();
        }
    }

    private void initProcessTransaction(Context context, TransactionListener transactionListener) {
        String str;
        boolean zEquals = this.mandateAccountDetails.getMandateType().equals(SDKConstants.SAVED_MANDATE);
        String str2 = SDKConstants.GA_KEY_NEW;
        if (zEquals) {
            str = PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS;
        } else {
            str = SDKConstants.GA_KEY_NEW;
        }
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_BANK_MANDATE, str);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), getProcessTransactionRequest(this.mandateAccountDetails.getPaymentMode()));
        if (this.mandateAccountDetails.getMandateType().equals(SDKConstants.SAVED_MANDATE)) {
            str2 = PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS;
        }
        paymentInstrument.setGaPaymentMode(str2);
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_BANK_MANDATE);
        TransactionProcessor transactionProcessor = this.mandateAccountDetails.getMandateType().equals(SDKConstants.SAVED_MANDATE) ? new TransactionProcessor(context, BaseViewModel.PaymentType.SAVED_BANK_MANDATE, paymentInstrument) : new TransactionProcessor(context, BaseViewModel.PaymentType.NEW_BANK_MANDATE, paymentInstrument);
        transactionProcessor.setRiskExtendInfo(SDKConstants.RISK_CONV_FEE_API_PARAM);
        transactionProcessor.setPaymentIntent(getUpdatedPaymentIntent());
        transactionProcessor.setTransactionListener(transactionListener);
        transactionProcessor.setMandateNativeFlow(true);
        transactionProcessor.startTransaction();
    }

    public static String replaceTalkback(String str, String str2, String str3) {
        return str == null ? "" : str.replace(str2, str3);
    }

    private void setHeaderText() {
        this.frequencyHeader.set(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_FREQUENCY, this.mContext.getString(R.string.pg_subs_frequency_title)));
        this.validityHeader.set(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_VALIDITY, this.mContext.getString(R.string.pg_subs_validity)));
        this.nextPaymentHeader.set(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_NEXT_PAYMENT, this.mContext.getString(R.string.pg_subscription_next_payment_due_date)));
        this.subsDetailHeading.set(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_SUBS_DETAILS, this.mContext.getString(R.string.pg_subscription_details)));
        this.amountTobePaidText.set(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_AMOUNT_TO_BE_PAID_NOW, this.mContext.getString(R.string.pg_subs_amount_to_be_paid_text)));
    }

    private void setSubscriptionDetailsData() {
        setHeaderText();
        if (!TextUtils.isEmpty(DirectPaymentBL.getInstance().getUltimateBenificiaryName())) {
            this.merchantName.set(DirectPaymentBL.getInstance().getUltimateBenificiaryName());
        } else if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getMerchantName())) {
            this.merchantName.set(MerchantBL.getMerchantInstance().getMerchantName());
        }
        this.bankAcNo.set(this.mandateAccountDetails.getChannelName() + " " + SDKUtility.getMaskedNumber(this.mandateAccountDetails.getAccountNumber()));
        this.ifscCode.set(this.mContext.getResources().getString(R.string.pg_ifsc_code_text) + ": " + this.mandateAccountDetails.getIfsc());
        String accountType = this.mandateAccountDetails.getAccountType();
        if (BankSharedPrefs.SOURCE_SAVINGS.equals(accountType)) {
            this.acType.set(this.mContext.getResources().getString(R.string.pg_savings_ac_text));
        } else if ("CA".equals(accountType)) {
            this.acType.set(this.mContext.getResources().getString(R.string.pg_current_ac_text));
        } else {
            this.acType.set(accountType);
        }
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo() != null) {
            this.subscriptionDetailsInfo = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo();
        }
        SubscriptionDetailsInfo subscriptionDetailsInfo = this.subscriptionDetailsInfo;
        if (subscriptionDetailsInfo != null && subscriptionDetailsInfo.getDetails() != null) {
            if (!TextUtils.isEmpty(this.subscriptionDetailsInfo.getDetails().getFrequencyValue())) {
                if (this.subscriptionDetailsInfo.getSubsType().equalsIgnoreCase(SDKConstants.PG_SUBS_TYPE_VARIABLE)) {
                    this.amountVaryTextVisibility.set(0);
                    this.recurringAmountTitle.set(SDKUtility.setRecurringBillAmountText(SDKConstants.KEY_RECURRING_BILL_AMOUNT, this.mContext.getResources().getString(R.string.pg_subs_recurring_bill_amount_text)));
                    this.recurringAmount.set(this.mContext.getResources().getString(R.string.pg_native_upto_amount, this.subscriptionDetailsInfo.getDetails().getFrequencyValue()));
                    this.amountVaryText.set(this.mContext.getString(R.string.pg_subs_upi_actual_amount_vary_text));
                } else {
                    this.recurringAmountTitle.set(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_RECURRING_BILL_AMOUNT, this.mContext.getResources().getString(R.string.pg_subs_recurring_bill_amount_text_fixed)));
                    this.recurringAmount.set(this.mContext.getResources().getString(R.string.pg_native_mandate_max_amount, this.subscriptionDetailsInfo.getDetails().getFrequencyValue()));
                }
                this.recurringAmountDesc.set(replaceTalkback((String) this.recurringAmount.get(), this.mContext.getString(R.string.pg_rupee_symbol), this.mContext.getString(R.string.pg_rupees)));
            }
            if (!TextUtils.isEmpty(this.subscriptionDetailsInfo.getDetails().getFrequencyKey())) {
                this.frequency.set(SDKUtils.capitalize(this.subscriptionDetailsInfo.getDetails().getFrequencyKey()));
            }
        }
        if (MerchantBL.getMerchantInstance().isZeroSubscriptionFlow) {
            this.toBePaidAmount.set(this.mContext.getString(R.string.pg_native_mandate_max_amount, "0"));
            this.confirmButtonText.set(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_ACTIVATE_SUBS, this.mContext.getString(R.string.pg_activate_subscription)));
            this.confirmDrawable.set(this.mContext.getResources().getDrawable(R.drawable.ic_security_paytm));
        } else {
            if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAmount())) {
                this.toBePaidAmount.set(this.mContext.getString(R.string.pg_native_mandate_max_amount, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getAmount())));
            }
            this.deductedTextHeader.set(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_AMOUNT_DEDUCT_DAYS, this.mContext.getString(R.string.pg_amount_will_be_deducted_text)));
            this.deductedTextVisibility.set(0);
            this.confirmButtonText.set(PaymentCalcUtils.getPaySecurelyText(this.mContext, getTotalInstantDiscount(), getInstrumentConvenienceFee(), 0.0d));
            this.confirmDrawable.set(this.mContext.getResources().getDrawable(R.drawable.ic_security_paytm));
        }
        JQAVH jqavh = this.toBePaidAmountDesc;
        String str = (String) this.toBePaidAmount.get();
        Context context = this.mContext;
        int i10 = R.string.pg_rupee_symbol;
        String string = context.getString(i10);
        Context context2 = this.mContext;
        int i11 = R.string.pg_rupees;
        jqavh.set(replaceTalkback(str, string, context2.getString(i11)));
        this.confirmButtonTextDesc.set(replaceTalkback((String) this.confirmButtonText.get(), this.mContext.getString(i10), this.mContext.getString(i11)));
        SubscriptionDetailsInfo subscriptionDetailsInfo2 = this.subscriptionDetailsInfo;
        if (subscriptionDetailsInfo2 != null && subscriptionDetailsInfo2.getStartDate() != null && this.subscriptionDetailsInfo.getEndDate() != null) {
            this.validity.set(DateFormatUtils.formatDateIntoDateMonthYear(this.subscriptionDetailsInfo.getStartDate()) + " - " + DateFormatUtils.formatDateIntoDateMonthYear(this.subscriptionDetailsInfo.getEndDate()));
            this.validityDesc.set(replaceTalkback((String) this.validity.get(), RFQ3AA8.GTM_CONSTANTS_SEPERATER, this.mContext.getString(R.string.pg_to)));
        }
        MandateAccountDetails mandateAccountDetails = this.mandateAccountDetails;
        if (mandateAccountDetails != null && mandateAccountDetails.getAuthType() != null) {
            if (this.mandateAccountDetails.getAuthType().equals("NET_BANKING")) {
                this.authText.set(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_BANK_MANDATE_NETBANKING, this.mContext.getResources().getString(R.string.pg_subs_e_nach_net_banking_text)));
            } else if (this.mandateAccountDetails.getAuthType().equals("DEBIT_CARD")) {
                this.authText.set(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_BANK_MANDATE_DEBIT_CARD, this.mContext.getResources().getString(R.string.pg_subs_e_nach_debit_card_text)));
            }
        }
        if (this.authText.get() != null) {
            this.authTextDesc.set(replaceTalkback((String) this.authText.get(), this.mContext.getString(R.string.pg_native_netbanking), this.mContext.getString(R.string.pg_net_banking)));
        }
        if (TextUtils.isEmpty(SDKUtils.getSubsNextPaymentDate())) {
            return;
        }
        this.mNextPayment.set(DateFormatUtils.formatSubscriptionNextPaymentDate(SDKUtils.getSubsNextPaymentDate()));
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent(PayMethodType.BANK_MANDATE.name(), null, null, null, null, Double.valueOf(getTotalInstantDiscount()), null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return PayMethodType.BANK_MANDATE.name();
    }

    public HashMap<String, String> getProcessTransactionRequest(String str) {
        return this.mandateAccountDetails.getMandateType().equals(SDKConstants.SAVED_MANDATE) ? PayUtility.getSavedMandatePtcParam(str, DirectPaymentBL.getInstance().getBankMandatePTCModel()) : PayUtility.getBankMandatePtcParam(str, DirectPaymentBL.getInstance().getBankMandatePTCModel());
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isChargesFetchAble() {
        return true;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onChargesAndOfferFetched() {
        super.onChargesAndOfferFetched();
        updatePayButtonText();
    }

    public void startTransaction(Context context, TransactionListener transactionListener) {
        if (NetworkUrlUtils.isNetworkAvailable(context)) {
            initProcessTransaction(context, transactionListener);
        } else {
            DialogUtility.showNoInternetDialog(context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.viewModel.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
        }
    }

    public void updatePayButtonText() {
        this.confirmButtonText.set(PaymentCalcUtils.getPaySecurelyText(this.mContext, getTotalInstantDiscount(), getInstrumentConvenienceFee(), getUpdatedPlatformFee()));
        this.confirmDrawable.set(this.mContext.getResources().getDrawable(R.drawable.ic_security_paytm));
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
