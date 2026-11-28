package net.one97.paytm.nativesdk.orflow.transaction.activity;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LocationUtils;
import net.one97.paytm.nativesdk.Utils.NativeOtpHelper;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor;
import net.one97.paytm.nativesdk.common.view.activity.BaseActivity;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.orflow.Utility;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment;
import net.one97.paytm.nativesdk.orflow.transaction.fragment.BankOfferTransactionFragment;
import net.one97.paytm.nativesdk.orflow.transaction.fragment.DebitCardTransactionDialog;
import net.one97.paytm.nativesdk.orflow.transaction.fragment.TransactionErrorFragment;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.transcation.PayFragment;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.widget.RetryBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankOfferTransactionActivity extends BaseActivity implements ActivityInteractor, PayFragmentInteractor, PaytmSDKRequestClient.OnCheckoutResponse {
    private static int REQUEST_CHECK_SETTINGS = 1;
    private boolean disableUiInteraction = false;
    private boolean disableErrorRetryButton = false;

    private void addNonUserInputBankOfferFragment() {
        PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument().setTransactionType(PromoPayOptionAdapterParam.TransactionType.NonUserInput);
        new BankOfferTransactionFragment().show(getSupportFragmentManager(), BaseBankOfferFragment.class.getSimpleName());
    }

    private void addObserver() {
        BankOfferTransactionModel.getInstance().getCheckGPSLocation().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.orflow.transaction.activity.BankOfferTransactionActivity.1
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_PERMISSION_AVAILABLE));
                    BankOfferTransactionActivity.this.requestGPSAccess();
                }
            }
        });
        BankOfferTransactionModel.getInstance().getCheckLocation().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.orflow.transaction.activity.BankOfferTransactionActivity.2
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    VVpVRy.oZ7qYn(BankOfferTransactionActivity.this, "android.permission.ACCESS_FINE_LOCATION", false, VVpVRy.MY3jR.LOCATION, "payment_gateway", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "payment_gateway", new JQAVH() { // from class: net.one97.paytm.nativesdk.orflow.transaction.activity.BankOfferTransactionActivity.2.1
                        @Override // com.paytm.utility.permission.JQAVH
                        public boolean onBlocked(Context context, ArrayList<String> arrayList) {
                            return super.onBlocked(context, arrayList);
                        }

                        @Override // com.paytm.utility.permission.JQAVH
                        public void onCancelled() {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_DENIED));
                        }

                        @Override // com.paytm.utility.permission.JQAVH
                        public void onDenied(Context context, ArrayList<String> arrayList) {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_DENIED));
                        }

                        @Override // com.paytm.utility.permission.JQAVH
                        public void onGranted(Context context, ArrayList<String> arrayList) {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_PERMISSION_AVAILABLE));
                            BankOfferTransactionActivity.this.checkForGPSLocation();
                        }

                        @Override // com.paytm.utility.permission.JQAVH
                        public void onReturnFromSettings(List<String> list, List<String> list2) {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_DENIED));
                        }
                    });
                }
            }
        });
    }

    private void addTransactionBottomSheet() {
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        if (companion.getInstance().getSelectedPaymentInstrument() == null) {
            finish();
            return;
        }
        boolean zIsPlatformFeeApplicable = VerticalFeeUtility.INSTANCE.isPlatformFeeApplicable();
        boolean z10 = ConvenienceFeeOrController.getInstance().isConvenienceFeeEnabled() && ConvenienceFeeOrController.getInstance().getCurrentConvFee() > 0.0d;
        int viewtype = companion.getInstance().getSelectedPaymentInstrument().getVIEWTYPE();
        if (viewtype == 11) {
            handleWalletSelection(z10, zIsPlatformFeeApplicable);
            return;
        }
        if (viewtype != 12) {
            switch (viewtype) {
                case 0:
                case 2:
                    addUserInputTransactionDialog();
                    break;
                case 1:
                case 3:
                case 4:
                    break;
                case 5:
                case 6:
                    if (companion.getInstance().getSelectedPaymentInstrument() == null || companion.getInstance().getSelectedPaymentInstrument().getFetchBalanceResponse() == null || companion.getInstance().getSelectedPaymentInstrument().getFetchBalanceResponse().getBody() == null) {
                        onPaymentFailed("", "", null);
                    } else if (companion.getInstance().getSelectedPaymentInstrument().getVIEWTYPE() == 6 || companion.getInstance().getSelectedPaymentInstrument().getFetchBalanceResponse().getBody().getPasscodeRequired() == null || companion.getInstance().getSelectedPaymentInstrument().getFetchBalanceResponse().getBody().getPasscodeRequired().booleanValue() || zIsPlatformFeeApplicable || z10) {
                        addUserInputTransactionDialog();
                    } else {
                        addNonUserInputBankOfferFragment();
                    }
                    break;
                default:
                    addNonUserInputBankOfferFragment();
                    break;
            }
            return;
        }
        if (z10 || zIsPlatformFeeApplicable) {
            addUserInputTransactionDialog();
        } else {
            addNonUserInputBankOfferFragment();
        }
    }

    private void addUserInputTransactionDialog() {
        PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument().setTransactionType(PromoPayOptionAdapterParam.TransactionType.UserInput);
        addDebitCardTransactionFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForGPSLocation() {
        if (!LocationUtils.isGPSLocationEnabled(this)) {
            requestGPSAccess();
        } else if (DirectPaymentBL.getInstance().getPostpaidLocationListner() != null) {
            DirectPaymentBL.getInstance().getPostpaidLocationListner().goforPostPaidTransaction();
        }
    }

    private void handleWalletSelection(boolean z10, boolean z11) {
        double platformFee = AmountFormatUtils.parseDouble(z10 ? ConvenienceFeeOrController.getInstance().getTotalAmount() : MerchantBL.getMerchantInstance().getAmount());
        if (z11) {
            platformFee += VerticalFeeUtility.INSTANCE.getPlatformFee();
        }
        if (PaymentModeUtils.isTwoFaRequired(PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument().getWalletTwoFAConfig(), Double.valueOf(platformFee)) && !DirectPaymentBL.getInstance().isTwoFaEventSent()) {
            if (z10 || z11) {
                PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_REQUIRED_TXN_CF);
            } else {
                PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_REQUIRED_TXN);
            }
            DirectPaymentBL.getInstance().setTwoFaEventSent(true);
        }
        addUserInputTransactionDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(ActivityResult activityResult) {
        activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String();
        resultFromActivity(SDKConstants.REQUEST_CODE_UPI_SET_PIN, activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), activityResult.getData());
    }

    private void removeCallBacks() {
        AfGFIA checkGPSLocation = BankOfferTransactionModel.getInstance().getCheckGPSLocation();
        Boolean bool = Boolean.FALSE;
        checkGPSLocation.postValue(bool);
        BankOfferTransactionModel.getInstance().getCheckLocation().postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestGPSAccess() {
        LocationUtils.displayLocationSettingsRequest(this, new OnSuccessListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.activity.BankOfferTransactionActivity.3
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public void onSuccess(Object obj) {
                etmafb.MY3jR.aXYSYCVY();
            }
        }, new OnFailureListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.activity.BankOfferTransactionActivity.4
            @Override // com.google.android.gms.tasks.OnFailureListener
            public void onFailure(Exception exc) {
                if (exc instanceof com.google.android.gms.common.api.JQAVH) {
                    try {
                        ((com.google.android.gms.common.api.JQAVH) exc).startResolutionForResult(BankOfferTransactionActivity.this, BankOfferTransactionActivity.REQUEST_CHECK_SETTINGS);
                    } catch (IntentSender.SendIntentException unused) {
                    }
                }
            }
        });
    }

    private void setDisableUiInteraction(boolean z10) {
        this.disableUiInteraction = z10;
    }

    public void addDebitCardTransactionFragment() {
        DebitCardTransactionDialog.INSTANCE.getInstance(PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument().getVIEWTYPE()).show(getSupportFragmentManager(), BaseBankOfferFragment.class.getSimpleName());
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void addPayFragment(Bundle bundle) {
        PayFragment payFragment = new PayFragment();
        payFragment.setArguments(bundle);
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        uvR31TdRtsRj.eLbhX59K(R.id.fragment_container, payFragment, PayFragment.class.getSimpleName());
        uvR31TdRtsRj.qLLw0g();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void backToCashierPage(Fragment fragment, String str, boolean z10) {
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        uvR31TdRtsRj.rtsRj(fragment);
        uvR31TdRtsRj.qLLw0g();
        if (z10) {
            onPaymentFailed(str, "", null);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableUiInteraction() {
        DirectPaymentBL.getInstance().setTransactionProcessing(true);
        setDisableUiInteraction(true);
        if (getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName()) != null) {
            ((BaseBankOfferFragment) getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName())).disableUiInteraction();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableUpiWalletPayOption() {
        this.disableErrorRetryButton = true;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void enableUiInteraction() {
        DirectPaymentBL.getInstance().setTransactionProcessing(false);
        setDisableUiInteraction(false);
        if (getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName()) != null) {
            ((BaseBankOfferFragment) getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName())).enableUiInteraction();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public String getChildClassName() {
        return BankOfferTransactionActivity.class.getSimpleName();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public boolean isUIEnable() {
        return !this.disableUiInteraction;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        Fragment fragmentIQPti;
        String stringExtra;
        String str;
        String str2;
        String str3;
        Fragment fragmentIQPti2;
        super.onActivityResult(i10, i11, intent);
        if (i10 == InstrumentActivity.PAYACTIVITY_REQUEST_CODE && i11 == InstrumentActivity.SHOW_ALERT) {
            if (intent != null) {
                onPaymentFailed(intent.getStringExtra("data"), "", null);
                return;
            }
            return;
        }
        if (i10 == REQUEST_CHECK_SETTINGS) {
            if (i11 == -1) {
                if (DirectPaymentBL.getInstance().getPostpaidLocationListner() != null) {
                    DirectPaymentBL.getInstance().getPostpaidLocationListner().goforPostPaidTransaction();
                    return;
                }
                return;
            } else {
                if (i11 == 0) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_USER_DENIED));
                    return;
                }
                return;
            }
        }
        if (i10 != 1002) {
            if (i10 != 234) {
                if (getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName()) == null || (fragmentIQPti = getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName())) == null) {
                    return;
                }
                ((BaseBankOfferFragment) fragmentIQPti).onActivityResult(i10, i11, intent);
                return;
            }
            Fragment fragmentIQPti3 = getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName());
            if (i11 == -1) {
                if (fragmentIQPti3 instanceof BaseBankOfferFragment) {
                    ((BaseBankOfferFragment) fragmentIQPti3).updateUpiPinState(true, DirectPaymentBL.getInstance().getAccRefId());
                    return;
                }
                return;
            } else {
                if (fragmentIQPti3 instanceof BaseBankOfferFragment) {
                    ((BaseBankOfferFragment) fragmentIQPti3).updateUpiPinState(false, null);
                    return;
                }
                return;
            }
        }
        if (i11 != -1 || intent == null) {
            stringExtra = "";
            str = stringExtra;
            str2 = str;
            str3 = str2;
        } else {
            String stringExtra2 = intent.getStringExtra(SDKConstants.EXTRA_UPI_MPIN);
            String stringExtra3 = intent.getStringExtra("seq_no");
            String stringExtra4 = intent.getStringExtra("device_id");
            str = stringExtra2;
            str2 = stringExtra3;
            stringExtra = intent.getStringExtra(SDKConstants.PG_BIO_AUTH_CRED);
            str3 = stringExtra4;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(stringExtra)) {
            onPaymentFailed(getString(R.string.pg_error_backpress_mpin_screen), "", null);
        } else {
            if (getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName()) == null || (fragmentIQPti2 = getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName())) == null) {
                return;
            }
            ((BaseBankOfferFragment) fragmentIQPti2).makeUpiPushPayment(stringExtra, str, str2, str3, this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(PayFragment.class.getSimpleName());
        if (fragmentIQPti instanceof PayFragment) {
            ((PayFragment) fragmentIQPti).onBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OnCheckoutResponse
    public void onCheckoutError(PaytmSDKRequestClient.ApiResponseError apiResponseError) {
        onPaymentFailed(apiResponseError.getErrorMsg(), String.valueOf(apiResponseError.getStatusCode()), null);
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bank_offer_transaction);
        if (Build.VERSION.SDK_INT == 26) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
        DirectPaymentBL.getInstance().setTimeOfEnteringPGPage(System.currentTimeMillis());
        DirectPaymentBL.getInstance().setSetPinMtactivityResultLauncher(registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.nativesdk.orflow.transaction.activity.MY3jR
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                this.eszJ2B0a.lambda$onCreate$0((ActivityResult) obj);
            }
        }));
        if (VerticalFeeUtility.INSTANCE.isPlatformFeeApplicable()) {
            PromoHelper.INSTANCE.getInstance().setPlatformFeeDetails(MerchantBL.getMerchantInstance().getVerticalFeeDisplayModel());
        }
        removeCallBacks();
        addObserver();
        Utility.INSTANCE.updateTxnAmountPaymentIntent();
        addTransactionBottomSheet();
        NativeOtpHelper nativeOtpHelper = new NativeOtpHelper(this, null);
        if (nativeOtpHelper.hasReadSmsPermission() && !nativeOtpHelper.hasOnlyReceiveSmsPermission()) {
            nativeOtpHelper.requestReceiveSmsPermission();
        }
        if (nativeOtpHelper.hasReadSmsPermission() || !nativeOtpHelper.hasOnlyReceiveSmsPermission()) {
            return;
        }
        nativeOtpHelper.requestReadSmsPermission();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeCallBacks();
        DirectPaymentBL.getInstance().setTransactionProcessing(false);
        PaytmSDK.setCheckoutCallbackListener(null);
        ApiSession.getInstance().destroySession();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void onPaymentFailed(String str, String str2, TransactionProcessor transactionProcessor) {
        enableUiInteraction();
        if (SDKConstants.VISA_GOOGLE_SAFTEY_NET_ERROR.equals(str2) && DirectPaymentBL.getInstance().getPaytmBaseView() != null) {
            DirectPaymentBL.getInstance().getPaytmBaseView().setIsVSCPEligible(false);
            DirectPaymentBL.getInstance().getPaytmBaseView().refreshLayout();
        }
        if (transactionProcessor != null && transactionProcessor.isOnClickFlow()) {
            RetryBottomSheet.getInstance(str).show(getSupportFragmentManager(), RetryBottomSheet.TAG);
            return;
        }
        if (getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName()) == null) {
            TransactionErrorFragment.INSTANCE.getInstance(this.disableErrorRetryButton, str).show(getSupportFragmentManager(), BaseBankOfferFragment.class.getSimpleName());
            return;
        }
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName());
        if (!(fragmentIQPti instanceof TransactionErrorFragment)) {
            ((BaseBankOfferFragment) fragmentIQPti).dismiss(true);
            TransactionErrorFragment.INSTANCE.getInstance(this.disableErrorRetryButton, str).show(getSupportFragmentManager(), BaseBankOfferFragment.class.getSimpleName());
            return;
        }
        TransactionErrorFragment transactionErrorFragment = (TransactionErrorFragment) fragmentIQPti;
        transactionErrorFragment.updateErrorMessage(str);
        if (this.disableErrorRetryButton) {
            transactionErrorFragment.disableRetryButton();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void onWebPageFinish() {
        if (getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName()) != null) {
            ((BaseBankOfferFragment) getSupportFragmentManager().iQPti(BaseBankOfferFragment.class.getSimpleName())).dismiss(true);
        }
        if (DirectPaymentBL.getInstance().getCurrentTransactionProcessor() != null) {
            DirectPaymentBL.getInstance().getCurrentTransactionProcessor().hideLoaderOnPayButton();
            DirectPaymentBL.getInstance().setCurrentTransactionProcessor(null);
        }
        ViewKeyboardUtils.dismissLoadingSheet(this);
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public void resultFromActivity(int i10, int i11, Intent intent) {
        super.resultFromActivity(i10, i11, intent);
        onActivityResult(i10, i11, intent);
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    /* JADX INFO: renamed from: shouldKillActivity */
    public boolean getShouldKillActivity() {
        return true;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void wrongPinEnteredListener(UpiCheckStatusResponse upiCheckStatusResponse) {
        if (upiCheckStatusResponse == null || upiCheckStatusResponse.getBottomSheet() == null || upiCheckStatusResponse.getBottomSheet().getMessage() == null || TextUtils.isEmpty(upiCheckStatusResponse.getBottomSheet().getMessage().getTitle())) {
            onPaymentFailed(getString(R.string.pg_default_upi_error_message), "", null);
        } else {
            onPaymentFailed(upiCheckStatusResponse.getBottomSheet().getMessage().getTitle(), "", null);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void addPageVisibleGAEvent() {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void enableUiAndHidePaymentsLoader() {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableSelectedUpiPayOption(String str) {
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OnCheckoutResponse
    public void onCheckoutSuccess(PaytmSDKRequestClient.CheckoutResponseData checkoutResponseData) {
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z10) {
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public void saveActivityFromFinish(String str) {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void showUpiEncouragementStrip(boolean z10, String str, boolean z11, String str2, UpiEncouragementStripListener upiEncouragementStripListener) {
    }
}
