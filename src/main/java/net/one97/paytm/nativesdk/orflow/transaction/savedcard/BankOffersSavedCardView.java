package net.one97.paytm.nativesdk.orflow.transaction.savedcard;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.VVpVRy;
import com.android.volley.VolleyError;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Consumer;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.CardHelper;
import net.one97.paytm.nativesdk.common.helpers.EmiHelper;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.helpers.OrFlowEmiApiStateListener;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.ResponseDataCarrier;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.databinding.SavedCardBankOfferBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui.DcEmiMobileNumberEligibilityCheckFragment;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.PayWithOtherInstrumentListener;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.PromoCodeDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.PromoCodeResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentBottomSheet;
import net.one97.paytm.nativesdk.instruments.emi.view.EMIDetailView;
import net.one97.paytm.nativesdk.instruments.savedCard.view.CvvLessPaymentInfoSheet;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView;
import net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;
import net.one97.paytm.nativesdk.util.ImageLoaderHelper;
import net.one97.paytm.nativesdk.widget.OnDelayClickListener;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankOffersSavedCardView extends PaytmBaseView implements BankOfferCardView, TransactionListener {
    private CardHelper cardHelper;
    private int cvvLength;
    private EmiHelper emiHelper;
    private boolean isCoFTConsentGiven;
    private boolean isCoFTConsentSheetShown;
    private Double netPayableAmount;
    private PayWithOtherInstrumentListener payWithOtherInstrumentListener;
    private final ArrayList<PaymentIntent> paymentIntent;
    private SavedCardBankOfferBinding saveCardLayoutBinding;
    private final SavedInstruments savedCard;
    private TransactionDialogListener transactionDialogListener;
    private TransactionProcessingBottomSheet transactionProcessingBottomSheet;
    private BankOfferSavedCardViewModel viewModel;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass1 extends OnDelayClickListener {
        public AnonymousClass1() {
        }

        @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
        public void onDelayClick(View view) {
            if (!NetworkUrlUtils.isNetworkAvailable(((PaytmBaseView) BankOffersSavedCardView.this).context)) {
                DialogUtility.showNoInternetDialog(((PaytmBaseView) BankOffersSavedCardView.this).context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.N1vNRFSd
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        dialogInterface.dismiss();
                    }
                });
                return;
            }
            if (BankOffersSavedCardView.this.savedCard == null || BankOffersSavedCardView.this.savedCard.getCardDetails() == null) {
                return;
            }
            String issuingBank = BankOffersSavedCardView.this.savedCard.getIssuingBank();
            String cardType = BankOffersSavedCardView.this.savedCard.getCardDetails().getCardType();
            String bankNameRegional = BankOffersSavedCardView.this.savedCard.getBankNameRegional();
            String totalAmount = ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled() ? ConvenienceFeeOrController.getInstance().getTotalAmount() : MerchantBL.getMerchantInstance().getAmount();
            VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
            if (verticalFeeUtility.isPlatformFeeApplicable()) {
                totalAmount = String.valueOf(AmountFormatUtils.parseDouble(totalAmount) + verticalFeeUtility.getPlatformFee());
            }
            if ("DEBIT_CARD".equalsIgnoreCase(cardType)) {
                DcEmiMobileNumberEligibilityCheckFragment.Companion companion = DcEmiMobileNumberEligibilityCheckFragment.INSTANCE;
                if (!companion.checkUserEligibilityFromCachedData(issuingBank)) {
                    companion.newInstance(issuingBank, bankNameRegional, totalAmount, new DcEmiMobileEligibilityCheckCallback() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView.1.1
                        @Override // net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback
                        public void onNumberIsEligible(String str, VVpVRy vVpVRy) {
                            vVpVRy.dismiss();
                            BankOffersSavedCardView.this.goAheadWithEmiPlanSelection();
                        }

                        @Override // net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback
                        public void onNumberIsNotEligible(String str, VVpVRy vVpVRy) {
                        }
                    }).show(((AppCompatActivity) ((PaytmBaseView) BankOffersSavedCardView.this).context).getSupportFragmentManager(), DcEmiMobileNumberEligibilityCheckFragment.class.getSimpleName());
                    return;
                }
            }
            BankOffersSavedCardView.this.goAheadWithEmiPlanSelection();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView$8, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass8 implements OrFlowEmiApiStateListener {
        public AnonymousClass8() {
        }

        @Override // net.one97.paytm.nativesdk.common.helpers.OrFlowEmiApiStateListener
        public void onError(String str) {
            DialogUtility.showDialog(((PaytmBaseView) BankOffersSavedCardView.this).context, str, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.XbU7b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
        }

        @Override // net.one97.paytm.nativesdk.common.helpers.OrFlowEmiApiStateListener
        public void onStartProgress() {
            BankOffersSavedCardView.this.showProgressLoader();
        }

        @Override // net.one97.paytm.nativesdk.common.helpers.OrFlowEmiApiStateListener
        public void onStopProgress() {
            BankOffersSavedCardView.this.hideProgressLoader();
        }
    }

    public BankOffersSavedCardView(Context context, SavedInstruments savedInstruments) {
        super(null);
        this.payWithOtherInstrumentListener = null;
        this.isCoFTConsentSheetShown = false;
        this.isCoFTConsentGiven = false;
        this.cvvLength = 3;
        this.transactionProcessingBottomSheet = null;
        this.context = context;
        this.savedCard = savedInstruments;
        this.paymentIntent = PromoHelper.INSTANCE.getInstance().getPaymentIntent();
    }

    private ArrayList<PaymentIntent> buildEmiPaymentIntent() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(this.savedCard.getChannelCode());
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(this.savedCard.getIssuingBank());
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        cardPaymentIntentData.setCardHash(this.savedCard.getCardDetails().getCardHash());
        cardPaymentIntentData.setBin6(this.savedCard.getCardDetails().getFirstSixDigit());
        cardPaymentIntentData.setBin8(this.savedCard.getCardDetails().getFirstEightDigit());
        cardPaymentIntentData.setPrepaidCard(this.savedCard.isPrepaidCard());
        cardPaymentIntentData.setCorporateCard(this.savedCard.isCorporateCard());
        return ConvenienceFeeController.getInstance().buildPaymentIntent(CardEmiUtils.getEmiTypeBasedOnCardType(this.savedCard.getCardDetails().getCardType()), arrayList, arrayList2, cardPaymentIntentData, this.cardHelper.getCardType(), Double.valueOf(0.0d), null);
    }

    private void changeCvvUi(SavedCardBankOfferBinding savedCardBankOfferBinding, boolean z10) {
        if (!z10) {
            savedCardBankOfferBinding.cvvErrMsg.setVisibility(8);
            savedCardBankOfferBinding.cvvErrMsg.setText("");
            savedCardBankOfferBinding.cvvLayout.setBackgroundResource(R.drawable.pg_input_field_background);
            return;
        }
        savedCardBankOfferBinding.cvvLayout.setBackgroundResource(R.drawable.edit_text_error_bg);
        savedCardBankOfferBinding.cvvErrMsg.setVisibility(0);
        RoboTextView roboTextView = savedCardBankOfferBinding.cvvErrMsg;
        Resources resources = this.context.getResources();
        int i10 = R.string.pg_enter_valid_cvv_saved_card;
        roboTextView.setText(resources.getString(i10));
        savedCardBankOfferBinding.cvvErrMsg.announceForAccessibility(this.context.getResources().getString(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeEMIUi(EmiDetailsModel emiDetailsModel) {
        updateEmiEligibility();
        if (emiDetailsModel == null) {
            return;
        }
        if (ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled()) {
            this.saveCardLayoutBinding.tvCFNoteOrFlow.setVisibility(0);
            this.saveCardLayoutBinding.tvCFNoteOrFlow.setText(PaymentCalcUtils.getConvenienceFeeSpannableString(this.context));
        } else {
            this.saveCardLayoutBinding.tvCFNoteOrFlow.setVisibility(8);
        }
        showCvvLayout();
        this.saveCardLayoutBinding.tvEmiAvailbale.setVisibility(8);
        this.saveCardLayoutBinding.emiPlanInfoView.setVisibility(0);
        EMIDetailView eMIDetailView = this.saveCardLayoutBinding.emiPlanInfoView;
        Double dValueOf = Double.valueOf(emiDetailsModel.getLoanAmount());
        String strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(emiDetailsModel.getTotalAmountWithInterest());
        String strPriceWithDecimal2 = AmountFormatUtils.priceWithDecimal(emiDetailsModel.getEmiPerMonth());
        String strPriceWithDecimal3 = AmountFormatUtils.priceWithDecimal(emiDetailsModel.getEmiGratificationCashbackAmount());
        String strPriceWithDecimal4 = AmountFormatUtils.priceWithDecimal(emiDetailsModel.getEmiGratificationDiscountAmount());
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        eMIDetailView.setEmiDetails(dValueOf, strPriceWithDecimal, strPriceWithDecimal2, strPriceWithDecimal3, strPriceWithDecimal4, AmountFormatUtils.priceWithDecimal(companion.getInstance().getPaytmCashBack()), AmountFormatUtils.priceWithDecimal(companion.getInstance().getInstantDiscount()), String.valueOf(emiDetailsModel.getInterval()), String.valueOf(emiDetailsModel.getInterestRate()), true, Double.valueOf(ConvenienceFeeOrController.getInstance().getCurrentConvFee()), Double.valueOf(VerticalFeeUtility.INSTANCE.getPlatformFee()), emiDetailsModel.getEffectiveAmount(), EMIDetailView.PlanType.LINK, false);
        double emiGratificationDiscountAmount = ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled() ? AmountFormatUtils.parseDouble(ConvenienceFeeOrController.getInstance().getTotalAmount()) : AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount());
        if (emiDetailsModel.getEmiGratificationDiscountAmount() > 0.0d) {
            emiGratificationDiscountAmount -= emiDetailsModel.getEmiGratificationDiscountAmount();
        }
        Double dValueOf2 = Double.valueOf(emiGratificationDiscountAmount);
        this.netPayableAmount = dValueOf2;
        this.transactionDialogListener.updatePaySecurelyText(AmountFormatUtils.priceWithDecimal(dValueOf2.doubleValue()));
    }

    private String getBankCode() {
        SavedInstruments savedInstruments = this.savedCard;
        return (savedInstruments == null || TextUtils.isEmpty(savedInstruments.getIssuingBank())) ? "" : this.savedCard.getIssuingBank();
    }

    private boolean getCoftCardPaymentInfo() {
        return !this.savedCard.isCardCoFT() || this.savedCard.isCoFTPaymentSupported();
    }

    private ArrayList<PaymentIntent> getPaymentIntent() {
        return (this.emiHelper.getMEmiDetailsModel() == null || !this.viewModel.isEmiEnabled()) ? this.paymentIntent : this.emiHelper.getEmiPaymentIntent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goAheadWithEmiPlanSelection() {
        this.viewModel.setEmiEnabled(true);
        openEmiPlanScreen();
        this.emiHelper.sendEmiGAEvent(this.savedCard.getSubventionType());
    }

    private void goForTransaction(String str, String str2, View view) {
        String str3;
        String planId;
        UnifiedOfferBody unifiedOfferBody;
        String cardType = this.cardHelper.getCardType();
        if (this.emiHelper.isEMIOfferApplicableAndNotValid(this.context, this.payWithOtherInstrumentListener)) {
            return;
        }
        if (this.emiHelper.getMEmiDetailsModel() == null || !this.viewModel.isEmiEnabled()) {
            str3 = cardType;
            planId = null;
        } else {
            planId = this.emiHelper.getMEmiDetailsModel().getPlanId();
            str3 = "EMI";
        }
        HashMap<String, String> emiTransactionParam = PayUtility.getEmiTransactionParam(SDKConstants.OTP, str3, str, "1", planId, CardEmiUtils.getEligibleMobileNumberForDcEmi(getBankCode(), this.cardHelper.getCardType()), false);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            emiTransactionParam.put("emiType", this.cardHelper.getCardType());
        } else {
            emiTransactionParam.put(PayUtility.EMI_TYPE, this.cardHelper.getCardType());
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(this.context, BaseViewModel.PaymentType.CARD, this.cardHelper.getPaymentInstrument(this.context, str2, getBankCode(), emiTransactionParam));
        transactionProcessor.setTransactionListener(this);
        transactionProcessor.setAssistParams(this.cardHelper.getAssistParams(str2, getBankCode()));
        transactionProcessor.setPaymentIntent((this.emiHelper.getMEmiDetailsModel() == null || !this.viewModel.isEmiEnabled()) ? getPaymentIntent() : this.emiHelper.updatePaymentIntentWithTenureDetails(getPaymentIntent()));
        if (("EMI".equalsIgnoreCase(str3) || SDKConstants.EMI_DC.equalsIgnoreCase(str3)) && (unifiedOfferBody = this.emiHelper.getUnifiedOfferBody()) != null) {
            transactionProcessor.setUnifiedOfferBody(unifiedOfferBody);
        }
        transactionProcessor.setEligibleForCoFT(this.savedCard.isEligibleForCoFT());
        transactionProcessor.setCoFTConsentGiven(this.isCoFTConsentGiven || this.saveCardLayoutBinding.cbCoFTConsent.isChecked());
        if (DirectPaymentBL.getInstance().isRiskConvenienceFeeApplied(this.cardHelper.getCardType())) {
            String riskConvenienceFeeAmount = DirectPaymentBL.getInstance().getRiskConvenienceFeeAmount(this.cardHelper.getCardType());
            transactionProcessor.setRiskExtendInfo(SDKConstants.RISK_CONV_FEE_API_PARAM);
            transactionProcessor.setRiskConvenienveFee(riskConvenienceFeeAmount);
        }
        DirectPaymentBL.getInstance().setCurrentTransactionProcessor(transactionProcessor);
        transactionProcessor.startTransaction(view);
        view.setOnClickListener(null);
    }

    private void hideCvvLayout() {
        this.saveCardLayoutBinding.cvvLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideProgressLoader() {
        this.transactionDialogListener.hidePaymentLoading();
        hidePaymentProgressbar(null);
        onProgressChange(true);
        this.saveCardLayoutBinding.emiPlanInfoView.setEnabled(false);
        this.saveCardLayoutBinding.emiPlanInfoView.setClickable(false);
        this.saveCardLayoutBinding.tvEmiAvailbale.setEnabled(true);
        this.saveCardLayoutBinding.tvEmiAvailbale.setClickable(true);
    }

    private void hideSubventionOfferView() {
        if (ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled()) {
            this.netPayableAmount = Double.valueOf(AmountFormatUtils.parseDouble(ConvenienceFeeOrController.getInstance().getTotalAmount()));
        } else {
            this.netPayableAmount = Double.valueOf(AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()));
        }
        this.transactionDialogListener.updatePaySecurelyText(AmountFormatUtils.priceWithDecimal(this.netPayableAmount.doubleValue()));
    }

    private void hitPromoCodeApiForSavedCard(final SavedCardBankOfferBinding savedCardBankOfferBinding, String str, boolean z10) {
        if (DirectPaymentBL.getInstance().isPromoCodeExist()) {
            final String promoCodeApiUrl = NativeSdkGtmLoader.getPromoCodeApiUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
            NativeSDKRepository.INSTANCE.getInstance().fetchPromoCodeDetail(str.replace(String.valueOf(SDKConstants.cardNumberSpace), ""), z10 ? "CREDIT_CARD" : "DEBIT_CARD", new NativeSDKRepository.Callback<PromoCodeResponse>() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView.6
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, PromoCodeResponse promoCodeResponse) {
                    BankOffersSavedCardView.this.showServerFailureAlert(volleyError);
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.API_TIME_OUT, BankOffersSavedCardView.this.cardHelper.getCardTypeName(), promoCodeApiUrl));
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(PromoCodeResponse promoCodeResponse) {
                    if (savedCardBankOfferBinding != null && BankOffersSavedCardView.this.viewModel.isSelected()) {
                        if (promoCodeResponse == null || promoCodeResponse.getBody() == null || promoCodeResponse.getBody().getPromoCodeDetail() == null || TextUtils.isEmpty(promoCodeResponse.getBody().getPromoCodeDetail().getPromoMsg())) {
                            savedCardBankOfferBinding.tvPromoMessage.setVisibility(8);
                        } else {
                            BankOffersSavedCardView.this.setPromoMessage(promoCodeResponse.getBody().getResultInfo().getResultStatus().equalsIgnoreCase("FAILURE"), promoCodeResponse.getBody().getPromoCodeDetail());
                        }
                    }
                }
            });
        }
    }

    private void initClickListener() {
        this.saveCardLayoutBinding.tvEmiAvailbale.setOnClickListener(new AnonymousClass1());
        this.saveCardLayoutBinding.emiPlanInfoView.getCross().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$initClickListener$0(view);
            }
        });
        this.saveCardLayoutBinding.emiPlanInfoView.getChangePlan().setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView.2
            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View view) {
                BankOffersSavedCardView.this.openEmiPlanScreen();
            }
        });
        this.saveCardLayoutBinding.tvCoFTCheckbox.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$initClickListener$1(view);
            }
        });
        this.saveCardLayoutBinding.cbCoFTConsent.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.LNd998w
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.lambda$initClickListener$2(compoundButton, z10);
            }
        });
        this.saveCardLayoutBinding.coFTKnowMore.setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView.3
            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View view) {
                BankOffersSavedCardView.this.cardHelper.showCoFTKnowMoreSheet(((PaytmBaseView) BankOffersSavedCardView.this).context, false, BankOffersSavedCardView.this.savedCard.getChannelName(), null);
            }
        });
    }

    private boolean isToShowCoFTConsentDialog() {
        return (this.savedCard.isCardCoFT() || !this.savedCard.isEligibleForCoFT() || this.isCoFTConsentSheetShown || this.saveCardLayoutBinding.cbCoFTConsent.isChecked() || this.cardHelper.isConsentLimitReached()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initClickListener$0(View view) {
        this.saveCardLayoutBinding.emiPlanInfoView.setVisibility(8);
        this.saveCardLayoutBinding.tvCFNoteOrFlow.setVisibility(8);
        this.saveCardLayoutBinding.tvCFNoteOrFlow.setText((CharSequence) null);
        this.emiHelper.resetEmiData();
        this.viewModel.setEmiEnabled(false);
        updateEmiEligibility();
        hideSubventionOfferView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initClickListener$1(View view) {
        CheckBox checkBox = this.saveCardLayoutBinding.cbCoFTConsent;
        checkBox.setChecked(!checkBox.isChecked());
        this.cardHelper.setPriTickCOFTConsent(!this.saveCardLayoutBinding.cbCoFTConsent.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initClickListener$2(CompoundButton compoundButton, boolean z10) {
        this.cardHelper.setPriTickCOFTConsent(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$savedCardSelected$3() {
        ViewKeyboardUtils.hideKeyboard(this.saveCardLayoutBinding.etCvv, this.context);
    }

    private void onProgressChange(boolean z10) {
        this.saveCardLayoutBinding.tvEmiAvailbale.setEnabled(z10);
        this.saveCardLayoutBinding.tvEmiAvailbale.setClickable(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openEmiPlanScreen() {
        openMultiItemPlanSelectionScreen();
    }

    private void openMultiItemPlanSelectionScreen() {
        BankData bankData = new BankData();
        bankData.setType(this.savedCard.getSubventionType());
        bankData.setBankName(this.savedCard.getIssuingBank());
        bankData.setBankNameToShow(this.savedCard.getDisplayNameRegional());
        bankData.setBankCode(this.savedCard.getIssuingBank());
        bankData.setCardType(this.savedCard.getCardDetails().getCardType());
        final ArrayList<ApplyPromoRequest.PaymentOption> arrayList = new ArrayList<>();
        ApplyPromoRequest.PaymentOption paymentOptionBuildPaymentOptionForSavedCardEmi = CardEmiUtils.buildPaymentOptionForSavedCardEmi(this.savedCard, MerchantBL.getMerchantInstance().getAmount(), 1);
        if (ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled()) {
            paymentOptionBuildPaymentOptionForSavedCardEmi.setConvFee(ConvenienceFeeOrController.getInstance().getCurrentConvFee());
        }
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        if (verticalFeeUtility.isPlatformFeeApplicable()) {
            paymentOptionBuildPaymentOptionForSavedCardEmi.setPlatformFee(verticalFeeUtility.getPlatformFee());
        }
        paymentOptionBuildPaymentOptionForSavedCardEmi.setTenure(PromoHelper.INSTANCE.getInstance().getValidOrOfferTenures(paymentOptionBuildPaymentOptionForSavedCardEmi.getPayMethod()));
        arrayList.add(paymentOptionBuildPaymentOptionForSavedCardEmi);
        this.emiHelper.setEmiPaymentIntent(buildEmiPaymentIntent());
        final AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        this.emiHelper.fetchAndShowEmiPlans(this.context, arrayList, bankData, null, new SavedCardPlanSelectionLister() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView.9
            @Override // net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister
            public void onPlanSelected(Object obj, EmiDetailsModel emiDetailsModel) {
                BankOffersSavedCardView.this.applyPromoWithSelectedTenure(arrayList, emiDetailsModel, anonymousClass8);
            }
        }, anonymousClass8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCVVError(SavedCardBankOfferBinding savedCardBankOfferBinding) {
        savedCardBankOfferBinding.cvvErrMsg.setVisibility(8);
        savedCardBankOfferBinding.cvvErrMsg.setText("");
        savedCardBankOfferBinding.cvvLayout.setBackgroundResource(R.drawable.pg_input_field_background);
    }

    private void savedCardSelected() {
        SavedInstruments savedInstruments = this.savedCard;
        if (savedInstruments == null || savedInstruments.getCardDetails() == null) {
            return;
        }
        this.viewModel.setSelected(true);
        this.viewModel.updateCoFTView();
        this.saveCardLayoutBinding.cbCoFTConsent.setChecked(this.cardHelper.isPreTickConsent());
        if (!TextUtils.isEmpty(this.savedCard.getCardDetails().getCvvLength())) {
            this.cvvLength = Integer.parseInt(this.savedCard.getCardDetails().getCvvLength());
        }
        if (this.savedCard.getIsDisabled() != null && this.savedCard.getIsDisabled().getStatus()) {
            DialogUtility.showErrorInstrumentDialog(this.context.getResources().getString(R.string.pg_your_card_is_blocked), this.savedCard.getIsDisabled().getMsgRegional(), this.context);
            return;
        }
        if (this.cvvLength > 0) {
            this.saveCardLayoutBinding.etCvv.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.cvvLength)});
        }
        if (this.savedCard.getHasLowSuccess() == null || !this.savedCard.getHasLowSuccess().getStatus()) {
            this.viewModel.lowSuccess.set(8);
        } else {
            this.viewModel.lowSuccess.set(0);
            this.saveCardLayoutBinding.textViewLowSuccess.setText(this.savedCard.getHasLowSuccess().getMsgRegional());
        }
        hitPromoCodeApiForSavedCard(this.saveCardLayoutBinding, this.savedCard.getCardDetails().getCardId(), this.savedCard.getCardDetails().getCardType().equalsIgnoreCase("CREDIT_CARD"));
        showCvvLayout();
        if (this.saveCardLayoutBinding.cvvLayout.getVisibility() != 0) {
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$savedCardSelected$3();
                }
            }, 200L);
        }
        setCVVTextWatcher();
    }

    private void setCVVNotRequiredText() {
        this.saveCardLayoutBinding.tvDoNotRequireCvv.setText(this.context.getString(R.string.pg_transaction_dont_require_cvv_text_updated));
        this.saveCardLayoutBinding.cvvLessKnowMore.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CvvLessPaymentInfoSheet.getInstance().show(((AppCompatActivity) ((PaytmBaseView) BankOffersSavedCardView.this).context).getSupportFragmentManager(), CvvLessPaymentInfoSheet.class.getSimpleName());
            }
        });
        this.saveCardLayoutBinding.tvDoNotRequireCvv.setMovementMethod(LinkMovementMethod.getInstance());
        this.saveCardLayoutBinding.tvDoNotRequireCvv.setVisibility(0);
    }

    private void setCVVTextWatcher() {
        this.saveCardLayoutBinding.etCvv.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView.5
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                BankOffersSavedCardView bankOffersSavedCardView = BankOffersSavedCardView.this;
                bankOffersSavedCardView.removeCVVError(bankOffersSavedCardView.saveCardLayoutBinding);
                if (BankOffersSavedCardView.this.cvvLength <= 0 || editable.toString().trim().length() != BankOffersSavedCardView.this.cvvLength) {
                    return;
                }
                ViewKeyboardUtils.hideKeyboard(BankOffersSavedCardView.this.saveCardLayoutBinding.etCvv, ((PaytmBaseView) BankOffersSavedCardView.this).context);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPromoMessage(boolean z10, PromoCodeDetail promoCodeDetail) {
        if (z10) {
            this.saveCardLayoutBinding.tvPromoMessage.setText(promoCodeDetail.getPromoErrorMsg());
            this.saveCardLayoutBinding.tvPromoMessage.setBackgroundColor(SafeColors.color(this.context, Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak));
            this.saveCardLayoutBinding.tvPromoMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium));
        } else {
            this.saveCardLayoutBinding.tvPromoMessage.setText(promoCodeDetail.getPromoMsg());
            this.saveCardLayoutBinding.tvPromoMessage.setBackgroundColor(SafeColors.color(this.context, Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak));
            this.saveCardLayoutBinding.tvPromoMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong));
        }
        this.saveCardLayoutBinding.tvPromoMessage.setVisibility(0);
    }

    private void showCvvLayout() {
        this.saveCardLayoutBinding.cvvLayout.setVisibility(0);
        if (this.savedCard.getChannelCode().equalsIgnoreCase("MAESTRO") || !this.savedCard.getCardDetails().isCvvRequired()) {
            this.saveCardLayoutBinding.cvvLayout.setVisibility(8);
            this.saveCardLayoutBinding.coFTNote.setVisibility(8);
            if (getCoftCardPaymentInfo()) {
                this.saveCardLayoutBinding.ltCoftDemoBankOffer.setVisibility(0);
                setCVVNotRequiredText();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showProgressLoader() {
        this.transactionDialogListener.showPaymentLoading();
        showPaymentProgressbar(null);
        onProgressChange(false);
        this.saveCardLayoutBinding.emiPlanInfoView.setEnabled(false);
        this.saveCardLayoutBinding.emiPlanInfoView.setClickable(false);
        this.saveCardLayoutBinding.tvEmiAvailbale.setEnabled(false);
        this.saveCardLayoutBinding.tvEmiAvailbale.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showServerFailureAlert(VolleyError volleyError) {
        String string;
        try {
            string = SDKUtility.getDebitCreditCardFailureReponse(new String(volleyError.networkResponse.data, StandardCharsets.UTF_8), this.context);
        } catch (Exception unused) {
            string = this.context.getResources().getString(R.string.pg_server_communication_failed);
        }
        Context context = this.context;
        DialogUtility.showDialog(context, context.getResources().getString(R.string.pg_unknown_error), string, null);
    }

    private void updateEmiEligibility() {
        double diffAmount = PaymentCalcUtils.getDiffAmount();
        double d10 = (!this.savedCard.isEmiAvailable() || this.savedCard.getMinAmount() == null || TextUtils.isEmpty(this.savedCard.getMinAmount().getValue())) ? -2.147483648E9d : AmountFormatUtils.parseDouble(this.savedCard.getMinAmount().getValue());
        double d11 = (!this.savedCard.isEmiAvailable() || this.savedCard.getMaxAmount() == null || TextUtils.isEmpty(this.savedCard.getMaxAmount().getValue())) ? 2.147483647E9d : AmountFormatUtils.parseDouble(this.savedCard.getMaxAmount().getValue());
        if (DirectPaymentBL.getInstance().isRiskConvenienceFeeApplied(this.cardHelper.getCardType())) {
            diffAmount = DirectPaymentBL.getInstance().getAmountWithRiskFee(this.cardHelper.getCardType(), PaymentCalcUtils.getDiffAmount());
        }
        boolean z10 = diffAmount >= d10 && diffAmount <= d11;
        if (this.savedCard.isEmiAvailable() && DirectPaymentBL.getInstance().isMultiItemEmiFlow() && z10) {
            this.saveCardLayoutBinding.tvEmiAvailbale.setVisibility(0);
            this.saveCardLayoutBinding.tvEmiAvailbale.setText(PaymentModeUtils.getEmiAvailableText(this.context, this.savedCard.getSubventionType()));
        } else {
            this.saveCardLayoutBinding.tvEmiAvailbale.setVisibility(8);
        }
        if (GTMLoader.getBoolean("hard_code_emi", false)) {
            this.saveCardLayoutBinding.tvEmiAvailbale.setVisibility(0);
        }
    }

    public void applyPromoWithSelectedTenure(ArrayList<ApplyPromoRequest.PaymentOption> arrayList, final EmiDetailsModel emiDetailsModel, OrFlowEmiApiStateListener orFlowEmiApiStateListener) {
        this.emiHelper.applyOfferWithSelectedTenure(this.context, arrayList, emiDetailsModel, orFlowEmiApiStateListener, new Consumer<ResponseDataCarrier<EmiDetailsModel>>() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView.10
            @Override // java.util.function.Consumer
            public void accept(ResponseDataCarrier<EmiDetailsModel> responseDataCarrier) {
                if (responseDataCarrier.getData() != null) {
                    BankOffersSavedCardView.this.changeEMIUi(emiDetailsModel);
                } else if (responseDataCarrier.errorMessage() != null) {
                    Toast.makeText(((PaytmBaseView) BankOffersSavedCardView.this).context, responseDataCarrier.errorMessage(), 1).show();
                } else {
                    Toast.makeText(((PaytmBaseView) BankOffersSavedCardView.this).context, "Something went wrong", 1).show();
                }
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        this.saveCardLayoutBinding.etCvv.setText("");
        this.saveCardLayoutBinding.cvvLayout.setVisibility(8);
        this.saveCardLayoutBinding.textViewLowSuccess.setVisibility(8);
        this.saveCardLayoutBinding.tvPromoMessage.setVisibility(8);
        this.saveCardLayoutBinding.tvEmiAvailbale.setEnabled(true);
        this.emiHelper.resetEmiData();
        this.viewModel.setSelected(false);
    }

    public PaytmBaseView getSavedCardView() {
        this.saveCardLayoutBinding = (SavedCardBankOfferBinding) W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.saved_card_bank_offer, null, false);
        this.cardHelper = new CardHelper(this.savedCard.getCardDetails().getCardType(), false, this.savedCard.getCardDetails().getCardId());
        this.emiHelper = new EmiHelper();
        BankOfferSavedCardViewModel bankOfferSavedCardViewModel = new BankOfferSavedCardViewModel(this.cardHelper.getCardTypeName(), this.savedCard);
        this.viewModel = bankOfferSavedCardViewModel;
        this.saveCardLayoutBinding.setSaveCardModel(bankOfferSavedCardViewModel);
        com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.context).pIeOLUO0(Integer.valueOf(CardEmiUtils.getCardImage(this.savedCard.getChannelCode()))).ivfTYNl(B7.AAnYcst.ALL).oFBLnx7(this.saveCardLayoutBinding.ivSavedCard);
        ImageLoaderHelper.with(this.context).load(this.savedCard.getbankLogoUrl()).error(NetworkUrlUtils.generateUrlForSavedInstruments(this.savedCard.getIssuingBank())).placeholder(Integer.valueOf(R.drawable.ic_bank_default_icon)).cacheType(B7.AAnYcst.AUTOMATIC).into(this.saveCardLayoutBinding.ivBankIconSavedCard);
        updateEmiEligibility();
        savedCardSelected();
        initClickListener();
        this.view = this.saveCardLayoutBinding.getRoot();
        return this;
    }

    public boolean isEmiFlowRunning() {
        EmiHelper emiHelper = this.emiHelper;
        return (emiHelper == null || emiHelper.getMEmiDetailsModel() == null) ? false : true;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onActivityResult(int i10, int i11, Intent intent) {
        PaytmSDKRequestClient.ApiResponseError apiResponseError;
        super.onActivityResult(i10, i11, intent);
        if (i11 != 0 || intent == null || (apiResponseError = (PaytmSDKRequestClient.ApiResponseError) intent.getSerializableExtra(EMIConstants.AUTH_ERROR)) == null) {
            return;
        }
        SDKUtility.handleVerticalError(apiResponseError, this.context);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void onProceedClick(final View view, final Double d10) {
        if (this.saveCardLayoutBinding.cvvLayout.getVisibility() != 0) {
            changeCvvUi(this.saveCardLayoutBinding, false);
            this.saveCardLayoutBinding.etCvv.setText("");
        } else if (this.cvvLength > 0 && this.saveCardLayoutBinding.etCvv.getText().toString().trim().length() != this.cvvLength) {
            changeCvvUi(this.saveCardLayoutBinding, true);
            PayUtility.sendPayClickedErrorGAEvent(this.cardHelper.getCardTypeName(), "CVV Not Entered (Saved Cards)");
            return;
        }
        if (!this.savedCard.isCardCoFT() || this.savedCard.isCoFTPaymentSupported()) {
            if (isToShowCoFTConsentDialog()) {
                this.isCoFTConsentSheetShown = true;
                this.cardHelper.setConsentNotGivenCount();
                this.cardHelper.showCoFTKnowMoreSheet(this.context, true, this.savedCard.getChannelName(), new CoFTConsentBottomSheet.ICoFTConsent() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedcard.BankOffersSavedCardView.4
                    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentBottomSheet.ICoFTConsent
                    public void acceptAndProceed() {
                        BankOffersSavedCardView.this.isCoFTConsentGiven = true;
                        BankOffersSavedCardView.this.onProceedClick(view, d10);
                    }

                    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentBottomSheet.ICoFTConsent
                    public void doItLater() {
                        BankOffersSavedCardView.this.isCoFTConsentGiven = false;
                        BankOffersSavedCardView.this.onProceedClick(view, d10);
                    }
                });
                return;
            }
            String str = this.savedCard.getCardDetails().getCardId() + "||" + this.saveCardLayoutBinding.etCvv.getText().toString().trim() + "|";
            PayUtility.sendPayClickedGAEvent(this.cardHelper.getCardTypeName(), SDKConstants.GA_KEY_SAVED_CARDS);
            goForTransaction(str, this.savedCard.getChannelCode(), view);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStart() {
        if (!(this.context instanceof AppCompatActivity)) {
            showProgressLoader();
            return;
        }
        TransactionProcessingBottomSheet transactionProcessingBottomSheet = new TransactionProcessingBottomSheet();
        this.transactionProcessingBottomSheet = transactionProcessingBottomSheet;
        transactionProcessingBottomSheet.show(((AppCompatActivity) this.context).getSupportFragmentManager(), TransactionProcessingBottomSheet.class.getSimpleName());
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStop() {
        TransactionProcessingBottomSheet transactionProcessingBottomSheet = this.transactionProcessingBottomSheet;
        if (transactionProcessingBottomSheet != null) {
            transactionProcessingBottomSheet.dismissAllowingStateLoss();
        } else {
            hideProgressLoader();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        savedCardSelected();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        this.viewModel.updateCoFTView();
        this.saveCardLayoutBinding.cbCoFTConsent.setChecked(this.cardHelper.isPreTickConsent());
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setPayWithOtherPayModeListener(PayWithOtherInstrumentListener payWithOtherInstrumentListener) {
        this.payWithOtherInstrumentListener = payWithOtherInstrumentListener;
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setTransactionDialogListener(TransactionDialogListener transactionDialogListener) {
        this.transactionDialogListener = transactionDialogListener;
    }
}
