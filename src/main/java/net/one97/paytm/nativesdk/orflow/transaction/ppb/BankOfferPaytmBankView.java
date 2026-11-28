package net.one97.paytm.nativesdk.orflow.transaction.ppb;

import Kc.AAnYcst;
import aedbszp.MY3jR;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.W7Cnq5;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.Objects;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LocationUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.PaytmBankInfoBankofferBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.PayWithOtherInstrumentListener;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PostpaidLocationListner;
import net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView;
import net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankOfferPaytmBankView extends PaytmBaseView implements PaytmPaymentsBankListener, BankOfferCardView, TransactionListener, PostpaidLocationListner {
    private BroadcastReceiver broadcastReceiver;
    private boolean isValid;
    private BankOfferPaytmBankViewModel paymentsBankViewModel;
    private PaytmBankInfoBankofferBinding paytmPaymentsBankInfoLytBinding;
    private TransactionDialogListener transactionDialogListener;
    private TransactionProcessingBottomSheet transactionProcessingBottomSheet;
    private PaymentModes wallet;

    public BankOfferPaytmBankView(Context context, Instruments instruments, boolean z10) {
        super(instruments);
        this.transactionDialogListener = null;
        this.transactionProcessingBottomSheet = null;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.orflow.transaction.ppb.BankOfferPaytmBankView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (SDKConstants.UNREGISTER_BROADCAST_PBP.equalsIgnoreCase(intent.getAction())) {
                    BankOfferPaytmBankView.this.unregisterBroadCast(context2);
                } else if (SDKConstants.REFRESH_PPB_POSTPAID_FILTER.equalsIgnoreCase(intent.getAction())) {
                    BankOfferPaytmBankView.this.paymentsBankViewModel.updateBalanceAndErrorView();
                }
            }
        };
        this.broadcastReceiver = broadcastReceiver;
        this.context = context;
        this.isValid = z10;
        registerReciever(context, broadcastReceiver);
    }

    private void enableDisableView(boolean z10) {
        PaymentModes paymentModes;
        if (z10) {
            this.paytmPaymentsBankInfoLytBinding.txtPrimaryInfo.setAlpha(1.0f);
            this.paytmPaymentsBankInfoLytBinding.txtPrimaryInfo.setAlpha(1.0f);
            this.paytmPaymentsBankInfoLytBinding.rbCardNumber.setAlpha(1.0f);
            return;
        }
        this.paytmPaymentsBankInfoLytBinding.txtPrimaryInfo.setAlpha(0.4f);
        this.paytmPaymentsBankInfoLytBinding.txtPrimaryInfo.setAlpha(0.4f);
        this.paytmPaymentsBankInfoLytBinding.rbCardNumber.setAlpha(0.4f);
        if (this.paymentsBankViewModel == null || (paymentModes = this.wallet) == null || !paymentModes.getOnboarding()) {
            return;
        }
        this.paymentsBankViewModel.mictLinesVisibility.set(8);
        this.paymentsBankViewModel.paybackVisibility.set(8);
        this.paymentsBankViewModel.termVisibility.set(8);
    }

    private SpannableString getTermsSpannableString(String str, String str2, final String str3) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return new SpannableString(str);
        }
        if (TextUtils.isEmpty(str)) {
            return new SpannableString(str2);
        }
        if (TextUtils.isEmpty(str2)) {
            return new SpannableString(str);
        }
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf = str.indexOf(str2);
        spannableString.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.orflow.transaction.ppb.BankOfferPaytmBankView.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                BankOfferPaytmBankView.this.openTermsAndConditionBottomSheet(str3);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                textPaint.setColor(textPaint.linkColor);
                textPaint.setUnderlineText(false);
            }
        }, iIndexOf, str2.length() + iIndexOf, 33);
        spannableString.setSpan(new ForegroundColorSpan(SafeColors.color(this.context, AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium)), iIndexOf, str2.length() + iIndexOf, 33);
        return spannableString;
    }

    private void goForTransaction(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("passcode") : "";
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.paymentsBankViewModel.goForTransaction(stringExtra, "");
    }

    private void setSelectedViewBold(Boolean bool) {
        if (this.isValid && DirectPaymentBL.getInstance().getSelectedInstrument() != null && DirectPaymentBL.getInstance().getSelectedInstrument().getPrimaryName().equalsIgnoreCase(PaymentModeUtils.getConfigurableDisplayName(this.context, this.wallet))) {
            this.paytmPaymentsBankInfoLytBinding.txtPrimaryInfo.setTypeface(null, 1);
            this.paytmPaymentsBankInfoLytBinding.rbCardNumber.setChecked(true);
            this.paymentsBankViewModel.setSelectedInstrument(false);
            DirectPaymentBL.getInstance().setPaytmBaseView(this);
        }
    }

    private Drawable setVectorForPreLollipop(int i10, Context context) {
        return context.getResources().getDrawable(i10, context.getTheme());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterBroadCast(Context context) {
        try {
            MY3jR.aXYSYCVY(context).osx7Pl0E(this.broadcastReceiver);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void addOnBoardingData(CJRFetchBalanceResponse cJRFetchBalanceResponse) {
        if (cJRFetchBalanceResponse == null || cJRFetchBalanceResponse.getBody() == null || cJRFetchBalanceResponse.getBody().getMictLinesRegional() == null) {
            this.paymentsBankViewModel.mictLinesVisibility.set(8);
            return;
        }
        this.paytmPaymentsBankInfoLytBinding.llMictLines.removeAllViews();
        for (int i10 = 0; i10 < cJRFetchBalanceResponse.getBody().getMictLinesRegional().size(); i10++) {
            TextView textView = (TextView) LayoutInflater.from(this.context).inflate(R.layout.item_mict_lines, (ViewGroup) this.paytmPaymentsBankInfoLytBinding.llMictLines, false);
            textView.setText(cJRFetchBalanceResponse.getBody().getMictLinesRegional().get(i10));
            this.paytmPaymentsBankInfoLytBinding.llMictLines.addView(textView);
        }
        this.paymentsBankViewModel.mictLinesVisibility.set(0);
        if (TextUtils.isEmpty(cJRFetchBalanceResponse.getBody().getDisplayMessageRegional())) {
            this.paymentsBankViewModel.paybackVisibility.set(8);
        } else {
            this.paymentsBankViewModel.paybackVisibility.set(0);
            this.paymentsBankViewModel.displayTextPostPaid.set(cJRFetchBalanceResponse.getBody().getDisplayMessageRegional());
        }
        this.paymentsBankViewModel.termVisibility.set(0);
        String string = this.context.getString(R.string.pg_native_terms_postpaid);
        if (cJRFetchBalanceResponse.getBody().getFullTnCDetails() == null || TextUtils.isEmpty(cJRFetchBalanceResponse.getBody().getFullTnCDetails().getLink())) {
            this.paymentsBankViewModel.termsNConditionPostPaid.set(new SpannableString(string));
        } else {
            this.paymentsBankViewModel.termsNConditionPostPaid.set(getTermsSpannableString(string, this.context.getString(R.string.pg_native_terms_n_condition), cJRFetchBalanceResponse.getBody().getFullTnCDetails().getLink()));
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void closeCachierSheet() {
        this.instruments.closeCashierSheet();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        deselectView();
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void deselectView() {
        this.paymentsBankViewModel.alreadyOpened = false;
        this.paytmPaymentsBankInfoLytBinding.rbCardNumber.setChecked(false);
        this.paymentsBankViewModel.mictLinesVisibility.set(8);
        this.paymentsBankViewModel.paybackVisibility.set(8);
        this.paymentsBankViewModel.termVisibility.set(8);
        this.paymentsBankViewModel.hideAmount();
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void disableView(boolean z10) {
        enableDisableView(!z10);
    }

    public PaytmBaseView getBankView(PaymentModes paymentModes, boolean z10) {
        this.paytmPaymentsBankInfoLytBinding = (PaytmBankInfoBankofferBinding) W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.paytm_bank_info_bankoffer, null, false);
        this.wallet = paymentModes;
        BankOfferPaytmBankViewModel bankOfferPaytmBankViewModel = new BankOfferPaytmBankViewModel(this.context, paymentModes, this, this, this.isValid, z10);
        this.paymentsBankViewModel = bankOfferPaytmBankViewModel;
        this.paytmPaymentsBankInfoLytBinding.setBankViewModel(bankOfferPaytmBankViewModel);
        enableDisableView(this.isValid);
        setTSecondaryTextColor();
        this.view = this.paytmPaymentsBankInfoLytBinding.getRoot();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.REFRESH_PPB_POSTPAID_FILTER);
        MY3jR.aXYSYCVY(this.context.getApplicationContext()).eLbhX59K(this.broadcastReceiver, intentFilter);
        setSelectedViewBold(this.paymentsBankViewModel.isPasscodeRequired);
        if (z10) {
            this.paytmPaymentsBankInfoLytBinding.ivPaytmInstrumentIcon.setImageResource(R.drawable.ic_paytm_postpaid_fgm);
            return this;
        }
        VVpVRy.zPJpxWz(this.context).pIeOLUO0(paymentModes.getPayChannelOptions().get(0).getBankLogoUrl()).zPJpxWz(Integer.valueOf(R.drawable.ic_paytm_payments_bank)).aB0u11(Integer.valueOf(R.drawable.ic_ppbl_logo)).ivfTYNl(B7.AAnYcst.AUTOMATIC).oFBLnx7(this.paytmPaymentsBankInfoLytBinding.ivPaytmInstrumentIcon);
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public Boolean getIsLayoutClickedManually() {
        return null;
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PostpaidLocationListner
    public void goforPostPaidTransaction() {
        this.paymentsBankViewModel.goForPostPaidTransaction();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void hidePaymentProgressbar(View view) {
        onProgressStop();
        super.hidePaymentProgressbar(null);
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void markViewSelected() {
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1008 && i11 == -1 && !this.paymentsBankViewModel.isPostpaid) {
            goForTransaction(intent);
            return;
        }
        if (i10 == 1009 && i11 == -1 && this.paymentsBankViewModel.isPostpaid) {
            goForTransaction(intent);
            return;
        }
        if (i10 == 2222 && this.paymentsBankViewModel.isPostpaid) {
            if (i11 == -1) {
                setdata(intent);
            }
        } else if (i10 == 3456) {
            if (i11 != -1) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.PP_SECURITY_SHIELD_BACK_BUTTON));
                return;
            }
            DirectPaymentBL.getInstance().setSecurityShieldVerifiedForPostpaid(true);
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.PP_SECURITY_SHIELD_SUCCESS));
            if (this.paymentsBankViewModel.geoLocationRequiredInFetchBalance(PaymentCalcUtils.getNetPayableAmountInDouble(this.paymentsBankViewModel.getTotalInstantDiscount(), this.paymentsBankViewModel.getInstrumentConvenienceFee())).booleanValue() && LocationUtils.isLocationPermissionNotGiven(this.context)) {
                DirectPaymentBL.getInstance().setPostpaidLocationListner(this);
                LocationUtils.askLocationPermissionForOrFlow(this.context);
            } else {
                BankOfferPaytmBankViewModel bankOfferPaytmBankViewModel = this.paymentsBankViewModel;
                bankOfferPaytmBankViewModel.goForTransaction("", bankOfferPaytmBankViewModel.getAuthToken());
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void onFetchBalance(Boolean bool) {
        setTSecondaryTextColor();
        setSelectedViewBold(bool);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void onProceedClick(View view, Double d10) {
        this.paymentsBankViewModel.setProceedButtonView(view);
        this.paymentsBankViewModel.proceedClicked(view, d10.doubleValue());
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStart() {
        if (this.context instanceof AppCompatActivity) {
            TransactionProcessingBottomSheet transactionProcessingBottomSheet = new TransactionProcessingBottomSheet();
            this.transactionProcessingBottomSheet = transactionProcessingBottomSheet;
            transactionProcessingBottomSheet.show(((AppCompatActivity) this.context).getSupportFragmentManager(), TransactionProcessingBottomSheet.class.getSimpleName());
        } else {
            TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
            if (transactionDialogListener != null) {
                transactionDialogListener.showPaymentLoading();
            }
            super.showPaymentProgressbar(null);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStop() {
        TransactionProcessingBottomSheet transactionProcessingBottomSheet = this.transactionProcessingBottomSheet;
        if (transactionProcessingBottomSheet != null) {
            transactionProcessingBottomSheet.dismissAllowingStateLoss();
            return;
        }
        TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
        if (transactionDialogListener != null) {
            transactionDialogListener.hidePaymentLoading();
        }
        super.hidePaymentProgressbar(null);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        this.paymentsBankViewModel.payMethodSelected(null);
        PaytmBaseView.isOnceClicked = true;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        this.paymentsBankViewModel.refreshLayout();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void registerReciever(Context context, BroadcastReceiver broadcastReceiver) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.UNREGISTER_BROADCAST);
        MY3jR.aXYSYCVY(context.getApplicationContext()).eLbhX59K(broadcastReceiver, intentFilter);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setTransactionDialogListener(TransactionDialogListener transactionDialogListener) {
        this.transactionDialogListener = transactionDialogListener;
    }

    public void setdata(Intent intent) {
        String stringExtra = intent.getStringExtra(SDKConstants.LATITUDE);
        String stringExtra2 = intent.getStringExtra("long");
        if (Objects.equals(stringExtra, "") || Objects.equals(stringExtra2, "") || Objects.equals(stringExtra2, CJRNetworkConstants.LOCATION_DEFAULT_VALUE) || Objects.equals(stringExtra, CJRNetworkConstants.LOCATION_DEFAULT_VALUE) || stringExtra == null || stringExtra2 == null) {
            Context context = this.context;
            DialogUtility.showDialog(context, context.getString(R.string.pg_geolocation_capture_failure_msg), null);
            return;
        }
        DirectPaymentBL.getInstance().setLatitude(stringExtra);
        DirectPaymentBL.getInstance().setLongitude(stringExtra2);
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_CAPTURE));
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_SUCCESS));
        BankOfferPaytmBankViewModel bankOfferPaytmBankViewModel = this.paymentsBankViewModel;
        bankOfferPaytmBankViewModel.goForTransaction("", bankOfferPaytmBankViewModel.getAuthToken());
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void showPaymentProgressbar(View view) {
        onProgressStart();
        super.showPaymentProgressbar(null);
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void disablePostPaid() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public PostpaidLocationListner getPostpaidLocationListner() {
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void hidePaymentsLoader() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void setTSecondaryTextColor() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void setViewDeselected() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void setViewSelected() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void showAnimation() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void startCheckingOfferAnimation() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void stopCheckingOfferAnimation() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openTermsAndConditionBottomSheet(String str) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void changeOfferTextBgColor(boolean z10) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void setIsLayoutClickedManually(boolean z10) {
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setPayWithOtherPayModeListener(PayWithOtherInstrumentListener payWithOtherInstrumentListener) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void showPostpaidPaymentTextOnPayButton(String str) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void toggleProceed(boolean z10) {
    }
}
