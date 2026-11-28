package net.one97.paytm.nativesdk.orflow.transaction.newcard;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.UvR31Td;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.CardHelper;
import net.one97.paytm.nativesdk.common.helpers.EmiHelper;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.cvvHelp.utils.CvvHelpCard;
import net.one97.paytm.nativesdk.cvvHelp.view.CvvHelpBottomSheet;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.PayWithOtherInstrumentListener;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankOffersNewCardViewModel extends androidx.databinding.MY3jR implements Response.ErrorListener {
    private int binLength;
    private BinResponse binResponse;
    private final CardHelper cardHelper;
    private String cardNumber;
    private final Context context;
    private final EmiHelper emiHelper;
    private String expiry;
    private final BankOfferNewCardListener listener;
    private Double netPayableAmount;
    private String newCardType;
    private PayWithOtherInstrumentListener payWithOtherInstrumentListener;
    private List<PaymentIntent> paymentIntent;
    private final TransactionListener transactionListener;
    public final ObservableInt lowSuccessRateVisibility = new ObservableInt(8);
    public final JQAVH lowSuccessRateText = new JQAVH("");
    public final ObservableInt expiryTitleVisibility = new ObservableInt(4);
    public final ObservableInt errorExpiryMessageVisibility = new ObservableInt(4);
    public final ObservableInt cvvTitleVisibility = new ObservableInt(4);
    public final ObservableInt errorCvvMessageVisibility = new ObservableInt(4);
    public final ObservableBoolean savedCardCheckValue = new ObservableBoolean(true);
    public final ObservableInt coFTKnowMoreVisibility = new ObservableInt(8);
    private String cvvNumber = "";
    private boolean isCvvRequired = true;
    private boolean isExpiryRequired = true;
    private int cvvLength = 3;
    private boolean isEmiEnabled = false;
    private boolean saveNewCard = true;
    private String bankCode = "";
    private androidx.appcompat.app.AAnYcst binDialog = null;

    /* JADX INFO: compiled from: Obfuscated */
    public interface SetOnFetchBinResult {
        void onComplete();

        void onError();
    }

    public BankOffersNewCardViewModel(Context context, CardHelper cardHelper, EmiHelper emiHelper, BankOfferNewCardListener bankOfferNewCardListener, TransactionListener transactionListener) {
        this.binLength = 9;
        this.context = context;
        this.emiHelper = emiHelper;
        this.cardHelper = cardHelper;
        this.listener = bankOfferNewCardListener;
        this.transactionListener = transactionListener;
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_COFT_BIN_DIGIT_LENGTH);
        if (num != null) {
            this.binLength = num.intValue();
        }
    }

    private String getCardType() {
        BinResponse binResponse = this.binResponse;
        if (binResponse == null || binResponse.getBody() == null || this.binResponse.getBody().getBinDetail() == null || TextUtils.isEmpty(this.binResponse.getBody().getBinDetail().getPaymentMode())) {
            return null;
        }
        return this.binResponse.getBody().getBinDetail().getPaymentMode();
    }

    private HashMap<String, String> getPGParams(String str, String str2, String str3, String str4, String str5, String str6) {
        BinResponse binResponse;
        HashMap<String, String> emiTransactionParam = PayUtility.getEmiTransactionParam(str, str2, str3, str4, str5, str6, false);
        if (this.emiHelper.getMEmiDetailsModel() != null && isEmiEnabled() && (binResponse = this.binResponse) != null && binResponse.getBody() != null && this.binResponse.getBody().getBinDetail() != null && !TextUtils.isEmpty(this.binResponse.getBody().getBinDetail().getPaymentMode())) {
            if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
                emiTransactionParam.put("emiType", getCardType());
            } else {
                emiTransactionParam.put(PayUtility.EMI_TYPE, getCardType());
            }
            emiTransactionParam.put("channelCode", this.binResponse.getBody().getBinDetail().getIssuingBankCode());
        }
        return emiTransactionParam;
    }

    private List<PaymentIntent> getPaymentIntent() {
        return (this.emiHelper.getMEmiDetailsModel() == null || !isEmiEnabled()) ? this.paymentIntent : this.emiHelper.getEmiPaymentIntent();
    }

    private void goForTransaction(String str, String str2, String str3, CardDetails cardDetails, View view) {
        String str4;
        String str5;
        UnifiedOfferBody unifiedOfferBody;
        String cardType = this.cardHelper.getCardType();
        if (this.emiHelper.isEMIOfferApplicableAndNotValid(this.context, this.payWithOtherInstrumentListener)) {
            return;
        }
        if (this.emiHelper.getMEmiDetailsModel() == null || !isEmiEnabled()) {
            str4 = cardType;
            str5 = null;
        } else {
            String planId = this.emiHelper.getMEmiDetailsModel().getPlanId();
            str4 = this.cardHelper.getCardType().contains(SDKConstants.NBFC) ? SDKConstants.EMI_CARDLESS : "EMI";
            str5 = planId;
        }
        PaymentInstrument paymentInstrument = this.cardHelper.getPaymentInstrument(this.context, str3, this.bankCode, getPGParams(str, str4, str2, this.saveNewCard ? "1" : "0", str5, CardEmiUtils.getEligibleMobileNumberForDcEmi(this.bankCode, getCardType())));
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        paymentInstrument.setAddNewCardFlow(true);
        TransactionProcessor transactionProcessor = new TransactionProcessor(this.context, BaseViewModel.PaymentType.CARD, paymentInstrument);
        transactionProcessor.setTransactionListener(this.transactionListener);
        transactionProcessor.setAssistParams(this.cardHelper.getAssistParams(str3, this.bankCode));
        transactionProcessor.setPaymentIntent((this.emiHelper.getMEmiDetailsModel() == null || !isEmiEnabled()) ? (ArrayList) getPaymentIntent() : this.emiHelper.updatePaymentIntentWithTenureDetails((ArrayList) getPaymentIntent()));
        transactionProcessor.setPaymentIntent((ArrayList) getPaymentIntent());
        if (("EMI".equalsIgnoreCase(str4) || SDKConstants.EMI_DC.equalsIgnoreCase(str4) || SDKConstants.EMI_CARDLESS.equalsIgnoreCase(str4)) && (unifiedOfferBody = this.emiHelper.getUnifiedOfferBody()) != null) {
            transactionProcessor.setUnifiedOfferBody(unifiedOfferBody);
        }
        if (DirectPaymentBL.getInstance().isRiskConvenienceFeeApplied(getBinPaymentMode())) {
            String riskConvenienceFeeAmount = DirectPaymentBL.getInstance().getRiskConvenienceFeeAmount(getBinPaymentMode());
            transactionProcessor.setRiskExtendInfo(SDKConstants.RISK_CONV_FEE_API_PARAM);
            transactionProcessor.setRiskConvenienveFee(riskConvenienceFeeAmount);
        }
        BinResponse binResponse = this.binResponse;
        if (binResponse != null && binResponse.getBody() != null && this.binResponse.getBody().getBinDetail() != null && this.binResponse.getBody().getBinDetail().isEligibleForCoFT()) {
            transactionProcessor.setEligibleForCoFT(this.binResponse.getBody().getBinDetail().isEligibleForCoFT());
            transactionProcessor.setCoFTConsentGiven(this.saveNewCard);
        }
        DirectPaymentBL.getInstance().setCurrentTransactionProcessor(transactionProcessor);
        transactionProcessor.startTransaction(view);
        view.setOnClickListener(null);
    }

    private boolean isFailure(BinResponse binResponse) {
        if (binResponse.getBody() == null || binResponse.getBody().getResultInfo() == null || binResponse.getBody().getResultInfo().getResultStatus() == null || !binResponse.getBody().getResultInfo().getResultStatus().equalsIgnoreCase("F")) {
            return false;
        }
        androidx.appcompat.app.AAnYcst aAnYcst = this.binDialog;
        if (aAnYcst == null) {
            this.binDialog = DialogUtility.showDialog(this.context, binResponse.getBody().getResultInfo().getResultMsgRegional(), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.W7Cnq5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    this.njNibPNp.lambda$isFailure$1(dialogInterface, i10);
                }
            });
            return true;
        }
        if (aAnYcst.isShowing()) {
            return true;
        }
        this.binDialog.show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$isFailure$1(DialogInterface dialogInterface, int i10) {
        crossClicked();
    }

    private boolean newCardValidate(final View view) {
        if (TextUtils.isEmpty(this.cardNumber) || isExpiryInvalid()) {
            return false;
        }
        String str = this.newCardType;
        if (str == null) {
            fetchBinDetails(this.cardNumber.replace(String.valueOf(SDKConstants.cardNumberSpace), ""), new SetOnFetchBinResult() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardViewModel.1
                @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardViewModel.SetOnFetchBinResult
                public void onComplete() {
                    BankOffersNewCardViewModel.this.listener.showHideProgressDialog(false);
                    BankOffersNewCardViewModel.this.proceedClicked(view);
                }

                @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardViewModel.SetOnFetchBinResult
                public void onError() {
                    BankOffersNewCardViewModel.this.listener.showHideProgressDialog(false);
                }
            });
            this.listener.showHideProgressDialog(true);
            return false;
        }
        if ("MAESTRO".equalsIgnoreCase(str) || SDKConstants.BAJAJ.equalsIgnoreCase(this.newCardType) || !this.isCvvRequired || this.cvvNumber.trim().length() == this.cvvLength) {
            return true;
        }
        this.listener.changeCardUi(true, 3);
        PayUtility.sendPayClickedErrorGAEvent(this.cardHelper.getCardTypeName(), "Invalid CVV (New Card)");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onBinResponseApi, reason: merged with bridge method [inline-methods] */
    public void lambda$fetchBinDetails$0(String str, BinResponse binResponse, SetOnFetchBinResult setOnFetchBinResult) {
        if (binResponse == null || binResponse.getBody() == null || binResponse.getBody().getBinDetail() == null) {
            this.lowSuccessRateVisibility.set(8);
        } else {
            if (isFailure(binResponse)) {
                return;
            }
            ApiSession.getInstance().setBinResponse(str, binResponse);
            this.binResponse = binResponse;
            this.newCardType = binResponse.getBody().getBinDetail().getChannelCode();
            this.isCvvRequired = Boolean.parseBoolean(this.binResponse.getBody().getBinDetail().getCvvRequired());
            this.isExpiryRequired = Boolean.parseBoolean(binResponse.getBody().getBinDetail().getExpiryRequired());
            if (!TextUtils.isEmpty(this.binResponse.getBody().getBinDetail().getCvvLength())) {
                this.cvvLength = Integer.parseInt(this.binResponse.getBody().getBinDetail().getCvvLength());
            }
            if (this.cvvLength > 0) {
                this.listener.changeCvvFieldLength(Integer.parseInt(binResponse.getBody().getBinDetail().getCvvLength()));
            }
            setCvvExpiryView();
            updateVisaSingleClickUI();
            if (binResponse.getBody().getHasLowSuccessRate() == null || !binResponse.getBody().getHasLowSuccessRate().getStatus()) {
                this.lowSuccessRateVisibility.set(8);
            } else {
                this.lowSuccessRateVisibility.set(0);
                this.lowSuccessRateText.set(binResponse.getBody().getHasLowSuccessRate().getMsgRegional());
            }
            this.coFTKnowMoreVisibility.set(ViewKeyboardUtils.setViewVisible(binResponse.getBody().getBinDetail().isEligibleForCoFT()));
            this.listener.updateNewCardImage(CardEmiUtils.getCardImage(binResponse.getBody().getBinDetail().getChannelCode()));
            this.bankCode = binResponse.getBody().getBinDetail().getIssuingBankCode();
        }
        if (setOnFetchBinResult != null) {
            setOnFetchBinResult.onComplete();
        }
    }

    private void setCvvExpiryView() {
        if (this.newCardType.equalsIgnoreCase("MAESTRO")) {
            this.listener.changeCvvRequiredNotRequired(false);
            this.listener.changeExpiryRequiredNotRequired(false);
        } else {
            this.listener.enableDisableCvv(this.isCvvRequired);
            this.listener.enableDisableExpiry(this.isExpiryRequired);
        }
    }

    private void showServerFailureAlert(VolleyError volleyError) {
        String string;
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.XbU7b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        try {
            string = SDKUtility.getDebitCreditCardFailureReponse(new String(volleyError.networkResponse.data, StandardCharsets.UTF_8), this.context);
        } catch (Exception unused) {
            string = this.context.getResources().getString(R.string.pg_server_communication_failed);
        }
        Context context = this.context;
        DialogUtility.showDialog(context, context.getResources().getString(R.string.pg_unknown_error), string, null);
    }

    public void checkBoxChanged(boolean z10) {
        this.saveNewCard = z10;
        this.savedCardCheckValue.set(z10);
    }

    public void crossClicked() {
        this.cardNumber = null;
        this.cvvNumber = null;
        this.expiry = null;
        this.binResponse = null;
        this.binDialog = null;
        this.cvvLength = 3;
    }

    public void cvvBeforeTextChange(Editable editable) {
        this.listener.changeCardUi(false, 3);
        if (TextUtils.isEmpty(editable.toString())) {
            this.cvvTitleVisibility.set(4);
            this.errorCvvMessageVisibility.set(4);
        } else {
            this.cvvTitleVisibility.set(0);
        }
        if (this.cvvLength > 0 && editable.toString().trim().length() == this.cvvLength) {
            this.listener.hideCvvKeyboard();
        }
        this.cvvNumber = editable.toString();
    }

    public void expiryBeforeTextChange(Editable editable) {
        this.listener.changeCardUi(false, 2);
        if (TextUtils.isEmpty(editable.toString())) {
            this.expiryTitleVisibility.set(4);
            this.errorExpiryMessageVisibility.set(4);
        } else {
            this.expiryTitleVisibility.set(0);
        }
        CardEmiUtils.validateCardExpiryDate(editable);
        if (editable.length() == 5) {
            if (!"MAESTRO".equalsIgnoreCase(this.newCardType) || this.isCvvRequired) {
                this.listener.cvvEditTextFocus();
            } else {
                this.listener.hideCvvKeyboard();
            }
        }
        this.expiry = editable.toString();
    }

    public void fetchBinDetails(final String str, final SetOnFetchBinResult setOnFetchBinResult) {
        final BinResponse binResposne = ApiSession.getInstance().getBinResposne(str);
        if (this.binResponse != null) {
            new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$fetchBinDetails$0(str, binResposne, setOnFetchBinResult);
                }
            });
        } else if (NetworkUrlUtils.isNetworkAvailable(this.context)) {
            NativeSDKRepository.INSTANCE.getInstance().fetchBinDetails(str, new NativeSDKRepository.Callback<BinResponse>() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardViewModel.2
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, BinResponse binResponse) {
                    SetOnFetchBinResult setOnFetchBinResult2 = setOnFetchBinResult;
                    if (setOnFetchBinResult2 != null) {
                        setOnFetchBinResult2.onError();
                    }
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(BinResponse binResponse) {
                    BankOffersNewCardViewModel.this.lambda$fetchBinDetails$0(str, binResponse, setOnFetchBinResult);
                }
            });
        }
    }

    public Integer getBinLength() {
        return Integer.valueOf(this.binLength);
    }

    public String getBinPaymentMode() {
        if (this.isEmiEnabled) {
            return this.cardHelper.getEmiType();
        }
        BinResponse binResponse = this.binResponse;
        if (binResponse != null && binResponse.getBody() != null && this.binResponse.getBody().getBinDetail() != null) {
            String paymentMode = this.binResponse.getBody().getBinDetail().getPaymentMode();
            if (!TextUtils.isEmpty(paymentMode)) {
                return paymentMode;
            }
        }
        return this.cardHelper.getCardType();
    }

    public CardDetails getCardDetailObject(String str, String str2) {
        if (TextUtils.isEmpty(str) || str.length() < 6) {
            return null;
        }
        CardDetails cardDetails = new CardDetails();
        cardDetails.setExpiryDate(str2);
        String strReplace = str.replace(SDKConstants.cardNumberSpace.toString(), "");
        if (strReplace.length() < 6) {
            return null;
        }
        cardDetails.setFirstSixDigit(strReplace.substring(0, 6));
        cardDetails.setLastFourDigit(strReplace.substring(strReplace.length() - 4));
        return cardDetails;
    }

    public String getCardNumber() {
        try {
            return this.cardNumber.replace(SDKConstants.cardNumberSpace.toString(), "");
        } catch (Exception unused) {
            return "";
        }
    }

    public String getChannelName() {
        BinResponse binResponse = this.binResponse;
        if (binResponse == null || binResponse.getBody() == null || this.binResponse.getBody().getBinDetail() == null) {
            return "";
        }
        String channelName = this.binResponse.getBody().getBinDetail().getChannelName();
        return !TextUtils.isEmpty(channelName) ? channelName : "";
    }

    public String getNewCardType() {
        return this.newCardType;
    }

    public String getUniqueValue() {
        String strSubstring;
        String issuingBankCode = "";
        if (TextUtils.isEmpty(this.cardNumber) || this.cardNumber.length() <= 4) {
            strSubstring = "";
        } else {
            String str = this.cardNumber;
            strSubstring = str.substring(str.length() - 4);
        }
        BinResponse binResponse = this.binResponse;
        if (binResponse != null && binResponse.getBody() != null && this.binResponse.getBody().getBinDetail() != null && this.binResponse.getBody().getBinDetail().getIssuingBankCode() != null) {
            issuingBankCode = this.binResponse.getBody().getBinDetail().getIssuingBankCode();
        }
        return strSubstring + issuingBankCode;
    }

    public void helpClicked() {
        CvvHelpBottomSheet cvvHelpBottomSheet = CvvHelpBottomSheet.getInstance(CvvHelpCard.NON_AMEX);
        if (this.newCardType != null && !TextUtils.isEmpty(this.cardNumber) && this.newCardType.equalsIgnoreCase("Amex")) {
            cvvHelpBottomSheet = CvvHelpBottomSheet.getInstance(CvvHelpCard.AMEX);
        }
        UvR31Td uvR31TdRtsRj = ((AppCompatActivity) this.context).getSupportFragmentManager().rtsRj();
        uvR31TdRtsRj.oZ7qYn("cvvsheet");
        cvvHelpBottomSheet.show(uvR31TdRtsRj, (String) null);
    }

    public boolean isCvvRequired() {
        return this.isCvvRequired;
    }

    public boolean isEmiEnabled() {
        return this.isEmiEnabled;
    }

    public boolean isEmiFlowRunning() {
        EmiHelper emiHelper = this.emiHelper;
        return (emiHelper == null || emiHelper.getMEmiDetailsModel() == null) ? false : true;
    }

    public boolean isExpiryInvalid() {
        if ("MAESTRO".equalsIgnoreCase(this.newCardType) || SDKConstants.BAJAJ.equalsIgnoreCase(this.newCardType) || !this.isExpiryRequired) {
            return false;
        }
        String str = this.expiry;
        if (str != null && str.length() >= 5 && ValidationUtils.expiryValidate(this.expiry)) {
            return false;
        }
        this.listener.changeCardUi(true, 2);
        return true;
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.API_TIME_OUT, this.cardHelper.getCardTypeName(), "url"));
        showServerFailureAlert(volleyError);
    }

    public void proceedClicked(View view) {
        String str;
        String str2;
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            Context context = this.context;
            Toast.makeText(context, context.getResources().getString(R.string.pg_internet_not_available), 0).show();
            PayUtility.sendPayClickedErrorGAEvent(this.cardHelper.getCardTypeName(), "Internet not available");
            return;
        }
        if (newCardValidate(view)) {
            if ("MAESTRO".equalsIgnoreCase(this.newCardType) || SDKConstants.BAJAJ.equalsIgnoreCase(this.newCardType)) {
                str = "";
            } else {
                String[] strArrSplit = this.expiry.split("/");
                str = strArrSplit[0] + SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL + strArrSplit[1];
            }
            if (this.newCardType.equalsIgnoreCase("MAESTRO") || !this.isCvvRequired || (str2 = this.cvvNumber) == null) {
                str2 = "";
            }
            String str3 = "|" + this.cardNumber.replace(SDKConstants.cardNumberSpace.toString(), "") + "|" + str2 + "|" + str;
            String str4 = this.binResponse.getBody().getAuthModes()[0];
            if (str4 == null) {
                str4 = "otp";
            }
            PayUtility.sendPayClickedGAEvent(this.cardHelper.getCardTypeName(), SDKConstants.GA_KEY_NEW);
            this.listener.openCoftConsent(view, str4, str3, str);
        }
    }

    public void proceedForTransaction(String str, String str2, String str3, View view) {
        goForTransaction(str, str2, this.newCardType, getCardDetailObject(this.cardNumber, str3), view);
    }

    public void setCardNumber(String str) {
        this.cardNumber = str;
    }

    public void setEmiEnabled(boolean z10) {
        this.isEmiEnabled = z10;
    }

    public void setNetPayableAmount(String str) {
        this.netPayableAmount = Double.valueOf(AmountFormatUtils.parseDouble(str));
    }

    public void setPayWithOtherInstrumentListener(PayWithOtherInstrumentListener payWithOtherInstrumentListener) {
        this.payWithOtherInstrumentListener = payWithOtherInstrumentListener;
    }

    public void setPaymentIntent(List<PaymentIntent> list) {
        this.paymentIntent = list;
    }

    public void updateVisaSingleClickUI() {
        if (!TextUtils.isEmpty(this.cardNumber) && this.netPayableAmount == null) {
            setNetPayableAmount(MerchantBL.getMerchantInstance().getAmount());
        }
    }
}
