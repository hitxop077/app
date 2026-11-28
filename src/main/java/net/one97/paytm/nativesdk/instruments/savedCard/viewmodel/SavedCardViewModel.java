package net.one97.paytm.nativesdk.instruments.savedCard.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.BiometricManagerUtil;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ItemOfferDetail;
import net.one97.paytm.nativesdk.common.helpers.BankOfferHelper;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonState;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.savedCard.listeners.SavedCardClickListener;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SavedCardViewModel extends BaseViewModel {
    public JQAVH bankName;
    public ObservableInt bioAuthVisibility;
    public ObservableInt bioIconVisibility;
    public JQAVH cardNumber;
    public String cardNumberAnnouncement;
    public ObservableInt coFTDetailVisibility;
    public ObservableInt coFTNoteVisibility;
    public ObservableInt coFTVisibility;
    private Context context;
    public ObservableBoolean cvvRequired;
    private ArrayList<ItemOfferDetail> emiItemOfferDetails;
    private ArrayList<PaymentIntent> emiPaymentIntent;
    public JQAVH imageUrl;
    public boolean isCardSelected;
    private boolean isCardShortcutFlow;
    public boolean isChargesAndOfferFetched;
    private boolean isCreditCardLayout;
    public Double multiEmiNetAmount;
    public Double netPayableAmount;
    public String promoCode;
    private SavedCardClickListener savedCardClickListener;
    private SavedInstruments savedInstruments;

    public SavedCardViewModel(Context context, String str, String str2, String str3, SavedInstruments savedInstruments, boolean z10, SavedCardClickListener savedCardClickListener) {
        super(context, savedCardClickListener);
        this.isCardSelected = false;
        this.coFTVisibility = new ObservableInt(8);
        this.coFTNoteVisibility = new ObservableInt(8);
        this.coFTDetailVisibility = new ObservableInt(8);
        this.bioAuthVisibility = new ObservableInt(8);
        this.bioIconVisibility = new ObservableInt(8);
        this.cvvRequired = new ObservableBoolean(true);
        this.isCardShortcutFlow = false;
        this.isChargesAndOfferFetched = true;
        this.savedInstruments = savedInstruments;
        this.context = context;
        JQAVH jqavh = new JQAVH("- " + str);
        this.cardNumber = jqavh;
        this.cardNumberAnnouncement = SDKUtility.wordInAString((String) jqavh.get(), str);
        this.bankName = new JQAVH(str2);
        this.imageUrl = new JQAVH(str3);
        if (savedInstruments != null && savedInstruments.getCardDetails() != null) {
            this.cvvRequired = new ObservableBoolean(savedInstruments.getCardDetails().isCvvRequired());
        }
        this.savedCardClickListener = savedCardClickListener;
        this.isCreditCardLayout = savedInstruments.getCardDetails().getCardType().contains("CREDIT_CARD");
        this.isEmiView = z10;
        this.savedCardClickListener = savedCardClickListener;
        if (DirectPaymentBL.getInstance().isBankOffersAvailable() || ConvenienceFeeController.getInstance().isConvenienceFeeEnabled()) {
            this.isChargesAndOfferFetched = false;
        }
        if (!z10) {
            convertObjectToAppliedOffer();
        }
        this.isBioAuthApplicable = BiometricManagerUtil.isPasskeyPreferredForCardPayment(context, savedInstruments.isPasskeyEligible());
        updateBioAuthVisibility();
        updateCoFTView();
        setPaySecurelyText();
    }

    private void clearEmiConvenienceFee() {
        this.emiPaymentIntent = null;
    }

    private void convertObjectToAppliedOffer() {
        if (DirectPaymentBL.getInstance().storeCashRedeemPointsAvailable() && DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            return;
        }
        BankOfferHelper.INSTANCE.applyPromoBulkOffer(this.context, this.savedInstruments.getUnifiedOffer(), getPaymentMode(), buildPaymentOption());
    }

    private ArrayList<PaymentIntent> getCurrentPaymentIntent() {
        return (this.isEmiEnabled || this.isEmiView) ? getEmiPaymentIntent() : getPaymentIntent();
    }

    public void buildEmiPaymentIntent() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(this.savedInstruments.getChannelCode());
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(this.savedInstruments.getIssuingBank());
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        cardPaymentIntentData.setCardHash(this.savedInstruments.getCardDetails().getCardHash());
        cardPaymentIntentData.setBin6(this.savedInstruments.getCardDetails().getFirstSixDigit());
        cardPaymentIntentData.setBin8(this.savedInstruments.getCardDetails().getFirstEightDigit());
        cardPaymentIntentData.setPrepaidCard(this.savedInstruments.isPrepaidCard());
        cardPaymentIntentData.setCorporateCard(this.savedInstruments.isCorporateCard());
        this.emiPaymentIntent = ConvenienceFeeController.getInstance().buildPaymentIntent(PayMethodType.EMI.name(), arrayList, arrayList2, cardPaymentIntentData, this.isCreditCardLayout ? "CREDIT_CARD" : "DEBIT_CARD", Double.valueOf(getTotalInstantDiscount()), null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(this.savedInstruments.getChannelCode());
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(this.savedInstruments.getIssuingBank());
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        cardPaymentIntentData.setCardHash(this.savedInstruments.getCardDetails().getCardHash());
        cardPaymentIntentData.setBin6(this.savedInstruments.getCardDetails().getFirstSixDigit());
        cardPaymentIntentData.setBin8(this.savedInstruments.getCardDetails().getFirstEightDigit());
        cardPaymentIntentData.setPrepaidCard(this.savedInstruments.isPrepaidCard());
        cardPaymentIntentData.setCorporateCard(this.savedInstruments.isCorporateCard());
        this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent(this.isCreditCardLayout ? "CREDIT_CARD" : "DEBIT_CARD", arrayList, arrayList2, cardPaymentIntentData, null, Double.valueOf(getTotalInstantDiscount()), null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        paymentOption.setTransactionAmount(PaymentCalcUtils.getDiffAmount() + "");
        paymentOption.setPayMethod(this.isCreditCardLayout ? "CREDIT_CARD" : "DEBIT_CARD");
        paymentOption.setBankCode(this.savedInstruments.getIssuingBank());
        if (isCardShortcutFlow()) {
            paymentOption.setBin(this.savedInstruments.getCardDetails().getFirstSixDigit());
            paymentOption.setCardHash(this.savedInstruments.getGcin());
        } else {
            paymentOption.setSavedCardId(this.savedInstruments.getCardDetails().getCardId());
        }
        paymentOption.setApplySubvention(false);
        paymentOption.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        return paymentOption;
    }

    public String getCardType() {
        return (this.isCreditCardLayout ? PayMethodType.CREDIT_CARD : PayMethodType.DEBIT_CARD).name();
    }

    public ArrayList<PaymentIntent> getEmiPaymentIntent() {
        if (this.emiPaymentIntent == null) {
            buildEmiPaymentIntent();
        }
        return this.emiPaymentIntent;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return (this.isCreditCardLayout ? PayMethodType.CREDIT_CARD : PayMethodType.DEBIT_CARD).name();
    }

    public String getPaymentMode() {
        return (this.isEmiEnabled || this.isEmiView) ? "EMI" : getCardType();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ProceedButtonState getProceedButtonState(boolean z10) {
        ProceedButtonState proceedButtonState = super.getProceedButtonState(z10);
        proceedButtonState.setBankCode(this.savedInstruments.getIssuingBank());
        proceedButtonState.setPaymentType(getCardType());
        return proceedButtonState;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public double getTotalInstantDiscount() {
        return super.getTotalInstantDiscount();
    }

    public Object getVerifyResponseModel() {
        return ConvenienceFeeController.INSTANCE.getInstance().getVerifyResponseModel(getCurrentPaymentIntent());
    }

    public void invalidatePaymentIntent() {
        this.paymentIntents = null;
        clearEmiConvenienceFee();
    }

    public boolean isCardShortcutFlow() {
        SavedInstruments savedInstruments = this.savedInstruments;
        return (savedInstruments == null || TextUtils.isEmpty(savedInstruments.getAssetType()) || !this.savedInstruments.getAssetType().equalsIgnoreCase(SDKConstants.ASSET_TYPE_TOKEN_SHORTCUT)) ? false : true;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isEmiHybridDisabled() {
        return this.savedInstruments.isEmiHybridDisabled();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isHybridDisabled() {
        return this.savedInstruments.isHybridDisabled();
    }

    public boolean isLimitExhaust() {
        return PaymentCalcUtils.isLimitExhaust(this.savedInstruments.getRemainingLimit());
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean isToShowUpiConsent(String str) {
        return UpiUtils.isToShowUpiConsent(str);
    }

    public void makeUpiConsentApiRequest(String str, boolean z10) {
        NativeSDKRepository.INSTANCE.getInstance().makeUpiConsentApiCall(str, z10);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onChargesAndOfferFetched() {
        super.onChargesAndOfferFetched();
        this.isChargesAndOfferFetched = true;
    }

    public void setConvenienceFeeOfEmi(double d10) {
        super.setConvenienceFee(d10);
    }

    public void setEmiEnabled(boolean z10) {
        this.isEmiEnabled = z10;
    }

    public void setEmiItemOfferDetails(ArrayList<ItemOfferDetail> arrayList) {
        this.emiItemOfferDetails = arrayList;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void setPaySecurelyText() {
        Double d10;
        if (this.isEmiView && !this.isCardSelected) {
            setProceedBtnText(this.context.getString(R.string.pg_select_emi_plan));
            return;
        }
        setProceedBtnText(null);
        if (!this.isEmiEnabled || (d10 = this.multiEmiNetAmount) == null) {
            this.netPayableAmount = Double.valueOf(PaymentCalcUtils.getNetPaySecurelyAmount(getTotalInstantDiscount(), getInstrumentConvenienceFee()));
            this.multiEmiNetAmount = null;
            super.setPaySecurelyText();
        } else {
            Double dValueOf = Double.valueOf(PaymentCalcUtils.getNetEmiPaySecurelyAmount(this.context, d10.doubleValue()));
            this.netPayableAmount = dValueOf;
            this.paySecurelyText.set(PaymentCalcUtils.getNetEmiPaySecurelyText(this.context, dValueOf.doubleValue(), getInstrumentConvenienceFee()));
            updateProceedButtonEmiAmount(false, this.multiEmiNetAmount.doubleValue());
        }
    }

    public void updateBioAuthPayButton() {
        updateProceedButtonState(new ProceedButtonState(isPayButtonDisable(false), null, getProceedButtonText(), getInstrumentConvenienceFee(), getTotalInstantDiscount(), getUpdatedPlatformFee(), Boolean.valueOf(this.isBioAuthApplicable)));
    }

    public void updateBioAuthVisibility() {
        if (this.isSelected && this.isBioAuthApplicable) {
            this.bioIconVisibility.set(8);
            this.bioAuthVisibility.set(0);
            updateBioAuthPayButton();
        } else {
            if (this.isBioAuthApplicable) {
                this.bioIconVisibility.set(0);
            }
            this.bioAuthVisibility.set(8);
        }
    }

    public void updateCoFTView() {
        if (this.savedInstruments.isCardCoFT() || !this.savedInstruments.isEligibleForCoFT()) {
            if (!this.savedInstruments.isCardCoFT() || this.savedInstruments.isCoFTPaymentSupported()) {
                return;
            }
            if (this.isSelected) {
                this.coFTNoteVisibility.set(0);
                return;
            } else {
                this.coFTNoteVisibility.set(8);
                return;
            }
        }
        if (this.isSelected) {
            this.coFTVisibility.set(8);
            this.coFTDetailVisibility.set(0);
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CHECKOUT_SCREEN, SDKConstants.GA_COFT_CHECKOUT_EXISTING_TOKENIZED_CARD, SDKConstants.GA_COFT_CHECKOUT_EVENT_ACTION_ELIGIBLE_EXISTING_CARD_SELECT));
        } else {
            this.coFTVisibility.set(0);
            this.coFTDetailVisibility.set(8);
            if (this.cvvRequired.get()) {
                return;
            }
            this.coFTNoteVisibility.set(8);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void updateProceedButtonState(boolean z10) {
        setProceedBtnText(null);
        Double d10 = this.multiEmiNetAmount;
        if (d10 != null) {
            updateProceedButtonEmiAmount(z10, d10.doubleValue());
        } else {
            super.updateProceedButtonState(z10);
        }
    }

    public void setPaySecurelyText(double d10) {
        try {
            this.multiEmiNetAmount = Double.valueOf(d10);
            setPaySecurelyText();
        } catch (Exception unused) {
            setPaySecurelyText();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
