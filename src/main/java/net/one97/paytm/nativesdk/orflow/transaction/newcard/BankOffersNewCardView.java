package net.one97.paytm.nativesdk.orflow.transaction.newcard;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.VVpVRy;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.function.Consumer;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SharedPreferenceWrapper;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.helpers.CardHelper;
import net.one97.paytm.nativesdk.common.helpers.EmiHelper;
import net.one97.paytm.nativesdk.common.helpers.OrFlowEmiApiStateListener;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.ResponseDataCarrier;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.NewCardBankOffersBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui.DcEmiMobileNumberEligibilityCheckFragment;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.PayWithOtherInstrumentListener;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentPopUpSheet;
import net.one97.paytm.nativesdk.instruments.emi.view.EMIDetailView;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.BinDetails;
import net.one97.paytm.nativesdk.orflow.promo.model.CardDetails;
import net.one97.paytm.nativesdk.orflow.promo.model.GetCardDetailsResponse;
import net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView;
import net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;
import net.one97.paytm.nativesdk.widget.OnDelayClickListener;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankOffersNewCardView extends PaytmBaseView implements BankOfferCardView, BankOfferNewCardListener, TransactionListener {
    private static final String TAG = "BankOffersNewCardView";
    private GetCardDetailsResponse cardDetailsResponse;
    private CardHelper cardHelper;
    private CoFTConsentPopUpSheet coFTConsentPopUpSheet;
    private NewCardBankOffersBinding debitCreditCardLayoutBinding;
    private EmiHelper emiHelper;
    private final ProgressDialog progressDialog;
    private TransactionDialogListener transactionDialogListener;
    private TransactionProcessingBottomSheet transactionProcessingBottomSheet;
    private Double txnAmount;
    private BankOffersNewCardViewModel viewModel;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardView$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass2 extends OnDelayClickListener {
        public AnonymousClass2() {
        }

        @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
        public void onDelayClick(View view) {
            if (!NetworkUrlUtils.isNetworkAvailable(((PaytmBaseView) BankOffersNewCardView.this).context)) {
                DialogUtility.showNoInternetDialog(((PaytmBaseView) BankOffersNewCardView.this).context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.LNd998w
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        dialogInterface.dismiss();
                    }
                });
                return;
            }
            CardDetails cardDetail = BankOffersNewCardView.this.getCardDetail();
            BinDetails binDetail = BankOffersNewCardView.this.getBinDetail(cardDetail);
            if (cardDetail == null || binDetail == null || TextUtils.isEmpty(binDetail.getIssuingBankCode())) {
                return;
            }
            String issuingBankCode = binDetail.getIssuingBankCode();
            String paymentMode = binDetail.getPaymentMode();
            String issuingBank = binDetail.getIssuingBank();
            if (TextUtils.isEmpty(issuingBank)) {
                issuingBank = "Bank";
            }
            double platformFee = ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled() ? AmountFormatUtils.parseDouble(ConvenienceFeeOrController.getInstance().getTotalAmount()) : AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount());
            VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
            if (verticalFeeUtility.isPlatformFeeApplicable()) {
                platformFee += verticalFeeUtility.getPlatformFee();
            }
            if ("DEBIT_CARD".equalsIgnoreCase(paymentMode)) {
                DcEmiMobileNumberEligibilityCheckFragment.Companion companion = DcEmiMobileNumberEligibilityCheckFragment.INSTANCE;
                if (!companion.checkUserEligibilityFromCachedData(issuingBankCode)) {
                    companion.newInstance(issuingBankCode, issuingBank, String.valueOf(platformFee), new DcEmiMobileEligibilityCheckCallback() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardView.2.1
                        @Override // net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback
                        public void onNumberIsEligible(String str, VVpVRy vVpVRy) {
                            vVpVRy.dismiss();
                            BankOffersNewCardView.this.goAheadWithEmiPlanSelection();
                        }

                        @Override // net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback
                        public void onNumberIsNotEligible(String str, VVpVRy vVpVRy) {
                        }
                    }).show(((AppCompatActivity) ((PaytmBaseView) BankOffersNewCardView.this).context).getSupportFragmentManager(), DcEmiMobileNumberEligibilityCheckFragment.class.getSimpleName());
                    return;
                }
            }
            BankOffersNewCardView.this.goAheadWithEmiPlanSelection();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardView$5, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass5 implements OrFlowEmiApiStateListener {
        public AnonymousClass5() {
        }

        @Override // net.one97.paytm.nativesdk.common.helpers.OrFlowEmiApiStateListener
        public void onError(String str) {
            DialogUtility.showDialog(((PaytmBaseView) BankOffersNewCardView.this).context, str, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.N1vNRFSd
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
        }

        @Override // net.one97.paytm.nativesdk.common.helpers.OrFlowEmiApiStateListener
        public void onStartProgress() {
            BankOffersNewCardView.this.showProgressLoader();
        }

        @Override // net.one97.paytm.nativesdk.common.helpers.OrFlowEmiApiStateListener
        public void onStopProgress() {
            BankOffersNewCardView.this.hideProgressLoader();
        }
    }

    public BankOffersNewCardView(Context context) {
        super(null);
        this.transactionProcessingBottomSheet = null;
        this.context = context;
        ProgressDialog progressDialogCreateProgressDialog = DialogUtility.createProgressDialog(context);
        this.progressDialog = progressDialogCreateProgressDialog;
        progressDialogCreateProgressDialog.setTitle(context.getResources().getString(R.string.pg_please_wait));
    }

    private ArrayList<PaymentIntent> buildEmiPaymentIntent() {
        CardDetails cardDetail = getCardDetail();
        BinDetails binDetail = getBinDetail(cardDetail);
        if (this.cardDetailsResponse.getBody() == null || this.cardDetailsResponse.getBody().getCardNumber() == null || cardDetail == null || binDetail == null) {
            return new ArrayList<>();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(binDetail.getChannelCode());
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(binDetail.getIssuingBankCode());
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        String strReplace = this.cardDetailsResponse.getBody().getCardNumber().replace(SDKConstants.cardNumberSpace.toString(), "");
        cardPaymentIntentData.setCardHash(this.cardDetailsResponse.getBody().getCardHash());
        cardPaymentIntentData.setBin6(strReplace.substring(0, 6));
        if (!PromoHelper.INSTANCE.getInstance().getIs8DigitBin() || cardDetail.getBinDetail() == null) {
            cardPaymentIntentData.setBin8(strReplace.substring(0, 8));
        } else {
            cardPaymentIntentData.setBin8(cardDetail.getBinDetail().getBin());
        }
        if (cardDetail.getPrepaidCard() != null) {
            cardPaymentIntentData.setPrepaidCard(cardDetail.getPrepaidCard().booleanValue());
        }
        cardPaymentIntentData.setCorporateCard(CardEmiUtils.checkIfCorporateCard(cardDetail.getSupportedCardSubTypes()));
        return ConvenienceFeeController.getInstance().buildPaymentIntent((cardDetail.getBinDetail() == null || cardDetail.getBinDetail().getPaymentMode() == null) ? "EMI" : CardEmiUtils.getEmiTypeBasedOnCardType(cardDetail.getBinDetail().getPaymentMode()), arrayList, arrayList2, cardPaymentIntentData, binDetail.getPaymentMode(), Double.valueOf(0.0d), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeEMIUi(EmiDetailsModel emiDetailsModel, String str) {
        if (ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled()) {
            this.debitCreditCardLayoutBinding.tvCFNoteOrFlow.setVisibility(0);
            this.debitCreditCardLayoutBinding.tvCFNoteOrFlow.setText(PaymentCalcUtils.getConvenienceFeeSpannableString(this.context));
        } else {
            this.debitCreditCardLayoutBinding.tvCFNoteOrFlow.setVisibility(8);
        }
        this.debitCreditCardLayoutBinding.tvEmiAvailable.setVisibility(8);
        this.debitCreditCardLayoutBinding.newCardEmiPlanInfoView.setVisibility(0);
        this.debitCreditCardLayoutBinding.newCardEmiPlanInfoView.setEmiDetails(Double.valueOf(emiDetailsModel.getLoanAmount()), str != null ? str : "", AmountFormatUtils.priceWithDecimal(emiDetailsModel.getEmiPerMonth()), AmountFormatUtils.priceWithDecimal(emiDetailsModel.getEmiGratificationCashbackAmount()), AmountFormatUtils.priceWithDecimal(emiDetailsModel.getEmiGratificationDiscountAmount()), null, null, String.valueOf(emiDetailsModel.getInterval()), String.valueOf(emiDetailsModel.getInterestRate()), true, Double.valueOf(0.0d), Double.valueOf(0.0d), emiDetailsModel.getEffectiveAmount(), EMIDetailView.PlanType.LINK, false);
        double emiGratificationDiscountAmount = ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled() ? AmountFormatUtils.parseDouble(ConvenienceFeeOrController.getInstance().getTotalAmount()) : AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount());
        if (emiDetailsModel.getEmiGratificationDiscountAmount() > 0.0d) {
            emiGratificationDiscountAmount -= emiDetailsModel.getEmiGratificationDiscountAmount();
        }
        this.viewModel.setNetPayableAmount(AmountFormatUtils.priceWithDecimal(emiGratificationDiscountAmount));
        this.transactionDialogListener.updatePaySecurelyText(AmountFormatUtils.priceWithDecimal(emiGratificationDiscountAmount));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BinDetails getBinDetail(CardDetails cardDetails) {
        if (cardDetails == null || cardDetails.getBinDetail() == null) {
            return null;
        }
        return cardDetails.getBinDetail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CardDetails getCardDetail() {
        if (this.cardDetailsResponse.getBody() == null || this.cardDetailsResponse.getBody().getCardDetails() == null) {
            return null;
        }
        return this.cardDetailsResponse.getBody().getCardDetails();
    }

    private String getCartType(CardDetails cardDetails) {
        BinDetails binDetail = getBinDetail(cardDetails);
        return (binDetail == null || binDetail.getPaymentMode() == null) ? "CREDIT_CARD" : binDetail.getPaymentMode();
    }

    private ArrayList<ApplyPromoRequest.PaymentOption> getPaymentOptionForEMI(String str) {
        String str2;
        ArrayList<ApplyPromoRequest.PaymentOption> arrayList = new ArrayList<>();
        GetCardDetailsResponse getCardDetailsResponse = this.cardDetailsResponse;
        if (getCardDetailsResponse != null && getCardDetailsResponse.getBody() != null && this.cardDetailsResponse.getBody().getCardDetails() != null && this.cardDetailsResponse.getBody().getCardDetails().getBinDetail() != null) {
            BinDetails binDetail = this.cardDetailsResponse.getBody().getCardDetails().getBinDetail();
            if ("CREDIT_CARD".equalsIgnoreCase(binDetail.getPaymentMode())) {
                str2 = "EMI";
            } else if ("DEBIT_CARD".equalsIgnoreCase(binDetail.getPaymentMode())) {
                str2 = SDKConstants.EMI_DC;
            } else {
                str2 = SDKConstants.NBFC.equalsIgnoreCase(binDetail.getPaymentMode()) ? SDKConstants.EMI_CARDLESS : "";
            }
            ApplyPromoRequest.PaymentOption paymentOptionBuildBasicPaymentOptionsForEmi = CardEmiUtils.buildBasicPaymentOptionsForEmi(str2, binDetail.getIssuingBankCode(), binDetail.getChannelCode(), str, 1);
            if (!TextUtils.isEmpty(this.cardDetailsResponse.getBody().getCardNumber())) {
                paymentOptionBuildBasicPaymentOptionsForEmi.setCardNo(this.cardDetailsResponse.getBody().getCardNumber().replace(SDKConstants.cardNumberSpace.toString(), ""));
            }
            if (ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled()) {
                paymentOptionBuildBasicPaymentOptionsForEmi.setConvFee(ConvenienceFeeOrController.getInstance().getCurrentConvFee());
            }
            VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
            if (verticalFeeUtility.isPlatformFeeApplicable()) {
                paymentOptionBuildBasicPaymentOptionsForEmi.setPlatformFee(verticalFeeUtility.getPlatformFee());
            }
            paymentOptionBuildBasicPaymentOptionsForEmi.setTenure(PromoHelper.INSTANCE.getInstance().getValidOrOfferTenures(str2));
            arrayList.add(paymentOptionBuildBasicPaymentOptionsForEmi);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goAheadWithEmiPlanSelection() {
        this.viewModel.setEmiEnabled(true);
        openEmiPlanScreen();
        this.emiHelper.sendEmiGAEvent(null);
    }

    private void handleCvvView(boolean z10) {
        if (!z10) {
            if (this.debitCreditCardLayoutBinding.etCvv.isEnabled()) {
                if (!"MAESTRO".equalsIgnoreCase(this.viewModel.getNewCardType()) && this.viewModel.isCvvRequired()) {
                    this.debitCreditCardLayoutBinding.tvCvv.setText(this.context.getResources().getString(R.string.pg_cvv));
                }
                this.viewModel.errorCvvMessageVisibility.set(4);
                this.debitCreditCardLayoutBinding.tvCvv.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralModerate, R.color.pg_text_neutral_moderate));
                this.debitCreditCardLayoutBinding.vCvvDivider.setBackgroundColor(SafeColors.color(this.context, Kc.AAnYcst.borderNeutralMedium, R.color.pg_border_neutral_medium));
                return;
            }
            return;
        }
        if (this.debitCreditCardLayoutBinding.etCvv.isEnabled()) {
            RoboTextView roboTextView = this.debitCreditCardLayoutBinding.tvErrorCvvMessage;
            Resources resources = this.context.getResources();
            int i10 = R.string.pg_native_enter_valid_cvv;
            roboTextView.setText(resources.getString(i10));
            this.viewModel.errorCvvMessageVisibility.set(0);
            RoboTextView roboTextView2 = this.debitCreditCardLayoutBinding.tvErrorCvvMessage;
            Context context = this.context;
            int i11 = Kc.AAnYcst.textNegativeStrong;
            int i12 = R.color.pg_text_negative_strong;
            roboTextView2.setTextColor(SafeColors.color(context, i11, i12));
            this.debitCreditCardLayoutBinding.tvErrorCvvMessage.announceForAccessibility(this.context.getResources().getString(i10));
            this.debitCreditCardLayoutBinding.vCvvDivider.setBackgroundColor(SafeColors.color(this.context, i11, i12));
        }
        PayUtility.sendPayClickedErrorGAEvent(this.cardHelper.getCardTypeName(), "Invalid CVV (New Cards)");
    }

    private void handleExpiryView(boolean z10) {
        if (!z10) {
            if (!"MAESTRO".equalsIgnoreCase(this.viewModel.getNewCardType())) {
                this.debitCreditCardLayoutBinding.tvExpiry.setText(this.context.getResources().getString(R.string.pg_native_expiry_validity_date));
            }
            this.debitCreditCardLayoutBinding.tvExpiry.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralModerate, R.color.pg_text_neutral_moderate));
            this.debitCreditCardLayoutBinding.vExpiryDivider.setBackgroundColor(SafeColors.color(this.context, Kc.AAnYcst.borderNeutralMedium, R.color.pg_border_neutral_medium));
            this.viewModel.errorExpiryMessageVisibility.set(4);
            return;
        }
        RoboTextView roboTextView = this.debitCreditCardLayoutBinding.tvErrorExpiryMessage;
        Resources resources = this.context.getResources();
        int i10 = R.string.pg_enter_valid_expiray;
        roboTextView.setText(resources.getString(i10));
        RoboTextView roboTextView2 = this.debitCreditCardLayoutBinding.tvErrorExpiryMessage;
        Context context = this.context;
        int i11 = Kc.AAnYcst.textNegativeStrong;
        int i12 = R.color.pg_text_negative_strong;
        roboTextView2.setTextColor(SafeColors.color(context, i11, i12));
        this.debitCreditCardLayoutBinding.tvErrorExpiryMessage.announceForAccessibility(this.context.getResources().getString(i10));
        this.viewModel.errorExpiryMessageVisibility.set(0);
        this.debitCreditCardLayoutBinding.vExpiryDivider.setBackgroundColor(SafeColors.color(this.context, i11, i12));
        PayUtility.sendPayClickedErrorGAEvent(this.cardHelper.getCardTypeName(), "Invalid Expiry Date (New Cards)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideProgressLoader() {
        this.transactionDialogListener.hidePaymentLoading();
        hidePaymentProgressbar(null);
    }

    private void hideSubventionOfferView() {
        double d10 = ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled() ? AmountFormatUtils.parseDouble(ConvenienceFeeOrController.getInstance().getTotalAmount()) : AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount());
        this.viewModel.setNetPayableAmount(AmountFormatUtils.priceWithDecimal(d10));
        this.transactionDialogListener.updatePaySecurelyText(AmountFormatUtils.priceWithDecimal(d10));
        this.debitCreditCardLayoutBinding.tvCFNoteOrFlow.setVisibility(8);
        this.viewModel.updateVisaSingleClickUI();
    }

    private void initListener() {
        this.debitCreditCardLayoutBinding.etCvv.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.AAnYcst
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                this.njNibPNp.lambda$initListener$1(view, z10);
            }
        });
        this.debitCreditCardLayoutBinding.newCardEmiPlanInfoView.getChangePlan().setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardView.1
            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View view) {
                BankOffersNewCardView.this.openEmiPlanScreen();
            }
        });
        this.debitCreditCardLayoutBinding.tvEmiAvailable.setOnClickListener(new AnonymousClass2());
        this.debitCreditCardLayoutBinding.newCardEmiPlanInfoView.getCross().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$initListener$2(view);
            }
        });
        this.debitCreditCardLayoutBinding.coFTKnowMore.setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardView.3
            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View view) {
                BankOffersNewCardView.this.coFTConsentPopUpSheet = CoFTConsentPopUpSheet.getInstance(true, new CoFTConsentPopUpSheet.ICoFTConsentPopUp() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardView.3.1
                    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentPopUpSheet.ICoFTConsentPopUp
                    public void acceptProceedToPay() {
                    }

                    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentPopUpSheet.ICoFTConsentPopUp
                    public void doItLater() {
                    }
                });
                BankOffersNewCardView.this.coFTConsentPopUpSheet.show(((AppCompatActivity) ((PaytmBaseView) BankOffersNewCardView.this).context).getSupportFragmentManager(), CoFTConsentPopUpSheet.class.getSimpleName());
            }
        });
        this.debitCreditCardLayoutBinding.etCardNumber.setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardView.4
            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode actionMode) {
            }
        });
    }

    private boolean isEmiAvailable(CardDetails cardDetails) {
        return cardDetails != null && Boolean.TRUE.equals(cardDetails.isEmiAvailable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$0(boolean z10) {
        if (z10 && this.viewModel.isExpiryInvalid()) {
            this.debitCreditCardLayoutBinding.etExpiryValidity.requestFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$1(View view, final boolean z10) {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$initListener$0(z10);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$2(View view) {
        this.debitCreditCardLayoutBinding.newCardEmiPlanInfoView.setVisibility(8);
        this.debitCreditCardLayoutBinding.tvEmiAvailable.setVisibility(0);
        this.emiHelper.resetEmiData();
        hideSubventionOfferView();
        this.viewModel.updateVisaSingleClickUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openEmiPlanScreen() {
        openMultiItemPlanSelectionScreen();
    }

    private void openMultiItemPlanSelectionScreen() {
        if (this.cardDetailsResponse.getBody() == null) {
            return;
        }
        BankData bankData = new BankData();
        CardDetails cardDetail = getCardDetail();
        BinDetails binDetail = getBinDetail(cardDetail);
        if (cardDetail == null || binDetail == null) {
            return;
        }
        bankData.setType(cardDetail.getSubventionType());
        bankData.setBankName(binDetail.getIssuingBank());
        bankData.setBankCode(binDetail.getIssuingBankCode());
        bankData.setCardType(binDetail.getPaymentMode());
        if (!TextUtils.isEmpty(binDetail.getIssuingBank())) {
            StringBuilder sb2 = new StringBuilder(binDetail.getIssuingBank());
            if ("CREDIT_CARD".equalsIgnoreCase(binDetail.getPaymentMode())) {
                sb2.append(" ");
                sb2.append(this.context.getString(R.string.pg_credit_card));
            } else if ("DEBIT_CARD".equalsIgnoreCase(binDetail.getPaymentMode())) {
                sb2.append(" ");
                sb2.append(this.context.getString(R.string.pg_debit_card));
            }
            bankData.setBankNameToShow(sb2.toString());
        }
        this.emiHelper.setEmiPaymentIntent(buildEmiPaymentIntent());
        final ArrayList<ApplyPromoRequest.PaymentOption> paymentOptionForEMI = getPaymentOptionForEMI(MerchantBL.getMerchantInstance().getAmount());
        final AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        this.emiHelper.fetchAndShowEmiPlans(this.context, paymentOptionForEMI, bankData, null, new SavedCardPlanSelectionLister() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardView.6
            @Override // net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister
            public void onPlanSelected(Object obj, EmiDetailsModel emiDetailsModel) {
                BankOffersNewCardView.this.applyPromoWithSelectedTenure(paymentOptionForEMI, emiDetailsModel, anonymousClass5);
            }
        }, anonymousClass5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showProgressLoader() {
        this.transactionDialogListener.showPaymentLoading();
        showPaymentProgressbar(null);
    }

    public void applyPromoWithSelectedTenure(ArrayList<ApplyPromoRequest.PaymentOption> arrayList, final EmiDetailsModel emiDetailsModel, OrFlowEmiApiStateListener orFlowEmiApiStateListener) {
        this.emiHelper.applyOfferWithSelectedTenure(this.context, arrayList, emiDetailsModel, orFlowEmiApiStateListener, new Consumer<ResponseDataCarrier<EmiDetailsModel>>() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardView.7
            @Override // java.util.function.Consumer
            public void accept(ResponseDataCarrier<EmiDetailsModel> responseDataCarrier) {
                if (responseDataCarrier.getData() != null) {
                    BankOffersNewCardView bankOffersNewCardView = BankOffersNewCardView.this;
                    EmiDetailsModel emiDetailsModel2 = emiDetailsModel;
                    bankOffersNewCardView.changeEMIUi(emiDetailsModel2, AmountFormatUtils.priceWithDecimal(emiDetailsModel2.getTotalAmountWithInterest()));
                } else if (responseDataCarrier.errorMessage() != null) {
                    Toast.makeText(((PaytmBaseView) BankOffersNewCardView.this).context, responseDataCarrier.errorMessage(), 1).show();
                } else {
                    Toast.makeText(((PaytmBaseView) BankOffersNewCardView.this).context, "Something went wrong", 1).show();
                }
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void changeCardUi(boolean z10, int i10) {
        if (i10 == 2) {
            handleExpiryView(z10);
        } else {
            if (i10 != 3) {
                return;
            }
            handleCvvView(z10);
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void changeCvvFieldLength(int i10) {
        this.debitCreditCardLayoutBinding.etCvv.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void changeCvvRequiredNotRequired(boolean z10) {
        Typeface typeface = this.debitCreditCardLayoutBinding.etCvv.getTypeface();
        if (z10) {
            this.debitCreditCardLayoutBinding.ivCvvHelp.setVisibility(0);
            RoboTextView roboTextView = this.debitCreditCardLayoutBinding.tvCvv;
            Resources resources = this.context.getResources();
            int i10 = R.string.pg_cvv;
            roboTextView.setText(resources.getString(i10));
            this.debitCreditCardLayoutBinding.etCvv.setHint(this.context.getResources().getString(i10));
            this.debitCreditCardLayoutBinding.etCvv.setText("");
            this.debitCreditCardLayoutBinding.etCvv.setClickable(true);
            this.debitCreditCardLayoutBinding.etCvv.setFocusableInTouchMode(true);
            this.debitCreditCardLayoutBinding.etCvv.setInputType(18);
        } else {
            this.debitCreditCardLayoutBinding.etCvv.setClickable(false);
            this.debitCreditCardLayoutBinding.etCvv.setFocusable(false);
            this.debitCreditCardLayoutBinding.ivCvvHelp.setVisibility(8);
            RoboTextView roboTextView2 = this.debitCreditCardLayoutBinding.tvCvv;
            Resources resources2 = this.context.getResources();
            int i11 = R.string.pg_native_cvv_not_required;
            roboTextView2.setText(resources2.getString(i11));
            this.debitCreditCardLayoutBinding.etCvv.setHint(this.context.getResources().getString(i11));
            this.debitCreditCardLayoutBinding.etCvv.setText(this.context.getResources().getString(R.string.pg_native_cvv_not_required_value));
            this.debitCreditCardLayoutBinding.etCvv.setInputType(1);
        }
        this.debitCreditCardLayoutBinding.etCvv.setTypeface(typeface);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void changeExpiryRequiredNotRequired(boolean z10) {
        if (z10) {
            RoboTextView roboTextView = this.debitCreditCardLayoutBinding.tvExpiry;
            Resources resources = this.context.getResources();
            int i10 = R.string.pg_native_expiry_validity_date;
            roboTextView.setText(resources.getString(i10));
            this.debitCreditCardLayoutBinding.etExpiryValidity.setHint(this.context.getResources().getString(i10));
            this.debitCreditCardLayoutBinding.etExpiryValidity.setText("");
            this.debitCreditCardLayoutBinding.etExpiryValidity.setClickable(true);
            this.debitCreditCardLayoutBinding.etExpiryValidity.setFocusableInTouchMode(true);
            return;
        }
        this.debitCreditCardLayoutBinding.etExpiryValidity.setClickable(false);
        this.debitCreditCardLayoutBinding.etExpiryValidity.setFocusable(false);
        RoboTextView roboTextView2 = this.debitCreditCardLayoutBinding.tvExpiry;
        Resources resources2 = this.context.getResources();
        int i11 = R.string.pg_native_expirary_nr;
        roboTextView2.setText(resources2.getString(i11));
        this.debitCreditCardLayoutBinding.etExpiryValidity.setHint(this.context.getResources().getString(i11));
        this.debitCreditCardLayoutBinding.etExpiryValidity.setText(this.context.getResources().getString(R.string.pg_native_expiry_nr_value));
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void closeKeyboard() {
        try {
            if (ViewKeyboardUtils.hideKeyboard((Activity) this.context)) {
                return;
            }
            ViewKeyboardUtils.hideKeyboard(this.debitCreditCardLayoutBinding.etCardNumber, this.context);
            ViewKeyboardUtils.hideKeyboard(this.debitCreditCardLayoutBinding.etExpiryValidity, this.context);
            ViewKeyboardUtils.hideKeyboard(this.debitCreditCardLayoutBinding.etCvv, this.context);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void cvvEditTextFocus() {
        if (this.debitCreditCardLayoutBinding.etCvv.isEnabled()) {
            this.debitCreditCardLayoutBinding.etCvv.requestFocus();
        } else {
            closeKeyboard();
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void enableDisableCvv(boolean z10) {
        this.debitCreditCardLayoutBinding.tvCvv.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralModerate, R.color.pg_text_neutral_moderate));
        changeCvvRequiredNotRequired(z10);
        if (z10) {
            return;
        }
        this.debitCreditCardLayoutBinding.ivCvvHelp.setVisibility(8);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void enableDisableExpiry(boolean z10) {
        this.debitCreditCardLayoutBinding.tvExpiry.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralModerate, R.color.pg_text_neutral_moderate));
        this.debitCreditCardLayoutBinding.vExpiryDivider.setBackgroundColor(SafeColors.color(this.context, Kc.AAnYcst.borderNeutralMedium, R.color.pg_border_neutral_medium));
        changeExpiryRequiredNotRequired(z10);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void expiryEditTextFocus() {
        if (this.debitCreditCardLayoutBinding.etExpiryValidity.isEnabled()) {
            this.debitCreditCardLayoutBinding.etExpiryValidity.requestFocus();
        } else {
            cvvEditTextFocus();
        }
    }

    public PaytmBaseView getDebitCreditCardsView(GetCardDetailsResponse getCardDetailsResponse) {
        this.cardDetailsResponse = getCardDetailsResponse;
        this.debitCreditCardLayoutBinding = (NewCardBankOffersBinding) androidx.databinding.W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.new_card_bank_offers, null, false);
        CardDetails cardDetail = getCardDetail();
        String cartType = getCartType(cardDetail);
        this.emiHelper = new EmiHelper();
        CardHelper cardHelper = new CardHelper(cartType, true, "");
        this.cardHelper = cardHelper;
        BankOffersNewCardViewModel bankOffersNewCardViewModel = new BankOffersNewCardViewModel(this.context, cardHelper, this.emiHelper, this, this);
        this.viewModel = bankOffersNewCardViewModel;
        bankOffersNewCardViewModel.setPaymentIntent(PromoHelper.INSTANCE.getInstance().getPaymentIntent());
        this.debitCreditCardLayoutBinding.etCardNumber.setLongClickable(false);
        NewCardBankOffersBinding newCardBankOffersBinding = this.debitCreditCardLayoutBinding;
        newCardBankOffersBinding.setView(newCardBankOffersBinding.getRoot());
        this.debitCreditCardLayoutBinding.setDebitCardModel(this.viewModel);
        if (getCardDetailsResponse.getBody() != null && getCardDetailsResponse.getBody().getCardNumber() != null) {
            this.debitCreditCardLayoutBinding.etCardNumber.setText(getCardDetailsResponse.getBody().getCardNumber());
            this.debitCreditCardLayoutBinding.etCardNumber.setOnClickListener(null);
            this.debitCreditCardLayoutBinding.etCardNumber.setClickable(false);
            this.debitCreditCardLayoutBinding.etCardNumber.clearFocus();
            this.debitCreditCardLayoutBinding.etExpiryValidity.requestFocus();
            this.debitCreditCardLayoutBinding.tvCardNumber.setContentDescription(getCardDetailsResponse.getBody().getCardNumber());
            if (cardDetail != null) {
                com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.context).pIeOLUO0(cardDetail.getIconUrl()).oFBLnx7(this.debitCreditCardLayoutBinding.ivCardLogo);
            }
            this.viewModel.setCardNumber(getCardDetailsResponse.getBody().getCardNumber());
            this.viewModel.fetchBinDetails(getCardDetailsResponse.getBody().getCardNumber().replace(SDKConstants.cardNumberSpace.toString(), "").substring(0, this.viewModel.getBinLength().intValue()), null);
        }
        if (isEmiAvailable(cardDetail) && DirectPaymentBL.getInstance().isMultiItemEmiFlow()) {
            this.debitCreditCardLayoutBinding.tvEmiAvailable.setVisibility(0);
            this.debitCreditCardLayoutBinding.tvEmiAvailable.setText(PaymentModeUtils.getEmiAvailableText(this.context, cardDetail.getSubventionType()));
        } else {
            this.debitCreditCardLayoutBinding.tvEmiAvailable.setVisibility(8);
        }
        initListener();
        this.view = this.debitCreditCardLayoutBinding.getRoot();
        return this;
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void hideCvvKeyboard() {
        ViewKeyboardUtils.hideKeyboard(this.debitCreditCardLayoutBinding.etCvv, this.context);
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
    public void onProceedClick(View view, Double d10) {
        this.txnAmount = d10;
        this.viewModel.proceedClicked(view);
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

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void openCoftConsent(final View view, final String str, final String str2, final String str3) {
        GetCardDetailsResponse getCardDetailsResponse;
        if (this.debitCreditCardLayoutBinding.cbSaveCard.isChecked()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_CLICKS_PROCEED_TO_PAY));
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_SELECTS_SAVEDCARD_CHECKBOX));
        }
        if (this.debitCreditCardLayoutBinding.cbSaveCard.isChecked() || (getCardDetailsResponse = this.cardDetailsResponse) == null || getCardDetailsResponse.getBody() == null || this.cardDetailsResponse.getBody().getCardHash() == null) {
            this.viewModel.proceedForTransaction(str, str2, str3, view);
            return;
        }
        int i10 = Calendar.getInstance().get(2);
        C6.AAnYcst sharedPreferenceWrapper = SharedPreferenceWrapper.getInstance();
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_SKIPS_CONSENT_BOX));
        if ((!sharedPreferenceWrapper.bsO5Vo(SDKConstants.COFT_CONSENT_POP_UP_MONTH, " ", false).equals(String.valueOf(i10)) || SDKUtility.isCoFTConsentSheetLimitReached(this.viewModel.getUniqueValue()) || DirectPaymentBL.getInstance().getCoftConsentPopUpOpened()) && (sharedPreferenceWrapper.bsO5Vo(SDKConstants.COFT_CONSENT_POP_UP_MONTH, " ", false).equals(String.valueOf(i10)) || DirectPaymentBL.getInstance().getCoftConsentPopUpOpened())) {
            this.viewModel.proceedForTransaction(str, str2, str3, view);
            return;
        }
        if (!sharedPreferenceWrapper.bsO5Vo(SDKConstants.COFT_CONSENT_POP_UP_MONTH, " ", false).equals(String.valueOf(i10))) {
            sharedPreferenceWrapper.wtGiK9b(SDKConstants.COFT_CONSENT_NEW_POP_UP_DATA_NEW_CARD, null, false);
        }
        this.coFTConsentPopUpSheet = CoFTConsentPopUpSheet.getInstance(false, new CoFTConsentPopUpSheet.ICoFTConsentPopUp() { // from class: net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOffersNewCardView.8
            @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentPopUpSheet.ICoFTConsentPopUp
            public void acceptProceedToPay() {
                BankOffersNewCardView.this.debitCreditCardLayoutBinding.cbSaveCard.setChecked(true);
                if (Integer.valueOf(SDKUtility.getCoftCardPopUpNumber(BankOffersNewCardView.this.viewModel.getUniqueValue())).equals(1)) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_PROVIDES_CONSENT_ON_FIRST_POPUP));
                }
                if (Integer.valueOf(SDKUtility.getCoftCardPopUpNumber(BankOffersNewCardView.this.viewModel.getUniqueValue())).equals(2)) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_PROVIDES_CONSENT_ON_SECOND_POPUP));
                }
                BankOffersNewCardView.this.viewModel.proceedForTransaction(str, str2, str3, view);
            }

            @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentPopUpSheet.ICoFTConsentPopUp
            public void doItLater() {
                if (Integer.valueOf(SDKUtility.getCoftCardPopUpNumber(BankOffersNewCardView.this.viewModel.getUniqueValue())).equals(1)) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_SELECTS_DO_IT_LATER_FIRST_POPUP));
                }
                if (Integer.valueOf(SDKUtility.getCoftCardPopUpNumber(BankOffersNewCardView.this.viewModel.getUniqueValue())).equals(2)) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_SELECTS_DO_IT_LATER_SECOND_POPUP));
                }
                BankOffersNewCardView.this.viewModel.proceedForTransaction(str, str2, str3, view);
            }
        });
        sharedPreferenceWrapper.wtGiK9b(SDKConstants.COFT_CONSENT_POP_UP_MONTH, String.valueOf(i10), false);
        GetCardDetailsResponse getCardDetailsResponse2 = this.cardDetailsResponse;
        if (getCardDetailsResponse2 != null && getCardDetailsResponse2.getBody() != null && this.cardDetailsResponse.getBody().getCardHash() != null) {
            SDKUtility.setCoFTConsentSheetOpenCount(this.viewModel.getUniqueValue());
        }
        DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(true);
        this.coFTConsentPopUpSheet.show(((AppCompatActivity) this.context).getSupportFragmentManager(), CoFTConsentPopUpSheet.class.getSimpleName());
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setPayWithOtherPayModeListener(PayWithOtherInstrumentListener payWithOtherInstrumentListener) {
        this.viewModel.setPayWithOtherInstrumentListener(payWithOtherInstrumentListener);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setTransactionDialogListener(TransactionDialogListener transactionDialogListener) {
        this.transactionDialogListener = transactionDialogListener;
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void showHideProgressDialog(boolean z10) {
        if (!z10) {
            this.progressDialog.hide();
        } else {
            this.progressDialog.show();
            DialogUtility.applyProgressDialogTheme(this.progressDialog);
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.newcard.BankOfferNewCardListener
    public void updateNewCardImage(int i10) {
        if (i10 == -1) {
            this.debitCreditCardLayoutBinding.ivCardLogo.setVisibility(8);
            return;
        }
        this.debitCreditCardLayoutBinding.ivCardLogo.setVisibility(0);
        Context context = this.context;
        if (context != null) {
            com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(Integer.valueOf(i10)).pv6OM(80, 80).ivfTYNl(B7.AAnYcst.AUTOMATIC).oFBLnx7(this.debitCreditCardLayoutBinding.ivCardLogo);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
    }
}
