package net.one97.paytm.nativesdk.instruments.savedCard.view;

import Jq.nWf.npHpAFFKC;
import android.animation.ObjectAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.UvR31Td;
import com.android.volley.VolleyError;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.BiometricManagerUtil;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.HealthType;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SharedPreferenceWrapper;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ItemOfferDetail;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.DownTimeBankInfo;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.RiskConvenienceFeeItem;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.databinding.SaveCardLayout2Binding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.EmiChannelInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.PromoCodeResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.AddMoneyFeeBottomSheet;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentBottomSheet;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.GridSelectedBottomSheet;
import net.one97.paytm.nativesdk.instruments.emi.listeners.EMINewCardAddedListener;
import net.one97.paytm.nativesdk.instruments.emi.view.EMIDetailView;
import net.one97.paytm.nativesdk.instruments.savedCard.listeners.OnConvertEmiClickListener;
import net.one97.paytm.nativesdk.instruments.savedCard.listeners.SavedCardClickListener;
import net.one97.paytm.nativesdk.instruments.savedCard.viewmodel.SavedCardViewModel;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.UpiEncouragementListener;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.nativesdk.util.ImageLoaderHelper;
import net.one97.paytm.nativesdk.widget.OnDelayClickListener;
import net.one97.paytm.nativesdk.widget.RoboTextView;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SavedCardView extends PGBaseView implements SavedCardClickListener, AddMoneyFeeBottomSheet.AddMoneyBottomSheetListener {
    public static final String PAYTM = "PAYTM";
    public static final int REQUEST_TENURE_FROM_SAVED_CARD = 2049;
    public static final int REQUEST_TENURE_FROM_SAVED_CARD_EMI_VIEW = 2050;
    public static final String SAVED_CARD_SELECTED = "SAVED_CARD_SELECTED";
    private static final String TAG = "SavedCardView";
    private static final String otp = "otp";
    private String bankCode;
    private BroadcastReceiver broadcastReceiver;
    private String currentEmiPlanId;
    private int currentEmiSubventionSelectedPosition;
    private char dash;
    private EMIDetailView emiDetailView;
    private String emiFinalPrice;
    private EMINewCardAddedListener emiNewCardListener;
    private ArrayList<ItemOfferDetail> emiOfferDetailsList;
    private String emiPlanData;
    private String fetchPlanResponse;
    private String fourDots;
    private boolean isCoFTConsentGiven;
    private boolean isCoFTConsentSheetShown;
    private boolean isCreditCardLayout;
    private boolean isEmiView;
    private boolean isLayoutManuallyClicked;
    boolean isOfferAvailable;
    private long lastClickTime;
    private SaveCardLayout2Binding lastRadioChecked;
    private EmiDetailsModel mEmiDetailsModel;
    private String mode;
    private BroadcastReceiver networkConnectivityReceiver;
    String offerText;
    private OnConvertEmiClickListener onConvertEmiClickListener;
    private boolean openEmiSheet;
    private BroadcastReceiver otherPaymentOptionBroadcastReceiver;
    private ViewGroup parentViewGroup;
    private int prevEmiSelectedPosition;
    private Intent receiverRegistering;
    private SaveCardLayout2Binding saveCardLayoutBinding;
    private boolean saveNewCard;
    private SavedInstruments savedCard;
    private SavedCardViewModel savedCardViewModel;
    public boolean shouldCloseOpenedCardViewFromEmiView;
    private boolean skipClick;
    private VpaBankAccountDetail vpaDetail;

    public SavedCardView(Context context, SavedInstruments savedInstruments, Instruments instruments, boolean z10, ViewGroup viewGroup) {
        super(instruments, context);
        this.prevEmiSelectedPosition = -1;
        this.dash = '-';
        this.bankCode = "";
        this.saveNewCard = true;
        this.fourDots = " •••• ";
        this.openEmiSheet = false;
        this.currentEmiSubventionSelectedPosition = -1;
        this.emiOfferDetailsList = null;
        this.shouldCloseOpenedCardViewFromEmiView = true;
        this.isCoFTConsentGiven = false;
        this.isCoFTConsentSheetShown = false;
        this.lastClickTime = 0L;
        this.parentViewGroup = null;
        this.onConvertEmiClickListener = null;
        this.skipClick = false;
        this.isLayoutManuallyClicked = true;
        this.broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (SDKConstants.UNREGISTER_BROADCAST_PBP.equalsIgnoreCase(intent.getAction())) {
                    SavedCardView.this.unregisterBroadCast(context2);
                }
            }
        };
        this.otherPaymentOptionBroadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (SDKConstants.OTHER_PAYMENT_OPTION_CLICKED.equalsIgnoreCase(intent.getAction())) {
                    if (NetworkUrlUtils.isNetworkAvailable(context2) && SavedCardView.this.savedCardViewModel != null && SavedCardView.this.savedCardViewModel.isSelected()) {
                        SavedCardView.this.fetchChargesAndOffer();
                    }
                    SavedCardView.this.unregisterOtherPaymentBroadCast(context2);
                }
            }
        };
        this.networkConnectivityReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if ("android.net.conn.CONNECTIVITY_CHANGE".equalsIgnoreCase(intent.getAction())) {
                    if (SavedCardView.this.receiverRegistering != null) {
                        SavedCardView.this.receiverRegistering = null;
                    } else if (NetworkUrlUtils.isNetworkAvailable(context2) && SavedCardView.this.savedCardViewModel != null && SavedCardView.this.savedCardViewModel.isSelected()) {
                        SavedCardView.this.fetchChargesAndOffer();
                    }
                }
            }
        };
        this.offerText = "";
        this.isOfferAvailable = false;
        this.savedCard = savedInstruments;
        this.isEmiView = z10;
        this.parentViewGroup = viewGroup;
    }

    private void attachLastUsedBadgeOverflowCheck() {
        final View root = this.saveCardLayoutBinding.getRoot();
        root.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.12
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                root.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                TextView textView = SavedCardView.this.saveCardLayoutBinding.tvLastUsedTag;
                RadioButton radioButton = SavedCardView.this.saveCardLayoutBinding.rbCheck;
                if (textView.getVisibility() == 0 && textView.getRight() + ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).getMarginEnd() > radioButton.getLeft() - ((ViewGroup.MarginLayoutParams) radioButton.getLayoutParams()).getMarginStart()) {
                    SavedCardView.this.moveBadgeToSecondRow();
                }
            }
        });
    }

    private void changeCvvUi(SaveCardLayout2Binding saveCardLayout2Binding, boolean z10) {
        if (!z10) {
            saveCardLayout2Binding.txtErrMsg.setVisibility(8);
            saveCardLayout2Binding.txtErrMsg.setText("");
            saveCardLayout2Binding.cvvLayout.setBackgroundResource(R.drawable.pg_input_field_background);
            return;
        }
        saveCardLayout2Binding.cvvLayout.setBackgroundResource(R.drawable.edit_text_error_bg);
        saveCardLayout2Binding.txtErrMsg.setVisibility(0);
        RoboTextView roboTextView = saveCardLayout2Binding.txtErrMsg;
        Resources resources = this.context.getResources();
        int i10 = R.string.pg_enter_valid_cvv_saved_card;
        roboTextView.setText(resources.getString(i10));
        saveCardLayout2Binding.txtErrMsg.announceForAccessibility(this.context.getResources().getString(i10));
        checkForScrollTo(saveCardLayout2Binding.getRoot());
    }

    private void checkForDownTime() {
        if (this.savedCard.getDownTimeBankInfo() != null) {
            this.saveCardLayoutBinding.tvLimitExhaust.setVisibility(8);
            DownTimeBankInfo downTimeBankInfo = this.savedCard.getDownTimeBankInfo();
            if (downTimeBankInfo.getBankHealth().equalsIgnoreCase(HealthType.RED.name())) {
                this.saveCardLayoutBinding.llChangesAndOfferDetail.setVisibility(8);
                Context context = this.context;
                ViewKeyboardUtils.showDownTimeView(context, this.saveCardLayoutBinding.tvDowntimeMessage, SafeColors.color(context, Kc.AAnYcst.backgroundNegativeWeak, R.color.pg_background_negative_weak), ExtensionsKt.getSafeString(downTimeBankInfo.getBankMessage(), this.context.getString(R.string.pg_bank_severe_health_message)));
                disableView(false);
                return;
            }
            if (downTimeBankInfo.getBankHealth().equalsIgnoreCase(HealthType.YELLOW.name())) {
                if (isSelected()) {
                    this.saveCardLayoutBinding.tvDowntimeMessage.setVisibility(8);
                    Context context2 = this.context;
                    ViewKeyboardUtils.showDownTimeView(context2, this.saveCardLayoutBinding.tvDowntimeSelected, SafeColors.color(context2, Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak), ExtensionsKt.getSafeString(downTimeBankInfo.getBankMessage(), this.context.getString(R.string.pg_bank_moderate_health_message)));
                } else {
                    this.saveCardLayoutBinding.tvDowntimeSelected.setVisibility(8);
                    Context context3 = this.context;
                    ViewKeyboardUtils.showDownTimeView(context3, this.saveCardLayoutBinding.tvDowntimeMessage, SafeColors.color(context3, Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak), ExtensionsKt.getSafeString(downTimeBankInfo.getBankMessage(), this.context.getString(R.string.pg_bank_moderate_health_message)));
                }
            }
        }
    }

    private int convertDpToPixel(int i10) {
        return (int) TypedValue.applyDimension(1, i10, this.context.getResources().getDisplayMetrics());
    }

    private void deselectWallet() {
        try {
            Intent intent = new Intent();
            intent.setAction(SDKConstants.DESELECT_WALLET);
            aedbszp.MY3jR.aXYSYCVY(this.context).zDWsfFRp(intent);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private void disableWallet() {
        try {
            Intent intent = new Intent();
            intent.setAction(SDKConstants.DISABLE_WALLET_UPI_COLLECT);
            aedbszp.MY3jR.aXYSYCVY(this.context).zDWsfFRp(intent);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private void enableView() {
        setDisabled(false);
        if (isSelected()) {
            setupCobrandedCardOfferText(true);
            this.saveCardLayoutBinding.rbCheck.setChecked(true);
        } else {
            this.saveCardLayoutBinding.rbCheck.setChecked(false);
            setupCobrandedCardOfferText(false);
        }
        this.saveCardLayoutBinding.savedTopLayout.setClickable(true);
        this.saveCardLayoutBinding.textViewError.setVisibility(8);
        this.saveCardLayoutBinding.savedTopLayout.setAlpha(1.0f);
        this.saveCardLayoutBinding.bankLogoContainerSavedCard.setAlpha(1.0f);
        this.savedCardViewModel.updateProceedButtonState(false);
        this.savedCardViewModel.setDisable(false);
    }

    private boolean getCoftCardPaymentInfo() {
        return !this.savedCard.isCardCoFT() || this.savedCard.isCoFTPaymentSupported();
    }

    private void getCvvLessPaymentText() {
        this.saveCardLayoutBinding.tvCvvLessText.setVisibility(0);
        this.saveCardLayoutBinding.coFTNote.setVisibility(8);
        this.saveCardLayoutBinding.ltCvvDemo.setVisibility(8);
    }

    private void goForTransaction(String str, String str2, String str3, TransactionProcessor transactionProcessor) {
        String str4;
        String pgPlanId;
        EMINewCardAddedListener eMINewCardAddedListener;
        String str5;
        String str6 = this.isCreditCardLayout ? "CREDIT_CARD" : "DEBIT_CARD";
        if (DirectPaymentBL.getInstance().isLinkEMIFlow()) {
            pgPlanId = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getPgPlanId();
            str4 = "EMI";
        } else {
            if (this.isEmiView && (eMINewCardAddedListener = this.emiNewCardListener) != null) {
                this.savedCardViewModel.isCardSelected = true;
                eMINewCardAddedListener.setCoFTData(this.saveNewCard, this.savedCard.isEligibleForCoFT(), this.isCoFTConsentGiven || this.saveCardLayoutBinding.cbCoFTConsent.isChecked());
                this.emiNewCardListener.onNewCardAdded(str2, getCardHash(), null, null);
                this.emiNewCardListener.setBankOfferCFDetails(this.savedCardViewModel.getEmiPaymentIntent(), this.savedCardViewModel.getInstrumentConvenienceFee(), this.mEmiDetailsModel, transactionProcessor);
                return;
            }
            str4 = str6;
            pgPlanId = null;
        }
        String str7 = "Debit Card";
        if (str4.equalsIgnoreCase("EMI")) {
            str5 = SDKConstants.GA_KEY_EMI;
        } else {
            str5 = this.isCreditCardLayout ? "Credit Card" : "Debit Card";
        }
        PayUtility.sendPayClickedGAEvent(str5, PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS, str3);
        HashMap<String, String> cardsTranscationParam = PayUtility.getCardsTranscationParam(str, str4, str2, this.saveNewCard ? "1" : "0", pgPlanId, false);
        cardsTranscationParam.put(SDKConstants.VARIABLE_LENGTH_OTP_SUPPORTED, "true");
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            cardsTranscationParam.put("emiType", this.isCreditCardLayout ? "CREDIT_CARD" : "DEBIT_CARD");
        } else {
            cardsTranscationParam.put(PayUtility.EMI_TYPE, this.isCreditCardLayout ? "CREDIT_CARD" : "DEBIT_CARD");
        }
        BiometricManagerUtil.addPasskeyPreferredForCardPayment(this.context, this.savedCard.isPasskeyEligible(), cardsTranscationParam);
        PaytmAssistParams paytmAssistParams = new PaytmAssistParams();
        if (!TextUtils.isEmpty(this.bankCode)) {
            paytmAssistParams.setBankCode(this.bankCode);
        }
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("otp")) {
            paytmAssistParams.setPayType(this.isCreditCardLayout ? "CC" : "DC");
        }
        if (!TextUtils.isEmpty(str3)) {
            paytmAssistParams.setCardType(str3);
        }
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), cardsTranscationParam);
        if (!TextUtils.isEmpty(this.bankCode)) {
            paymentInstrument.setBankCode(this.bankCode);
        }
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("otp")) {
            paymentInstrument.setPayType(this.isCreditCardLayout ? "CC" : "DC");
        }
        if (!TextUtils.isEmpty(str3)) {
            paymentInstrument.setCardType(str3);
        }
        if (this.savedCard.getCardDetails() != null && this.savedCard.getCardDetails().getLastFourDigit() != null) {
            paymentInstrument.setLastFourDigit(this.savedCard.getCardDetails().getLastFourDigit());
            paymentInstrument.setPutInLastUsed(true);
        }
        if (str4.equalsIgnoreCase("EMI")) {
            str7 = SDKConstants.GA_KEY_EMI;
        } else if (this.isCreditCardLayout) {
            str7 = "Credit Card";
        }
        paymentInstrument.setGaPaymentMethod(str7);
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.CARD);
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setEligibleForCoFT(this.savedCard.isEligibleForCoFT());
        transactionProcessor.setCoFTConsentGiven(this.isCoFTConsentGiven || this.saveCardLayoutBinding.cbCoFTConsent.isChecked());
        if (this.isCoFTConsentGiven || this.saveCardLayoutBinding.cbCoFTConsent.isChecked()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CHECKOUT_SCREEN, SDKConstants.GA_COFT_CHECKOUT_EXISTING_TOKENIZED_CARD, "existing_card_tokenization_request_success"));
        }
        transactionProcessor.setAssistParams(paytmAssistParams);
        transactionProcessor.setOfferBody(this.savedCardViewModel.getPaymentOffer());
        transactionProcessor.setPaymentIntent(this.savedCardViewModel.getUpdatedPaymentIntent(true));
        if (DirectPaymentBL.getInstance().isRiskConvenienceFeeApplied(getPayMode()) || (this.savedCardViewModel.getInstrumentConvenienceFee() > 0.0d && DirectPaymentBL.getInstance().isAddMoney())) {
            String riskConvenienceFeeAmount = DirectPaymentBL.getInstance().getRiskConvenienceFeeAmount(getPayMode());
            transactionProcessor.setRiskExtendInfo(SDKConstants.RISK_CONV_FEE_API_PARAM);
            transactionProcessor.setRiskConvenienveFee(riskConvenienceFeeAmount);
        }
        transactionProcessor.startTransaction(null);
        if (this.saveCardLayoutBinding.llUpiCheckbox.getVisibility() == 0) {
            this.savedCardViewModel.makeUpiConsentApiRequest(this.savedCard.getIssuingBank(), this.saveCardLayoutBinding.cbUpiCheckbox.isChecked());
        }
    }

    private void hideCvvLessKnowMoreIfBioAuthVisible() {
        if (isBioAuthStripVisible()) {
            this.saveCardLayoutBinding.ltCvvDemo.setVisibility(8);
        }
    }

    private void hideEmiTags() {
        this.saveCardLayoutBinding.tvEmiAvailableInfo.setVisibility(8);
        this.saveCardLayoutBinding.lytEmiConvertStrip.setVisibility(8);
    }

    private void hideUpiConsentCheckbox() {
        this.saveCardLayoutBinding.llUpiCheckbox.setVisibility(8);
        this.saveCardLayoutBinding.cbUpiCheckbox.setChecked(false);
    }

    private void hideUpiPayOption() {
        Object obj = this.context;
        if (obj instanceof ActivityInteractor) {
            ((ActivityInteractor) obj).showUpiEncouragementStrip(false, null, false, "", null);
        }
    }

    private void hitPromoCodeApiForSavedCard(final SaveCardLayout2Binding saveCardLayout2Binding, String str, boolean z10) {
        if (DirectPaymentBL.getInstance().isPromoCodeExist()) {
            final String promoCodeApiUrl = NativeSdkGtmLoader.getPromoCodeApiUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
            NativeSDKRepository.INSTANCE.getInstance().fetchPromoCodeDetail(str.replace(String.valueOf(this.dash), "").replace(SDKConstants.cardNumberSpace.toString(), ""), z10 ? "CREDIT_CARD" : "DEBIT_CARD", new NativeSDKRepository.Callback<PromoCodeResponse>() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.18
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, PromoCodeResponse promoCodeResponse) {
                    SavedCardView.this.showServerFailureAlert(volleyError);
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.API_TIME_OUT, SavedCardView.this.isCreditCardLayout ? "Credit Card" : "Debit Card", promoCodeApiUrl));
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(PromoCodeResponse promoCodeResponse) {
                    if (saveCardLayout2Binding == null || SavedCardView.this.lastRadioChecked == null) {
                        return;
                    }
                    if (promoCodeResponse == null || promoCodeResponse.getBody() == null || promoCodeResponse.getBody().getPromoCodeDetail() == null || TextUtils.isEmpty(promoCodeResponse.getBody().getPromoCodeDetail().getPromoMsg())) {
                        saveCardLayout2Binding.tvPromoMessage.setVisibility(8);
                        return;
                    }
                    if (promoCodeResponse.getBody().getResultInfo().getResultStatus().equalsIgnoreCase("FAILURE")) {
                        saveCardLayout2Binding.tvPromoMessage.setText(promoCodeResponse.getBody().getPromoCodeDetail().getPromoErrorMsg());
                        saveCardLayout2Binding.tvPromoMessage.setVisibility(0);
                        saveCardLayout2Binding.tvPromoMessage.setBackgroundColor(SafeColors.color(((PaytmBaseView) SavedCardView.this).context, Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak));
                        saveCardLayout2Binding.tvPromoMessage.setTextColor(SafeColors.color(((PaytmBaseView) SavedCardView.this).context, Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium));
                        return;
                    }
                    saveCardLayout2Binding.tvPromoMessage.setText(promoCodeResponse.getBody().getPromoCodeDetail().getPromoMsg());
                    saveCardLayout2Binding.tvPromoMessage.setVisibility(0);
                    saveCardLayout2Binding.tvPromoMessage.setBackgroundColor(SafeColors.color(((PaytmBaseView) SavedCardView.this).context, Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak));
                    saveCardLayout2Binding.tvPromoMessage.setTextColor(SafeColors.color(((PaytmBaseView) SavedCardView.this).context, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong));
                }
            });
        }
    }

    private boolean isBioAuthStripVisible() {
        return this.savedCardViewModel.bioAuthVisibility.get() == 0;
    }

    private boolean isConsentLimitReached() {
        String strBsO5Vo = SharedPreferenceWrapper.getInstance().bsO5Vo(SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, null, false);
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_CONSENT_COFT_LIMITED_VALUE);
        if (num == null) {
            num = 2;
        }
        if (strBsO5Vo != null) {
            try {
                JSONObject jSONObject = new JSONObject(strBsO5Vo);
                String cardId = this.savedCard.getCardDetails().getCardId();
                if (jSONObject.has(cardId) && jSONObject.getInt(cardId) == num.intValue()) {
                    return true;
                }
            } catch (JSONException e10) {
                LogUtility.e(TAG, "SavedCardView JSONException: " + e10.getMessage());
            }
        }
        return false;
    }

    private boolean isEMiAvailableClickable() {
        if (SystemClock.elapsedRealtime() - this.lastClickTime < 1000) {
            return false;
        }
        this.lastClickTime = SystemClock.elapsedRealtime();
        return true;
    }

    private boolean isPreTickConsent() {
        String strBsO5Vo = SharedPreferenceWrapper.getInstance().bsO5Vo(SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, null, false);
        boolean z10 = GTMLoader.getBoolean(SDKConstants.KEY_GTM_COFT_PRE_TICK_CONSENT, true);
        if (strBsO5Vo != null) {
            try {
                JSONObject jSONObject = new JSONObject(strBsO5Vo);
                String str = this.savedCard.getCardDetails().getCardId() + "_preTick";
                if (jSONObject.has(str)) {
                    return jSONObject.getBoolean(str) && z10;
                }
            } catch (JSONException e10) {
                LogUtility.e(TAG, "SavedCardView JSONException: " + e10.getMessage());
            }
        }
        return z10;
    }

    private boolean isToShowCoFTConsentDialog() {
        return (this.savedCard.isCardCoFT() || !this.savedCard.isEligibleForCoFT() || this.isCoFTConsentSheetShown || this.saveCardLayoutBinding.cbCoFTConsent.isChecked() || isConsentLimitReached()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openEmiFlowForSavedCard$1() {
        DirectPaymentBL.getInstance().setInitialSavedCardForEmi(this.savedCard);
        this.onConvertEmiClickListener.onClick();
        this.skipClick = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$proceedClicked$2(String str, TransactionProcessor transactionProcessor, boolean z10) {
        if (z10) {
            goForTransaction(this.mode, str, this.savedCard.getChannelCode(), transactionProcessor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$proceedClicked$3(final String str, final TransactionProcessor transactionProcessor, boolean z10) {
        if (z10) {
            isDeviceBindingRequiredForAddNPay(this.context, new OnDeviceBindingInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.RFQ3AA8
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener
                public final void onStatusReceived(boolean z11) {
                    this.eszJ2B0a.lambda$proceedClicked$2(str, transactionProcessor, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeCvvErrorMessageNormal(SaveCardLayout2Binding saveCardLayout2Binding) {
        saveCardLayout2Binding.txtErrMsg.setVisibility(8);
        saveCardLayout2Binding.txtErrMsg.setText("");
        saveCardLayout2Binding.cvvLayout.setBackgroundResource(R.drawable.pg_input_field_background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveBadgeToSecondRow() {
        ConstraintLayout constraintLayout = (ConstraintLayout) this.saveCardLayoutBinding.tvLastUsedTag.getParent();
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(constraintLayout);
        int i10 = R.id.tvLastUsedTag;
        rfq3aa8.uYRSwDm(i10, 3);
        rfq3aa8.uYRSwDm(i10, 4);
        rfq3aa8.uYRSwDm(i10, 6);
        int i11 = R.id.rb_cardType;
        rfq3aa8.rtsRj(i10, 3, i11, 3);
        rfq3aa8.rtsRj(i10, 4, i11, 4);
        rfq3aa8.rtsRj(i10, 6, R.id.iv_saved_card, 7);
        rfq3aa8.rjljd6i(constraintLayout);
    }

    private void onEmiTenureSelected(EmiChannelInfo emiChannelInfo, int i10, Bundle bundle, boolean z10) {
        if (emiChannelInfo == null) {
            return;
        }
        hideUpiConsentCheckbox();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openEmiFlowForSavedCard() {
        if (this.skipClick || this.onConvertEmiClickListener == null) {
            return;
        }
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.LNd998w
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        ViewKeyboardUtils.hideKeyboard(this.saveCardLayoutBinding.lytEmiConvertStrip, this.context);
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PayMethodType.EMI);
        if (instrument != null) {
            boolean zIsEmiHybridDisabled = instrument.isEmiHybridDisabled();
            boolean zIsHybridDisabled = instrument.isHybridDisabled();
            if ((zIsEmiHybridDisabled || zIsHybridDisabled) && DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                disableWallet();
                showHybridEmiErrorMessage();
            }
        }
        this.skipClick = true;
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$openEmiFlowForSavedCard$1();
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void proceedClicked(final boolean z10, final TransactionProcessor transactionProcessor) {
        if (this.savedCard.isCardCoFT() && !this.savedCard.isCoFTPaymentSupported()) {
            if (!this.isEmiView) {
                DirectPaymentBL.getInstance().setCoftCardBSFlow(true);
                ((InstrumentActivity) this.context).getSupportFragmentManager().rtsRj().eLbhX59K(R.id.fl_grid_bottomsheet, GridSelectedBottomSheet.newInstance(DebitCreditCreditCardsView.class.getSimpleName(), this.context.getString(R.string.pg_debit_and_credit), null), GridSelectedBottomSheet.class.getSimpleName()).qLLw0g();
                return;
            } else {
                EMINewCardAddedListener eMINewCardAddedListener = this.emiNewCardListener;
                if (eMINewCardAddedListener != null) {
                    eMINewCardAddedListener.goBackDueToCoftUnavailability();
                    return;
                }
                return;
            }
        }
        if (this.savedCardViewModel.checkValidatePromoText() || TextUtils.isEmpty(this.mode)) {
            return;
        }
        if (this.saveCardLayoutBinding.cvvLayout.getVisibility() == 0) {
            SavedInstruments savedInstruments = this.savedCard;
            if (savedInstruments != null && savedInstruments.getCardDetails() != null && !TextUtils.isEmpty(this.savedCard.getCardDetails().getCvvLength()) && this.saveCardLayoutBinding.etCvv.getText().toString().trim().length() != Integer.parseInt(this.savedCard.getCardDetails().getCvvLength())) {
                changeCvvUi(this.saveCardLayoutBinding, true);
                PayUtility.sendPayClickedErrorGAEvent(this.isCreditCardLayout ? "Credit Card" : "Debit Card", "CVV Not Entered (Saved Cards)");
                return;
            }
        } else {
            changeCvvUi(this.saveCardLayoutBinding, false);
            this.saveCardLayoutBinding.etCvv.setText("");
        }
        if (isToShowCoFTConsentDialog()) {
            this.isCoFTConsentSheetShown = true;
            setConsentNotGivenCount();
            CoFTConsentBottomSheet.getInstance(Boolean.TRUE, this.savedCard.getChannelName(), new CoFTConsentBottomSheet.ICoFTConsent() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.17
                @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentBottomSheet.ICoFTConsent
                public void acceptAndProceed() {
                    SavedCardView.this.isCoFTConsentGiven = true;
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CHECKOUT_SCREEN, SDKConstants.GA_COFT_CHECKOUT_EXISTING_TOKENIZED_CARD, SDKConstants.GA_COFT_CHECKOUT_EVENT_ACTION_EXISTING_POP_UP_CONSENT_COFT));
                    SavedCardView.this.proceedClicked(z10, transactionProcessor);
                }

                @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentBottomSheet.ICoFTConsent
                public void doItLater() {
                    SavedCardView.this.isCoFTConsentGiven = false;
                    SavedCardView.this.proceedClicked(z10, transactionProcessor);
                }
            }).show(((AppCompatActivity) this.context).getSupportFragmentManager(), CoFTConsentBottomSheet.class.getSimpleName());
            return;
        }
        final String strGenerateCardInfo = CardEmiUtils.generateCardInfo(this.savedCard, this.saveCardLayoutBinding.etCvv.getText().toString().trim());
        if (DirectPaymentBL.getInstance().isRiskConvenienceFeeApplied(getPayMode()) && z10) {
            showRiskConvenienceFeeInfo();
            return;
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", this.isCreditCardLayout ? SDKConstants.AI_KEY_SAVED_CC : SDKConstants.AI_KEY_SAVED_DC));
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && DirectPaymentBL.getInstance().isWalletChecked() && !ValidationUtils.isPaytmOtpValidated(this.context)) {
            return;
        }
        if (!isWalletReactivateFlowForAddNPay()) {
            goForTransaction(this.mode, strGenerateCardInfo, this.savedCard.getChannelCode(), transactionProcessor);
        } else {
            registerWalletEventFlux(new OnWalletReactivationInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.XbU7b
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener
                public final void onStatusReceived(boolean z11) {
                    this.eszJ2B0a.lambda$proceedClicked$3(strGenerateCardInfo, transactionProcessor, z11);
                }
            });
            openWallReactivationFlow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void savedCardSelected() {
        savedCardSelected(false);
    }

    private void sendEmiGAEvent() {
        String str;
        if (DirectPaymentBL.getInstance().isMultiItemEmiFlow()) {
            String subventionType = this.savedCard.getSubventionType();
            if (SDKConstants.EmiSubventionType.ZERO_COST.name().equalsIgnoreCase(subventionType)) {
                str = "zero cost emi";
            } else {
                str = SDKConstants.EmiSubventionType.LOW_COST.name().equalsIgnoreCase(subventionType) ? "low cost emi" : "emi available";
            }
            AnalyticsEventUtils.sendGaEvents(new HashMap<String, Object>(str) { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.13
                final /* synthetic */ String val$emiTypeKey;

                {
                    this.val$emiTypeKey = str;
                    put("event_category", ScanNPayPaymentsConstants.EMI);
                    put("event_action", "emi_available_clicked");
                    put("event_label", str);
                    put("event_label2", "normal checkout");
                    put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
                }
            });
        }
    }

    private void setConsentNotGivenCount() {
        String strBsO5Vo = SharedPreferenceWrapper.getInstance().bsO5Vo(SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, null, false);
        try {
            JSONObject jSONObject = strBsO5Vo != null ? new JSONObject(strBsO5Vo) : new JSONObject();
            String cardId = this.savedCard.getCardDetails().getCardId();
            if (jSONObject.has(cardId)) {
                int i10 = jSONObject.getInt(cardId);
                if (i10 == 1) {
                    i10 = 2;
                }
                jSONObject.put(cardId, i10);
            } else {
                jSONObject.put(cardId, 1);
            }
            SharedPreferenceWrapper.getInstance().wtGiK9b(SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, jSONObject.toString(), false);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private void setCvvLessView() {
        if (isBioAuthStripVisible()) {
            this.saveCardLayoutBinding.ltCvvDemo.setVisibility(8);
            return;
        }
        if (this.mEmiDetailsModel != null && !this.savedCard.getCardDetails().isCvvRequired()) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.saveCardLayoutBinding.ltCvvDemo.getLayoutParams();
            layoutParams.setMargins(convertDpToPixel(42), convertDpToPixel(16), convertDpToPixel(20), 0);
            this.saveCardLayoutBinding.ltCvvDemo.setLayoutParams(layoutParams);
        }
        this.saveCardLayoutBinding.ltCvvDemo.setVisibility(0);
        this.saveCardLayoutBinding.tvCvvLessText.setVisibility(8);
        this.saveCardLayoutBinding.coFTNote.setVisibility(8);
    }

    private void setLeftRightMargin(int i10, LinearLayout linearLayout) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.setMargins(convertDpToPixel(i10), convertDpToPixel(10), convertDpToPixel(0), convertDpToPixel(0));
        linearLayout.setLayoutParams(layoutParams);
    }

    private void setPaySecurelyText() {
        this.savedCardViewModel.setPaySecurelyText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPriTickCOFTConsent(boolean z10) {
        String strBsO5Vo = SharedPreferenceWrapper.getInstance().bsO5Vo(SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, null, false);
        try {
            JSONObject jSONObject = strBsO5Vo != null ? new JSONObject(strBsO5Vo) : new JSONObject();
            jSONObject.put(this.savedCard.getCardDetails().getCardId() + "_preTick", z10);
            SharedPreferenceWrapper.getInstance().wtGiK9b(SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, jSONObject.toString(), false);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private void setUpiEncouragementStripText(Boolean bool, String str) {
        VpaBankAccountDetail vpaBankAccountDetail = this.vpaDetail;
        if (vpaBankAccountDetail != null && vpaBankAccountDetail.getPerTxnLimit() != null && !TextUtils.isEmpty(this.vpaDetail.getPerTxnLimit().toString()) && PaymentCalcUtils.isUpiLimitLessThanDiffAmount(this.vpaDetail.getPerTxnLimit().toString())) {
            hideUpiPayOption();
            return;
        }
        if (!DeviceInfoUtils.isPaytmApp(this.context) || !PaymentModeUtils.isUpiPushEnabled() || this.vpaDetail == null) {
            hideUpiPayOption();
            return;
        }
        if (!this.savedCard.getIssuingBank().equals("PAYTM")) {
            showUpiEncouragementStrip(bool.booleanValue(), str);
        } else if (DirectPaymentBL.getInstance().isPPBUpiFlag()) {
            showUpiEncouragementStrip(bool.booleanValue(), str);
        } else {
            hideUpiPayOption();
        }
    }

    private void setupCobrandedCardOffer() {
        if (this.savedCard.isCardCoBranded() && MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().containsKey(SDKConstants.CO_BRANDED_OFFER_ENABLED)) {
            String str = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().get(SDKConstants.CO_BRANDED_OFFER_ENABLED);
            Objects.requireNonNull(str);
            if (str.equalsIgnoreCase("Y") && GTMLoader.getBoolean(SDKConstants.KEY_CO_BRANDED_OFFER_ENABLED, true)) {
                this.savedCardViewModel.offerAnimationVisibility.set(0);
            }
        }
    }

    private void setupCobrandedCardOfferText(boolean z10) {
        if (MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().containsKey(SDKConstants.CO_BRANDED_OFFER_ENABLED)) {
            String str = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().get(SDKConstants.CO_BRANDED_OFFER_ENABLED);
            Objects.requireNonNull(str);
            if (str.equalsIgnoreCase("Y") && GTMLoader.getBoolean(SDKConstants.KEY_CO_BRANDED_OFFER_ENABLED, true) && this.savedCard.isCardCoBranded()) {
                if (!z10) {
                    this.savedCardViewModel.offerAnimationVisibility.set(0);
                    this.saveCardLayoutBinding.tvCobrandedCardOffer.setVisibility(8);
                } else {
                    this.savedCardViewModel.offerAnimationVisibility.set(8);
                    this.saveCardLayoutBinding.tvCobrandedCardOffer.setVisibility(0);
                    this.saveCardLayoutBinding.tvCobrandedCardOffer.setText(R.string.pg_paytm_cobranded_card_promo_text);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCvvLayout() {
        if (this.savedCardViewModel.isCardShortcutFlow()) {
            return;
        }
        this.mode = "otp";
        if (this.mEmiDetailsModel == null || this.savedCard.getCardDetails().isCvvRequired() || !getCoftCardPaymentInfo()) {
            this.saveCardLayoutBinding.cvvLayout.setVisibility(0);
            setLeftRightMargin(28, this.saveCardLayoutBinding.cvvLayout);
        } else {
            this.saveCardLayoutBinding.cvvLayout.setVisibility(8);
            setCvvLessView();
        }
        if (this.savedCard.getChannelCode().equalsIgnoreCase("MAESTRO") || !this.savedCard.getCardDetails().isCvvRequired()) {
            this.saveCardLayoutBinding.cvvLayout.setVisibility(8);
        }
        if (!this.savedCard.isCardCoFT() || this.savedCard.isCoFTPaymentSupported()) {
            return;
        }
        this.saveCardLayoutBinding.cvvLayout.setVisibility(8);
        this.saveCardLayoutBinding.ltCvvDemo.setVisibility(8);
        this.saveCardLayoutBinding.tvCvvLessText.setVisibility(8);
        this.saveCardLayoutBinding.coFTNote.setVisibility(0);
    }

    private void showEmiAvailable() {
        if ((DirectPaymentBL.getInstance().isPGOverlayFlow() && DirectPaymentBL.getInstance().storeCashRedeemPointsAvailable() && TextUtils.isEmpty(DirectPaymentBL.getInstance().getHybridModeForInstrument(PayMethodType.EMI.name()))) || !this.savedCard.isEmiAvailable()) {
            hideEmiTags();
            return;
        }
        if (DirectPaymentBL.getInstance().isMultiItemEmiFlow()) {
            if (this.isEmiView) {
                hideEmiTags();
            } else {
                if (TextUtils.isEmpty(this.savedCard.getSubventionType())) {
                    this.saveCardLayoutBinding.tvEmiAvailableInfo.setText(this.context.getString(R.string.pg_emi_option));
                    this.saveCardLayoutBinding.tvEmiConvertText.setText(this.context.getString(R.string.pg_emi_option_available_checkbox));
                } else {
                    this.saveCardLayoutBinding.tvEmiAvailableInfo.setText(PaymentModeUtils.getEmiAvailableText(this.context, this.savedCard.getSubventionType()));
                    this.saveCardLayoutBinding.tvEmiConvertText.setText(PaymentModeUtils.getEmiAvailableCheckBoxText(this.context, this.savedCard.getSubventionType()));
                }
                showEmiTagForSelectionState();
            }
        } else if (this.isEmiView || this.saveCardLayoutBinding.lytEmiDetail.getRoot().getVisibility() == 0) {
            hideEmiTags();
        } else {
            showEmiTagForSelectionState();
            this.saveCardLayoutBinding.tvEmiAvailableInfo.setText(this.context.getString(R.string.pg_emi_option));
            this.saveCardLayoutBinding.tvEmiConvertText.setText(this.context.getString(R.string.pg_emi_option_available_checkbox));
        }
        RoboTextView roboTextView = this.saveCardLayoutBinding.tvEmiAvailableInfo;
        roboTextView.setContentDescription(SDKUtility.wordInAString(roboTextView.getText().toString(), "EMI"));
        SaveCardLayout2Binding saveCardLayout2Binding = this.saveCardLayoutBinding;
        saveCardLayout2Binding.lytEmiConvertStrip.setContentDescription(SDKUtility.wordInAString(saveCardLayout2Binding.tvEmiConvertText.getText().toString(), "EMI"));
    }

    private void showEmiTagForSelectionState() {
        if (!isSelected()) {
            this.saveCardLayoutBinding.tvEmiAvailableInfo.setVisibility(0);
            this.saveCardLayoutBinding.lytEmiConvertStrip.setVisibility(8);
            return;
        }
        this.saveCardLayoutBinding.tvEmiAvailableInfo.setVisibility(8);
        this.saveCardLayoutBinding.lytEmiConvertStrip.setVisibility(0);
        this.savedCardViewModel.setProceedBtnText(null);
        this.savedCardViewModel.updateProceedButtonState(false);
        showCvvLayout();
        fetchChargesAndOffer();
    }

    private void showHybridEmiErrorMessage() {
        String string;
        String string2;
        String channelName = this.savedCard.getChannelName();
        if (TextUtils.isEmpty(channelName)) {
            string = this.context.getString(R.string.pg_native_paytm_wallet_channel_error, "EMI");
            string2 = "";
        } else {
            string2 = this.context.getString(R.string.pg_native_channel_selected, channelName);
            string = this.context.getString(R.string.pg_native_paytm_wallet_channel_error, channelName);
        }
        ViewKeyboardUtils.showErrorInSnackBar(this.context, string2, string, true);
    }

    private void showRiskConvenienceFeeInfo() {
        RiskConvenienceFeeItem riskConvenienceFeeItem = DirectPaymentBL.getInstance().getRiskConvenienceFeeItem(getPayMode());
        AddMoneyFeeBottomSheet companion = AddMoneyFeeBottomSheet.INSTANCE.getInstance(riskConvenienceFeeItem.getFeePercent(), riskConvenienceFeeItem.getReason(), getPayMode());
        Context context = this.context;
        if (context instanceof AppCompatActivity) {
            try {
                UvR31Td uvR31TdRtsRj = ((AppCompatActivity) context).getSupportFragmentManager().rtsRj();
                uvR31TdRtsRj.ivfTYNl(companion, AddMoneyFeeBottomSheet.TAG);
                uvR31TdRtsRj.qLLw0g();
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
            companion.setCallbackListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showServerFailureAlert(VolleyError volleyError) {
        String string;
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.20
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        try {
            string = SDKUtility.getDebitCreditCardFailureReponse(new String(volleyError.networkResponse.data, "UTF-8"), this.context);
        } catch (Exception unused) {
            string = this.context.getResources().getString(R.string.pg_server_communication_failed);
        }
        Context context = this.context;
        DialogUtility.showDialog(context, context.getResources().getString(R.string.pg_unknown_error), string, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUpiConsentCheckbox() {
        if (!this.savedCardViewModel.isCardShortcutFlow() && "DEBIT_CARD".equalsIgnoreCase(this.savedCard.getCardDetails().getCardType())) {
            if (!this.savedCardViewModel.isToShowUpiConsent(this.savedCard.getIssuingBank()) || this.savedCardViewModel.isEmiEnabled) {
                hideUpiConsentCheckbox();
                if (PaymentCalcUtils.isUpiOverAllLimitExhaust()) {
                    return;
                }
                showUpiPayOption();
                return;
            }
            this.saveCardLayoutBinding.llUpiCheckbox.setVisibility(0);
            this.saveCardLayoutBinding.cbUpiCheckbox.setChecked(true);
            this.saveCardLayoutBinding.tvUpiCheckbox.setText(this.context.getString(R.string.pg_upi_consent_text, this.savedCard.getIssuingBankRegional() + " " + this.context.getString(R.string.pg_native_bank)));
        }
    }

    private void showUpiEncouragementStrip(boolean z10, String str) {
        Object obj = this.context;
        if (obj instanceof ActivityInteractor) {
            ((ActivityInteractor) obj).showUpiEncouragementStrip(true, this.savedCard.getIssuingBankRegional(), z10, str, new UpiEncouragementStripListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.4
                @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener
                public void onUpiPayOptionClicked() {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_ENCOURAGEMENT, SDKConstants.UPI_SAVED_DC_SELECTED, MerchantBL.getMerchantInstance().getOrderId(), (String) SavedCardView.this.savedCardViewModel.bankName.get(), MerchantBL.getMerchantInstance().getMid()));
                    SavedCardView.this.onUpiPayClick();
                }
            });
        }
    }

    private void showUpiPayOption() {
        this.vpaDetail = UpiUtils.isToShowUpiPayOption(this.savedCard.getIssuingBank(), this.context);
        setUpiEncouragementStripText(Boolean.FALSE, "");
        if (DirectPaymentBL.getInstance().isBankOffersAvailable() && this.vpaDetail != null && MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().containsKey(SDKConstants.KEY_UPI_ENCOURAGEMENT_OFFER_TEXT)) {
            String str = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().get(SDKConstants.KEY_UPI_ENCOURAGEMENT_OFFER_TEXT);
            Objects.requireNonNull(str);
            if (str.equalsIgnoreCase("Y")) {
                ApplyPromoResponse.PaymentOffer paymentOffer = ApiSession.getInstance().getPaymentOffer(UpiUtils.buildUpiPaymentOption(this.vpaDetail));
                if (OfferPromoUtils.isFetchedOfferValid(paymentOffer)) {
                    setUpiEncouragementStripText(Boolean.TRUE, paymentOffer.getPromotext());
                }
            }
        }
    }

    private void uncheckLastSavedCardEmi() {
        if (DirectPaymentBL.getInstance().getLastSelectedEmiSavedView() != null) {
            DirectPaymentBL.getInstance().getLastSelectedEmiSavedView().deselectView();
            DirectPaymentBL.getInstance().setLastSelectedEmiSavedView(null);
        }
        DirectPaymentBL.getInstance().setLastSelectedEmiSavedView(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterBroadCast(Context context) {
        try {
            aedbszp.MY3jR.aXYSYCVY(context).osx7Pl0E(this.broadcastReceiver);
        } catch (IllegalArgumentException e10) {
            LogUtility.e(TAG, "SavedCardView IllegalArgumentException: " + e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterOtherPaymentBroadCast(Context context) {
        try {
            aedbszp.MY3jR.aXYSYCVY(context).osx7Pl0E(this.otherPaymentOptionBroadcastReceiver);
        } catch (IllegalArgumentException e10) {
            LogUtility.e(TAG, "SavedCardView IllegalArgumentException: " + e10.getMessage());
        }
    }

    public void checkBoxChanged(CompoundButton compoundButton, boolean z10) {
        this.saveNewCard = z10;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        this.savedCardViewModel.clearChargesAndOffer();
        this.saveCardLayoutBinding.tvProceedDeductInfo.setVisibility(8);
        closeKeyboard();
        this.savedCardViewModel.setEmiEnabled(false);
        this.saveCardLayoutBinding.rbCheck.setChecked(false);
        setupCobrandedCardOfferText(false);
        if (!this.savedCard.getCardDetails().isCvvRequired() && GTMLoader.getBoolean(SDKConstants.PG_CVV_LESS_NEW_UI, false) && getCoftCardPaymentInfo()) {
            getCvvLessPaymentText();
        }
        this.saveCardLayoutBinding.ltCvvDemo.setVisibility(8);
        checkForDownTime();
        this.isDefaultSelect = false;
        this.saveCardLayoutBinding.lytEmiDetail.getRoot().setVisibility(8);
        this.saveCardLayoutBinding.etCvv.setText("");
        if (this.saveCardLayoutBinding.lytEmiDetail.getRoot().getVisibility() == 0) {
            this.saveCardLayoutBinding.lytEmiDetail.getRoot().setVisibility(8);
        }
        updateEmiEligibility();
        this.saveCardLayoutBinding.cvvLayout.setVisibility(8);
        this.saveCardLayoutBinding.tvPromoMessage.setVisibility(8);
        this.prevEmiSelectedPosition = -1;
        this.savedCardViewModel.setSelected(false);
        this.savedCardViewModel.updateCoFTView();
        this.savedCardViewModel.updateBioAuthVisibility();
        this.saveCardLayoutBinding.cbCoFTConsent.setChecked(isPreTickConsent());
        setSelected(false);
        handleCFVisibility();
        hideUpiConsentCheckbox();
        hideUpiPayOption();
        this.shouldCloseOpenedCardViewFromEmiView = true;
        this.currentEmiPlanId = null;
    }

    public void deselectView() {
        setSelected(false);
        handleCFVisibility();
        closeView();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        SavedCardViewModel savedCardViewModel = this.savedCardViewModel;
        Double d10 = savedCardViewModel.multiEmiNetAmount;
        if (d10 != null) {
            savedCardViewModel.updateProceedButtonEmiAmount(true, d10.doubleValue());
        } else {
            savedCardViewModel.updateProceedButtonState(true);
        }
    }

    public void disableView(boolean z10) {
        setDisabled(true);
        if (z10) {
            this.saveCardLayoutBinding.textViewError.setVisibility(0);
        }
        this.saveCardLayoutBinding.rbCheck.setChecked(false);
        setupCobrandedCardOfferText(false);
        this.saveCardLayoutBinding.cvvLayout.setVisibility(8);
        this.saveCardLayoutBinding.savedTopLayout.setClickable(false);
        this.saveCardLayoutBinding.savedTopLayout.setAlpha(0.4f);
        this.saveCardLayoutBinding.bankLogoContainerSavedCard.setAlpha(0.4f);
        this.savedCardViewModel.updateProceedButtonState(true);
        this.savedCardViewModel.setDisable(true);
        setupCobrandedCardOfferText(false);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        SavedCardViewModel savedCardViewModel = this.savedCardViewModel;
        Double d10 = savedCardViewModel.multiEmiNetAmount;
        if (d10 != null) {
            savedCardViewModel.updateProceedButtonEmiAmount(false, d10.doubleValue());
        } else {
            savedCardViewModel.updateProceedButtonState(false);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.SavedCardClickListener
    public String getCardHash() {
        return this.savedCard.getCardDetails().getCardHash();
    }

    public String getCardType() {
        SavedInstruments savedInstruments = this.savedCard;
        return (savedInstruments == null || TextUtils.isEmpty(savedInstruments.getChannelCode())) ? "" : this.savedCard.getChannelCode();
    }

    public String getFirstSixDigit() {
        SavedInstruments savedInstruments = this.savedCard;
        return (savedInstruments == null || savedInstruments.getCardDetails() == null || TextUtils.isEmpty(this.savedCard.getCardDetails().getFirstSixDigit())) ? "" : this.savedCard.getCardDetails().getFirstSixDigit();
    }

    public String getLastFourDigit() {
        SavedInstruments savedInstruments = this.savedCard;
        return (savedInstruments == null || savedInstruments.getCardDetails() == null || TextUtils.isEmpty(this.savedCard.getCardDetails().getLastFourDigit())) ? "" : this.savedCard.getCardDetails().getLastFourDigit();
    }

    public String getPayMode() {
        return this.isCreditCardLayout ? PayMethodType.CREDIT_CARD.name() : PayMethodType.DEBIT_CARD.name();
    }

    public String getPromoCode() {
        String str = this.savedCardViewModel.promoCode;
        return str == null ? "" : str;
    }

    public PaytmBaseView getSavedCardView() {
        SaveCardLayout2Binding saveCardLayout2Binding = (SaveCardLayout2Binding) W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.save_card_layout_2, null, false);
        this.saveCardLayoutBinding = saveCardLayout2Binding;
        this.emiDetailView = saveCardLayout2Binding.lytEmiDetail.emiDetails;
        this.isCreditCardLayout = this.savedCard.getCardDetails().getCardType().contains("CREDIT_CARD");
        SavedCardViewModel savedCardViewModel = new SavedCardViewModel(this.context, this.savedCard.getCardDetails().getLastFourDigit(), this.savedCard.getBankNameRegional(), this.savedCard.getIconUrl(), this.savedCard, this.isEmiView, this);
        this.savedCardViewModel = savedCardViewModel;
        this.saveCardLayoutBinding.setSaveCardModel(savedCardViewModel);
        this.view = this.saveCardLayoutBinding.getRoot();
        SavedCardViewModel savedCardViewModel2 = this.savedCardViewModel;
        if (savedCardViewModel2.isEmiView || savedCardViewModel2.isEmiEnabled) {
            initializeChargesAndOfferDetailView(this.saveCardLayoutBinding.llChangesAndOfferDetail);
        } else {
            initializeChargesAndOfferDetailView(this.saveCardLayoutBinding.llChangesAndOfferDetail, savedCardViewModel2.getChangesAndOfferDataListener(), ViewKeyboardUtils.getChargesAndOfferBottomView());
        }
        setPaySecurelyText();
        if (this.isEmiView) {
            this.savedCardViewModel.setProceedBtnText(this.context.getString(R.string.pg_select_emi_plan));
            this.savedCardViewModel.updateProceedButtonState(false);
            this.emiDetailView.getCross().setVisibility(8);
        } else {
            this.emiDetailView.getCross().setVisibility(0);
        }
        if (PaymentCalcUtils.isRiskConvFeeApplicable(getCardHash())) {
            OfferPromoUtils.handlePromotionVisibility(this.saveCardLayoutBinding.tvPromotion, 8, getCardHash());
        } else {
            OfferPromoUtils.handlePromotionVisibility(this.saveCardLayoutBinding.tvPromotion, 0, getCardHash());
        }
        this.emiDetailView.getCross().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SavedCardView.this.saveCardLayoutBinding.lytEmiDetail.getRoot().setVisibility(8);
                SavedCardView.this.updateEmiEligibility();
                SavedCardView.this.emiDetailView.hideDetail();
                SavedCardView.this.savedCardViewModel.setEmiEnabled(false);
                SavedCardView.this.showUpiConsentCheckbox();
                SavedCardView.this.prevEmiSelectedPosition = -1;
                SavedCardView.this.currentEmiSubventionSelectedPosition = -1;
                SavedCardView.this.mEmiDetailsModel = null;
                SavedCardView.this.emiPlanData = null;
                SavedCardView.this.showCvvLayout();
                SavedCardView.this.fetchChargesAndOffer();
            }
        });
        this.saveCardLayoutBinding.tvCoFTCheckbox.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SavedCardView.this.saveCardLayoutBinding.cbCoFTConsent.setChecked(!SavedCardView.this.saveCardLayoutBinding.cbCoFTConsent.isChecked());
                SavedCardView savedCardView = SavedCardView.this;
                savedCardView.setPriTickCOFTConsent(!savedCardView.saveCardLayoutBinding.cbCoFTConsent.isChecked());
                if (SavedCardView.this.saveCardLayoutBinding.cbCoFTConsent.isChecked()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CHECKOUT_SCREEN, SDKConstants.GA_COFT_CHECKOUT_EXISTING_TOKENIZED_CARD, "paynow_autoticked_consent_unselected"));
                }
            }
        });
        this.saveCardLayoutBinding.cbCoFTConsent.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                SavedCardView.this.setPriTickCOFTConsent(z10);
                if (z10) {
                    return;
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CHECKOUT_SCREEN, SDKConstants.GA_COFT_CHECKOUT_EXISTING_TOKENIZED_CARD, "paynow_autoticked_consent_unselected"));
            }
        });
        this.saveCardLayoutBinding.coFTKnowMore.setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.8
            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View view) {
                CoFTConsentBottomSheet.getInstance(Boolean.FALSE, SavedCardView.this.savedCard.getChannelName(), null).show(((AppCompatActivity) ((PaytmBaseView) SavedCardView.this).context).getSupportFragmentManager(), CoFTConsentBottomSheet.class.getSimpleName());
            }
        });
        this.saveCardLayoutBinding.bioAuthKnowMore.setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.9
            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View view) {
                BiometricManagerUtil.showBioAuthKnowMoreSheet(((PaytmBaseView) SavedCardView.this).context);
            }
        });
        this.saveCardLayoutBinding.lytEmiConvertStrip.setOnClickListener(new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.10
            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View view) {
                SavedCardView.this.openEmiFlowForSavedCard();
            }
        });
        this.saveCardLayoutBinding.getRoot().setTag(this.savedCard);
        if (this.isEmiView) {
            hideEmiTags();
        }
        updateEmiEligibility();
        VVpVRy.zPJpxWz(this.context).pIeOLUO0(Integer.valueOf(CardEmiUtils.getCardImage(this.savedCard.getChannelCode()))).oFBLnx7(this.saveCardLayoutBinding.ivSavedCard);
        this.saveCardLayoutBinding.savedTopLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SavedCardView.this.savedCardSelected();
            }
        });
        this.view = this.saveCardLayoutBinding.getRoot();
        registerBroadcast();
        if (this.savedCard.getCardTypeRegional() != null) {
            this.saveCardLayoutBinding.rbCardType.setText(this.savedCard.getCardTypeRegional());
        }
        ImageLoaderHelper.with(this.context).load(this.savedCard.getbankLogoUrl()).error(NetworkUrlUtils.generateUrlForSavedInstruments(this.savedCard.getIssuingBank())).placeholder(Integer.valueOf(R.drawable.ic_bank_default_icon)).into(this.saveCardLayoutBinding.ivBankIconSavedCard);
        handleCFVisibility();
        if (this.savedCardViewModel.isLimitExhaust()) {
            disableView(false);
            this.saveCardLayoutBinding.tvLimitExhaust.setVisibility(0);
        }
        checkForDownTime();
        if (!this.savedCard.getCardDetails().isCvvRequired() && GTMLoader.getBoolean(SDKConstants.PG_CVV_LESS_NEW_UI, false) && getCoftCardPaymentInfo()) {
            getCvvLessPaymentText();
        }
        setupCobrandedCardOffer();
        String amountDeductionInfo = SDKUtility.setAmountDeductionInfo(this.context);
        if (amountDeductionInfo != null) {
            this.saveCardLayoutBinding.tvProceedDeductInfo.setText(amountDeductionInfo);
        }
        attachLastUsedBadgeOverflowCheck();
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public Object getVerifyResponseModel() {
        return this.savedCardViewModel.getVerifyResponseModel();
    }

    public VpaBankAccountDetail getVpaDetail() {
        return this.vpaDetail;
    }

    public void handleCFVisibility() {
        if (!DirectPaymentBL.getInstance().isAddMoney() || !GTMLoader.getString(SDKConstants.CF_LABEL_WV_GTM).contains(this.savedCardViewModel.getPaymentMode()) || DirectPaymentBL.getInstance().isSubsCriptionFlow() || isSelected() || !PaymentCalcUtils.isRiskConvFeeApplicable(this.savedCard.getCardDetails().getCardHash())) {
            this.saveCardLayoutBinding.tvGeneralPayModeInfo.setVisibility(8);
        } else {
            this.saveCardLayoutBinding.tvGeneralPayModeInfo.setText(this.context.getString(R.string.pg_add_money_net_banking_cf_applicable));
            this.saveCardLayoutBinding.tvGeneralPayModeInfo.setVisibility(0);
        }
    }

    public boolean isCreditCardLayout() {
        return this.isCreditCardLayout;
    }

    public boolean isTenureSelected() {
        return this.mEmiDetailsModel != null;
    }

    public void makeUpiPushPayment(String str, String str2, String str3, String str4) {
        if ((DirectPaymentBL.getInstance().getPaytmBaseView() instanceof SavedCardView) && this.savedCardViewModel.isSelected()) {
            this.savedCardViewModel.callMtCommonPayApi(this.vpaDetail, str2, str, str3, false);
        }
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

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.AddMoneyFeeBottomSheet.AddMoneyBottomSheetListener
    public void onAddMoneyProceedClicked() {
        proceedClicked(false, new TransactionProcessor(this.context, this));
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onDestroy() {
        super.onDestroy();
        if (this.isEmiView) {
            this.savedCardViewModel.clearChargesAndOffer();
        }
        this.savedCardViewModel.setProceedBtnText(null);
        this.savedCardViewModel.updateProceedButtonState(false);
        if (this.context != null) {
            unRegisterBroadcast();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onPause() {
        super.onPause();
        unRegisterBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        if (this.skipClick) {
            return;
        }
        if (!this.savedCardViewModel.isCardShortcutFlow()) {
            proceedClicked(true, proceedButtonInfo.getTransactionProcessor());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(SDKConstants.LAST_FOUR, this.savedCard.getCardDetails().getLastFourDigit());
        bundle.putString(SDKConstants.CHANNEL_CODE, this.savedCard.getChannelCode());
        bundle.putString(SDKConstants.CARD_LENGTH, this.savedCard.getCnMax().toString());
        bundle.putString(SDKConstants.ISSUING_BANK, this.savedCard.getIssuingBank());
        ((InstrumentActivity) this.context).getSupportFragmentManager().rtsRj().eLbhX59K(R.id.fl_grid_bottomsheet, GridSelectedBottomSheet.newInstance(DebitCreditCreditCardsView.class.getSimpleName(), this.context.getString(R.string.pg_debit_and_credit), bundle), GridSelectedBottomSheet.class.getSimpleName()).qLLw0g();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onResume() {
        super.onResume();
        registerBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        PaymentModeUtils.updatePaymentOptionChangedHashmap(this, SDKConstants.GA_KEY_SAVED_CARDS);
        this.isLayoutManuallyClicked = false;
        this.isDefaultSelect = z10;
        savedCardSelected();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        setPaySecurelyText();
        this.savedCardViewModel.invalidatePaymentIntent();
        updateEmiEligibility();
        showUpiConsentCheckbox();
        this.saveCardLayoutBinding.lytEmiDetail.getRoot().setVisibility(8);
        this.mEmiDetailsModel = null;
        this.emiPlanData = null;
        this.currentEmiSubventionSelectedPosition = -1;
        this.currentEmiPlanId = null;
        this.savedCardViewModel.setEmiEnabled(false);
        this.prevEmiSelectedPosition = -1;
        this.fetchPlanResponse = null;
        this.savedCardViewModel.updateCoFTView();
        this.savedCardViewModel.updateBioAuthVisibility();
        hideCvvLessKnowMoreIfBioAuthVisible();
        this.saveCardLayoutBinding.cbCoFTConsent.setChecked(isPreTickConsent());
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void registerBroadcast() {
        if (this.context == null || this.isRegistered) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.UNREGISTER_BROADCAST);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).eLbhX59K(this.broadcastReceiver, intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction(SDKConstants.OTHER_PAYMENT_OPTION_CLICKED);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).eLbhX59K(this.otherPaymentOptionBroadcastReceiver, intentFilter2);
        Context context = this.context;
        if (context != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.receiverRegistering = context.registerReceiver(this.networkConnectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null, 4);
            } else {
                context.registerReceiver(this.networkConnectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null);
            }
        }
        super.registerBroadcast();
    }

    public void selectView() {
        savedCardSelected(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.SavedCardClickListener
    public void sendBulkOfferEvent() {
        String str;
        if (SDKUtility.isAppInvokeFlow()) {
            String str2 = this.savedCard.getIssuingBank() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + this.savedCard.getChannelCode();
            if (this.isCreditCardLayout) {
                str = "Credit Card-" + str2;
            } else {
                str = "Debit Card-" + str2;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_BULK_OFFERS, str));
        }
    }

    public void setEmiChannelInfo(EmiDetailsModel emiDetailsModel, boolean z10) {
        this.mEmiDetailsModel = emiDetailsModel;
        SavedCardViewModel savedCardViewModel = this.savedCardViewModel;
        savedCardViewModel.isEmiEnabled = true;
        this.shouldCloseOpenedCardViewFromEmiView = false;
        savedCardViewModel.isCardSelected = true;
        hideUpiConsentCheckbox();
        this.savedCardViewModel.setPaySecurelyText(emiDetailsModel.getPayableAmount());
    }

    public void setEmiConvenienceFee(double d10) {
        SavedCardViewModel savedCardViewModel = this.savedCardViewModel;
        if (savedCardViewModel != null) {
            savedCardViewModel.setConvenienceFeeOfEmi(d10);
        }
    }

    public void setEmiNewCardListener(EMINewCardAddedListener eMINewCardAddedListener) {
        this.emiNewCardListener = eMINewCardAddedListener;
    }

    public void setOnConvertEmiClickListener(OnConvertEmiClickListener onConvertEmiClickListener) {
        this.onConvertEmiClickListener = onConvertEmiClickListener;
    }

    @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.SavedCardClickListener
    public void showAnimation(boolean z10) {
        if (z10 || !PaytmBaseView.isOnceClicked) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.19
            @Override // java.lang.Runnable
            public void run() {
                ObjectAnimator.ofInt(((PaytmBaseView) SavedCardView.this).instruments.getScrollView(), "scrollY", (int) SavedCardView.this.getView().getY()).setDuration(500L).start();
            }
        }, 1000L);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void unRegisterBroadcast() {
        try {
            super.unRegisterBroadcast();
            Context context = this.context;
            if (context != null) {
                unregisterBroadCast(context);
                this.context.unregisterReceiver(this.networkConnectivityReceiver);
            }
        } catch (Exception e10) {
            LogUtility.e(TAG, "SavedCardView Exception: " + e10.getMessage());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.SavedCardClickListener
    public void updateEmiEligibility() {
        if (this.savedCard.getMaxAmount() == null || this.savedCard.getMinAmount() == null) {
            this.saveCardLayoutBinding.tvGeneralPayModeInfo.setVisibility(8);
            hideEmiTags();
            return;
        }
        double d10 = Double.parseDouble(this.savedCard.getMinAmount().getValue());
        double d11 = Double.parseDouble(this.savedCard.getMaxAmount().getValue());
        if (this.isEmiView && !PaymentModeUtils.isEmiOptionToBeShown(this.savedCardViewModel.getPaymentOffer(), Double.valueOf(this.savedCardViewModel.getInstrumentConvenienceFee()), d10, d11)) {
            disableView(true);
            return;
        }
        if (this.isEmiView || !this.savedCard.isEmiAvailable()) {
            enableView();
        } else if (PaymentModeUtils.isEmiOptionToBeShown(this.savedCardViewModel.getPaymentOffer(), Double.valueOf(this.savedCardViewModel.getInstrumentConvenienceFee()), d10, d11)) {
            showEmiAvailable();
        } else {
            hideEmiTags();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onUpiPayClick() {
        if (DeviceInfoUtils.isPaytmApp(this.context) && PaymentModeUtils.isUpiPushEnabled() && this.vpaDetail != null) {
            if (!DirectPaymentBL.getInstance().isBankOffersAvailable() && !ConvenienceFeeController.getInstance().isConvenienceFeeEnabled()) {
                this.savedCardViewModel.startUpiPush(this.context, this.vpaDetail, "push", String.valueOf(PaymentCalcUtils.getDiffAmount()), false, new TransactionProcessor(this.context, this));
            } else if (this.context instanceof UpiEncouragementListener) {
                Intent intent = new Intent();
                intent.setAction(npHpAFFKC.MDRasD);
                aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
                ((UpiEncouragementListener) this.context).autoSelectUpiPushView(this.vpaDetail.getPgBankCode());
            }
        }
    }

    private void savedCardSelected(boolean z10) {
        if (isSelected()) {
            return;
        }
        if (SDKUtility.isSubscriptionAmountDeductionInfoApplicable()) {
            this.saveCardLayoutBinding.tvProceedDeductInfo.setVisibility(0);
        }
        if (this.isEmiView && !z10) {
            Intent intent = new Intent();
            intent.setAction(SAVED_CARD_SELECTED);
            aedbszp.MY3jR.aXYSYCVY(this.context).zDWsfFRp(intent);
        }
        if (DirectPaymentBL.getInstance().lastInsufficuentAmountError != null) {
            DirectPaymentBL.getInstance().lastInsufficuentAmountError.set("");
        }
        if (!this.isEmiView) {
            DirectPaymentBL.getInstance().closeOpnedView();
            DirectPaymentBL.getInstance().setPaytmBaseView(this);
        }
        EmiDetailsModel emiDetailsModel = this.mEmiDetailsModel;
        boolean zIsItemBasedOffer = emiDetailsModel != null ? emiDetailsModel.isItemBasedOffer() : false;
        if (DirectPaymentBL.getInstance().isLinkEMIFlow() || (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() != null)) {
            this.emiDetailView.setEmiDetails(null, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiTotalAmount(), DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiAmount(), DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiCashback(), CJRNetworkConstants.LOCATION_DEFAULT_VALUE, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getAdditionalCashback(), null, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiMonths(), DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiInterestRate(), false, Double.valueOf(0.0d), Double.valueOf(0.0d), null, EMIDetailView.PlanType.LINK, zIsItemBasedOffer);
            this.emiDetailView.showDetail();
            this.saveCardLayoutBinding.lytEmiDetail.getRoot().setVisibility(0);
        }
        setSelected(true);
        if (!this.isEmiView) {
            setPaySecurelyText();
        }
        this.savedCardViewModel.setSelected(true);
        this.savedCard.getDisplayName();
        checkForDownTime();
        this.savedCardViewModel.updateCoFTView();
        this.savedCardViewModel.updateBioAuthVisibility();
        hideCvvLessKnowMoreIfBioAuthVisible();
        boolean zIsPreTickConsent = isPreTickConsent();
        this.saveCardLayoutBinding.cbCoFTConsent.setChecked(zIsPreTickConsent);
        if (zIsPreTickConsent) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CHECKOUT_SCREEN, SDKConstants.GA_COFT_CHECKOUT_EXISTING_TOKENIZED_CARD, "paynow_autoticked_consent_preselected"));
        }
        if (SDKUtility.isAppInvokeFlow()) {
            String str = this.isCreditCardLayout ? SDKConstants.AI_KEY_SAVED_CC : SDKConstants.AI_KEY_SAVED_DC;
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_CLICKED, str, "YES"));
            if ("ADDANDPAY".equals(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_ADDANDPAY_CLICKED, str));
            }
        }
        if (!this.isEmiView) {
            fetchChargesAndOffer();
        }
        if (this.isLayoutManuallyClicked) {
            PayUtility.sendDefaultPaymodeGAEvent();
            PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
            PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
        }
        this.isLayoutManuallyClicked = true;
        SavedInstruments savedInstruments = this.savedCard;
        if (savedInstruments != null && savedInstruments.getIsDisabled() != null && this.savedCard.getIsDisabled().getStatus()) {
            DialogUtility.showErrorInstrumentDialog(this.context.getResources().getString(R.string.pg_your_card_is_blocked), this.savedCard.getIsDisabled().getMsgRegional(), this.context);
            this.saveCardLayoutBinding.rbCheck.setChecked(false);
            setupCobrandedCardOfferText(false);
            return;
        }
        if (DirectPaymentBL.getInstance().getSelectedInstrument() != null && DirectPaymentBL.getInstance().getSelectedInstrument().getBaseViewModel() != null) {
            DirectPaymentBL.getInstance().getSelectedInstrument().getBaseViewModel().deselectView();
        }
        this.saveCardLayoutBinding.rbCheck.setChecked(true);
        setupCobrandedCardOfferText(true);
        this.saveCardLayoutBinding.rbCardType.setTag(this.savedCard);
        if (!this.isEmiView && this.savedCard.isEmiAvailable() && this.savedCardViewModel.isChargesAndOfferFetched) {
            updateEmiEligibility();
        }
        this.savedCardViewModel.setEmiEnabled(false);
        if (!this.isEmiView) {
            showCvvLayout();
        }
        showCvvLayout();
        this.saveCardLayoutBinding.tvUpiCheckbox.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SavedCardView.this.saveCardLayoutBinding.cbUpiCheckbox.setChecked(!SavedCardView.this.saveCardLayoutBinding.cbUpiCheckbox.isChecked());
            }
        });
        this.lastRadioChecked = this.saveCardLayoutBinding;
        SavedInstruments savedInstruments2 = this.savedCard;
        if (savedInstruments2 != null && savedInstruments2.getCardDetails() != null && !TextUtils.isEmpty(this.savedCard.getCardDetails().getCvvLength())) {
            this.saveCardLayoutBinding.etCvv.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Integer.parseInt(this.savedCard.getCardDetails().getCvvLength()))});
        }
        this.saveCardLayoutBinding.etCvv.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.15
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                SavedCardView savedCardView = SavedCardView.this;
                savedCardView.makeCvvErrorMessageNormal(savedCardView.saveCardLayoutBinding);
                if (SavedCardView.this.savedCard == null || SavedCardView.this.savedCard.getCardDetails() == null || TextUtils.isEmpty(SavedCardView.this.savedCard.getCardDetails().getCvvLength())) {
                    if (editable.toString().trim().length() == 3) {
                        ViewKeyboardUtils.hideKeyboard(SavedCardView.this.saveCardLayoutBinding.etCvv, ((PaytmBaseView) SavedCardView.this).context);
                    }
                } else if (editable.toString().trim().length() == Integer.parseInt(SavedCardView.this.savedCard.getCardDetails().getCvvLength())) {
                    ViewKeyboardUtils.hideKeyboard(SavedCardView.this.saveCardLayoutBinding.etCvv, ((PaytmBaseView) SavedCardView.this).context);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        });
        if (this.saveCardLayoutBinding.cvvLayout.getVisibility() != 0) {
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView.16
                @Override // java.lang.Runnable
                public void run() {
                    ViewKeyboardUtils.hideKeyboard(SavedCardView.this.saveCardLayoutBinding.etCvv, ((PaytmBaseView) SavedCardView.this).context);
                }
            }, 200L);
        }
        this.bankCode = this.savedCard.getIssuingBank();
        checkForScrollTo(this.saveCardLayoutBinding.getRoot());
        PaytmBaseView.isOnceClicked = true;
        if (this.isEmiView) {
            return;
        }
        hitPromoCodeApiForSavedCard(this.saveCardLayoutBinding, this.savedCard.getCardDetails().getCardId(), this.savedCard.getCardDetails().getCardType().equalsIgnoreCase("CREDIT_CARD"));
        showUpiConsentCheckbox();
        updateEmiEligibility();
        if (this.savedCard.getCardDetails().isCvvRequired() || !getCoftCardPaymentInfo()) {
            return;
        }
        setCvvLessView();
    }

    @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.SavedCardClickListener
    public void closeKeyboard() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.SavedCardClickListener
    public void changeArrowIcon(boolean z10) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.SavedCardClickListener
    public void changeRemainingAmt(String str) {
    }
}
