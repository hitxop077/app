package net.one97.paytm.nativesdk.instruments.upicollect.viewmodel;

import Kc.AAnYcst;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AfGFIA;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.eventflux.sdk.GU39Hcg;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.flux.PGUpiEventFluxSubscriberImpl;
import net.one97.paytm.nativesdk.instruments.upicollect.UpiCollectValidateVpaPolicy;
import net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener;
import net.one97.paytm.nativesdk.instruments.upicollect.models.RecurringDetails;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiDeeplinkResponse;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel;
import net.one97.paytm.nativesdk.instruments.upicollect.models.VerifyVpaResponse;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiIntentProviderFragment;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiIntentWarningPopUpSheet;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.DeeplinkInfo;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiCollectViewModelNew extends BaseViewModel implements Response.ErrorListener, Response.Listener {
    private final String BHIM_UPI_COLLECT;
    private final String INVALID_VPA_ADDRESS;
    private final int LOWER_LIMIT_ID;
    private final int UPPER_LIMIT_ID;
    public JQAVH amount;
    private String cashierRequestId;
    private String cmId;
    private Context context;
    public JQAVH disableMessage;
    public ObservableInt disableMessageCollectVisibility;
    public ObservableInt disableMessageIntentVisibility;
    public ObservableInt errorMessageIntentVisibility;
    public JQAVH intentUserErrorMessage;
    private boolean isAlreadySelected;
    private boolean isPaytmPsp;
    public ObservableBoolean isProceedButtonClicked;
    private boolean isTimerDone;
    public ObservableBoolean isTransactionStated;
    private boolean isUpiActivityStarted;
    public AfGFIA isUpiCollectVerified;
    public boolean isUpiIntentAppSelected;
    private boolean isUpiIntentSelected;
    public ObservableBoolean isVerifyClickable;
    private boolean isVerifyNumericIdClicked;
    private boolean isVpaVerified;
    private UpiCollectListener listener;
    private String numericAddress;
    private PaymentModes paymentModes;
    private final String paytmPspLIst;
    private UpiOptionsModel selectedUpiOptionsModel;
    private String transId;
    public String upiAddress;
    private ArrayList<UpiOptionsModel> upiAppsInstalled;
    public ObservableInt upiCollectVisibility;
    private Uri.Builder upiDeepLink;
    public ObservableInt upiEligibilityNoteVisibility;
    public JQAVH upiEligibilityWarningNote;
    private UpiIntentProviderFragment upiIntentProviderFragment;
    public ObservableInt upiIntentSeparatorVisibility;
    public JQAVH upiLimitExhaustWarningNote;
    public ObservableInt upiLimitNoteVisibility;
    private HashMap<String, Boolean> upiPayModesMap;
    public ObservableInt verifiedIconVisibility;
    public ObservableInt verifiedNumericProgressVisibility;
    public ObservableInt verifiedNumericVisibility;
    public ObservableInt verifiedProgressVisibility;
    public JQAVH verifyMessage;
    public ObservableInt verifyNumericTextVisibility;
    public ObservableInt verifyTextColor;
    private String vpaAddress;
    private VpaBankAccountDetail vpaDetail;
    public ObservableInt vpaInputLayoutVisibility;
    public ObservableInt vpaListVisibility;
    public JQAVH vpaText;
    public JQAVH vpaVerifiedNumericText;

    public UpiCollectViewModelNew(Context context, PaymentModes paymentModes, UpiCollectListener upiCollectListener) {
        super(context, upiCollectListener);
        this.upiCollectVisibility = new ObservableInt(0);
        this.upiIntentSeparatorVisibility = new ObservableInt(0);
        this.amount = new JQAVH("");
        this.verifiedIconVisibility = new ObservableInt(8);
        this.verifiedNumericVisibility = new ObservableInt(8);
        this.vpaListVisibility = new ObservableInt(8);
        this.isUpiCollectVerified = new AfGFIA(Boolean.FALSE);
        this.verifiedProgressVisibility = new ObservableInt(8);
        this.verifiedNumericProgressVisibility = new ObservableInt(8);
        this.verifyMessage = new JQAVH("");
        this.vpaText = new JQAVH("");
        this.verifyNumericTextVisibility = new ObservableInt(8);
        this.verifyTextColor = new ObservableInt();
        this.isVerifyClickable = new ObservableBoolean(true);
        this.disableMessageIntentVisibility = new ObservableInt(8);
        this.errorMessageIntentVisibility = new ObservableInt(8);
        this.disableMessage = new JQAVH("");
        this.intentUserErrorMessage = new JQAVH("");
        this.disableMessageCollectVisibility = new ObservableInt(8);
        this.upiEligibilityNoteVisibility = new ObservableInt(8);
        this.upiLimitNoteVisibility = new ObservableInt(8);
        this.upiEligibilityWarningNote = new JQAVH("");
        this.upiLimitExhaustWarningNote = new JQAVH("");
        this.vpaVerifiedNumericText = new JQAVH("");
        this.isProceedButtonClicked = new ObservableBoolean(false);
        this.isTransactionStated = new ObservableBoolean(false);
        this.upiPayModesMap = new HashMap<>();
        this.LOWER_LIMIT_ID = 7;
        this.UPPER_LIMIT_ID = 11;
        this.cmId = null;
        this.isUpiActivityStarted = false;
        this.isTimerDone = false;
        this.isAlreadySelected = false;
        this.isUpiIntentSelected = true;
        this.isVerifyNumericIdClicked = true;
        this.isPaytmPsp = false;
        this.BHIM_UPI_COLLECT = "BHIM UPI COLLECT";
        this.INVALID_VPA_ADDRESS = "Invalid VPA address";
        this.paytmPspLIst = GTMLoader.getString(SDKConstants.KEY_PAYTM_PSP_LIST, "");
        this.isUpiIntentAppSelected = false;
        this.listener = upiCollectListener;
        this.context = context;
        this.vpaInputLayoutVisibility = new ObservableInt(8);
        this.paymentModes = paymentModes;
        populatePayModesMap();
        this.vpaInputLayoutVisibility.set(isUpiIntentEnabled() ? 0 : 8);
        this.upiCollectVisibility.set(isUpiCollectEnabled() ? 0 : 8);
        this.upiIntentSeparatorVisibility.set((isUpiCollectEnabled() && isUpiIntentEnabledAndNotSuppress()) ? 0 : 8);
    }

    private void OfferNotApplicable() {
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() || isUpiIntentSelected() || this.isVerifyNumericIdClicked || !this.isVpaVerified || getPaymentOffer() != null || getInstrumentConvenienceFee() > 0.0d) {
            return;
        }
        this.isProceedButtonClicked.set(true);
        proceedToPay(this.listener.getTransactionProcessor());
    }

    private boolean appInstalledOrNot(String str) {
        try {
            this.context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            LogUtility.e(UpiCollectViewModelNew.class.getSimpleName(), e10.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callProcessTransanctionForCollect(TransactionProcessor transactionProcessor) {
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()));
        HashMap<String, String> upiCollectParam = PayUtility.getUpiCollectParam(this.vpaAddress);
        if (!TextUtils.isEmpty(this.cmId)) {
            upiCollectParam.put(SDKConstants.KEY_PAYER_CMID, this.cmId);
        }
        if (isNativeJsonFlowEnabled()) {
            this.listener.closeKeyboard();
        }
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), strAddAuthDefaultParams, upiCollectParam);
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_COllECT);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", SDKConstants.AI_KEY_UPI_COLLECT));
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && DirectPaymentBL.getInstance().isWalletChecked() && !ValidationUtils.isPaytmOtpValidated(this.context)) {
            return;
        }
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_COllECT, SDKConstants.GA_KEY_NEW, TextUtils.isEmpty(this.upiAddress) ? "" : this.upiAddress.replace("@", ""));
        transactionProcessor.setPaymentType("upi_collect");
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setOfferBody(getPaymentOffer());
        transactionProcessor.setPaymentIntent(getUpdatedPaymentIntent(true));
        transactionProcessor.startTransaction(null);
    }

    private Pair<Boolean, String> isLimitExhaustUPI(String str) {
        return PaymentCalcUtils.isLimitExhaust(this.paymentModes) ? new Pair<>(Boolean.TRUE, this.paymentModes.getUserErrorMessage()) : PaymentCalcUtils.isLimitExhaustUPI(this.paymentModes, str, this.context);
    }

    private boolean isPaytmInIntentList() {
        Iterator<UpiOptionsModel> it2 = this.upiAppsInstalled.iterator();
        while (it2.hasNext()) {
            if (it2.next().getResolveInfo().activityInfo.packageName.equals("net.one97.paytm")) {
                return true;
            }
        }
        return false;
    }

    private boolean isPaytmPspVpa(String str) {
        if (!TextUtils.isEmpty(this.paytmPspLIst)) {
            for (String str2 : this.paytmPspLIst.split(",")) {
                if (str.contains(str2)) {
                    this.isPaytmPsp = true;
                    return true;
                }
            }
        }
        this.isPaytmPsp = false;
        return false;
    }

    private boolean isToShowUpiIntentWarning() {
        return !PaymentModeUtils.isUpiPushEnabled() && isUpiIntentEnabled() && isPaytmInIntentList();
    }

    private boolean isVPAInvalid(TransactionProcessor transactionProcessor) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return true;
        }
        if (!this.isNumericIDSelected && TextUtils.isEmpty(this.vpaAddress)) {
            this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_native_enter_vpa_address_new));
            PayUtility.sendPayClickedErrorGAEvent("BHIM UPI COLLECT", "Invalid VPA address");
            return true;
        }
        if (!this.isNumericIDSelected && checkIfPaytmPsp(Arrays.asList(this.vpaAddress.split("@")))) {
            return true;
        }
        if (!this.isNumericIDSelected && !this.vpaAddress.matches(SDKConstants.VPA_REGEX)) {
            this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_invalid_upi_id_new));
            PayUtility.sendPayClickedErrorGAEvent("BHIM UPI COLLECT", "Invalid VPA address");
            return true;
        }
        if (this.isNumericIDSelected && TextUtils.isEmpty(this.numericAddress)) {
            this.verifyNumericTextVisibility.set(8);
            this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_native_enter_numeric_address));
            PayUtility.sendPayClickedErrorGAEvent("BHIM UPI COLLECT", "Invalid VPA address");
            return true;
        }
        if (this.isNumericIDSelected && (this.numericAddress.length() <= 7 || this.numericAddress.length() >= 11)) {
            this.verifyNumericTextVisibility.set(8);
            this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_invalid_numeric_id));
            PayUtility.sendPayClickedErrorGAEvent("BHIM UPI COLLECT", "Invalid VPA address");
            return true;
        }
        if (checkValidatePromoText()) {
            return true;
        }
        boolean z10 = this.isVpaVerified;
        if (!z10 && this.isNumericIDSelected) {
            this.verifyNumericTextVisibility.set(0);
            this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_verify_numeric_id));
            return true;
        }
        if (z10 || this.isNumericIDSelected || !DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            return false;
        }
        this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_verify_vpa_id));
        return true;
    }

    private void onResponseSubsFlow(VerifyVpaResponse verifyVpaResponse, TransactionProcessor transactionProcessor, boolean z10) {
        RecurringDetails recurringDetails = verifyVpaResponse.getBody().getRecurringDetails();
        if (verifyVpaResponse.getBody().getResultInfo() != null) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams("Validate VPA status", "App_Validate_VPA_status", "UPI_Autopay_input", verifyVpaResponse.getBody().getResultInfo().getResultCode(), verifyVpaResponse.getBody().getResultInfo().getResultMsg()));
        }
        if (recurringDetails == null) {
            this.isVpaVerified = false;
            this.verifiedIconVisibility.set(8);
            this.isUpiCollectVerified.setValue(Boolean.FALSE);
            this.verifyNumericTextVisibility.set(8);
            if (this.isNumericIDSelected) {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_subs_psp_recurring_numeric_error_text));
                return;
            } else {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_subs_psp_recurring_vpa_error_text));
                return;
            }
        }
        if (!recurringDetails.getPspSupportedRecurring().booleanValue() || !recurringDetails.getBankSupportedRecurring().booleanValue()) {
            if (recurringDetails.getPspSupportedRecurring().booleanValue() && !recurringDetails.getBankSupportedRecurring().booleanValue()) {
                this.isVpaVerified = false;
                this.verifiedIconVisibility.set(8);
                this.verifiedNumericVisibility.set(8);
                this.isUpiCollectVerified.setValue(Boolean.FALSE);
                this.verifyNumericTextVisibility.set(8);
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_subs_upi_linked_bank_not_supported));
                return;
            }
            this.isVpaVerified = false;
            this.verifiedIconVisibility.set(8);
            this.isUpiCollectVerified.setValue(Boolean.FALSE);
            this.verifyNumericTextVisibility.set(8);
            if (this.isNumericIDSelected) {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_subs_psp_recurring_numeric_error_text));
                return;
            } else {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_subs_psp_recurring_vpa_error_text));
                return;
            }
        }
        if (!this.isNumericIDSelected) {
            this.verifiedIconVisibility.set(0);
        } else if (!TextUtils.isEmpty(this.numericAddress)) {
            this.verifiedNumericVisibility.set(0);
            this.vpaVerifiedNumericText.set(this.context.getString(R.string.pg_verified_numeric_id) + " " + verifyVpaResponse.getBody().getVpa());
            this.verifyNumericTextVisibility.set(8);
        }
        this.isUpiCollectVerified.setValue(Boolean.TRUE);
        String vpa = verifyVpaResponse.getBody().getVpa();
        this.upiAddress = vpa;
        String strSubstring = vpa.substring(vpa.indexOf(64));
        this.upiAddress = strSubstring;
        sendEventAppInvokeUpiCollect(strSubstring);
        this.verifyNumericTextVisibility.set(8);
        this.listener.changeVpaEditTextUi(false, SDKConstants.VPA_VERIFIED);
        if (isNumericCollectSelected() || !MerchantBL.getMerchantInstance().getAOAMerchant()) {
            this.vpaAddress = verifyVpaResponse.getBody().getVpa();
        }
        this.isVpaVerified = true;
        if (!TextUtils.isEmpty(this.vpaAddress) && this.isVpaVerified && isPaytmPspVpa(this.vpaAddress) && isToShowUpiIntentWarning()) {
            this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_paytm_collect_upi_error));
        }
        if (z10) {
            if (isBankOfferApplicable() && isBankOfferNotFetch()) {
                fetchChargesAndOffer();
            } else {
                proceedToPay(transactionProcessor);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onValidateVPAErrorResponse(VerifyVpaResponse verifyVpaResponse, TransactionProcessor transactionProcessor, boolean z10) {
        this.isVerifyClickable.set(true);
        if (!this.isNumericIDSelected) {
            this.isVpaVerified = true;
        }
        this.verifiedProgressVisibility.set(8);
        if (z10) {
            proceedToPay(this.listener.getTransactionProcessor());
        } else {
            fetchChargesAndOffer();
        }
        if (!DirectPaymentBL.getInstance().isSubsCriptionFlow() || verifyVpaResponse == null || verifyVpaResponse.getBody() == null || verifyVpaResponse.getBody().getResultInfo() == null) {
            return;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams("Validate VPA status", "App_Validate_VPA_status", "UPI_Autopay_input", verifyVpaResponse.getBody().getResultInfo().getResultCode(), verifyVpaResponse.getBody().getResultInfo().getResultMsg()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onValidateVPAResponse(VerifyVpaResponse verifyVpaResponse, TransactionProcessor transactionProcessor, boolean z10) {
        this.isVerifyClickable.set(true);
        if (verifyVpaResponse == null || verifyVpaResponse.getBody() == null) {
            return;
        }
        if (verifyVpaResponse.getBody().getCmId() != null) {
            this.cmId = verifyVpaResponse.getBody().getCmId();
        } else {
            this.cmId = null;
        }
        if (!this.isNumericIDSelected) {
            this.verifiedProgressVisibility.set(8);
        }
        if (verifyVpaResponse.getBody().getResultInfo() != null && SDKConstants.ERROR_CODE_501.equals(verifyVpaResponse.getBody().getResultInfo().getResultCode())) {
            if (this.isNumericIDSelected) {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_vpa_validate_error_on_upi_number));
                return;
            } else {
                this.isVpaVerified = true;
                return;
            }
        }
        if (verifyVpaResponse.getBody() != null && verifyVpaResponse.getBody().getResultInfo() != null && verifyVpaResponse.getBody().getResultInfo().getResultMsg().equalsIgnoreCase(this.context.getString(R.string.pg_upi_rate_limit_msg))) {
            Context context = this.context;
            Toast.makeText(context, context.getString(R.string.pg_upi_id_too_many_attempts), 1).show();
            return;
        }
        if (verifyVpaResponse.getBody().getValid() == null && (verifyVpaResponse.getBody().getResultInfo() == null || verifyVpaResponse.getBody().getResultInfo().getResultMsg() == null)) {
            return;
        }
        if (verifyVpaResponse.getBody().getValid() == null || !verifyVpaResponse.getBody().getValid().booleanValue()) {
            this.isVpaVerified = false;
            this.verifiedIconVisibility.set(8);
            this.verifiedNumericVisibility.set(8);
            this.isUpiCollectVerified.setValue(Boolean.FALSE);
            this.verifyNumericTextVisibility.set(8);
            this.listener.changeVpaEditTextUi(true, verifyVpaResponse.getBody().getResultInfo().getResultMsg());
            return;
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            onResponseSubsFlow(verifyVpaResponse, this.listener.getTransactionProcessor(), z10);
            upiGaEvents(SDKConstants.GA_EVENT_ACTION_VERIFY_VPA_CLICK_SUCCESS);
            return;
        }
        if (this.isNumericIDSelected) {
            if (!TextUtils.isEmpty(this.numericAddress)) {
                this.verifiedNumericVisibility.set(0);
                String vpa = verifyVpaResponse.getBody().getVpa();
                this.vpaVerifiedNumericText.set(this.context.getString(R.string.pg_verified_numeric_id) + " " + vpa);
                this.verifyNumericTextVisibility.set(8);
            }
            upiGaEvents(SDKConstants.GA_EVENT_ACTION_VERIFY_NUMERICID_CLICK_SUCCESS);
        }
        this.isUpiCollectVerified.setValue(Boolean.TRUE);
        if (isNumericCollectSelected() || !MerchantBL.getMerchantInstance().getAOAMerchant()) {
            this.vpaAddress = verifyVpaResponse.getBody().getVpa();
        }
        if (verifyVpaResponse.getBody().getCmId() != null) {
            this.upiAddress = verifyVpaResponse.getBody().getCmId();
        } else {
            String vpa2 = verifyVpaResponse.getBody().getVpa();
            this.upiAddress = vpa2;
            if (vpa2 != null) {
                this.upiAddress = vpa2.substring(vpa2.indexOf(64));
            }
        }
        sendEventAppInvokeUpiCollect(this.upiAddress);
        this.listener.changeVpaEditTextUi(false, SDKConstants.VPA_VERIFIED);
        this.isVpaVerified = true;
        if (!TextUtils.isEmpty(this.vpaAddress) && this.isVpaVerified && isPaytmPspVpa(this.vpaAddress) && isToShowUpiIntentWarning()) {
            this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_paytm_collect_upi_error));
        }
        if (this.isNumericIDSelected && (!this.isVerifyNumericIdClicked || z10)) {
            this.isProceedButtonClicked.set(true);
            proceedToPay(this.listener.getTransactionProcessor());
        }
        if (this.isNumericIDSelected || !z10) {
            return;
        }
        proceedToPay(this.listener.getTransactionProcessor());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008e A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:2:0x0000, B:4:0x0024, B:23:0x008e, B:25:0x00a4, B:27:0x00b8, B:26:0x00b5, B:9:0x0032, B:11:0x0044, B:15:0x0053, B:19:0x0062, B:21:0x0078, B:22:0x007b), top: B:31:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4 A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:2:0x0000, B:4:0x0024, B:23:0x008e, B:25:0x00a4, B:27:0x00b8, B:26:0x00b5, B:9:0x0032, B:11:0x0044, B:15:0x0053, B:19:0x0062, B:21:0x0078, B:22:0x007b), top: B:31:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b5 A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:2:0x0000, B:4:0x0024, B:23:0x008e, B:25:0x00a4, B:27:0x00b8, B:26:0x00b5, B:9:0x0032, B:11:0x0044, B:15:0x0053, B:19:0x0062, B:21:0x0078, B:22:0x007b), top: B:31:0x0000 }] */
    private void openUpiApplication() {
        Context context;
        try {
            ActivityInfo activityInfo = this.selectedUpiOptionsModel.getResolveInfo().activityInfo;
            ComponentName componentName = new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name);
            Intent intent = new Intent("android.intent.action.VIEW");
            if (MerchantBL.getMerchantInstance().isOffusAndNotDeeplink() && DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                intent.setData(Uri.parse(this.upiDeepLink.toString()));
                intent.setComponent(componentName);
                context = this.context;
                if (context instanceof Activity) {
                    ((AppCompatActivity) context).startActivityForResult(intent, UpiCollectViewNew.REQUEST_CODE_UPI_APP);
                    DirectPaymentBL.getInstance().setUpiOptionsModel(this.selectedUpiOptionsModel);
                } else {
                    context.startActivity(intent);
                }
            } else if (this.selectedUpiOptionsModel.getResolveInfo().activityInfo.packageName.contains("net.one97.paytm")) {
                Uri.Builder builderAppendQueryParameter = this.upiDeepLink.scheme("paytmmp").appendQueryParameter(DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.KEY_UTM_SOURCE_MANDATE : SDKConstants.KEY_UTM_SOURCE, MerchantBL.getMerchantInstance().getAOAMerchant() ? SDKConstants.UTM_VALUE_AOAONUS : SDKConstants.UTM_VALUE_PG_ONLINE);
                if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                    registerPGUpiIntentEventFlux();
                }
                UpiUtils.startMTIntentFlow(this.context, builderAppendQueryParameter.toString());
                DirectPaymentBL.getInstance().setUpiOptionsModel(this.selectedUpiOptionsModel);
            } else {
                intent.setData(Uri.parse(this.upiDeepLink.toString()));
                intent.setComponent(componentName);
                context = this.context;
                if (context instanceof Activity) {
                    ((AppCompatActivity) context).startActivityForResult(intent, UpiCollectViewNew.REQUEST_CODE_UPI_APP);
                    DirectPaymentBL.getInstance().setUpiOptionsModel(this.selectedUpiOptionsModel);
                } else {
                    context.startActivity(intent);
                }
            }
            this.isUpiActivityStarted = true;
        } catch (Exception e10) {
            this.listener.hideLoaderOnPayButton();
            LogUtility.e("UpiCollectViewModel", "Something went wrong when opening application" + e10.toString());
        }
    }

    private void populatePayModesMap() {
        if (this.paymentModes != null) {
            for (int i10 = 0; i10 < this.paymentModes.getPayChannelOptions().size(); i10++) {
                this.upiPayModesMap.put(this.paymentModes.getPayChannelOptions().get(i10).getChannelCode(), Boolean.TRUE);
            }
        }
    }

    private void registerPGUpiIntentEventFlux() {
        new PGUpiEventFluxSubscriberImpl(new PGUpiEventListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew.6
            @Override // net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener
            public void onStatusReceived(GU39Hcg gU39Hcg) {
                UpiCollectViewModelNew upiCollectViewModelNew = UpiCollectViewModelNew.this;
                upiCollectViewModelNew.makeTxnStatusRequest(upiCollectViewModelNew.listener.getTransactionProcessor());
            }
        }).subscribe();
    }

    private void sendEventAppInvokeUpiCollect(String str) {
        if (MerchantBL.getMerchantInstance().isTransparentAppInvoke() || MerchantBL.getMerchantInstance().isAppInvoke()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_NEW_UPI_ENTERED, str));
        }
    }

    private void setAmountIfNeeded() {
        this.amount.set("");
    }

    private void upiGaEvents(String str) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_EVENT_CATEGORY_UPI_COLLECT, str, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), "android", MerchantBL.getMerchantInstance().isOffus()));
    }

    public void bhimUpiClicked(View view) {
        if (this.isAlreadySelected) {
            return;
        }
        this.isAlreadySelected = true;
        if (DirectPaymentBL.getInstance().lastInsufficuentAmountError != null) {
            DirectPaymentBL.getInstance().lastInsufficuentAmountError.set("");
        }
        if (this.vpaInputLayoutVisibility.get() == 0) {
            hideBhimUpi();
            this.listener.closeKeyboard();
        } else {
            setSelected(true);
            setAmountIfNeeded();
            if (!MerchantBL.getMerchantInstance().getSupressUpiAppsFlag()) {
                this.listener.showUpiIntent();
            }
            this.listener.changeArrowIcon(true);
            this.listener.selectView();
        }
        PayUtility.sendDefaultPaymodeGAEvent();
        PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
        PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
        if (this.isUpiIntentSelected) {
            checkValidatePromoText(false);
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_CLICKED, SDKConstants.AI_KEY_UPI_COLLECT, "YES"));
        }
        if (!PaymentModeUtils.isUpiIntentEnabled() || MerchantBL.getMerchantInstance().getSupressUpiAppsFlag()) {
            this.upiCollectVisibility.set(PaymentModeUtils.isUpiCollectEnabled() ? 0 : 8);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        if (!this.isUpiIntentAppSelected || !isUpiIntentEnabled()) {
            this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent(PayMethodType.UPI.name(), null, null, null, null, Double.valueOf(getTotalInstantDiscount()), null);
        } else {
            cardPaymentIntentData.setAccountType(SDKConstants.UPI_INTENT);
            this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent(PayMethodType.UPI.name(), null, null, cardPaymentIntentData, null, Double.valueOf(getTotalInstantDiscount()), SDKConstants.UPI_INTENT);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        paymentOption.setTransactionAmount(PaymentCalcUtils.getDiffAmount() + "");
        paymentOption.setPayMethod(PayMethodType.UPI.name());
        paymentOption.setVpa(this.vpaAddress);
        paymentOption.setApplySubvention(false);
        paymentOption.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        return paymentOption;
    }

    public boolean checkIfPaytmPsp(List<String> list) {
        if (list.size() <= 1 || !((DirectPaymentBL.getInstance().isSubsCriptionFlow() || GTMLoader.getBoolean(SDKConstants.PG_KEY_DISABLE_PAYTM_PSP_COLLECT, false)) && list.get(1).equalsIgnoreCase("paytm"))) {
            return false;
        }
        this.listener.changeVpaEditTextUi(true, this.context.getString(R.string.pg_paytm_psp_collect_error));
        return true;
    }

    public void fetchDeepLinkForIntentFlow(TransactionProcessor transactionProcessor) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        try {
            if (!appInstalledOrNot(this.selectedUpiOptionsModel.getResolveInfo().activityInfo.packageName)) {
                Context context = this.context;
                Toast.makeText(context, context.getString(R.string.pg_app_not_installed), 1).show();
                return;
            }
            if (checkValidatePromoText()) {
                return;
            }
            PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_INTENT, SDKConstants.GA_KEY_NEW, this.selectedUpiOptionsModel.getAppName());
            PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, null);
            paymentInstrument.setRequestBody(PaymentUtility.INSTANCE.getUpiIntentRequestBody(this.selectedUpiOptionsModel.getAppName()));
            paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_INTENT);
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
            if (isNativeJsonFlowEnabled()) {
                paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
            } else {
                paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
            }
            transactionProcessor.setPaymentInstruments(paymentInstrument);
            transactionProcessor.setPaymentType(BaseViewModel.PaymentType.UPI_INTENT);
            transactionProcessor.setTransactionProcessorListener(new TransactionProcessorListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew.5
                @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
                public void onIntentFlowComplete() {
                    if (UpiCollectViewModelNew.this.listener != null) {
                        UpiCollectViewModelNew.this.listener.onIntentFlowComplete();
                    }
                }

                @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
                public void onProcessTransactionResponse(Object obj) {
                    UpiCollectViewModelNew.this.onResponse(obj);
                }
            });
            DirectPaymentBL.getInstance().setPromoCodeBankOfferAI("");
            transactionProcessor.setPaymentIntent(getUpdatedPaymentIntent(true));
            transactionProcessor.startTransaction(null);
            UpiIntentProviderFragment upiIntentProviderFragment = this.upiIntentProviderFragment;
            if (upiIntentProviderFragment == null || !upiIntentProviderFragment.isVisible()) {
                return;
            }
            this.upiIntentProviderFragment.dismiss();
        } catch (Exception unused) {
            Context context2 = this.context;
            Toast.makeText(context2, context2.getString(R.string.pg_app_not_installed), 1).show();
        }
    }

    public String getCashierRequestId() {
        return this.cashierRequestId;
    }

    public String getNetPayableAmount() {
        return PaymentCalcUtils.getNetPayableAmount(getTotalInstantDiscount(), getInstrumentConvenienceFee());
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return PayMethodType.UPI.name();
    }

    public VpaBankAccountDetail getPrimaryVpa() {
        List<VpaBankAccountDetail> allUnFilteredVpas = UpiUtils.getAllUnFilteredVpas();
        if (allUnFilteredVpas == null || allUnFilteredVpas.size() <= 0) {
            return null;
        }
        return allUnFilteredVpas.get(0);
    }

    public UpiOptionsModel getSelectedUpiOptionsModel() {
        return this.selectedUpiOptionsModel;
    }

    public String getTransId() {
        return this.transId;
    }

    public ArrayList<UpiOptionsModel> getUpiAppsInstalled() {
        return this.upiAppsInstalled;
    }

    public Object getVerifyResponseModel() {
        return ConvenienceFeeController.INSTANCE.getInstance().getVerifyResponseModel(getUpdatedPaymentIntent());
    }

    public VpaBankAccountDetail getVpaDetail() {
        return this.vpaDetail;
    }

    public void hideBhimUpi() {
        setSelected(false);
        this.amount.set("");
        this.listener.clearVpaAddress();
        this.vpaInputLayoutVisibility.set(8);
        this.listener.changeArrowIcon(false);
        this.verifiedNumericVisibility.set(8);
        this.isAlreadySelected = false;
        clearChargesAndOffer();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isChargesFetchAble() {
        return this.isUpiIntentAppSelected || this.listener.isUpiCollectSelected();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isEmiHybridDisabled() {
        return this.paymentModes.isEmiHybridDisabled();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isHybridDisabled() {
        return this.paymentModes.isHybridDisabled();
    }

    public Pair<Boolean, String> isLimitExhaustUpiCollect() {
        return isLimitExhaustUPI("UPI");
    }

    public Pair<Boolean, String> isLimitExhaustUpiIntent() {
        return isLimitExhaustUPI(SDKConstants.UPI_PUSH);
    }

    public boolean isNumericCollectSelected() {
        return this.isNumericIDSelected;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isOfferFetchAble() {
        return this.isVpaVerified;
    }

    public boolean isUpiActivityStarted() {
        return this.isUpiActivityStarted;
    }

    public boolean isUpiCollectEnabled() {
        if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAmount())) {
            double d10 = AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount());
            if (d10 > 0.0d && !PaymentModeUtils.isUpiCollectEnabledForAmount(d10)) {
                return false;
            }
        }
        return this.upiPayModesMap.get("UPI") != null && this.upiPayModesMap.get("UPI").booleanValue();
    }

    public boolean isUpiIntentEnabled() {
        ArrayList<UpiOptionsModel> arrayList;
        return DirectPaymentBL.getInstance().isNativeJsonRequestSupported() && this.upiPayModesMap.get("UPIPUSH") != null && this.upiPayModesMap.get("UPIPUSH").booleanValue() && (arrayList = this.upiAppsInstalled) != null && arrayList.size() > 0;
    }

    public boolean isUpiIntentEnabledAndNotSuppress() {
        return PaymentModeUtils.isUpiIntentEnabled() && !MerchantBL.getMerchantInstance().getSupressUpiAppsFlag();
    }

    public boolean isUpiIntentSelected() {
        return this.isUpiIntentSelected;
    }

    public boolean isVpaVerified() {
        return this.isVpaVerified;
    }

    public void makeTxnStatusRequest(TransactionProcessor transactionProcessor) {
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NativeSdkGtmLoader.getUpiTransactionStatus(), PayUtility.getUpiCollectWithAppParam(getTransId(), getCashierRequestId()));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_INTENT);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.UPI_INTENT);
        transactionProcessor.makeTransactionStatusRequest(getTransId(), null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onChargesAndOfferFetched() {
        super.onChargesAndOfferFetched();
        OfferNotApplicable();
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) {
        this.listener.hideFetchDeeplinkDialog();
        this.listener.hideLoaderOnPayButton();
        if (this.isTimerDone) {
            Context context = this.context;
            Toast.makeText(context, context.getString(R.string.pg_native_some_went_wrong), 0).show();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onOfferNotApplicable() {
        super.onOfferNotApplicable();
        OfferNotApplicable();
    }

    @Override // com.android.volley.Response.Listener
    public void onResponse(Object obj) {
        String deeplink;
        if (obj instanceof DeeplinkInfo) {
            this.isTimerDone = true;
            DeeplinkInfo deeplinkInfo = (DeeplinkInfo) obj;
            deeplink = deeplinkInfo.getDeepLink();
            this.transId = deeplinkInfo.getTransId();
            this.cashierRequestId = deeplinkInfo.getCashierRequestId();
        } else if (obj instanceof UpiDeeplinkResponse) {
            UpiDeeplinkResponse upiDeeplinkResponse = (UpiDeeplinkResponse) obj;
            deeplink = upiDeeplinkResponse.getBody().getDeeplink();
            this.transId = upiDeeplinkResponse.getBody().getTransId();
            this.cashierRequestId = upiDeeplinkResponse.getBody().getCashierRequestId();
        } else {
            deeplink = "";
        }
        if (!TextUtils.isEmpty(deeplink)) {
            this.upiDeepLink = Uri.parse(deeplink).buildUpon();
            this.listener.hideFetchDeeplinkDialog();
            if (this.isTimerDone) {
                openUpiApplication();
                return;
            }
            return;
        }
        this.listener.hideFetchDeeplinkDialog();
        this.listener.hideLoaderOnPayButton();
        if (this.isTimerDone) {
            Context context = this.context;
            Toast.makeText(context, context.getString(R.string.pg_native_some_went_wrong), 0).show();
        }
    }

    public void onUpiAppClick(View view) {
        UpiIntentWarningPopUpSheet.getInstance(new UpiIntentWarningPopUpSheet.UpiIntentWarningPopUp() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew.1
            @Override // net.one97.paytm.nativesdk.instruments.upicollect.view.UpiIntentWarningPopUpSheet.UpiIntentWarningPopUp
            public void proceed() {
                UpiCollectViewModelNew.this.openUpiIntentList();
            }
        }).show(((AppCompatActivity) this.context).getSupportFragmentManager(), UpiIntentWarningPopUpSheet.class.getSimpleName());
    }

    public void openUpiIntentList() {
        this.listener.clearVpaAddress();
        clearChargesAndOffer();
        this.isUpiIntentAppSelected = true;
        UpiIntentProviderFragment upiIntentProviderFragment = UpiIntentProviderFragment.getInstance();
        this.upiIntentProviderFragment = upiIntentProviderFragment;
        upiIntentProviderFragment.setUpiCollectViewModel(this);
        this.upiIntentProviderFragment.show(((AppCompatActivity) this.context).getSupportFragmentManager(), UpiIntentProviderFragment.class.getSimpleName());
    }

    public void proceedToPay(final TransactionProcessor transactionProcessor) {
        if (((Boolean) isLimitExhaustUpiCollect().first).booleanValue() || isVPAInvalid(transactionProcessor)) {
            return;
        }
        if (this.isPaytmPsp && DeviceInfoUtils.isPaytmApp(this.context) && PaymentModeUtils.isUpiPushEnabled()) {
            PaytmSDK.getUpiCallBackListener().checkPaytmVpa((Activity) this.context, this.vpaAddress, new UpiPushCallbackListener.CheckPaytmVpaListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew.3
                @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckPaytmVpaListener
                public void onResponse(VpaBankAccountDetail vpaBankAccountDetail) {
                    if (vpaBankAccountDetail == null) {
                        UpiCollectViewModelNew.this.callProcessTransanctionForCollect(transactionProcessor);
                        return;
                    }
                    UpiCollectViewModelNew.this.vpaDetail = vpaBankAccountDetail;
                    UpiCollectViewModelNew upiCollectViewModelNew = UpiCollectViewModelNew.this;
                    upiCollectViewModelNew.startUpiPush(upiCollectViewModelNew.context, vpaBankAccountDetail, SDKConstants.PUSH_FROM_COLLECT, UpiCollectViewModelNew.this.getNetPayableAmount(), false, UpiCollectViewModelNew.this.listener.getTransactionProcessor());
                }
            });
        } else {
            callProcessTransanctionForCollect(transactionProcessor);
        }
    }

    public void proceedToPayUpi(boolean z10, TransactionProcessor transactionProcessor) {
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            upiIntentGaEvents(SDKConstants.GA_EVENT_CATEGORY_UPI_INTENT_SUBS);
        } else {
            upiIntentGaEvents(SDKConstants.GA_EVENT_CATEGORY_UPI_INTENT);
        }
        if (((Boolean) isLimitExhaustUpiIntent().first).booleanValue()) {
            return;
        }
        transactionProcessor.setUserConsentOnConvertAddNPay(z10);
        if (this.selectedUpiOptionsModel == null) {
            return;
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", SDKConstants.AI_KEY_UPI_INTENT));
        }
        if (checkValidatePromoText(false)) {
            return;
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && DirectPaymentBL.getInstance().isWalletChecked() && !ValidationUtils.isPaytmOtpValidated(this.context)) {
            return;
        }
        fetchDeepLinkForIntentFlow(transactionProcessor);
    }

    public void refreshLayout() {
        setAmountIfNeeded();
        clearChargesAndOffer();
    }

    public void setNumericCollectSelected(boolean z10) {
        this.isNumericIDSelected = z10;
    }

    public void setSelectedUpiOptionsModel(UpiOptionsModel upiOptionsModel) {
        this.selectedUpiOptionsModel = upiOptionsModel;
    }

    public void setUpiActivityStarted(boolean z10) {
        this.isUpiActivityStarted = z10;
    }

    public void setUpiAppsInstalled(ArrayList<UpiOptionsModel> arrayList) {
        this.upiAppsInstalled = arrayList;
    }

    public void setUpiIntentSelected(boolean z10) {
        this.isUpiIntentSelected = z10;
        if (z10) {
            if (SDKUtility.isAppInvokeFlow()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_CLICKED, SDKConstants.AI_KEY_UPI_INTENT, "YES"));
            }
            this.listener.changeVpaEditTextUi(false, null);
            fetchChargesAndOffer();
        }
    }

    public void setVpaVerified(boolean z10) {
        this.isVpaVerified = z10;
    }

    public boolean shouldBypassValidateVpaForDeferredFlow() {
        return UpiCollectValidateVpaPolicy.shouldBypassValidateVpa(DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk(), DirectPaymentBL.getInstance().isSubsCriptionFlow(), this.isNumericIDSelected);
    }

    public void upiIntentGaEvents(String str) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPIIntent(str, SDKConstants.GA_EVENT_ACTION_VERIFY_UPI_INTENT_APP_CLICK, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getMid(), "android", this.selectedUpiOptionsModel.getAppName(), PaymentCalcUtils.getFlowTypeWallet(), MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS));
    }

    public void verifyNumericID(View view) {
        this.isNumericIDSelected = true;
        verifyVPA(null, false);
        upiGaEvents(SDKConstants.GA_EVENT_ACTION_VERIFY_NUMERICID_CLICK);
    }

    public void verifyNumericIDClicked(boolean z10, View view) {
        this.isVerifyNumericIdClicked = z10;
        verifyNumericID(view);
    }

    public void verifyVPA(View view) {
        String str;
        if (this.vpaAddress != null && ((str = this.numericAddress) == null || str.isEmpty())) {
            this.isNumericIDSelected = false;
            verifyVPA(null, true);
            upiGaEvents(SDKConstants.GA_EVENT_ACTION_VERIFY_VPA_CLICK);
        } else {
            if (this.numericAddress == null) {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_native_enter_vpa_address_new));
                return;
            }
            this.isNumericIDSelected = true;
            verifyVPA(null, true);
            upiGaEvents(SDKConstants.GA_EVENT_ACTION_VERIFY_NUMERICID_CLICK);
        }
    }

    public void vpaAddressBeforeTextChange(Editable editable) {
        if (UpiUtils.isNumericVPADisabled() || editable.toString().trim().isEmpty() || !TextUtils.isDigitsOnly(editable)) {
            this.vpaAddress = editable.toString().trim();
            this.numericAddress = "";
        } else {
            this.numericAddress = editable.toString().trim();
            this.vpaAddress = "";
        }
        this.verifiedIconVisibility.set(8);
        this.verifiedNumericVisibility.set(8);
        this.isUpiCollectVerified.setValue(Boolean.FALSE);
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            this.verifyMessage.set(this.context.getString(R.string.pg_verify_vpa));
            this.verifyTextColor.set(SafeColors.color(this.context, AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
        }
    }

    private void verifyVPA(final TransactionProcessor transactionProcessor, final boolean z10) {
        if (TextUtils.isEmpty(this.vpaAddress) && !this.isNumericIDSelected) {
            this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_native_enter_vpa_address_new));
            return;
        }
        if (this.isNumericIDSelected || !checkIfPaytmPsp(Arrays.asList(this.vpaAddress.split("@")))) {
            if (this.isNumericIDSelected && TextUtils.isEmpty(this.numericAddress)) {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_native_enter_numeric_address));
                return;
            }
            if (!this.isNumericIDSelected && !this.vpaAddress.matches(SDKConstants.VPA_REGEX)) {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_invalid_upi_id_new));
                return;
            }
            if (this.isNumericIDSelected && (this.numericAddress.length() <= 7 || this.numericAddress.length() >= 11)) {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_invalid_numeric_id));
                return;
            }
            if (!this.isNumericIDSelected && this.vpaAddress.trim().contains(" ")) {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_invalid_upi_id_new));
                return;
            }
            if (this.isNumericIDSelected && this.numericAddress.trim().contains(" ")) {
                this.listener.changeVpaEditTextUi(true, this.context.getResources().getString(R.string.pg_invalid_numeric_id));
                return;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_HANDLE_ENTERED, MerchantBL.getMerchantInstance().getOrderId(), this.vpaAddress, MerchantBL.getMerchantInstance().getMid()));
            if (NetworkUrlUtils.isNetworkAvailable(this.context)) {
                if (shouldBypassValidateVpaForDeferredFlow()) {
                    onValidateVPAErrorResponse(null, transactionProcessor, z10);
                    return;
                }
                this.isVerifyClickable.set(false);
                if (!this.isNumericIDSelected) {
                    if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                        this.verifiedProgressVisibility.set(0);
                    }
                } else {
                    this.listener.changeVpaEditTextUi(false, "");
                }
                String str = this.isNumericIDSelected ? this.numericAddress : this.vpaAddress;
                this.listener.showLoaderOnPayButton();
                NativeSDKRepository.INSTANCE.getInstance().validateVPA(str, new NativeSDKRepository.Callback<VerifyVpaResponse>() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew.2
                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onErrorResponse(VolleyError volleyError, VerifyVpaResponse verifyVpaResponse) {
                        UpiCollectViewModelNew.this.listener.hideLoaderOnPayButton();
                        UpiCollectViewModelNew.this.onValidateVPAErrorResponse(verifyVpaResponse, transactionProcessor, z10);
                    }

                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onResponse(VerifyVpaResponse verifyVpaResponse) {
                        UpiCollectViewModelNew.this.listener.hideLoaderOnPayButton();
                        UpiCollectViewModelNew.this.onValidateVPAResponse(verifyVpaResponse, transactionProcessor, z10);
                    }
                }, this.isNumericIDSelected);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
