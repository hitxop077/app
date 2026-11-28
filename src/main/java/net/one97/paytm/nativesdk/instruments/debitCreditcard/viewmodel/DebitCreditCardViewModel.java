package net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AfGFIA;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.HealthType;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.CardHelper;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.RiskConvenienceFeeItem;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.cvvHelp.utils.CvvHelpCard;
import net.one97.paytm.nativesdk.cvvHelp.view.CvvHelpBottomSheet;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.PromoCodeResponse;
import net.one97.paytm.nativesdk.instruments.emi.listeners.EMINewCardAddedListener;
import net.one97.paytm.nativesdk.instruments.emi.listeners.NewCardCommunicator;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.savedCardProfile.models.SavedCardVault;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class DebitCreditCardViewModel extends BaseViewModel implements Response.ErrorListener {
    public static final String DIRECT = "direct";
    private static final String TAG = "DebitCreditCardViewModel";
    private String aggregatePgConvenienceFee;
    public String bankCode;
    public String bankName;
    public String bankNameRegional;
    private String bin6;
    private androidx.appcompat.app.AAnYcst binDialog;
    public Integer binLength;
    private BinResponse binResponse;
    private BinResponse binResponseFromEmiView;
    private androidx.appcompat.app.AAnYcst cardDetailsSIDialog;
    private String cardHash;
    private CardHelper cardHelper;
    public ObservableInt cardImageVisibility;
    private String cardInfo;
    private boolean cardLayoutVisible;
    private String cardNumber;
    public ObservableInt cardNumberTitleVisibility;
    private int cardSizeMinimum;
    private int cardSizeShouldBe;
    public ObservableInt coFTKnowMoreVisibility;
    private final Context context;
    public ObservableInt crossVisibility;
    public int cvvLength;
    private String cvvNumber;
    public ObservableInt cvvTitleVisibility;
    public androidx.databinding.JQAVH debitCardOrCreditCard;
    public ObservableInt downtimeVisibility;
    private BankData emiBankData;
    private EMINewCardAddedListener emiNewCardListener;
    public String errorCardMessage;
    public ObservableInt errorCardMessageVisibility;
    public ObservableInt errorCvvMessageVisibility;
    public ObservableInt errorExpiryMessageVisibility;
    private String expiary;
    public ObservableInt expiryTitleVisibility;
    public FetchCardDetailsResponse fetchCardDetailsResponse;
    public boolean isCVVRequired;
    public boolean isCardSelected;
    private boolean isCreditCardLayout;
    public boolean isExpiryRequired;
    public AfGFIA isFetchBinCompleted;
    private boolean isFetchBinProcessing;
    private boolean isZestMoneyTransaction;
    public ObservableInt limitExhaustErrorVisibility;
    private final DebitCreditCardListener listener;
    public androidx.databinding.JQAVH lowSuccessRateText;
    private EmiDetailsModel mEmiDetailsModel;
    public Double multiEmiNetAmount;
    public Double netPayableAmount;
    private NewCardCommunicator newCardCommunicator;
    public String newCardType;
    public androidx.databinding.JQAVH offerText;
    public ObservableInt offerTitleVisibility;
    public String otpAtmTransaction;
    public androidx.databinding.JQAVH payWithDebitOrCreditCard;
    private PaymentModes paymentModes;
    public androidx.databinding.JQAVH promoCodeText;
    public ObservableInt promoCodeVisibility;
    public ObservableBoolean radioChecked;
    private boolean saveNewCard;
    public ObservableBoolean savedCardCheckValue;
    public AfGFIA setDigitThreshhold;
    public ObservableInt upiCheckboxVisibility;
    public ObservableBoolean upiConsentChecked;
    public ObservableInt upiPayOptionVisibility;

    /* JADX INFO: compiled from: Obfuscated */
    public interface SetOnFetchBinResult {
        void onComplete();

        void onError();
    }

    public DebitCreditCardViewModel(Context context, CardHelper cardHelper, boolean z10, boolean z11, DebitCreditCardListener debitCreditCardListener) {
        super(context, debitCreditCardListener);
        this.binLength = 9;
        this.crossVisibility = new ObservableInt(8);
        this.offerTitleVisibility = new ObservableInt(8);
        this.cardNumberTitleVisibility = new ObservableInt(0);
        this.errorCardMessageVisibility = new ObservableInt(8);
        this.errorExpiryMessageVisibility = new ObservableInt(8);
        this.expiryTitleVisibility = new ObservableInt(0);
        this.cvvTitleVisibility = new ObservableInt(0);
        this.errorCvvMessageVisibility = new ObservableInt(8);
        this.savedCardCheckValue = new ObservableBoolean(false);
        this.isCVVRequired = true;
        this.isExpiryRequired = true;
        this.cvvLength = 3;
        this.bankCode = "";
        this.bankName = "";
        this.bankNameRegional = "";
        this.radioChecked = new ObservableBoolean(false);
        this.fetchCardDetailsResponse = null;
        this.isCardSelected = false;
        this.multiEmiNetAmount = null;
        this.coFTKnowMoreVisibility = new ObservableInt(8);
        this.downtimeVisibility = new ObservableInt(8);
        this.cvvNumber = "";
        this.saveNewCard = false;
        this.cardSizeShouldBe = 0;
        this.cardSizeMinimum = 0;
        this.binDialog = null;
        this.cardDetailsSIDialog = null;
        this.cardInfo = null;
        this.binResponseFromEmiView = null;
        this.newCardCommunicator = null;
        this.context = context;
        this.listener = debitCreditCardListener;
        this.isCreditCardLayout = z10;
        this.isEmiView = z11;
        AfGFIA afGFIA = new AfGFIA();
        this.isFetchBinCompleted = afGFIA;
        afGFIA.setValue(Boolean.FALSE);
        debitCreditCardListener.clearRadioGroup();
        this.promoCodeVisibility = new ObservableInt(8);
        this.upiCheckboxVisibility = new ObservableInt(8);
        this.upiConsentChecked = new ObservableBoolean(true);
        this.upiPayOptionVisibility = new ObservableInt(8);
        this.cardImageVisibility = new ObservableInt(4);
        this.lowSuccessRateText = new androidx.databinding.JQAVH("");
        this.offerText = new androidx.databinding.JQAVH("");
        this.promoCodeText = new androidx.databinding.JQAVH("");
        AfGFIA afGFIA2 = new AfGFIA();
        this.setDigitThreshhold = afGFIA2;
        afGFIA2.setValue(19);
        this.limitExhaustErrorVisibility = new ObservableInt(8);
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_COFT_BIN_DIGIT_LENGTH);
        this.binLength = num;
        if (num == null) {
            this.binLength = 9;
        }
        if (this.isCreditCardLayout) {
            DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
            PayMethodType payMethodType = PayMethodType.CREDIT_CARD;
            if (directPaymentBL.getInstrument(payMethodType) != null) {
                this.debitCardOrCreditCard = new androidx.databinding.JQAVH(DirectPaymentBL.getInstance().getInstrument(payMethodType).getDisplayNameRegional());
            } else {
                this.debitCardOrCreditCard = new androidx.databinding.JQAVH("");
            }
            this.payWithDebitOrCreditCard = new androidx.databinding.JQAVH(context.getResources().getString(R.string.pg_pay_with_a_new_credit_card));
            this.paymentModes = DirectPaymentBL.getInstance().getInstrument(payMethodType);
        } else {
            DirectPaymentBL directPaymentBL2 = DirectPaymentBL.getInstance();
            PayMethodType payMethodType2 = PayMethodType.DEBIT_CARD;
            if (directPaymentBL2.getInstrument(payMethodType2) != null) {
                this.debitCardOrCreditCard = new androidx.databinding.JQAVH(DirectPaymentBL.getInstance().getInstrument(payMethodType2).getDisplayNameRegional());
            } else {
                this.debitCardOrCreditCard = new androidx.databinding.JQAVH("");
            }
            this.payWithDebitOrCreditCard = new androidx.databinding.JQAVH(context.getResources().getString(R.string.pg_pay_with_a_new_debit_card));
            this.paymentModes = DirectPaymentBL.getInstance().getInstrument(payMethodType2);
        }
        if (this.isEmiView) {
            DirectPaymentBL directPaymentBL3 = DirectPaymentBL.getInstance();
            PayMethodType payMethodType3 = PayMethodType.EMI;
            if (directPaymentBL3.getInstrument(payMethodType3) != null) {
                this.debitCardOrCreditCard = new androidx.databinding.JQAVH(DirectPaymentBL.getInstance().getInstrument(payMethodType3).getDisplayNameRegional());
                this.paymentModes = DirectPaymentBL.getInstance().getInstrument(payMethodType3);
            }
        }
        this.netPayableAmount = Double.valueOf(PaymentCalcUtils.getDiffAmount());
        if (DirectPaymentBL.getInstance().isPennyDropFlow() || GTMLoader.getBoolean(SDKConstants.KEY_GTM_COFT_PRE_TICK_CONSENT, true) || (DirectPaymentBL.getInstance().isSubsCriptionFlow() && !"ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getSelectedPaymentMode()))) {
            this.savedCardCheckValue = new ObservableBoolean(true);
            this.saveNewCard = true;
        }
        DirectPaymentBL.getInstance().setIsNewDebitCreditCard(true);
        this.cardHelper = cardHelper;
    }

    private ArrayList<PaymentIntent> buildPaymentIntent(String str, String str2) {
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        BinResponse binResponse = this.binResponse;
        if (binResponse != null && binResponse.getBody() != null && this.binResponse.getBody().getBinDetail() != null) {
            arrayList.add(this.binResponse.getBody().getBinDetail().getIssuingBankCode());
            arrayList2.add(this.binResponse.getBody().getBinDetail().getChannelCode());
        }
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        cardPaymentIntentData.setBin6(this.bin6);
        cardPaymentIntentData.setCardHash(this.cardHash);
        BinResponse binResponse2 = this.binResponse;
        if (binResponse2 != null && binResponse2.getBody() != null) {
            cardPaymentIntentData.setPrepaidCard(this.binResponse.getBody().isPrepaidCard());
            cardPaymentIntentData.setCorporateCard(CardEmiUtils.checkIfCorporateCard(this.binResponse.getBody().getSupportedCardSubTypes()));
        }
        return ConvenienceFeeController.getInstance().buildPaymentIntent(str, arrayList2, arrayList, cardPaymentIntentData, str2, Double.valueOf(getTotalInstantDiscount()), null);
    }

    private void fetchBinDetails(final String str, final SetOnFetchBinResult setOnFetchBinResult) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.HicDZW
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        final BinResponse binResposne = ApiSession.getInstance().getBinResposne(str);
        if (binResposne != null) {
            new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$fetchBinDetails$4(str, binResposne, setOnFetchBinResult);
                }
            });
        } else if (NetworkUrlUtils.isNetworkAvailable(this.context) && !this.isFetchBinProcessing) {
            this.isFetchBinProcessing = true;
            NativeSDKRepository.INSTANCE.getInstance().fetchBinDetails(str, new NativeSDKRepository.Callback<BinResponse>() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.DebitCreditCardViewModel.2
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, BinResponse binResponse) {
                    DebitCreditCardViewModel.this.isFetchBinProcessing = false;
                    SetOnFetchBinResult setOnFetchBinResult2 = setOnFetchBinResult;
                    if (setOnFetchBinResult2 != null) {
                        setOnFetchBinResult2.onError();
                    }
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(BinResponse binResponse) {
                    DebitCreditCardViewModel.this.isFetchBinProcessing = false;
                    DebitCreditCardViewModel.this.lambda$fetchBinDetails$4(str, binResponse, setOnFetchBinResult);
                }
            });
        }
    }

    private void goForTransaction(String str, String str2, String str3, CardDetails cardDetails, TransactionProcessor transactionProcessor) {
        String channelCode;
        String str4;
        BinResponse binResponse;
        String str5;
        String binPaymentMode = getBinPaymentMode();
        if (this.isEmiView) {
            this.isCardSelected = true;
            cardDetails.setEmiType(this.binResponse.getBody().getBinDetail().getPaymentMode());
            cardDetails.setCardType(this.binResponse.getBody().getBinDetail().getChannelCode());
            EMINewCardAddedListener eMINewCardAddedListener = this.emiNewCardListener;
            if (eMINewCardAddedListener != null) {
                eMINewCardAddedListener.setCoFTData(this.saveNewCard, this.binResponse.getBody().getBinDetail().isEligibleForCoFT(), this.savedCardCheckValue.get());
                this.emiNewCardListener.onNewCardAdded(this.cardInfo, this.cardHash, cardDetails, this.emiBankData);
                this.emiNewCardListener.setBankOfferCFDetails(getPaymentIntent(), getInstrumentConvenienceFee(), this.mEmiDetailsModel, transactionProcessor);
                return;
            } else {
                NewCardCommunicator newCardCommunicator = this.newCardCommunicator;
                if (newCardCommunicator != null) {
                    newCardCommunicator.setCoFTData(this.saveNewCard, this.binResponse.getBody().getBinDetail().isEligibleForCoFT(), this.savedCardCheckValue.get());
                    this.newCardCommunicator.onProceedButtonClicked(removeSpaces(this.cardNumber), this.binResponse, this.cardInfo);
                    return;
                }
                return;
            }
        }
        try {
            channelCode = this.binResponse.getBody().getBinDetail().getChannelCode();
        } catch (Exception e10) {
            LogUtility.e(TAG, "DebitCreditCardViewModel Exception: " + e10.getMessage());
            channelCode = "";
        }
        if (binPaymentMode.equalsIgnoreCase("EMI")) {
            str4 = SDKConstants.GA_KEY_EMI;
        } else {
            str4 = this.isCreditCardLayout ? "Credit Card" : "Debit Card";
        }
        PayUtility.sendPayClickedGAEvent(str4, SDKConstants.GA_KEY_NEW, channelCode);
        String pgPlanId = DirectPaymentBL.getInstance().isLinkEMIFlow() ? DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getPgPlanId() : null;
        String str6 = this.saveNewCard ? "1" : "0";
        if (this.upiCheckboxVisibility.get() == 0) {
            makeUpiConsentApiRequest(this.bankCode, this.upiConsentChecked.get());
        }
        HashMap<String, String> cardsTranscationParam = PayUtility.getCardsTranscationParam(str, binPaymentMode, str2, str6, pgPlanId, this.listener.isCardShortcutFlow());
        cardsTranscationParam.put(SDKConstants.VARIABLE_LENGTH_OTP_SUPPORTED, "true");
        if ((this.isEmiView || DirectPaymentBL.getInstance().isLinkEMIFlow()) && (binResponse = this.binResponse) != null && binResponse.getBody() != null && this.binResponse.getBody().getBinDetail() != null && !TextUtils.isEmpty(this.binResponse.getBody().getBinDetail().getPaymentMode())) {
            if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
                cardsTranscationParam.put("emiType", this.binResponse.getBody().getBinDetail().getPaymentMode());
            } else {
                cardsTranscationParam.put(PayUtility.EMI_TYPE, this.binResponse.getBody().getBinDetail().getPaymentMode());
            }
            cardsTranscationParam.put("channelCode", this.binResponse.getBody().getBinDetail().getIssuingBankCode());
        }
        PaytmAssistParams paytmAssistParams = new PaytmAssistParams();
        if (!TextUtils.isEmpty(this.bankCode)) {
            paytmAssistParams.setBankCode(this.bankCode);
        }
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("otp")) {
            paytmAssistParams.setPayType(this.cardHelper.getCardMode());
        }
        if (!TextUtils.isEmpty(str3)) {
            paytmAssistParams.setCardType(str3);
        }
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), cardsTranscationParam);
        if (!TextUtils.isEmpty(this.bankCode)) {
            paymentInstrument.setBankCode(this.bankCode);
        }
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("otp")) {
            paymentInstrument.setPayType(this.cardHelper.getCardMode());
        }
        if (!TextUtils.isEmpty(str3)) {
            paymentInstrument.setCardType(str3);
        }
        if (this.saveNewCard && cardDetails != null && cardDetails.getLastFourDigit() != null) {
            paymentInstrument.setPutInLastUsed(true);
            paymentInstrument.setLastFourDigit(cardDetails.getLastFourDigit());
        }
        if (binPaymentMode.equalsIgnoreCase("EMI")) {
            str5 = SDKConstants.GA_KEY_EMI;
        } else {
            str5 = this.isCreditCardLayout ? "Credit Card" : "Debit Card";
        }
        paymentInstrument.setGaPaymentMethod(str5);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.CARD);
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setAssistParams(paytmAssistParams);
        transactionProcessor.setOfferBody(getPaymentOffer());
        paymentInstrument.setAddNewCardFlow(true);
        if (DirectPaymentBL.getInstance().isRiskConvenienceFeeApplied(getBinPaymentMode()) || (AmountFormatUtils.parseDouble(this.aggregatePgConvenienceFee) > 0.0d && DirectPaymentBL.getInstance().isAddMoney())) {
            String riskConvenienceFeeAmount = DirectPaymentBL.getInstance().getRiskConvenienceFeeAmount(getBinPaymentMode());
            transactionProcessor.setRiskExtendInfo(SDKConstants.RISK_CONV_FEE_API_PARAM);
            transactionProcessor.setRiskConvenienveFee(riskConvenienceFeeAmount);
        }
        transactionProcessor.setPaymentIntent(getUpdatedPaymentIntent(true));
        transactionProcessor.setSavedCardTransaction(false);
        BinResponse binResponse2 = this.binResponse;
        if (binResponse2 != null && binResponse2.getBody() != null && this.binResponse.getBody().getBinDetail() != null && this.binResponse.getBody().getBinDetail().isEligibleForCoFT()) {
            transactionProcessor.setEligibleForCoFT(this.binResponse.getBody().getBinDetail().isEligibleForCoFT());
            transactionProcessor.setCoFTConsentGiven(this.savedCardCheckValue.get());
            if (this.savedCardCheckValue.get()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CHECKOUT_SCREEN, SDKConstants.GA_COFT_CHECKOUT_NEW_TOKENIZED_CARD, SDKConstants.GA_COFT_CHECKOUT_EVENT_ACTION_ADD_NEW_CARD_PROCEED_CONSENT_REQUEST_SUCCESS));
            }
        }
        transactionProcessor.startTransaction(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCardDetailsResponse(FetchCardDetailsResponse fetchCardDetailsResponse) {
        List<String> list;
        if (fetchCardDetailsResponse == null || fetchCardDetailsResponse.getBody() == null) {
            showErrorDialog(null);
            this.listener.disableProceedButton();
            return;
        }
        this.cardHash = fetchCardDetailsResponse.getBody().getCardHash();
        if (fetchCardDetailsResponse.getBody().getCardDetails() != null && fetchCardDetailsResponse.getBody().getCardDetails().getBinDetail() != null) {
            BinDetail binDetail = fetchCardDetailsResponse.getBody().getCardDetails().getBinDetail();
            if (!TextUtils.isEmpty(binDetail.getChannelName()) && !PaytmSDK.getmEnabledPayModeMap().isEmpty() && (list = PaytmSDK.getmEnabledPayModeMap().get("CCDC")) != null && !list.isEmpty() && list.contains(binDetail.getChannelName())) {
                showErrorDialog(this.context.getString(R.string.pg_invalid_card));
            }
        }
        if (!MerchantBL.getMerchantInstance().getAOAMerchant()) {
            if (TextUtils.isEmpty(this.cardHash)) {
                showErrorDialog(this.context.getString(R.string.pg_card_details_error));
            } else {
                monthEditTextFocus();
                if (!this.isEmiView) {
                    buildPaymentIntent();
                    fetchChargesAndOffer();
                }
            }
        }
        NewCardCommunicator newCardCommunicator = this.newCardCommunicator;
        if (newCardCommunicator != null) {
            newCardCommunicator.onCardDetailsFetch(removeSpaces(this.cardNumber), this.binResponse, fetchCardDetailsResponse);
        }
        if (this.isEmiView) {
            return;
        }
        this.listener.enableProceedButton();
    }

    private void handleFullCardEntered() {
        if (isCardNumberInvalid()) {
            return;
        }
        if (this.binResponse.getBody().getDownTimeBankInfo() == null || !this.binResponse.getBody().getDownTimeBankInfo().getBankHealth().equalsIgnoreCase(HealthType.RED.name())) {
            hitPromoCodeApi(this.cardNumber, this.isCreditCardLayout);
            sendNewCardNumberEventAppInvoke("card_number");
            fetchChargesAndOffer();
            fetchCardDetails();
        }
    }

    private void handleZestMoneyTransaction(TransactionProcessor transactionProcessor) {
        PayUtility.sendPayClickedGAEvent(this.isCreditCardLayout ? "Credit Card" : "Debit Card", SDKConstants.GA_KEY_NEW);
        HashMap map = new HashMap();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("authMode", "3D");
        map.put("paymentMode", "EMI");
        map.put("channelCode", SDKConstants.ZEST_MONEY_CHANNEL_CODE);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            map.put("emiType", SDKConstants.NBFC);
        } else {
            map.put(PayUtility.EMI_TYPE, SDKConstants.NBFC);
        }
        map.put("isEmi", "true");
        map.put("paymentFlow", PaymentCalcUtils.getFlowTypeWallet());
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), map);
        paymentInstrument.setGaPaymentMethod(this.isCreditCardLayout ? "Credit Card" : "Debit Card");
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.CARD);
        transactionProcessor.setPaymentIntent(getPaymentIntent());
        transactionProcessor.startTransaction(null);
    }

    private void hitPromoCodeApi(String str, boolean z10) {
        if (DirectPaymentBL.getInstance().isPromoCodeExist()) {
            final String promoCodeApiUrl = NativeSdkGtmLoader.getPromoCodeApiUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
            NativeSDKRepository.INSTANCE.getInstance().fetchPromoCodeDetail(str.replace(String.valueOf(SDKConstants.cardNumberSpace), ""), z10 ? "CREDIT_CARD" : "DEBIT_CARD", new NativeSDKRepository.Callback<PromoCodeResponse>() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.DebitCreditCardViewModel.3
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, PromoCodeResponse promoCodeResponse) {
                    DebitCreditCardViewModel.this.showServerFailureAlert(volleyError);
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.API_TIME_OUT, DebitCreditCardViewModel.this.isCreditCardLayout ? "Credit Card" : "Debit Card", promoCodeApiUrl));
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(PromoCodeResponse promoCodeResponse) {
                    if (promoCodeResponse == null || promoCodeResponse.getBody() == null || promoCodeResponse.getBody().getPromoCodeDetail() == null || TextUtils.isEmpty(promoCodeResponse.getBody().getPromoCodeDetail().getPromoMsg())) {
                        return;
                    }
                    if (promoCodeResponse.getBody().getResultInfo().getResultStatus().equalsIgnoreCase("FAILURE")) {
                        DebitCreditCardViewModel.this.promoCodeText.set(promoCodeResponse.getBody().getPromoCodeDetail().getPromoErrorMsg());
                        DebitCreditCardViewModel.this.promoCodeVisibility.set(0);
                        DebitCreditCardViewModel.this.listener.changePromoCodeBg(true);
                    } else {
                        DebitCreditCardViewModel.this.promoCodeText.set(promoCodeResponse.getBody().getPromoCodeDetail().getPromoMsg());
                        DebitCreditCardViewModel.this.promoCodeVisibility.set(0);
                        DebitCreditCardViewModel.this.listener.changePromoCodeBg(false);
                    }
                }
            });
        }
    }

    private boolean isFullCardValid() {
        String str;
        BinResponse binResponse = this.binResponse;
        if (binResponse != null && binResponse.getBody() != null && this.binResponse.getBody().getBinDetail() != null && (str = this.cardNumber) != null) {
            int length = str.replace(SDKConstants.cardNumberSpace.toString(), "").trim().length();
            int i10 = this.cardSizeMinimum;
            if (i10 <= 0) {
                i10 = this.cardSizeShouldBe;
            }
            int i11 = this.cardSizeShouldBe;
            if (i11 != 0 && length >= i10 && length <= i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBinResponseApi$5(DialogInterface dialogInterface, int i10) {
        crossClicked(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$proceedForTransaction$1(String str, String str2, TransactionProcessor transactionProcessor, boolean z10) {
        if (z10) {
            goForTransaction(str, this.cardInfo, this.newCardType, getCardDetailObject(this.cardNumber, str2), transactionProcessor);
            DirectPaymentBL.getInstance().setIsNewDebitCreditCard(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$proceedForTransaction$2(final String str, final String str2, final TransactionProcessor transactionProcessor, boolean z10) {
        if (z10) {
            isDeviceBindingRequiredForAddNPay(this.context, new OnDeviceBindingInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.RFQ3AA8
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener
                public final void onStatusReceived(boolean z11) {
                    this.eszJ2B0a.lambda$proceedForTransaction$1(str, str2, transactionProcessor, z11);
                }
            });
            return;
        }
        Intent intent = new Intent();
        intent.setAction(SDKConstants.CLOSE_BOTTOMSHEET);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCardDetailsMandatorySIDialog$6(DialogInterface dialogInterface, int i10) {
        this.savedCardCheckValue.set(true);
    }

    private boolean newCardValidate() {
        String str;
        BinResponse binResponse;
        if (this.listener.isCardShortcutFlow() && (binResponse = this.binResponse) != null && binResponse.getBody() != null && this.binResponse.getBody().getBinDetail() != null && isCardNumberNotMatching()) {
            this.listener.changeCardUi(true, 5);
            return false;
        }
        if (isCardNumberInvalid() || isExiparyInvalid()) {
            return false;
        }
        if (!TextUtils.isEmpty(this.newCardType) && SDKConstants.BAJAJ.equalsIgnoreCase(this.newCardType)) {
            return true;
        }
        if (!"MAESTRO".equalsIgnoreCase(this.newCardType) && this.isCVVRequired && ((str = this.cvvNumber) == null || str.length() < this.cvvLength)) {
            this.listener.changeCardUi(true, 3);
            PayUtility.sendPayClickedErrorGAEvent(this.isCreditCardLayout ? "Credit Card" : "Debit Card", "Invalid CVV (New Card)");
            return false;
        }
        if (this.newCardType == null) {
            fetchBinDetails(this.cardNumber.replace(String.valueOf(SDKConstants.cardNumberSpace), ""), new SetOnFetchBinResult() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.DebitCreditCardViewModel.1
                @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.DebitCreditCardViewModel.SetOnFetchBinResult
                public void onComplete() {
                    DebitCreditCardViewModel.this.listener.showHideProgressDialog(false);
                }

                @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.DebitCreditCardViewModel.SetOnFetchBinResult
                public void onError() {
                    DebitCreditCardViewModel.this.listener.showHideProgressDialog(false);
                }
            });
            this.listener.showHideProgressDialog(true);
            return false;
        }
        BinResponse binResponse2 = this.binResponse;
        if (binResponse2 != null && binResponse2.getBody() != null && this.binResponse.getBody().getBinDetail() != null && this.binResponse.getBody().getBinDetail().getCvvRequired().equalsIgnoreCase(SDKConstants.FALSE)) {
            return true;
        }
        if (this.cvvLength <= 0 || this.cvvNumber.trim().length() == this.cvvLength) {
            return this.isSelected;
        }
        this.listener.changeCardUi(true, 3);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onBinResponseApi, reason: merged with bridge method [inline-methods] */
    public void lambda$fetchBinDetails$4(String str, BinResponse binResponse, SetOnFetchBinResult setOnFetchBinResult) {
        String string;
        if (binResponse != null && binResponse.getBody() != null) {
            if (binResponse.getBody() != null && binResponse.getBody().getResultInfo() != null && binResponse.getBody().getResultInfo().getResultStatus() != null && binResponse.getBody().getResultInfo().getResultStatus().equalsIgnoreCase("F")) {
                androidx.appcompat.app.AAnYcst aAnYcst = this.binDialog;
                if (aAnYcst == null) {
                    this.errorCardMessage = binResponse.getBody().getResultInfo().getResultMsgRegional();
                    this.listener.changeCardUi(true, 4);
                    return;
                } else {
                    if (aAnYcst.isShowing()) {
                        return;
                    }
                    this.binDialog.show();
                    return;
                }
            }
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && binResponse.getBody() != null && binResponse.getBody().getResultInfo() != null && binResponse.getBody().getResultInfo().getResultStatus() != null && binResponse.getBody().getResultInfo().getResultStatus().equalsIgnoreCase("S") && !binResponse.getBody().getIsSubscriptionAvailable() && !binResponse.getBody().getBinDetail().isEligibleForCoFT() && !"ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getSelectedPaymentMode())) {
                this.listener.showCoftError(binResponse.getBody().getErrorMessageRegional());
                this.listener.disableProceedButton();
                return;
            }
            if (binResponse.getBody() != null && binResponse.getBody().getBinDetail() != null && !binResponse.getBody().getBinDetail().isEligibleForCoFT() && DirectPaymentBL.getInstance().isPennyDropFlow()) {
                this.listener.showCoftError(this.context.getString(R.string.pg_coft_is_eligible_false_message));
                return;
            }
            if (binResponse.getBody() == null || binResponse.getBody().getBinDetail() == null) {
                return;
            }
            BankData bankData = this.emiBankData;
            if (bankData != null && !TextUtils.isEmpty(bankData.getCardType()) && !this.emiBankData.getCardType().equalsIgnoreCase(binResponse.getBody().getBinDetail().getPaymentMode())) {
                if (binResponse.getBody().getBinDetail().getPaymentMode().equalsIgnoreCase("DEBIT_CARD")) {
                    string = this.context.getString(R.string.pg_native_card_number_debit_card_error);
                } else if (binResponse.getBody().getBinDetail().getPaymentMode().equalsIgnoreCase("CREDIT_CARD")) {
                    string = this.context.getString(R.string.pg_native_card_number_credit_card_error);
                } else {
                    string = binResponse.getBody().getBinDetail().getPaymentMode().equalsIgnoreCase(SDKConstants.NBFC) ? this.context.getString(R.string.pg_native_card_number_nbfc_error) : "";
                }
                this.errorCardMessage = string;
                this.listener.changeCardUi(true, 100);
                this.binDialog = DialogUtility.showDialog(this.context, string, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.N1vNRFSd
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        this.njNibPNp.lambda$onBinResponseApi$5(dialogInterface, i10);
                    }
                });
                return;
            }
            BankData bankData2 = this.emiBankData;
            if (bankData2 != null && !TextUtils.isEmpty(bankData2.getBankCode()) && !this.emiBankData.getBankCode().equalsIgnoreCase(binResponse.getBody().getBinDetail().getIssuingBankCode())) {
                this.errorCardMessage = this.context.getString(R.string.pg_different_bank_error);
                this.listener.changeCardUi(true, 100);
                return;
            }
            if (this.isEmiView && !binResponse.getBody().getEmiAvailable().booleanValue()) {
                String errorMessage = binResponse.getBody().getErrorMessage();
                if (TextUtils.isEmpty(errorMessage)) {
                    errorMessage = this.context.getString(R.string.pg_emi_not_available_card);
                }
                this.errorCardMessage = errorMessage;
                this.listener.changeCardUi(true, 100);
                return;
            }
            ApiSession.getInstance().setBinResponse(str, binResponse);
            this.binResponse = binResponse;
            NewCardCommunicator newCardCommunicator = this.newCardCommunicator;
            if (newCardCommunicator != null) {
                newCardCommunicator.onBinFetched(binResponse);
            }
            if (binResponse.getBody().getBinDetail() != null) {
                this.newCardType = binResponse.getBody().getBinDetail().getChannelCode();
                this.isCVVRequired = Boolean.parseBoolean(binResponse.getBody().getBinDetail().getCvvRequired());
                this.isExpiryRequired = Boolean.parseBoolean(binResponse.getBody().getBinDetail().getExpiryRequired());
                this.cvvLength = Integer.parseInt(binResponse.getBody().getBinDetail().getCvvLength());
                this.isCreditCardLayout = "CREDIT_CARD".equalsIgnoreCase(binResponse.getBody().getBinDetail().getPaymentMode());
                this.cardHelper.setCardType(binResponse.getBody().getBinDetail().getPaymentMode());
                int i10 = this.cvvLength;
                if (i10 > 0) {
                    this.listener.changeCvvFieldLength(i10);
                }
            }
            if (binResponse.getBody().getAuthModes() != null) {
                this.listener.enableDisableCvv(true);
                this.otpAtmTransaction = binResponse.getBody().getAuthModes()[0];
                this.listener.atmRadioChecked(!binResponse.getBody().getAuthModes()[0].equalsIgnoreCase("otp"));
            }
            if (!this.listener.isCardShortcutFlow()) {
                if ("MAESTRO".equalsIgnoreCase(this.newCardType)) {
                    this.listener.changeCvvRequiredNotRequired(false);
                    this.listener.changeExpiryRequiredNotRequired(false);
                } else {
                    if (binResponse.getBody().getAuthModes() != null) {
                        this.listener.enableDisableCvv(binResponse.getBody().getAuthModes().length <= 1);
                    }
                    this.listener.enableDisableExpiry(true);
                }
                this.listener.enableDisableCvv(this.isCVVRequired);
                this.listener.enableDisableExpiry(this.isExpiryRequired);
                int cardImage = (binResponse.getBody().getBinDetail() == null || binResponse.getBody().getBinDetail().getChannelCode() == null || TextUtils.isEmpty(binResponse.getBody().getBinDetail().getChannelCode())) ? -1 : CardEmiUtils.getCardImage(binResponse.getBody().getBinDetail().getChannelCode());
                if (cardImage != -1) {
                    this.listener.updateNewCardImage(cardImage);
                } else if (binResponse.getBody() != null) {
                    this.listener.updateNewCardImage(binResponse.getBody().getBinDetail().getIconUrl());
                }
            } else if (this.binResponse.getBody().getBinDetail() != null) {
                if (isCardNumberNotMatching()) {
                    this.listener.changeCardUi(true, 5);
                } else {
                    if ("MAESTRO".equalsIgnoreCase(this.newCardType)) {
                        this.listener.changeCvvRequiredNotRequired(false);
                        this.listener.changeExpiryRequiredNotRequired(false);
                    } else {
                        if (binResponse.getBody().getAuthModes() != null) {
                            this.listener.enableDisableCvv(binResponse.getBody().getAuthModes().length <= 1);
                        }
                        this.listener.enableDisableExpiry(true);
                    }
                    this.listener.enableDisableCvv(this.isCVVRequired);
                    this.listener.enableDisableExpiry(this.isExpiryRequired);
                }
            }
            this.bankCode = binResponse.getBody().getBinDetail().getIssuingBankCode();
            this.bankName = binResponse.getBody().getBinDetail().getIssuingBank();
            this.bankNameRegional = binResponse.getBody().getBinDetail().getIssuingBankRegional();
            this.cardSizeShouldBe = Integer.parseInt(binResponse.getBody().getBinDetail().getCardNumberMaxLength());
            String cardNumberMinLength = binResponse.getBody().getBinDetail().getCardNumberMinLength();
            this.cardSizeMinimum = (cardNumberMinLength == null || cardNumberMinLength.isEmpty()) ? this.cardSizeShouldBe : Integer.parseInt(cardNumberMinLength);
            if (GTMLoader.getBoolean(SDKConstants.PG_KEY_AUTOLINKING_NEW_RUPAY_CC, false) && binResponse.getBody().getBinDetail().getChannelName().equalsIgnoreCase(SDKConstants.RUPAY) && this.isCreditCardLayout) {
                DirectPaymentBL.getInstance().setRupayCreditCard(true);
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParamsForRupayCreditUpi(SDKConstants.GA_EVENT_NEW_CARDS_RUPAY_CC_ENTERED, this.bankName, MerchantBL.getMerchantInstance().getMid()));
            }
            this.setDigitThreshhold.setValue(Integer.valueOf(this.cardSizeShouldBe));
            String strRemoveSpaces = removeSpaces(this.cardNumber);
            if (strRemoveSpaces != null && strRemoveSpaces.length() >= 6) {
                this.bin6 = strRemoveSpaces.substring(0, 6);
            }
        }
        this.isFetchBinCompleted.postValue(Boolean.TRUE);
        if (!this.isEmiView) {
            updateProceedButtonState(false);
        }
        if (setOnFetchBinResult != null) {
            setOnFetchBinResult.onComplete();
        }
        if (binResponse != null && binResponse.getBody().getBinDetail().isEligibleForCoFT()) {
            this.coFTKnowMoreVisibility.set(0);
        }
        if (PaymentCalcUtils.isLimitExhaust(this.binResponse.getBody().getRemainingLimit())) {
            this.limitExhaustErrorVisibility.set(0);
            return;
        }
        if (binResponse != null && binResponse.getBody().getDownTimeBankInfo() != null) {
            this.downtimeVisibility.set(0);
            this.listener.showDowntimeMessage(binResponse.getBody().getDownTimeBankInfo());
        } else {
            if (this.isEmiView) {
                return;
            }
            this.listener.enableProceedButton();
        }
    }

    private String removeSpaces(String str) {
        if (str != null) {
            return str.replace(String.valueOf(SDKConstants.cardNumberSpace), "");
        }
        return null;
    }

    private void sendNewCardNumberEventAppInvoke(String str) {
        if (SDKUtility.isAppInvokeFlow()) {
            if (this.isCreditCardLayout) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("credit_card_number_entered", str));
            } else {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_DEBIT_CARD_NUMBER_ENTERED, str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showErrorDialog(String str) {
        if (TextUtils.isEmpty(str)) {
            str = this.context.getString(R.string.pg_something_went_wrong);
        }
        DialogUtility.showDialog(this.context, str, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.W7Cnq5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        });
    }

    private boolean showRiskConvenienceFeeInfo() {
        RiskConvenienceFeeItem riskConvenienceFeeItem;
        if (!DirectPaymentBL.getInstance().isRiskConvenienceFeeApplied(getBinPaymentMode()) || (riskConvenienceFeeItem = DirectPaymentBL.getInstance().getRiskConvenienceFeeItem(getBinPaymentMode())) == null) {
            return false;
        }
        this.listener.showRiskConvenienceFeeInfo(riskConvenienceFeeItem.getFeePercent(), riskConvenienceFeeItem.getReason(), getBinPaymentMode());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showServerFailureAlert(VolleyError volleyError) {
        String string;
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.GU39Hcg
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

    public void _updateProceedButtonEmiAmount(boolean z10, double d10) {
        this.multiEmiNetAmount = Double.valueOf(d10);
        super.updateProceedButtonEmiAmount(z10, d10);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        paymentOption.setTransactionAmount(PaymentCalcUtils.getDiffAmount() + "");
        paymentOption.setPayMethod(this.isCreditCardLayout ? "CREDIT_CARD" : "DEBIT_CARD");
        paymentOption.setBankCode(this.bankCode);
        paymentOption.setCardNo(this.cardNumber.replace(SDKConstants.cardNumberSpace.toString(), ""));
        paymentOption.setApplySubvention(false);
        paymentOption.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        return paymentOption;
    }

    public void cardNumberBeforeTextChange(Editable editable) {
        String string = editable.toString();
        if (this.listener.isCardShortcutFlow()) {
            string = CardEmiUtils.cardNumberStream(editable, this.listener.getCardShortcutBundle().getString(SDKConstants.CARD_LENGTH), this.listener.getCardShortcutBundle().getString(SDKConstants.LAST_FOUR));
        }
        BinResponse binResponse = this.binResponse;
        if (binResponse == null || binResponse.getBody() == null || this.binResponse.getBody().getDownTimeBankInfo() == null || !this.binResponse.getBody().getDownTimeBankInfo().getBankHealth().equalsIgnoreCase(HealthType.RED.name())) {
            clearChargesAndOffer();
        }
        ObservableInt observableInt = this.promoCodeVisibility;
        if (observableInt != null) {
            observableInt.set(8);
        }
        if (TextUtils.isEmpty(string)) {
            this.crossVisibility.set(8);
            this.errorCardMessageVisibility.set(8);
        } else {
            this.cardNumberTitleVisibility.set(0);
            if (this.listener.isCardShortcutFlow()) {
                this.cardImageVisibility.set(0);
                this.crossVisibility.set(8);
            } else {
                this.crossVisibility.set(0);
            }
        }
        NewCardCommunicator newCardCommunicator = this.newCardCommunicator;
        if (newCardCommunicator != null) {
            newCardCommunicator.onCardNumberChanged(editable.toString());
        }
        this.listener.changeCardUi(false, 1);
        String strRemoveSpaces = removeSpaces(this.cardNumber);
        this.cardNumber = string;
        String strRemoveSpaces2 = removeSpaces(string);
        if (strRemoveSpaces2 != null && ((strRemoveSpaces2.length() == this.binLength.intValue() && !strRemoveSpaces2.equalsIgnoreCase(strRemoveSpaces)) || ((strRemoveSpaces2.length() > this.binLength.intValue() && TextUtils.isEmpty(this.newCardType)) || (strRemoveSpaces != null && strRemoveSpaces2.length() > this.binLength.intValue() && strRemoveSpaces.length() > this.binLength.intValue() && !strRemoveSpaces2.substring(0, this.binLength.intValue() - 1).equals(strRemoveSpaces.substring(0, this.binLength.intValue() - 1)))))) {
            BinResponse binResponse2 = this.binResponseFromEmiView;
            if (binResponse2 != null) {
                lambda$fetchBinDetails$4(strRemoveSpaces2, binResponse2, null);
            } else {
                fetchBinDetails(strRemoveSpaces2, null);
            }
        }
        if (this.binResponse != null) {
            if (!this.listener.isCardShortcutFlow()) {
                int i10 = this.cardSizeMinimum;
                if (i10 <= 0) {
                    i10 = this.cardSizeShouldBe;
                }
                if (this.cardNumber.trim().length() > this.cardSizeShouldBe) {
                    this.listener.changeCardUi(true, 1);
                } else if (this.cardNumber.trim().length() >= i10 && this.cardNumber.trim().length() <= this.cardSizeShouldBe) {
                    handleFullCardEntered();
                }
            } else if (this.binResponse.getBody() == null || this.binResponse.getBody().getBinDetail() == null || !isCardNumberNotMatching()) {
                int length = this.cardNumber.trim().length();
                int i11 = this.cardSizeMinimum;
                if (i11 <= 0) {
                    i11 = this.cardSizeShouldBe;
                }
                if (length >= i11 && this.cardNumber.trim().length() <= this.cardSizeShouldBe && strRemoveSpaces != null && strRemoveSpaces.equalsIgnoreCase(string)) {
                    handleFullCardEntered();
                }
            } else {
                this.listener.changeCardUi(true, 5);
            }
        } else if (this.cardNumber.trim().length() >= 16 && !this.listener.isCardShortcutFlow()) {
            this.listener.changeCardUi(true, 1);
        }
        if (strRemoveSpaces2 == null || strRemoveSpaces2.length() >= this.binLength.intValue()) {
            return;
        }
        this.newCardType = null;
        if (!this.listener.isCardShortcutFlow()) {
            this.cardImageVisibility.set(4);
            this.listener.updateNewCardImage(-1);
        }
        this.upiPayOptionVisibility.set(8);
        this.upiCheckboxVisibility.set(8);
        this.coFTKnowMoreVisibility.set(8);
        this.downtimeVisibility.set(8);
        this.limitExhaustErrorVisibility.set(8);
        this.listener.enableDisableCvv(true);
        this.cardSizeShouldBe = 0;
        this.cardSizeMinimum = 0;
        this.listener.clearRadioGroup();
        this.listener.enableDisableExpiry(true);
        this.listener.changeCvvRequiredNotRequired(true);
        this.listener.changeExpiryRequiredNotRequired(true);
        this.isFetchBinProcessing = false;
        this.binResponse = null;
        this.cvvLength = 3;
        if (!this.isEmiView) {
            this.listener.enableProceedButton();
        }
        DirectPaymentBL.getInstance().setRupayCreditCard(false);
    }

    public void checkBoxChanged(CompoundButton compoundButton, boolean z10) {
        if (!z10 && DirectPaymentBL.getInstance().isSubsCriptionFlow() && !"ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getSelectedPaymentMode())) {
            showCardDetailsMandatorySIDialog();
        }
        this.saveNewCard = z10;
        this.savedCardCheckValue.set(z10);
    }

    public void crossClicked(boolean z10) {
        this.cardNumber = null;
        this.cvvNumber = null;
        this.expiary = null;
        this.cardHash = null;
        this.binResponse = null;
        this.binDialog = null;
        this.upiPayOptionVisibility.set(8);
        clearChargesAndOffer();
        this.listener.clearNewCardInfo(z10);
        DirectPaymentBL.getInstance().setRupayCreditCard(false);
        DirectPaymentBL.getInstance().setIsNewDebitCreditCard(false);
        setPaySecurelyText();
    }

    public void cvvBeforeTextChange(Editable editable) {
        String str;
        this.listener.changeCardUi(false, 3);
        if (TextUtils.isEmpty(editable.toString())) {
            this.cvvTitleVisibility.set(8);
            this.errorCvvMessageVisibility.set(8);
        } else {
            this.cvvTitleVisibility.set(0);
        }
        if (this.cvvLength > 0 && (str = this.newCardType) != null && !str.equalsIgnoreCase("MAESTRO") && editable.toString().trim().length() == this.cvvLength) {
            int i10 = this.cardSizeMinimum;
            if (i10 <= 0) {
                i10 = this.cardSizeShouldBe;
            }
            if (this.cardSizeShouldBe != 0 && this.cardNumber.trim().length() >= i10 && this.cardNumber.trim().length() <= this.cardSizeShouldBe) {
                this.listener.hideCvvKeyBoard();
            }
            sendNewCardNumberEventAppInvoke(SDKConstants.AI_KEY_CVV);
        }
        this.cvvNumber = editable.toString();
    }

    public void debitCardViewClicked(View view) {
        if (DirectPaymentBL.getInstance().lastInsufficuentAmountError != null) {
            DirectPaymentBL.getInstance().lastInsufficuentAmountError.set("");
        }
        if (this.cardLayoutVisible) {
            hideAllLayouts();
            this.listener.changeArrowIcon(false);
            DirectPaymentBL.getInstance().setPaytmBaseView(null);
            this.listener.closeKeyboard();
            setSelected(false);
            return;
        }
        this.radioChecked.set(true);
        setSelected(true);
        this.listener.cardClicked();
        this.listener.changeArrowIcon(true);
        this.cardLayoutVisible = true;
        if (!DirectPaymentBL.getInstance().isPennyDropFlow()) {
            PayUtility.sendDefaultPaymodeGAEvent();
            PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
            PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
        }
        this.radioChecked.set(true);
        this.listener.showNewCardAnimation();
        setPaySecurelyText();
    }

    public void expiryBeforeTextChange(Editable editable) {
        this.listener.changeCardUi(false, 2);
        if (TextUtils.isEmpty(editable.toString())) {
            this.errorExpiryMessageVisibility.set(8);
        } else {
            this.expiryTitleVisibility.set(0);
        }
        CardEmiUtils.validateCardExpiryDate(editable);
        if (editable.length() == 5) {
            int i10 = this.cardSizeMinimum;
            if (i10 <= 0) {
                i10 = this.cardSizeShouldBe;
            }
            if (this.cardSizeShouldBe != 0 && this.cardNumber.trim().length() >= i10 && this.cardNumber.trim().length() <= this.cardSizeShouldBe) {
                if (!this.isCVVRequired) {
                    this.listener.hideCvvKeyBoard();
                }
                this.listener.cvvEditTextFocus();
            }
            sendNewCardNumberEventAppInvoke(SDKConstants.AI_KEY_EXPIRY);
        }
        this.expiary = editable.toString();
    }

    public void fetchCardDetails() {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.XbU7b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        if (this.isExpiryRequired) {
            monthEditTextFocus();
        } else if (this.isCVVRequired) {
            this.listener.cvvEditTextFocus();
        } else {
            this.listener.hideCvvKeyBoard();
        }
        if (TextUtils.isEmpty(this.cardNumber)) {
            return;
        }
        if (this.isEmiView || ConvenienceFeeController.getInstance().isConvenienceFeeEnabled()) {
            FetchCardDetailsResponse fetchCardDetailsResponse = this.fetchCardDetailsResponse;
            if (fetchCardDetailsResponse != null) {
                handleCardDetailsResponse(fetchCardDetailsResponse);
            } else {
                NativeSDKRepository.INSTANCE.getInstance().fetchCardDetails(true, this.cardNumber, new NativeSDKRepository.Callback<FetchCardDetailsResponse>() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.DebitCreditCardViewModel.4
                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onErrorResponse(VolleyError volleyError, FetchCardDetailsResponse fetchCardDetailsResponse2) {
                        NetworkResponse networkResponse;
                        int i10;
                        String message = volleyError != null ? volleyError.getMessage() : "";
                        if (volleyError != null && (networkResponse = volleyError.networkResponse) != null && (i10 = networkResponse.statusCode) != 401 && i10 != 403 && i10 != 410) {
                            DebitCreditCardViewModel.this.showErrorDialog(message);
                        }
                        DebitCreditCardViewModel.this.listener.disableProceedButton();
                    }

                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onResponse(FetchCardDetailsResponse fetchCardDetailsResponse2) {
                        DebitCreditCardViewModel.this.handleCardDetailsResponse(fetchCardDetailsResponse2);
                    }
                });
            }
        }
    }

    public String getBinPaymentMode() {
        if (this.isEmiView || DirectPaymentBL.getInstance().isLinkEMIFlow()) {
            BinResponse binResponse = this.binResponse;
            return (binResponse == null || binResponse.getBody() == null || this.binResponse.getBody().getBinDetail() == null) ? PayMethodType.EMI.name() : CardEmiUtils.getEmiTypeBasedOnCardType(this.binResponse.getBody().getBinDetail().getPaymentMode());
        }
        BinResponse binResponse2 = this.binResponse;
        if (binResponse2 != null && binResponse2.getBody() != null && this.binResponse.getBody().getBinDetail() != null) {
            String paymentMode = this.binResponse.getBody().getBinDetail().getPaymentMode();
            if (!TextUtils.isEmpty(paymentMode)) {
                return paymentMode;
            }
        }
        return this.isCreditCardLayout ? PayMethodType.CREDIT_CARD.name() : PayMethodType.DEBIT_CARD.name();
    }

    public BinResponse getBinResponse() {
        return this.binResponse;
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

    public String getCardHash() {
        return this.cardHash;
    }

    public String getCardNumber() {
        try {
            return this.cardNumber.replace(SDKConstants.cardNumberSpace.toString(), "");
        } catch (Exception unused) {
            return "";
        }
    }

    public String getCardType() {
        return (this.isCreditCardLayout ? PayMethodType.CREDIT_CARD : PayMethodType.DEBIT_CARD).name();
    }

    public String getChannelName() {
        BinResponse binResponse = this.binResponse;
        if (binResponse == null || binResponse.getBody() == null || this.binResponse.getBody().getBinDetail() == null) {
            return "";
        }
        String channelName = this.binResponse.getBody().getBinDetail().getChannelName();
        return !TextUtils.isEmpty(channelName) ? channelName : "";
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return (this.isCreditCardLayout ? PayMethodType.CREDIT_CARD : PayMethodType.DEBIT_CARD).name();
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

    public Object getVerifyResponseModel() {
        return ConvenienceFeeController.INSTANCE.getInstance().getVerifyResponseModel(getUpdatedPaymentIntent());
    }

    public void helpClicked(View view) {
        CvvHelpBottomSheet cvvHelpBottomSheet = (this.newCardType == null || TextUtils.isEmpty(this.cardNumber) || !this.newCardType.equalsIgnoreCase("Amex")) ? CvvHelpBottomSheet.getInstance(CvvHelpCard.NON_AMEX) : CvvHelpBottomSheet.getInstance(CvvHelpCard.AMEX);
        cvvHelpBottomSheet.show(((AppCompatActivity) this.context).getSupportFragmentManager(), "cvvsheet");
    }

    public void hideAllLayouts() {
        this.upiCheckboxVisibility.set(8);
        this.upiPayOptionVisibility.set(8);
        this.downtimeVisibility.set(8);
        if (!this.listener.isCardShortcutFlow()) {
            this.cardImageVisibility.set(4);
        }
        this.limitExhaustErrorVisibility.set(8);
        this.cardLayoutVisible = false;
        this.bankCode = "";
        this.radioChecked.set(false);
        this.listener.clearNewCardInfo(false);
        this.cardHash = null;
        clearChargesAndOffer();
        this.multiEmiNetAmount = null;
        setSelected(false);
    }

    public boolean isCardNumberInvalid() {
        String str = this.cardNumber;
        if (str == null || str.length() <= 0) {
            this.listener.changeCardUi(true, 1);
            return true;
        }
        BinResponse binResponse = this.binResponse;
        if (binResponse == null || binResponse.getBody() == null || this.binResponse.getBody().getBinDetail() == null) {
            this.listener.changeCardUi(true, 1);
            return true;
        }
        if (CardEmiUtils.isCardNumberLengthValid(this.cardNumber, this.cardSizeShouldBe, this.cardSizeMinimum)) {
            return false;
        }
        this.listener.changeCardUi(true, 1);
        return true;
    }

    public boolean isCardNumberNotMatching() {
        return (this.binResponse.getBody().getBinDetail().getChannelCode().equalsIgnoreCase(this.listener.getCardShortcutBundle().getString(SDKConstants.CHANNEL_CODE)) && this.binResponse.getBody().getBinDetail().getCardNumberMaxLength().equalsIgnoreCase(this.listener.getCardShortcutBundle().getString(SDKConstants.CARD_LENGTH)) && this.binResponse.getBody().getBinDetail().getIssuingBankCode().equalsIgnoreCase(this.listener.getCardShortcutBundle().getString(SDKConstants.ISSUING_BANK))) ? false : true;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isChargesFetchAble() {
        if (this.isEmiView || this.isEmiEnabled || !isFullCardValid()) {
            return false;
        }
        return (ConvenienceFeeController.getInstance().isConvenienceFeeEnabled() && TextUtils.isEmpty(this.cardHash)) ? false : true;
    }

    public boolean isCreditCardLayout() {
        return this.isCreditCardLayout;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isEmiHybridDisabled() {
        return this.paymentModes.isEmiHybridDisabled();
    }

    public boolean isExiparyInvalid() {
        if (!this.isExpiryRequired || "MAESTRO".equalsIgnoreCase(this.newCardType) || SDKConstants.BAJAJ.equalsIgnoreCase(this.newCardType)) {
            return false;
        }
        String str = this.expiary;
        if (str != null && str.length() >= 5 && ValidationUtils.expiryValidate(this.expiary)) {
            return false;
        }
        this.listener.changeCardUi(true, 2);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isHybridDisabled() {
        return this.paymentModes.isHybridDisabled();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isOfferFetchAble() {
        return (this.isEmiView || this.isEmiEnabled || !isFullCardValid()) ? false : true;
    }

    public boolean isZestMoneyTransaction() {
        return this.isZestMoneyTransaction;
    }

    public void makeUpiConsentApiRequest(String str, boolean z10) {
        NativeSDKRepository.INSTANCE.getInstance().makeUpiConsentApiCall(str, z10);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onChargesAndOfferFetched() {
        super.onChargesAndOfferFetched();
        ApplyPromoResponse.PaymentOffer paymentOffer = getPaymentOffer();
        if (paymentOffer == null || paymentOffer.getPromotext() == null) {
            this.offerTitleVisibility.set(8);
        } else if (DirectPaymentBL.getInstance().getPgDealsOverlayFlowOfferSelected() != null) {
            this.offerTitleVisibility.set(0);
            this.offerText.set(paymentOffer.getPromotext());
        }
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.API_TIME_OUT, this.isCreditCardLayout ? "Credit Card" : "Debit Card", "url"));
        showServerFailureAlert(volleyError);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onOfferNotApplicable() {
        super.onOfferNotApplicable();
        this.offerTitleVisibility.set(8);
    }

    public void proceedClicked(boolean z10, TransactionProcessor transactionProcessor) {
        String str;
        String str2;
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.AAnYcst
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            PayUtility.sendPayClickedErrorGAEvent(this.cardHelper.getCardTypeName(), this.context.getResources().getString(R.string.pg_internet_not_available));
            return;
        }
        if (this.isZestMoneyTransaction) {
            handleZestMoneyTransaction(transactionProcessor);
            return;
        }
        if (!newCardValidate() || checkValidatePromoText()) {
            return;
        }
        if (!this.isExpiryRequired || this.newCardType.equalsIgnoreCase("MAESTRO") || SDKConstants.BAJAJ.equalsIgnoreCase(this.newCardType)) {
            str = "";
        } else {
            String[] strArrSplit = this.expiary.split("/");
            str = strArrSplit[0] + SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL + strArrSplit[1];
        }
        if (!this.isCVVRequired || this.newCardType.equalsIgnoreCase("MAESTRO") || (str2 = this.cvvNumber) == null) {
            str2 = "";
        }
        this.cardInfo = "|" + this.cardNumber.replace(SDKConstants.cardNumberSpace.toString(), "") + "|" + str2 + "|" + str;
        String str3 = this.otpAtmTransaction;
        if (z10 && showRiskConvenienceFeeInfo()) {
            return;
        }
        if ((DirectPaymentBL.getInstance().isSubsCriptionFlow() && DirectPaymentBL.getInstance().isWalletChecked() && !ValidationUtils.isPaytmOtpValidated(this.context)) || this.limitExhaustErrorVisibility.get() == 0) {
            return;
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", this.isCreditCardLayout ? SDKConstants.AI_KEY_NEW_CC : SDKConstants.AI_KEY_NEW_DC));
        }
        if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
            if (SavedCardVault.OCL.equals(DirectPaymentBL.getInstance().getSavedCardVault())) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_HOME, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_ADD_NEW_CARD_PAYNOW, SDKConstants.GA_EVENT_PG_SCS_PAYTM_APP));
            } else if (SavedCardVault.PMALL.equals(DirectPaymentBL.getInstance().getSavedCardVault())) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_MALL, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_PAYNOW_MALL, SDKConstants.GA_EVENT_PG_SCS_PAYTM_MALL));
            }
        } else if (this.savedCardCheckValue.get()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CHECKOUT_SCREEN, SDKConstants.GA_COFT_CHECKOUT_NEW_TOKENIZED_CARD, "paynow_autoticked_consent_preselected"));
        } else {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CHECKOUT_SCREEN, SDKConstants.GA_COFT_CHECKOUT_NEW_TOKENIZED_CARD, "paynow_autoticked_consent_unselected"));
        }
        String str4 = this.cardNumber;
        if (str4 != null && str4.length() > 4) {
            DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
            String str5 = this.cardNumber;
            directPaymentBL.setLastFour(str5.substring(str5.length() - 4));
        }
        this.listener.openCoftConsent(transactionProcessor, str, str3);
    }

    public void proceedForTransaction(final TransactionProcessor transactionProcessor, final String str, final String str2) {
        if (isWalletReactivateFlowForAddNPay()) {
            registerWalletEventFlux(new OnWalletReactivationInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.LNd998w
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener
                public final void onStatusReceived(boolean z10) {
                    this.eszJ2B0a.lambda$proceedForTransaction$2(str2, str, transactionProcessor, z10);
                }
            });
            openWallReactivationFlow();
        } else {
            goForTransaction(str2, this.cardInfo, this.newCardType, getCardDetailObject(this.cardNumber, str), transactionProcessor);
            DirectPaymentBL.getInstance().setIsNewDebitCreditCard(true);
        }
    }

    public void refreshLayout(BankData bankData) {
        setEmiData(bankData);
        setPaySecurelyText();
    }

    public void setAggregatePgConvFee(String str) {
        this.aggregatePgConvenienceFee = str;
    }

    public void setBinResponse(BinResponse binResponse) {
        this.binResponseFromEmiView = binResponse;
    }

    public void setCardNumber(String str) {
        this.cardNumber = str;
    }

    public void setCreditCardLayout(boolean z10) {
        this.isCreditCardLayout = z10;
    }

    public void setEmiConvenienceFee(double d10) {
        super.setConvenienceFee(d10);
    }

    public void setEmiData(BankData bankData) {
        this.emiBankData = bankData;
    }

    public void setEmiDetails(EmiDetailsModel emiDetailsModel) {
        this.mEmiDetailsModel = emiDetailsModel;
    }

    public void setEmiNewCardListener(EMINewCardAddedListener eMINewCardAddedListener) {
        this.emiNewCardListener = eMINewCardAddedListener;
    }

    public void setFetchCardDetailsResponse(FetchCardDetailsResponse fetchCardDetailsResponse) {
        this.fetchCardDetailsResponse = fetchCardDetailsResponse;
        if (fetchCardDetailsResponse == null || fetchCardDetailsResponse.getBody() == null) {
            return;
        }
        this.cardHash = this.fetchCardDetailsResponse.getBody().getCardHash();
    }

    public void setNewCardCommunicator(NewCardCommunicator newCardCommunicator) {
        this.newCardCommunicator = newCardCommunicator;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void setPaySecurelyText() {
        if (this.isEmiView) {
            return;
        }
        setProceedBtnText(null);
        super.setPaySecurelyText();
        this.netPayableAmount = Double.valueOf(PaymentCalcUtils.getNetPaySecurelyAmount(getTotalInstantDiscount(), getTotalInstantDiscount()));
    }

    public void setPaymentIntents(ArrayList<PaymentIntent> arrayList) {
        ArrayList<PaymentIntent> arrayList2 = new ArrayList<>();
        this.paymentIntents = arrayList2;
        arrayList2.addAll(arrayList);
    }

    public void setPreEnteredExpiry(String str) {
        this.expiary = str;
    }

    public void setZestMoneyTransaction(boolean z10) {
        this.isZestMoneyTransaction = z10;
    }

    public void showCardDetailsMandatorySIDialog() {
        androidx.appcompat.app.AAnYcst aAnYcst = this.cardDetailsSIDialog;
        if (aAnYcst == null) {
            Context context = this.context;
            this.cardDetailsSIDialog = DialogUtility.showDialog(context, context.getResources().getString(R.string.pg_coft_si_saving_card_details_dialog), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    this.njNibPNp.lambda$showCardDetailsMandatorySIDialog$6(dialogInterface, i10);
                }
            });
        } else {
            if (aAnYcst.isShowing()) {
                return;
            }
            this.cardDetailsSIDialog.show();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void updateProceedButtonState(boolean z10) {
        Double d10 = this.multiEmiNetAmount;
        if (d10 != null) {
            _updateProceedButtonEmiAmount(z10, d10.doubleValue());
        } else {
            super.updateProceedButtonState(z10);
        }
    }

    private void monthEditTextFocus() {
        String str = this.newCardType;
        if (str == null || !str.equalsIgnoreCase(fhlIYZ.aHPnUQdkNO)) {
            this.listener.monthEditTextFocus();
        } else {
            this.listener.closeKeyboard();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        this.paymentIntents = buildPaymentIntent(getBinPaymentMode(), null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
