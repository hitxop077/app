package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.B7egvu;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.VaiTyLF;
import com.paytm.network.utils.CJRNetworkConstants;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Objects;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.HealthType;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SharedPreferenceWrapper;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.CardHelper;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.DownTimeBankInfo;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.DebitCreditCardLayoutBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.DebitCreditCardViewModel;
import net.one97.paytm.nativesdk.instruments.emi.listeners.EMINewCardAddedListener;
import net.one97.paytm.nativesdk.instruments.emi.listeners.NewCardCommunicator;
import net.one97.paytm.nativesdk.instruments.emi.view.EMIDetailView;
import net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.listeners.UpiEncouragementListener;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class DebitCreditCreditCardsView extends PGBaseView implements DebitCreditCardListener, AddMoneyFeeBottomSheet.AddMoneyBottomSheetListener {
    private static final String PAYTM = "Paytm";
    private static final String TAG = "DebitCreditCreditCardsView";
    private BroadcastReceiver broadcastReceiver;
    private CardHelper cardHelper;
    private Bundle cardShortcutBundle;
    private String cardType;
    private CoFTConsentPopUpSheet coFTConsentPopUpSheet;
    private boolean creditCard;
    private DebitCreditCardLayoutBinding debitCreditCardLayoutBinding;
    private DebitCreditCardViewModel debitCreditCardViewModel;
    private String debitCreditHeader;
    private BankData emiBankData;
    private EMIDetailView emiDetailView;
    private Boolean isCardShortcutFlow;
    private boolean isEmiView;
    private Q5YIo mImplViewModel;
    private BroadcastReceiver networkConnectivityReceiver;
    private NewCardCommunicator newCardCommunicator;
    private PaymentOffer offer;
    private ProgressDialog progressDialog;
    private Intent receiverRegistering;
    public boolean shouldCloseOpenedCardViewFromEmiView;
    private boolean viewCreatedFirstTime;
    private VpaBankAccountDetail vpaDetail;

    public DebitCreditCreditCardsView(Context context, boolean z10, boolean z11, Instruments instruments, BankData bankData) {
        super(instruments, context);
        this.shouldCloseOpenedCardViewFromEmiView = true;
        this.cardShortcutBundle = null;
        this.isCardShortcutFlow = Boolean.FALSE;
        this.viewCreatedFirstTime = false;
        this.newCardCommunicator = null;
        this.networkConnectivityReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if ("android.net.conn.CONNECTIVITY_CHANGE".equalsIgnoreCase(intent.getAction())) {
                    if (DebitCreditCreditCardsView.this.receiverRegistering != null) {
                        DebitCreditCreditCardsView.this.receiverRegistering = null;
                    } else {
                        if (!NetworkUrlUtils.isNetworkAvailable(context2) || DebitCreditCreditCardsView.this.debitCreditCardViewModel == null) {
                            return;
                        }
                        DebitCreditCreditCardsView.this.debitCreditCardViewModel.fetchCardDetails();
                    }
                }
            }
        };
        this.broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (SDKConstants.UNREGISTER_BROADCAST.equalsIgnoreCase(intent.getAction())) {
                    DebitCreditCreditCardsView.this.unregisterBroadCast(context2);
                }
            }
        };
        this.context = context;
        this.creditCard = z10;
        this.cardType = z10 ? "CREDIT_CARD" : "DEBIT_CARD";
        this.isEmiView = z11;
        ProgressDialog progressDialogCreateProgressDialog = DialogUtility.createProgressDialog(context);
        this.progressDialog = progressDialogCreateProgressDialog;
        progressDialogCreateProgressDialog.setTitle(context.getResources().getString(R.string.pg_please_wait));
        this.emiBankData = bankData;
        BroadcastReceiver broadcastReceiver = this.broadcastReceiver;
        if (broadcastReceiver != null) {
            registerReciever(context, broadcastReceiver);
            if (this.isEmiView) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(SDKConstants.EMI_REFRESH_FILTER);
                intentFilter.addAction(SavedCardView.SAVED_CARD_SELECTED);
                if (Build.VERSION.SDK_INT >= 26) {
                    context.registerReceiver(this.broadcastReceiver, intentFilter, SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null, 4);
                } else {
                    context.registerReceiver(this.broadcastReceiver, intentFilter, SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.receiverRegistering = context.registerReceiver(this.networkConnectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null, 4);
        } else {
            this.receiverRegistering = context.registerReceiver(this.networkConnectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null);
        }
        String amountDeductionInfo = SDKUtility.setAmountDeductionInfo(context);
        if (amountDeductionInfo != null) {
            this.debitCreditCardLayoutBinding.tvProceedDeductInfo.setText(amountDeductionInfo);
        }
    }

    private void enableWallet() {
        try {
            Intent intent = new Intent();
            intent.setAction(SDKConstants.ENABLE_WALLET_UPI_COLLECT);
            aedbszp.MY3jR.aXYSYCVY(this.context).zDWsfFRp(intent);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideUpiConsentCheckbox() {
        this.debitCreditCardViewModel.upiCheckboxVisibility.set(8);
        this.debitCreditCardLayoutBinding.cbUpiCheckbox.setChecked(false);
        this.debitCreditCardViewModel.upiConsentChecked.set(false);
    }

    private void hideUpiPayOption() {
        this.debitCreditCardViewModel.upiPayOptionVisibility.set(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpiEncouragementStripText$0() {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_ENCOURAGEMENT, SDKConstants.UPI_NEW_DC_ADDED, MerchantBL.getMerchantInstance().getOrderId(), this.debitCreditCardViewModel.bankName, MerchantBL.getMerchantInstance().getMid()));
        onUpiPayClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpiEncouragementStripText$1() {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_ENCOURAGEMENT, SDKConstants.UPI_NEW_DC_ADDED, MerchantBL.getMerchantInstance().getOrderId(), this.debitCreditCardViewModel.bankName, MerchantBL.getMerchantInstance().getMid()));
        onUpiPayClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDebitCreditCardViewSelected() {
        if (!this.isEmiView) {
            DirectPaymentBL.getInstance().closeOpnedView();
        }
        if (DirectPaymentBL.getInstance().isCoftCardBSFlow()) {
            removeHeaderLayout();
            DirectPaymentBL.getInstance().setCoftCardBSFlow(false);
        }
        setSelected(true);
        if (SDKUtility.isSubscriptionAmountDeductionInfoApplicable()) {
            this.debitCreditCardLayoutBinding.tvProceedDeductInfo.setVisibility(0);
        }
        this.debitCreditCardViewModel.setSelected(true);
        selectedView();
        if (this.debitCreditCardLayoutBinding.ivOptionItemLogo.getVisibility() == 0) {
            this.debitCreditCardLayoutBinding.llSublogo.setVisibility(8);
        }
        this.debitCreditCardLayoutBinding.cardViewInnerLayout.setVisibility(0);
        changeArrowIcon(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onKnowMoreClicked() {
        CoFTConsentPopUpSheet coFTConsentPopUpSheet = CoFTConsentPopUpSheet.getInstance(true, new CoFTConsentPopUpSheet.ICoFTConsentPopUp() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.19
            @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentPopUpSheet.ICoFTConsentPopUp
            public void acceptProceedToPay() {
            }

            @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentPopUpSheet.ICoFTConsentPopUp
            public void doItLater() {
            }
        });
        this.coFTConsentPopUpSheet = coFTConsentPopUpSheet;
        coFTConsentPopUpSheet.show(((AppCompatActivity) this.context).getSupportFragmentManager(), CoFTConsentPopUpSheet.class.getSimpleName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onUpiPayClick() {
        if (DeviceInfoUtils.isPaytmApp(this.context) && PaymentModeUtils.isUpiPushEnabled() && this.vpaDetail != null) {
            if (!DirectPaymentBL.getInstance().isBankOffersAvailable() && !ConvenienceFeeController.getInstance().isConvenienceFeeEnabled()) {
                this.debitCreditCardViewModel.startUpiPush(this.context, this.vpaDetail, "push", String.valueOf(PaymentCalcUtils.getDiffAmount()), false, new TransactionProcessor(this.context, this));
                return;
            }
            if (this.context instanceof UpiEncouragementListener) {
                Intent intent = new Intent();
                intent.setAction(SDKConstants.CLOSE_BOTTOMSHEET);
                intent.putExtra(SDKConstants.UPI_ENCOURAGEMENT_STRIP_SELECTION, true);
                aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
                ((UpiEncouragementListener) this.context).autoSelectUpiPushView(this.vpaDetail.getPgBankCode());
            }
        }
    }

    private void removeHeaderLayout() {
        this.debitCreditCardLayoutBinding.ivOptionItemLogo.setVisibility(8);
        this.debitCreditCardLayoutBinding.tvOptionItemPrimaryInfo.setVisibility(8);
        this.debitCreditCardLayoutBinding.tvGeneralPayModeInfo.setVisibility(8);
        this.debitCreditCardLayoutBinding.ivRightArrow.setVisibility(8);
        this.debitCreditCardLayoutBinding.llSublogo.setVisibility(8);
        this.debitCreditCardLayoutBinding.cardViewOuterLayout.setPadding(0, 0, 0, 0);
    }

    private void selectedView() {
        if (!this.isEmiView) {
            DirectPaymentBL.getInstance().setPaytmBaseView(this);
        }
        PaytmBaseView.isOnceClicked = true;
        checkForScrollTo(this.debitCreditCardLayoutBinding.getRoot());
    }

    private void setTitleText() {
        if (PaymentCalcUtils.isHybridCase()) {
            this.context.getString(R.string.pg_pay_remaining_amount, AmountFormatUtils.priceWithDecimal(PaymentCalcUtils.getDiffAmount()));
            return;
        }
        if (this.isEmiView) {
            this.context.getString(R.string.pg_new_card_title_emi_view_new);
            return;
        }
        if (this.isCardShortcutFlow.booleanValue()) {
            this.context.getString(R.string.pg_enter_card_shortcut_details);
            return;
        }
        String str = this.debitCreditHeader;
        if (str != null && str.equals(this.context.getString(R.string.pg_prepaid_and_Debit))) {
            this.context.getString(R.string.pg_enter_pc_dc_details);
            return;
        }
        String str2 = this.debitCreditHeader;
        if (str2 != null && str2.equals(this.context.getString(R.string.pg_credit))) {
            this.context.getString(R.string.pg_enter_cc_details);
            return;
        }
        if (this.debitCreditHeader == null || (!DirectPaymentBL.getInstance().isLinkEMIFlow() && (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() == null))) {
            this.context.getString(R.string.pg_enter_pc_dc_cc_details);
        } else {
            this.context.getString(R.string.pg_enter_emi_card_details, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getBankName(), MerchantBL.getMerchantInstance().getCardType());
        }
    }

    public static boolean shouldAutoScrollOnKeyboard(boolean z10, boolean z11, boolean z12) {
        return z10 && z11 && !z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUpiConsentCheckbox() {
        boolean zIsToShowUpiConsent;
        if (TextUtils.isEmpty(this.debitCreditCardViewModel.bankCode)) {
            hideUpiConsentCheckbox();
            return;
        }
        if (Objects.equals(this.debitCreditCardViewModel.getBinPaymentMode(), "DEBIT_CARD")) {
            DebitCreditCardViewModel debitCreditCardViewModel = this.debitCreditCardViewModel;
            zIsToShowUpiConsent = UpiUtils.isToShowUpiConsent(debitCreditCardViewModel.bankCode, null, debitCreditCardViewModel.getBinPaymentMode());
        } else {
            DebitCreditCardViewModel debitCreditCardViewModel2 = this.debitCreditCardViewModel;
            zIsToShowUpiConsent = UpiUtils.isToShowUpiConsent(debitCreditCardViewModel2.bankCode, debitCreditCardViewModel2.newCardType, debitCreditCardViewModel2.getBinPaymentMode());
        }
        if ("DEBIT_CARD".equalsIgnoreCase(this.debitCreditCardViewModel.getBinPaymentMode()) && zIsToShowUpiConsent) {
            this.debitCreditCardViewModel.upiCheckboxVisibility.set(0);
            this.debitCreditCardLayoutBinding.tvUpiCheckbox.setText(this.context.getString(R.string.pg_upi_consent_text, this.debitCreditCardViewModel.bankNameRegional));
            this.debitCreditCardViewModel.upiConsentChecked.set(true);
        } else if (GTMLoader.getBoolean(SDKConstants.PG_KEY_AUTOLINKING_NEW_RUPAY_CC, false) && "CREDIT_CARD".equalsIgnoreCase(this.debitCreditCardViewModel.getBinPaymentMode()) && this.debitCreditCardViewModel.getChannelName().equalsIgnoreCase(SDKConstants.RUPAY) && zIsToShowUpiConsent) {
            this.debitCreditCardViewModel.upiCheckboxVisibility.set(0);
            this.debitCreditCardLayoutBinding.tvUpiCheckbox.setText(this.context.getString(R.string.pg_upi_consent_text_for_rupay_credit, this.debitCreditCardViewModel.bankNameRegional));
            this.debitCreditCardViewModel.upiConsentChecked.set(GTMLoader.getBoolean(SDKConstants.PG_KEY_AUTOLINKING_NEW_RUPAY_CC_CHECK, false));
        } else {
            hideUpiConsentCheckbox();
            if (PaymentCalcUtils.isUpiOverAllLimitExhaust()) {
                return;
            }
            showUpiPayOption();
        }
    }

    private void showUpiPayOption() {
        this.vpaDetail = UpiUtils.isToShowUpiPayOption(this.debitCreditCardViewModel.bankCode, this.context);
        setUpiEncouragementStripText(false, "");
        if (DirectPaymentBL.getInstance().isBankOffersAvailable() && this.vpaDetail != null && MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().containsKey(SDKConstants.KEY_UPI_ENCOURAGEMENT_OFFER_TEXT)) {
            String str = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().get(SDKConstants.KEY_UPI_ENCOURAGEMENT_OFFER_TEXT);
            Objects.requireNonNull(str);
            if (str.equalsIgnoreCase("Y")) {
                ApplyPromoResponse.PaymentOffer paymentOffer = ApiSession.getInstance().getPaymentOffer(UpiUtils.buildUpiPaymentOption(this.vpaDetail));
                if (OfferPromoUtils.isFetchedOfferValid(paymentOffer)) {
                    setUpiEncouragementStripText(true, paymentOffer.getPromotext());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterBroadCast(Context context) {
        if (context != null) {
            try {
                aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).osx7Pl0E(this.broadcastReceiver);
                aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).osx7Pl0E(this.networkConnectivityReceiver);
            } catch (IllegalArgumentException e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void cardClicked() {
        if (!this.isEmiView) {
            DirectPaymentBL.getInstance().closeOpnedView();
        }
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        setSelected(true);
        if (this.debitCreditCardLayoutBinding.ivOptionItemLogo.getVisibility() == 0) {
            this.debitCreditCardLayoutBinding.llSublogo.setVisibility(8);
        }
        if (SDKUtility.isSubscriptionAmountDeductionInfoApplicable()) {
            this.debitCreditCardLayoutBinding.tvProceedDeductInfo.setVisibility(0);
        }
        if (DirectPaymentBL.getInstance().isLinkEMIFlow() || (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() != null)) {
            this.emiDetailView.setEmiDetails(null, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiTotalAmount(), DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiAmount(), DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiCashback(), CJRNetworkConstants.LOCATION_DEFAULT_VALUE, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getAdditionalCashback(), null, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiMonths(), DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiInterestRate(), false, Double.valueOf(0.0d), Double.valueOf(0.0d), null, EMIDetailView.PlanType.LINK, false);
            this.emiDetailView.showDetail();
            this.debitCreditCardLayoutBinding.lytEmiDetail.getRoot().setVisibility(0);
        }
        if (SDKUtility.isAppInvokeFlow()) {
            String str = this.debitCreditCardViewModel.isCreditCardLayout() ? SDKConstants.AI_KEY_NEW_CC : SDKConstants.AI_KEY_NEW_DC;
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_CLICKED, str, "YES"));
            if ("ADDANDPAY".equals(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_ADDANDPAY_CLICKED, str));
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void changeArrowIcon(boolean z10) {
        if (z10) {
            this.debitCreditCardLayoutBinding.ivRightArrow.animate().rotation(180.0f).setDuration(300L).start();
        } else {
            this.debitCreditCardLayoutBinding.ivRightArrow.animate().rotation(0.0f).setDuration(300L).start();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void changeCardUi(boolean z10, int i10) {
        if (i10 == 1) {
            if (!z10) {
                this.debitCreditCardLayoutBinding.llCardNumber.setBackgroundResource(R.drawable.card_et_view_selected_background);
                this.debitCreditCardLayoutBinding.tvEnterCardNumber.setText(this.context.getResources().getString(R.string.pg_enter_your_card_details));
                this.debitCreditCardLayoutBinding.tvEnterCardNumber.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong));
                this.debitCreditCardViewModel.errorCardMessageVisibility.set(8);
                return;
            }
            RoboTextView roboTextView = this.debitCreditCardLayoutBinding.tvErrorCardMessage;
            Resources resources = this.context.getResources();
            int i11 = R.string.pg_enter_valid_card_number;
            roboTextView.setText(resources.getString(i11));
            this.debitCreditCardLayoutBinding.llCardNumber.setBackgroundResource(R.drawable.card_et_view_error_background);
            this.debitCreditCardLayoutBinding.tvErrorCardMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
            this.debitCreditCardLayoutBinding.tvErrorCardMessage.announceForAccessibility(this.context.getResources().getString(i11));
            this.debitCreditCardViewModel.errorCardMessageVisibility.set(0);
            PayUtility.sendPayClickedErrorGAEvent(this.cardHelper.getCardTypeName(), "Invalid Card Number (New Cards)");
            return;
        }
        if (i10 == 2) {
            if (!z10) {
                DebitCreditCardViewModel debitCreditCardViewModel = this.debitCreditCardViewModel;
                if (debitCreditCardViewModel.isExpiryRequired && !"MAESTRO".equalsIgnoreCase(debitCreditCardViewModel.newCardType)) {
                    this.debitCreditCardLayoutBinding.tvExpiry.setText(this.context.getResources().getString(R.string.pg_native_expiry_validity_date));
                }
                this.debitCreditCardViewModel.errorExpiryMessageVisibility.set(8);
                this.debitCreditCardLayoutBinding.tvExpiry.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralModerate, R.color.pg_text_neutral_moderate));
                return;
            }
            RoboTextView roboTextView2 = this.debitCreditCardLayoutBinding.tvErrorExpiryMessage;
            Resources resources2 = this.context.getResources();
            int i12 = R.string.pg_enter_valid_expiray;
            roboTextView2.setText(resources2.getString(i12));
            this.debitCreditCardLayoutBinding.etExpiryValidity.setBackgroundResource(R.drawable.card_et_view_error_background);
            this.debitCreditCardLayoutBinding.tvErrorExpiryMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
            this.debitCreditCardLayoutBinding.tvErrorExpiryMessage.announceForAccessibility(this.context.getResources().getString(i12));
            this.debitCreditCardViewModel.errorExpiryMessageVisibility.set(0);
            PayUtility.sendPayClickedErrorGAEvent(this.cardHelper.getCardTypeName(), "Invalid Expiry Date (New Cards)");
            return;
        }
        if (i10 == 3) {
            if (!z10) {
                if (this.debitCreditCardLayoutBinding.etCvv.isEnabled()) {
                    if (!"MAESTRO".equalsIgnoreCase(this.debitCreditCardViewModel.newCardType) && this.debitCreditCardViewModel.isCVVRequired) {
                        this.debitCreditCardLayoutBinding.tvCvv.setText(this.context.getResources().getString(R.string.pg_cvv));
                    }
                    this.debitCreditCardViewModel.errorCvvMessageVisibility.set(8);
                    if (this.debitCreditCardLayoutBinding.etCvv.hasFocus()) {
                        this.debitCreditCardLayoutBinding.llCvv.setBackgroundResource(R.drawable.card_et_view_selected_background);
                    }
                    this.debitCreditCardLayoutBinding.tvCvv.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralModerate, R.color.pg_text_neutral_moderate));
                    return;
                }
                return;
            }
            if (this.debitCreditCardLayoutBinding.etCvv.isEnabled()) {
                RoboTextView roboTextView3 = this.debitCreditCardLayoutBinding.tvErrorCvvMessage;
                Resources resources3 = this.context.getResources();
                int i13 = R.string.pg_native_enter_valid_cvv;
                roboTextView3.setText(resources3.getString(i13));
                this.debitCreditCardViewModel.errorCvvMessageVisibility.set(0);
                this.debitCreditCardLayoutBinding.llCvv.setBackgroundResource(R.drawable.card_et_view_error_background);
                this.debitCreditCardLayoutBinding.tvErrorCvvMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
                this.debitCreditCardLayoutBinding.tvErrorCvvMessage.announceForAccessibility(this.context.getResources().getString(i13));
            }
            PayUtility.sendPayClickedErrorGAEvent(this.cardHelper.getCardTypeName(), "Invalid CVV (New Cards)");
            return;
        }
        if (i10 == 4) {
            if (z10) {
                this.debitCreditCardViewModel.crossClicked(true);
                this.debitCreditCardLayoutBinding.tvErrorCardMessage.setText(this.debitCreditCardViewModel.errorCardMessage);
                this.debitCreditCardLayoutBinding.tvErrorCardMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
                this.debitCreditCardLayoutBinding.llCardNumber.setBackgroundResource(R.drawable.card_et_view_error_background);
                this.debitCreditCardLayoutBinding.tvErrorCardMessage.announceForAccessibility(this.debitCreditCardViewModel.errorCardMessage);
                this.debitCreditCardViewModel.errorCardMessageVisibility.set(0);
                return;
            }
            return;
        }
        if (i10 == 5) {
            if (z10) {
                this.debitCreditCardLayoutBinding.tvErrorCardMessage.setText(this.context.getResources().getString(R.string.pg_card_number_mismatch));
                this.debitCreditCardLayoutBinding.tvErrorCardMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
                this.debitCreditCardLayoutBinding.llCardNumber.setBackgroundResource(R.drawable.card_et_view_error_background);
                this.debitCreditCardLayoutBinding.tvErrorCardMessage.announceForAccessibility(this.context.getResources().getString(R.string.pg_enter_valid_card_number));
                this.debitCreditCardViewModel.errorCardMessageVisibility.set(0);
                return;
            }
            return;
        }
        if (i10 == 100 && z10) {
            this.debitCreditCardViewModel.crossClicked(true);
            this.debitCreditCardLayoutBinding.tvErrorCardMessage.setText(this.debitCreditCardViewModel.errorCardMessage);
            this.debitCreditCardLayoutBinding.tvErrorCardMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
            this.debitCreditCardLayoutBinding.llCardNumber.setBackgroundResource(R.drawable.card_et_view_error_background);
            this.debitCreditCardLayoutBinding.tvErrorCardMessage.announceForAccessibility(this.context.getResources().getString(R.string.pg_enter_valid_card_number));
            this.debitCreditCardViewModel.errorCardMessageVisibility.set(0);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void changeCvvFieldLength(int i10) {
        this.debitCreditCardLayoutBinding.etCvv.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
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

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void changeExpiryRequiredNotRequired(boolean z10) {
        if (!z10) {
            this.debitCreditCardLayoutBinding.etExpiryValidity.setClickable(false);
            this.debitCreditCardLayoutBinding.etExpiryValidity.setFocusable(false);
            this.debitCreditCardLayoutBinding.tvExpiry.setText(this.context.getResources().getString(R.string.pg_native_expirary_nr));
            this.debitCreditCardLayoutBinding.etExpiryValidity.setText(this.context.getResources().getString(R.string.pg_native_expiry_nr_value));
            return;
        }
        this.debitCreditCardLayoutBinding.tvExpiry.setText(this.context.getResources().getString(R.string.pg_native_expiry_validity_date));
        this.debitCreditCardLayoutBinding.etExpiryValidity.setHint(this.context.getResources().getString(R.string.pg_native_card_expiry_text));
        this.debitCreditCardLayoutBinding.etExpiryValidity.setText("");
        this.debitCreditCardLayoutBinding.etExpiryValidity.setClickable(true);
        this.debitCreditCardLayoutBinding.etExpiryValidity.setFocusableInTouchMode(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void changePromoCodeBg(boolean z10) {
        if (z10) {
            this.debitCreditCardLayoutBinding.tvPromoMessage.setBackgroundColor(SafeColors.color(this.context, Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak));
            this.debitCreditCardLayoutBinding.tvPromoMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium));
        } else {
            this.debitCreditCardLayoutBinding.tvPromoMessage.setBackgroundColor(SafeColors.color(this.context, Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak));
            this.debitCreditCardLayoutBinding.tvPromoMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong));
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void clearNewCardInfo(boolean z10) {
        if (!z10) {
            try {
                this.debitCreditCardLayoutBinding.etCardNumber.setText("");
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
                return;
            }
        }
        this.debitCreditCardLayoutBinding.etCvv.setText("");
        this.debitCreditCardLayoutBinding.etExpiryValidity.setText("");
        this.debitCreditCardLayoutBinding.tvDowntimeMessage.setVisibility(8);
        if (!this.isCardShortcutFlow.booleanValue()) {
            updateNewCardImage(-1);
        }
        this.debitCreditCardLayoutBinding.etCardNumber.requestFocus();
        changeCvvRequiredNotRequired(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void closeKeyboard() {
        try {
            if (ViewKeyboardUtils.hideKeyboard((Activity) this.context)) {
                return;
            }
            ViewKeyboardUtils.hideKeyboard(this.debitCreditCardLayoutBinding.etCardNumber, this.context);
            ViewKeyboardUtils.hideKeyboard(this.debitCreditCardLayoutBinding.etExpiryValidity, this.context);
            ViewKeyboardUtils.hideKeyboard(this.debitCreditCardLayoutBinding.etCvv, this.context);
        } catch (Exception unused) {
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        setSelected(false);
        this.debitCreditCardLayoutBinding.tvProceedDeductInfo.setVisibility(8);
        this.debitCreditCardViewModel.isSelected = false;
        changeArrowIcon(false);
        this.debitCreditCardViewModel.hideAllLayouts();
        this.debitCreditCardLayoutBinding.cardViewInnerLayout.setVisibility(8);
        this.debitCreditCardLayoutBinding.lytEmiDetail.getRoot().setVisibility(8);
        LinearLayout linearLayout = this.debitCreditCardLayoutBinding.llCvv;
        int i10 = R.drawable.card_et_view_background;
        linearLayout.setBackgroundResource(i10);
        this.debitCreditCardLayoutBinding.etExpiryValidity.setBackgroundResource(i10);
        this.debitCreditCardLayoutBinding.llCardNumber.setBackgroundResource(i10);
        closeKeyboard();
        clearChargesAndOffer();
        DirectPaymentBL.getInstance().setEmiViewSelectedEmiChannelInfo(null);
        this.shouldCloseOpenedCardViewFromEmiView = true;
        DirectPaymentBL.getInstance().setIsNewDebitCreditCard(false);
        DirectPaymentBL.getInstance().setRupayCreditCard(false);
        if (this.debitCreditCardLayoutBinding.ivOptionItemLogo.getVisibility() == 0) {
            this.debitCreditCardLayoutBinding.llSublogo.setVisibility(0);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void cvvEditTextFocus() {
        if (this.debitCreditCardLayoutBinding.etCvv.isEnabled()) {
            this.debitCreditCardLayoutBinding.etCvv.requestFocus();
        } else {
            closeKeyboard();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        this.debitCreditCardViewModel.updateProceedButtonState(true);
    }

    public void editTextSpeechAccessibility(final String str) {
        B7egvu.iQPti(this.debitCreditCardLayoutBinding.etCardNumber, new androidx.core.view.MY3jR() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.16
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View view, n61oxo9k.LksRT6 lksRT6) {
                super.onInitializeAccessibilityNodeInfo(view, lksRT6);
                lksRT6.fDw2PHn(str.replaceAll(".(?!$)", "$0 "));
                ViewKeyboardUtils.setEditTextMaxLength((EditText) view, 30);
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void enableDisableCvv(boolean z10) {
        this.debitCreditCardLayoutBinding.tvCvv.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralModerate, R.color.pg_text_neutral_moderate));
        if (z10) {
            changeCvvRequiredNotRequired(true);
        } else {
            changeCvvRequiredNotRequired(false);
            this.debitCreditCardLayoutBinding.ivCvvHelp.setVisibility(8);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void enableDisableExpiry(boolean z10) {
        this.debitCreditCardLayoutBinding.tvExpiry.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralModerate, R.color.pg_text_neutral_moderate));
        if (z10) {
            changeExpiryRequiredNotRequired(true);
        } else {
            changeExpiryRequiredNotRequired(false);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        this.debitCreditCardViewModel.updateProceedButtonState(false);
        updateProceedButtonBackground(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public Bundle getCardShortcutBundle() {
        return this.cardShortcutBundle;
    }

    public PaytmBaseView getDebitCreditCardsView() {
        DebitCreditCardLayoutBinding debitCreditCardLayoutBinding = (DebitCreditCardLayoutBinding) androidx.databinding.W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.debit_credit_card_layout, null, false);
        this.debitCreditCardLayoutBinding = debitCreditCardLayoutBinding;
        this.emiDetailView = debitCreditCardLayoutBinding.lytEmiDetail.emiDetails;
        setGetFocus(false);
        setMorePaymentOption(true);
        this.view = this.debitCreditCardLayoutBinding.getRoot();
        this.debitCreditCardLayoutBinding.etCardNumber.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.3
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z10) {
                if (z10) {
                    if (DebitCreditCreditCardsView.this.debitCreditCardViewModel.errorCardMessageVisibility.get() == 8) {
                        DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.llCardNumber.setBackgroundResource(R.drawable.card_et_view_selected_background);
                    }
                    DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etCardNumber.setHint("");
                } else {
                    if (DebitCreditCreditCardsView.this.debitCreditCardViewModel.errorCardMessageVisibility.get() == 8) {
                        DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.llCardNumber.setBackgroundResource(R.drawable.card_et_view_background);
                    }
                    DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etCardNumber.setHint(R.string.card_masked_hint);
                }
            }
        });
        this.debitCreditCardLayoutBinding.etExpiryValidity.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.4
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, final boolean z10) {
                if (z10) {
                    if (DebitCreditCreditCardsView.this.debitCreditCardViewModel.errorExpiryMessageVisibility.get() == 8) {
                        DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etExpiryValidity.setBackgroundResource(R.drawable.card_et_view_selected_background);
                    }
                    DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etExpiryValidity.setHint("");
                } else {
                    if (DebitCreditCreditCardsView.this.debitCreditCardViewModel.errorExpiryMessageVisibility.get() == 8) {
                        DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etExpiryValidity.setBackgroundResource(R.drawable.card_et_view_background);
                    }
                    DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etExpiryValidity.setHint(R.string.pg_native_card_expiry_text);
                }
                new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!DebitCreditCreditCardsView.this.isCardShortcutFlow()) {
                            if (z10 && DebitCreditCreditCardsView.this.debitCreditCardViewModel.isCardNumberInvalid()) {
                                DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etCardNumber.requestFocus();
                                return;
                            }
                            return;
                        }
                        if (z10) {
                            if ((DebitCreditCreditCardsView.this.debitCreditCardViewModel.getBinResponse() == null || DebitCreditCreditCardsView.this.debitCreditCardViewModel.getBinResponse().getBody() == null || DebitCreditCreditCardsView.this.debitCreditCardViewModel.getBinResponse().getBody().getBinDetail() == null || !DebitCreditCreditCardsView.this.debitCreditCardViewModel.isCardNumberNotMatching()) && !DebitCreditCreditCardsView.this.debitCreditCardViewModel.isCardNumberInvalid()) {
                                return;
                            }
                            DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etMask.requestFocus();
                        }
                    }
                }, 200L);
            }
        });
        this.debitCreditCardLayoutBinding.etCvv.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.5
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, final boolean z10) {
                if (z10) {
                    if (DebitCreditCreditCardsView.this.debitCreditCardViewModel.errorCvvMessageVisibility.get() == 8) {
                        DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.llCvv.setBackgroundResource(R.drawable.card_et_view_selected_background);
                    }
                    DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etCvv.setHint("");
                } else {
                    if (DebitCreditCreditCardsView.this.debitCreditCardViewModel.errorCvvMessageVisibility.get() == 8) {
                        DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.llCvv.setBackgroundResource(R.drawable.card_et_view_background);
                    }
                    DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etCvv.setHint(R.string.pg_cvv);
                }
                new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (z10 && DebitCreditCreditCardsView.this.debitCreditCardViewModel.isExiparyInvalid()) {
                            DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etExpiryValidity.requestFocus();
                        }
                    }
                }, 200L);
            }
        });
        String str = this.cardType;
        if (str == null || str.isEmpty()) {
            this.cardType = "CREDIT_CARD";
        }
        CardHelper cardHelper = new CardHelper(this.cardType, true, "");
        this.cardHelper = cardHelper;
        this.debitCreditCardViewModel = new DebitCreditCardViewModel(this.context, cardHelper, this.creditCard, this.isEmiView, this);
        if (this.isCardShortcutFlow.booleanValue()) {
            goForCardShortcutFlow();
        }
        this.debitCreditCardViewModel.setEmiData(this.emiBankData);
        PaymentOffer paymentOffer = this.offer;
        if (paymentOffer != null) {
            String title = paymentOffer.getOffer().getTitle();
            removeHeaderLayout();
            if (title != null && !title.isEmpty()) {
                this.debitCreditCardViewModel.offerTitleVisibility.set(0);
                this.debitCreditCardViewModel.offerText.set(title);
            }
        }
        if (this.isCardShortcutFlow.booleanValue()) {
            removeHeaderLayout();
        }
        DebitCreditCardViewModel debitCreditCardViewModel = this.debitCreditCardViewModel;
        if (debitCreditCardViewModel.isEmiView || debitCreditCardViewModel.isEmiEnabled) {
            initializeChargesAndOfferDetailView(this.debitCreditCardLayoutBinding.llChangesAndOfferDetail);
        } else if (this.isCardShortcutFlow.booleanValue()) {
            initializeChargesAndOfferDetailView(this.debitCreditCardLayoutBinding.llChangesAndOfferDetail, this.debitCreditCardViewModel.getChangesAndOfferDataListener(), this.debitCreditCardLayoutBinding.cfAndOfferDetail, true);
        } else {
            initializeChargesAndOfferDetailView(this.debitCreditCardLayoutBinding.llChangesAndOfferDetail, this.debitCreditCardViewModel.getChangesAndOfferDataListener(), ViewKeyboardUtils.getChargesAndOfferBottomView(), true);
        }
        if (this.isEmiView) {
            this.debitCreditCardViewModel.updateProceedButtonState(false);
            removeHeaderLayout();
        }
        if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
            removeHeaderLayout();
        }
        this.debitCreditCardLayoutBinding.etCardNumber.setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.6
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
        this.debitCreditCardLayoutBinding.etCardNumber.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.7
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                DebitCreditCreditCardsView.this.editTextSpeechAccessibility(editable.toString());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        });
        this.debitCreditCardLayoutBinding.etCardNumber.setLongClickable(false);
        this.debitCreditCardLayoutBinding.setDebitCardModel(this.debitCreditCardViewModel);
        this.view = this.debitCreditCardLayoutBinding.getRoot();
        this.debitCreditCardLayoutBinding.upiPayOption.getRoot().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_ENCOURAGEMENT, SDKConstants.UPI_NEW_DC_ADDED, MerchantBL.getMerchantInstance().getOrderId(), DebitCreditCreditCardsView.this.debitCreditCardViewModel.bankName, MerchantBL.getMerchantInstance().getMid()));
                DebitCreditCreditCardsView.this.onUpiPayClick();
            }
        });
        this.debitCreditCardLayoutBinding.tvUpiCheckbox.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DebitCreditCreditCardsView.this.debitCreditCardViewModel.upiConsentChecked.set(!DebitCreditCreditCardsView.this.debitCreditCardViewModel.upiConsentChecked.get());
            }
        });
        this.debitCreditCardLayoutBinding.cbUpiCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.10
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                DebitCreditCreditCardsView.this.debitCreditCardViewModel.upiConsentChecked.set(z10);
            }
        });
        this.debitCreditCardViewModel.isFetchBinCompleted.observe((androidx.lifecycle.RkdvoZ) this.context, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.11
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(Boolean bool) {
                if (!bool.booleanValue()) {
                    DebitCreditCreditCardsView.this.hideUpiConsentCheckbox();
                    return;
                }
                DebitCreditCreditCardsView.this.showUpiConsentCheckbox();
                if (DebitCreditCreditCardsView.this.debitCreditCardViewModel.fetchCardDetailsResponse == null) {
                    Editable editableNewEditable = Editable.Factory.getInstance().newEditable(DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etCardNumber.getText());
                    if (DebitCreditCreditCardsView.this.isCardShortcutFlow()) {
                        editableNewEditable = Editable.Factory.getInstance().newEditable(DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etMask.getRawText());
                    }
                    DebitCreditCreditCardsView.this.debitCreditCardViewModel.cardNumberBeforeTextChange(editableNewEditable);
                }
            }
        });
        this.debitCreditCardViewModel.setDigitThreshhold.observe((androidx.lifecycle.RkdvoZ) this.context, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.12
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(Integer num) {
                DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etCardNumber.setThreshhold(num.intValue());
            }
        });
        this.debitCreditCardLayoutBinding.ivCross.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DebitCreditCreditCardsView.this.debitCreditCardViewModel.crossClicked(false);
            }
        });
        this.debitCreditCardLayoutBinding.cardViewOuterLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DebitCreditCreditCardsView.this.debitCreditCardViewModel.isSelected) {
                    return;
                }
                DebitCreditCreditCardsView.this.onDebitCreditCardViewSelected();
            }
        });
        this.debitCreditCardLayoutBinding.coFTKnowMore.setText(TextUtils.concat(this.context.getString(R.string.pg_save_card_for_future_payments), " ", this.context.getString(R.string.pg_know_more)));
        setCoftConsentCheckBoxText();
        this.debitCreditCardLayoutBinding.getRoot().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.15
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int i10;
                if (DebitCreditCreditCardsView.this.isSelected()) {
                    Rect rect = new Rect();
                    DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.getRoot().getWindowVisibleDisplayFrame(rect);
                    int height = DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.getRoot().getRootView().getHeight();
                    int i11 = height - rect.bottom;
                    boolean z10 = ((double) i11) > ((double) height) * 0.15d;
                    int[] iArr = new int[2];
                    DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.getRoot().getLocationOnScreen(iArr);
                    int height2 = (height - i11) - DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.getRoot().getHeight();
                    if (!DebitCreditCreditCardsView.shouldAutoScrollOnKeyboard(DebitCreditCreditCardsView.this.isSelected(), z10, DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etExpiryValidity.hasFocus() || DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.etCvv.hasFocus()) || (i10 = iArr[1]) <= height2) {
                        return;
                    }
                    int i12 = i10 - height2;
                    DebitCreditCreditCardsView debitCreditCreditCardsView = DebitCreditCreditCardsView.this;
                    debitCreditCreditCardsView.scrollCardToTop(debitCreditCreditCardsView.debitCreditCardLayoutBinding.getRoot(), i12);
                }
            }
        });
        return this;
    }

    public PaytmBaseView getNewDebitCreditCardsView(VaiTyLF vaiTyLF, Class cls) {
        this.mImplViewModel = new KpPYc30(vaiTyLF).eszJ2B0a(cls);
        return getDebitCreditCardsView();
    }

    public String getPayMode() {
        return this.debitCreditCardViewModel.getBinPaymentMode();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public Object getVerifyResponseModel() {
        return this.debitCreditCardViewModel.getVerifyResponseModel();
    }

    public void goForCardShortcutFlow() {
        this.debitCreditCardLayoutBinding.etCardNumber.setVisibility(8);
        HashMap<String, String> maskedCardParameters = CardEmiUtils.getMaskedCardParameters(this.cardShortcutBundle.getString(SDKConstants.LAST_FOUR), this.cardShortcutBundle.getString(SDKConstants.CARD_LENGTH));
        this.debitCreditCardLayoutBinding.etMask.setHint(maskedCardParameters.get(SDKConstants.HINT));
        this.debitCreditCardLayoutBinding.etMask.setMask(maskedCardParameters.get(SDKConstants.MASK));
        this.debitCreditCardLayoutBinding.etLastFour.setText(maskedCardParameters.get(SDKConstants.LAST_FOUR));
        this.debitCreditCardLayoutBinding.cardShortcutNote.setVisibility(0);
        this.debitCreditCardViewModel.cardNumberTitleVisibility.set(0);
        this.debitCreditCardViewModel.cardImageVisibility.set(0);
        this.debitCreditCardLayoutBinding.etMask.setVisibility(0);
        this.debitCreditCardLayoutBinding.etLastFour.setVisibility(0);
        com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.context).pIeOLUO0(Integer.valueOf(CardEmiUtils.getCardImage(this.cardShortcutBundle.getString(SDKConstants.CHANNEL_CODE)))).oFBLnx7(this.debitCreditCardLayoutBinding.ivCardLogo);
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void hideCvvKeyBoard() {
        ViewKeyboardUtils.hideKeyboard(this.debitCreditCardLayoutBinding.etCvv, this.context);
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public boolean isCardShortcutFlow() {
        return this.isCardShortcutFlow.booleanValue();
    }

    public void makeUpiPushPayment(String str, String str2, String str3, String str4) {
        if ((DirectPaymentBL.getInstance().getPaytmBaseView() instanceof DebitCreditCreditCardsView) && isSelected()) {
            this.debitCreditCardViewModel.callMtCommonPayApi(this.vpaDetail, str2, str, str3, false);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void monthEditTextFocus() {
        if (this.debitCreditCardLayoutBinding.etExpiryValidity.isEnabled()) {
            this.debitCreditCardLayoutBinding.etExpiryValidity.requestFocus();
        } else {
            cvvEditTextFocus();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.AddMoneyFeeBottomSheet.AddMoneyBottomSheetListener
    public void onAddMoneyProceedClicked() {
        this.debitCreditCardViewModel.proceedClicked(false, new TransactionProcessor(this.context, this));
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onDestroy() {
        this.debitCreditCardViewModel.setProceedBtnText(null);
        unregisterBroadCast(this.context);
        this.broadcastReceiver = null;
        this.networkConnectivityReceiver = null;
        super.onDestroy();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        this.debitCreditCardViewModel.proceedClicked(true, proceedButtonInfo.getTransactionProcessor());
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        setSelected(true);
        if (SDKUtility.isSubscriptionAmountDeductionInfoApplicable()) {
            this.debitCreditCardLayoutBinding.tvProceedDeductInfo.setVisibility(0);
        }
        setTitleText();
        onDebitCreditCardViewSelected();
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void openCoftConsent(final TransactionProcessor transactionProcessor, final String str, final String str2) {
        if (this.debitCreditCardLayoutBinding.cbSaveCard.isChecked()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_CLICKS_PROCEED_TO_PAY));
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_SELECTS_SAVEDCARD_CHECKBOX));
        }
        if (GTMLoader.getBoolean(SDKConstants.PG_KEY_AUTOLINKING_NEW_RUPAY_CC, false) && "CREDIT_CARD".equalsIgnoreCase(this.debitCreditCardViewModel.getBinPaymentMode()) && this.debitCreditCardViewModel.getChannelName().equalsIgnoreCase(SDKConstants.RUPAY) && this.debitCreditCardViewModel.upiConsentChecked.get()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParamsForRupayCreditUpi(SDKConstants.GA_NEW_CARDS_LINK_RUPAY_CC_TO_UPI, this.debitCreditCardViewModel.bankName, MerchantBL.getMerchantInstance().getMid()));
        }
        if (DirectPaymentBL.getInstance().isPennyDropFlow() || this.debitCreditCardLayoutBinding.cbSaveCard.isChecked() || this.debitCreditCardLayoutBinding.cbSaveCard.getVisibility() != 0) {
            this.debitCreditCardViewModel.proceedForTransaction(transactionProcessor, str, str2);
            return;
        }
        int i10 = Calendar.getInstance().get(2);
        C6.AAnYcst sharedPreferenceWrapper = SharedPreferenceWrapper.getInstance();
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_SKIPS_CONSENT_BOX));
        if ((!sharedPreferenceWrapper.bsO5Vo(SDKConstants.COFT_CONSENT_POP_UP_MONTH, " ", false).equals(String.valueOf(i10)) || SDKUtility.isCoFTConsentSheetLimitReached(this.debitCreditCardViewModel.getUniqueValue()) || DirectPaymentBL.getInstance().getCoftConsentPopUpOpened()) && (sharedPreferenceWrapper.bsO5Vo(SDKConstants.COFT_CONSENT_POP_UP_MONTH, " ", false).equals(String.valueOf(i10)) || DirectPaymentBL.getInstance().getCoftConsentPopUpOpened())) {
            this.debitCreditCardViewModel.proceedForTransaction(transactionProcessor, str, str2);
            return;
        }
        if (!sharedPreferenceWrapper.bsO5Vo(SDKConstants.COFT_CONSENT_POP_UP_MONTH, " ", false).equals(String.valueOf(i10))) {
            sharedPreferenceWrapper.wtGiK9b(SDKConstants.COFT_CONSENT_NEW_POP_UP_DATA_NEW_CARD, null, false);
        }
        this.coFTConsentPopUpSheet = CoFTConsentPopUpSheet.getInstance(false, new CoFTConsentPopUpSheet.ICoFTConsentPopUp() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.17
            @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentPopUpSheet.ICoFTConsentPopUp
            public void acceptProceedToPay() {
                DebitCreditCreditCardsView.this.debitCreditCardLayoutBinding.cbSaveCard.setChecked(true);
                if (Integer.valueOf(SDKUtility.getCoftCardPopUpNumber(DebitCreditCreditCardsView.this.debitCreditCardViewModel.getUniqueValue())).equals(1)) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_PROVIDES_CONSENT_ON_FIRST_POPUP));
                }
                if (Integer.valueOf(SDKUtility.getCoftCardPopUpNumber(DebitCreditCreditCardsView.this.debitCreditCardViewModel.getUniqueValue())).equals(2)) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_PROVIDES_CONSENT_ON_SECOND_POPUP));
                }
                DebitCreditCreditCardsView.this.debitCreditCardViewModel.proceedForTransaction(transactionProcessor, str, str2);
            }

            @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentPopUpSheet.ICoFTConsentPopUp
            public void doItLater() {
                if (Integer.valueOf(SDKUtility.getCoftCardPopUpNumber(DebitCreditCreditCardsView.this.debitCreditCardViewModel.getUniqueValue())).equals(1)) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_SELECTS_DO_IT_LATER_FIRST_POPUP));
                }
                if (Integer.valueOf(SDKUtility.getCoftCardPopUpNumber(DebitCreditCreditCardsView.this.debitCreditCardViewModel.getUniqueValue())).equals(2)) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_SELECTS_DO_IT_LATER_SECOND_POPUP));
                }
                DebitCreditCreditCardsView.this.debitCreditCardViewModel.proceedForTransaction(transactionProcessor, str, str2);
            }
        });
        sharedPreferenceWrapper.wtGiK9b(SDKConstants.COFT_CONSENT_POP_UP_MONTH, String.valueOf(i10), false);
        SDKUtility.setCoFTConsentSheetOpenCount(this.debitCreditCardViewModel.getUniqueValue());
        DirectPaymentBL.getInstance().setCoftConsentPopUpOpened(true);
        this.coFTConsentPopUpSheet.show(((AppCompatActivity) this.context).getSupportFragmentManager(), CoFTConsentPopUpSheet.class.getSimpleName());
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        this.debitCreditCardViewModel.refreshLayout(this.emiBankData);
        this.debitCreditCardLayoutBinding.lytEmiDetail.getRoot().setVisibility(8);
        if (this.debitCreditCardViewModel.isFetchBinCompleted.getValue() == null || !((Boolean) this.debitCreditCardViewModel.isFetchBinCompleted.getValue()).booleanValue() || TextUtils.isEmpty(this.debitCreditCardViewModel.bankCode) || PaymentCalcUtils.isUpiOverAllLimitExhaust()) {
            return;
        }
        showUpiPayOption();
    }

    public void seedDataFromEmiView(String str, BinResponse binResponse, FetchCardDetailsResponse fetchCardDetailsResponse, String str2) {
        this.debitCreditCardViewModel.setCardNumber(str);
        this.debitCreditCardViewModel.setBinResponse(binResponse);
        this.debitCreditCardViewModel.setFetchCardDetailsResponse(fetchCardDetailsResponse);
        this.debitCreditCardLayoutBinding.etCardNumber.setEnabled(false);
        this.debitCreditCardViewModel.crossVisibility.set(8);
        this.debitCreditCardLayoutBinding.newCardCrossContainer.setVisibility(8);
        this.debitCreditCardViewModel.cardNumberBeforeTextChange(Editable.Factory.getInstance().newEditable(str));
        this.debitCreditCardLayoutBinding.etCardNumber.setText(str);
        NewCardCommunicator newCardCommunicator = this.newCardCommunicator;
        if (newCardCommunicator != null) {
            newCardCommunicator.onBinFetched(binResponse);
            this.newCardCommunicator.onCardDetailsFetch(str, binResponse, fetchCardDetailsResponse);
        }
        enableDisableCvv(this.debitCreditCardViewModel.isCVVRequired);
        enableDisableExpiry(this.debitCreditCardViewModel.isExpiryRequired);
        String string = this.debitCreditCardLayoutBinding.etCvv.getText().toString();
        if (!TextUtils.isEmpty(string)) {
            this.debitCreditCardViewModel.cvvBeforeTextChange(Editable.Factory.getInstance().newEditable(string));
        }
        String string2 = this.debitCreditCardLayoutBinding.etExpiryValidity.getText().toString();
        if (!TextUtils.isEmpty(string2)) {
            this.debitCreditCardViewModel.setPreEnteredExpiry(string2);
        }
        setEmiPaySecurelyText(str2);
    }

    public void setCoftConsentCheckBoxText() {
        try {
            String string = this.context.getString(R.string.pg_know_more);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.18
                final long delay = 600;
                long startTime = 0;

                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.startTime < 600) {
                        return;
                    }
                    this.startTime = jCurrentTimeMillis;
                    DebitCreditCreditCardsView.this.onKnowMoreClicked();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                    textPaint.setColor(SafeColors.color(((PaytmBaseView) DebitCreditCreditCardsView.this).context, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
                }
            }, 0, string.length(), 33);
            this.debitCreditCardLayoutBinding.coFTKnowMore.setText(TextUtils.concat(this.context.getString(R.string.pg_save_card_for_future_payments), " ", spannableString));
            this.debitCreditCardLayoutBinding.coFTKnowMore.setMovementMethod(LinkMovementMethod.getInstance());
            this.debitCreditCardLayoutBinding.coFTKnowMore.setFocusable(false);
        } catch (Exception unused) {
            this.debitCreditCardLayoutBinding.coFTKnowMore.setText(TextUtils.concat(this.context.getString(R.string.pg_save_card_for_future_payments), " ", this.context.getString(R.string.pg_know_more)));
            this.debitCreditCardLayoutBinding.coFTKnowMore.setMovementMethod(LinkMovementMethod.getInstance());
            this.debitCreditCardLayoutBinding.coFTKnowMore.setFocusable(false);
        }
    }

    public void setEmiBankData(BankData bankData) {
        if (bankData != null) {
            this.emiBankData = bankData;
            this.creditCard = "CREDIT_CARD".equals(bankData.getCardType());
            this.cardType = bankData.getCardType();
            this.debitCreditCardViewModel.setEmiData(bankData);
            this.debitCreditCardViewModel.setCreditCardLayout("CREDIT_CARD".equals(bankData.getCardType()));
        }
    }

    public void setEmiChannelInfo(EmiDetailsModel emiDetailsModel) {
        DebitCreditCardViewModel debitCreditCardViewModel = this.debitCreditCardViewModel;
        debitCreditCardViewModel.isCardSelected = true;
        debitCreditCardViewModel.isEmiEnabled = true;
        debitCreditCardViewModel.setEmiDetails(emiDetailsModel);
        this.shouldCloseOpenedCardViewFromEmiView = false;
    }

    public void setEmiConvenienceFee(double d10) {
        this.debitCreditCardViewModel.setEmiConvenienceFee(d10);
    }

    public void setEmiNewCardListener(EMINewCardAddedListener eMINewCardAddedListener) {
        this.debitCreditCardViewModel.setEmiNewCardListener(eMINewCardAddedListener);
    }

    public void setEmiPaySecurelyText(String str) {
        try {
            this.debitCreditCardViewModel.multiEmiNetAmount = Double.valueOf(AmountFormatUtils.parseDouble(str));
            this.debitCreditCardViewModel.setProceedBtnText(null);
            this.debitCreditCardViewModel.netPayableAmount = Double.valueOf(PaymentCalcUtils.getNetEmiPaySecurelyAmount(this.context, AmountFormatUtils.parseDouble(str)));
            DebitCreditCardViewModel debitCreditCardViewModel = this.debitCreditCardViewModel;
            debitCreditCardViewModel.paySecurelyText.set(PaymentCalcUtils.getNetEmiPaySecurelyText(this.context, debitCreditCardViewModel.netPayableAmount.doubleValue(), this.debitCreditCardViewModel.getInstrumentConvenienceFee()));
            this.debitCreditCardViewModel._updateProceedButtonEmiAmount(false, AmountFormatUtils.parseDouble(str));
        } catch (Exception unused) {
            this.debitCreditCardViewModel.setPaySecurelyText();
        }
    }

    public void setNewCardCommunicator(NewCardCommunicator newCardCommunicator) {
        this.newCardCommunicator = newCardCommunicator;
        this.debitCreditCardViewModel.setNewCardCommunicator(newCardCommunicator);
    }

    public void setPaySecurelyText() {
        this.debitCreditCardViewModel.setPaySecurelyText();
    }

    public void setPrimaryInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.debitCreditCardLayoutBinding.tvOptionItemPrimaryInfo.setText(str);
    }

    public void setUpiEncouragementStripText(boolean z10, String str) {
        VpaBankAccountDetail vpaBankAccountDetail = this.vpaDetail;
        if (vpaBankAccountDetail != null && vpaBankAccountDetail.getPerTxnLimit() != null && !TextUtils.isEmpty(this.vpaDetail.getPerTxnLimit().toString()) && PaymentCalcUtils.isUpiLimitLessThanDiffAmount(this.vpaDetail.getPerTxnLimit().toString())) {
            hideUpiPayOption();
            return;
        }
        if (!"DEBIT_CARD".equalsIgnoreCase(this.debitCreditCardViewModel.getBinPaymentMode()) || !DeviceInfoUtils.isPaytmApp(this.context) || !PaymentModeUtils.isUpiPushEnabled() || this.vpaDetail == null) {
            hideUpiPayOption();
            return;
        }
        if (!this.debitCreditCardViewModel.bankName.equals("Paytm")) {
            if (GTMLoader.getBoolean(SDKConstants.PG_SHOULD_SHOW_UPI_ENCOURAGEMENT_STRIP, false)) {
                this.debitCreditCardViewModel.upiPayOptionVisibility.set(0);
                this.debitCreditCardLayoutBinding.upiPayOption.upiPayText.setText(ViewKeyboardUtils.getUPIEncouragementStripSpannable(this.context, this.debitCreditCardViewModel.bankNameRegional, z10, new UpiEncouragementStripListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.Bv3FS
                    @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener
                    public final void onUpiPayOptionClicked() {
                        this.eszJ2B0a.lambda$setUpiEncouragementStripText$1();
                    }
                }, false));
                return;
            }
            return;
        }
        if (!DirectPaymentBL.getInstance().isPPBUpiFlag()) {
            hideUpiPayOption();
        } else if (GTMLoader.getBoolean(SDKConstants.PG_SHOULD_SHOW_UPI_ENCOURAGEMENT_STRIP, false)) {
            this.debitCreditCardViewModel.upiPayOptionVisibility.set(0);
            this.debitCreditCardLayoutBinding.upiPayOption.upiPayText.setText(ViewKeyboardUtils.getUPIEncouragementStripSpannable(this.context, this.debitCreditCardViewModel.bankNameRegional, z10, new UpiEncouragementStripListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.Lx1jI
                @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener
                public final void onUpiPayOptionClicked() {
                    this.eszJ2B0a.lambda$setUpiEncouragementStripText$0();
                }
            }, false));
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void showCoftError(String str) {
        this.debitCreditCardLayoutBinding.tvErrorCardMessage.setText(str);
        this.debitCreditCardLayoutBinding.tvErrorCardMessage.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
        this.debitCreditCardLayoutBinding.tvErrorCardMessage.announceForAccessibility(str);
        this.debitCreditCardViewModel.errorCardMessageVisibility.set(0);
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void showDowntimeMessage(DownTimeBankInfo downTimeBankInfo) {
        if (downTimeBankInfo.getBankHealth().equalsIgnoreCase(HealthType.RED.name())) {
            Context context = this.context;
            ViewKeyboardUtils.showDownTimeView(context, this.debitCreditCardLayoutBinding.tvDowntimeMessage, SafeColors.color(context, Kc.AAnYcst.backgroundNegativeWeak, R.color.pg_background_negative_weak), ExtensionsKt.getSafeString(downTimeBankInfo.getBankMessage(), this.context.getString(R.string.pg_bank_severe_health_message)));
            disableProceedButton();
            updateProceedButtonBackground(false);
            return;
        }
        if (downTimeBankInfo.getBankHealth().equalsIgnoreCase(HealthType.YELLOW.name())) {
            Context context2 = this.context;
            ViewKeyboardUtils.showDownTimeView(context2, this.debitCreditCardLayoutBinding.tvDowntimeMessage, SafeColors.color(context2, Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak), ExtensionsKt.getSafeString(downTimeBankInfo.getBankMessage(), this.context.getString(R.string.pg_bank_moderate_health_message)));
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void showHideProgressDialog(boolean z10) {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            if (!z10) {
                progressDialog.hide();
            } else {
                progressDialog.show();
                DialogUtility.applyProgressDialogTheme(this.progressDialog);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void showRiskConvenienceFeeInfo(String str, String str2, String str3) {
        AddMoneyFeeBottomSheet companion = AddMoneyFeeBottomSheet.INSTANCE.getInstance(str, str2, str3);
        Context context = this.context;
        if (context instanceof AppCompatActivity) {
            companion.show(((AppCompatActivity) context).getSupportFragmentManager(), AddMoneyFeeBottomSheet.TAG);
            companion.setCallbackListener(this);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void updateNewCardImage(int i10) {
        if (i10 == -1) {
            this.debitCreditCardViewModel.cardImageVisibility.set(4);
            return;
        }
        this.debitCreditCardViewModel.cardImageVisibility.set(0);
        Context context = this.context;
        if (context == null || ((Activity) context).isFinishing()) {
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.context).pIeOLUO0(Integer.valueOf(i10)).pwNLHN6(true).ivfTYNl(B7.AAnYcst.NONE).oFBLnx7(this.debitCreditCardLayoutBinding.ivCardLogo);
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void scrollTo(View view) {
    }

    public PaytmBaseView getNewDebitCreditCardsView(Q5YIo q5YIo) {
        this.mImplViewModel = q5YIo;
        return getDebitCreditCardsView();
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void updateNewCardImage(String str) {
        if (TextUtils.isEmpty(str)) {
            this.debitCreditCardViewModel.cardImageVisibility.set(4);
            return;
        }
        this.debitCreditCardViewModel.cardImageVisibility.set(0);
        Context context = this.context;
        if (context == null || ((Activity) context).isFinishing()) {
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.context).pIeOLUO0(str).pwNLHN6(true).ivfTYNl(B7.AAnYcst.NONE).oFBLnx7(this.debitCreditCardLayoutBinding.ivCardLogo);
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void clearRadioGroup() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void closeCachierSheet() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void hideNewCardAnimation() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void payWithOtherInstrumentForBankOfferCards() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void showNewCardAnimation() {
    }

    public DebitCreditCreditCardsView(Context context, Instruments instruments, String str, Bundle bundle) {
        super(instruments, context);
        this.shouldCloseOpenedCardViewFromEmiView = true;
        this.cardShortcutBundle = null;
        this.isCardShortcutFlow = Boolean.FALSE;
        this.viewCreatedFirstTime = false;
        this.newCardCommunicator = null;
        this.networkConnectivityReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if ("android.net.conn.CONNECTIVITY_CHANGE".equalsIgnoreCase(intent.getAction())) {
                    if (DebitCreditCreditCardsView.this.receiverRegistering != null) {
                        DebitCreditCreditCardsView.this.receiverRegistering = null;
                    } else {
                        if (!NetworkUrlUtils.isNetworkAvailable(context2) || DebitCreditCreditCardsView.this.debitCreditCardViewModel == null) {
                            return;
                        }
                        DebitCreditCreditCardsView.this.debitCreditCardViewModel.fetchCardDetails();
                    }
                }
            }
        };
        this.broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (SDKConstants.UNREGISTER_BROADCAST.equalsIgnoreCase(intent.getAction())) {
                    DebitCreditCreditCardsView.this.unregisterBroadCast(context2);
                }
            }
        };
        this.context = context;
        this.debitCreditHeader = str;
        this.cardShortcutBundle = bundle;
        if (bundle != null) {
            this.isCardShortcutFlow = Boolean.TRUE;
        }
        this.offer = DirectPaymentBL.getInstance().getPgDealsOverlayFlowOfferSelected();
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void atmRadioChecked(boolean z10) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void scrollTo(int i10) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.DebitCreditCardListener
    public void showHideAnimation(View view, boolean z10) {
    }
}
