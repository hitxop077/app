package net.one97.paytm.nativesdk.instruments;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.android.volley.Request;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.pairip.VMRunner;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringJoiner;
import java.util.function.Consumer;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CustomSnackBar;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.GAEventUtils;
import net.one97.paytm.nativesdk.Utils.HealthType;
import net.one97.paytm.nativesdk.Utils.LocationUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.TopSnackbar;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.NativeInstrumentBinding;
import net.one97.paytm.nativesdk.instruments.common.BasePGImpl;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.linkPayments.view.LinkBasedPaymentWarningBottomSheet;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet;
import net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsBottomsheet;
import net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsSheet;
import net.one97.paytm.nativesdk.paymethods.views.fragments.LoadingInstrumentFragment;
import net.one97.paytm.nativesdk.paymethods.views.fragments.OrderSummaryFragment;
import net.one97.paytm.nativesdk.transcation.CancelPaymentRetentionSheet;
import net.one97.paytm.nativesdk.transcation.PayFragment;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.view.TranscationStatusSheet;
import net.one97.paytm.utils.XaeRKn;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class InstrumentActivity extends BasePGImpl {
    public static int PAYACTIVITY_REQUEST_CODE = 11;
    private static int REQUEST_CHECK_SETTINGS = 1;
    public static int SHOW_ALERT = 12;
    private NativeInstrumentBinding binding;
    private Handler orderSummaryHandler;
    private Runnable orderSummaryRunnable;
    private TranscationStatusSheet transcationStatusSheet;
    private boolean disableUiInteraction = false;
    private boolean shouldKillActivity = true;
    private Boolean isFromSettings = Boolean.FALSE;

    /* JADX INFO: Access modifiers changed from: private */
    public void addObserver() {
        InstrumentActivityViewModel.getInstance().getCheckGPSLocation().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.3
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_PERMISSION_AVAILABLE));
                    InstrumentActivity.this.requestGPSAccess();
                }
            }
        });
        InstrumentActivityViewModel.getInstance().getCheckLocation().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.4
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    com.paytm.utility.permission.VVpVRy.oZ7qYn(InstrumentActivity.this, "android.permission.ACCESS_FINE_LOCATION", false, com.paytm.utility.permission.VVpVRy.MY3jR.LOCATION, "payment_gateway", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "payment_gateway", new com.paytm.utility.permission.JQAVH() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.4.1
                        @Override // com.paytm.utility.permission.JQAVH
                        public boolean onBlocked(Context context, ArrayList<String> arrayList) {
                            if (DirectPaymentBL.getInstance().isLinkPaymentFlow() && DirectPaymentBL.getInstance().getPostpaidLocationListner() == null) {
                                InstrumentActivity.this.showWarningSheet(Boolean.TRUE);
                            }
                            return super.onBlocked(context, arrayList);
                        }

                        @Override // com.paytm.utility.permission.JQAVH
                        public void onCancelled() {
                            if (!InstrumentActivity.this.isFromSettings.booleanValue() && DirectPaymentBL.getInstance().isLinkPaymentFlow() && DirectPaymentBL.getInstance().getPostpaidLocationListner() == null) {
                                InstrumentActivity.this.showWarningSheet(Boolean.TRUE);
                            }
                            InstrumentActivity.this.isFromSettings = Boolean.FALSE;
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_DENIED));
                        }

                        @Override // com.paytm.utility.permission.JQAVH
                        public void onDenied(Context context, ArrayList<String> arrayList) {
                            if (DirectPaymentBL.getInstance().isLinkPaymentFlow() && DirectPaymentBL.getInstance().getPostpaidLocationListner() == null) {
                                InstrumentActivity.this.showWarningSheet(Boolean.TRUE);
                            }
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_DENIED));
                        }

                        @Override // com.paytm.utility.permission.JQAVH
                        public void onGranted(Context context, ArrayList<String> arrayList) {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_PERMISSION_AVAILABLE));
                            InstrumentActivity.this.checkForGPSLocation();
                        }

                        @Override // com.paytm.utility.permission.JQAVH
                        public void onReturnFromSettings(List<String> list, List<String> list2) {
                            InstrumentActivity instrumentActivity = InstrumentActivity.this;
                            Boolean bool2 = Boolean.TRUE;
                            instrumentActivity.isFromSettings = bool2;
                            if (DirectPaymentBL.getInstance().isLinkPaymentFlow() && DirectPaymentBL.getInstance().getPostpaidLocationListner() == null) {
                                InstrumentActivity.this.showWarningSheet(bool2);
                            }
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_DENIED));
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForGPSLocation() {
        if (!LocationUtils.isGPSLocationEnabled(this)) {
            requestGPSAccess();
        } else if (DirectPaymentBL.getInstance().getPostpaidLocationListner() != null) {
            DirectPaymentBL.getInstance().getPostpaidLocationListner().goforPostPaidTransaction();
        } else {
            InstrumentActivityViewModel.getInstance().updateButtonState();
        }
    }

    private void dismissAlertDialog() {
        if (PaytmSDK.getCallbackListener() != null) {
            if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
                PaytmSDK.getCallbackListener().onBackPressedFinish();
            } else {
                PaytmSDK.getCallbackListener().onBackPressedCancelTransaction();
            }
        }
        Intent intent = new Intent("kill");
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).zDWsfFRp(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dismissAlertDialogForLinkPostTxn, reason: merged with bridge method [inline-methods] */
    public void lambda$callCloseOrder$3(String str) {
        if (TextUtils.isEmpty(str)) {
            dismissAlertDialog();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(SDKConstants.RESPONSE, str);
        SDKUtility.openLinkPostPaymentActivity(this, bundle);
    }

    public static /* synthetic */ void fdmP9GD(StringJoiner stringJoiner, VpaBankAccountDetail vpaBankAccountDetail) {
        if (vpaBankAccountDetail.getBankMetaData() == null || vpaBankAccountDetail.getBankMetaData().getBankHealth() == null || vpaBankAccountDetail.getBankMetaData().getBankHealth().getCategory() == null || !vpaBankAccountDetail.getBankMetaData().getBankHealth().getCategory().equalsIgnoreCase(HealthType.RED.name())) {
            return;
        }
        stringJoiner.add(vpaBankAccountDetail.getPgBankCode());
    }

    private void getCcDowntime(SavedInstruments savedInstruments, StringJoiner stringJoiner) {
        if (savedInstruments.getDownTimeBankInfo() != null && savedInstruments.getDownTimeBankInfo().getBankHealth().equalsIgnoreCase(HealthType.RED.name()) && "Credit Card".equalsIgnoreCase(savedInstruments.getCardType())) {
            stringJoiner.add(savedInstruments.getDownTimeBankInfo().getBankCode());
        }
    }

    private void getDcDowntime(SavedInstruments savedInstruments, StringJoiner stringJoiner) {
        if (savedInstruments.getDownTimeBankInfo() != null && savedInstruments.getDownTimeBankInfo().getBankHealth().equalsIgnoreCase(HealthType.RED.name()) && "Debit Card".equalsIgnoreCase(savedInstruments.getCardType())) {
            stringJoiner.add(savedInstruments.getDownTimeBankInfo().getBankCode());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getNBDowntime, reason: merged with bridge method [inline-methods] */
    public void lambda$getPaymentOption$6(PayChannelOptions payChannelOptions, StringJoiner stringJoiner) {
        if (payChannelOptions.getDownTimeBankInfo() == null || !payChannelOptions.getDownTimeBankInfo().getBankHealth().equalsIgnoreCase(HealthType.RED.name())) {
            return;
        }
        stringJoiner.add(payChannelOptions.getDownTimeBankInfo().getBankCode());
    }

    private void getPaymentOption(GroupedMerchantPayOption groupedMerchantPayOption, GroupedMerchantPayOption groupedMerchantPayOption2, Boolean bool) {
        StringJoiner stringJoiner = new StringJoiner(",");
        final StringJoiner stringJoiner2 = new StringJoiner(",");
        final StringJoiner stringJoiner3 = new StringJoiner(",");
        final StringJoiner stringJoiner4 = new StringJoiner(",");
        if (!bool.booleanValue()) {
            groupedMerchantPayOption = groupedMerchantPayOption2;
        }
        if (groupedMerchantPayOption != null) {
            if (groupedMerchantPayOption.getSavedInstruments() != null) {
                groupedMerchantPayOption.getSavedInstruments().forEach(new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.W7Cnq5
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.eszJ2B0a.lambda$getPaymentOption$5(stringJoiner2, stringJoiner3, (SavedInstruments) obj);
                    }
                });
            }
            if (groupedMerchantPayOption.getOtherOptions() != null) {
                groupedMerchantPayOption.getOtherOptions().forEach(new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.GU39Hcg
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.eszJ2B0a.lambda$getPaymentOption$7(stringJoiner4, (PaymentModes) obj);
                    }
                });
            }
            if (groupedMerchantPayOption.getUpiProfile() != null && groupedMerchantPayOption.getUpiProfile().getRespDetails() != null && groupedMerchantPayOption.getUpiProfile().getRespDetails().getProfileDetail() != null && groupedMerchantPayOption.getUpiProfile().getRespDetails().getProfileDetail().getBankAccounts() != null) {
                getUpiDowntime(groupedMerchantPayOption.getUpiProfile(), stringJoiner);
            }
        }
        if (TextUtils.isEmpty(stringJoiner.toString()) && TextUtils.isEmpty(stringJoiner2.toString()) && TextUtils.isEmpty(stringJoiner3.toString()) && TextUtils.isEmpty(stringJoiner4.toString())) {
            return;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventForDowntime(stringJoiner.toString(), stringJoiner2.toString(), stringJoiner3.toString(), stringJoiner4.toString(), MerchantBL.getMerchantInstance().getMid()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Double getPaymentRetentionSavingOrCashback() {
        return Double.valueOf(MerchantBL.getMerchantInstance().getCustomerCashbackPoints() > 0.0d ? MerchantBL.getMerchantInstance().getCustomerCashbackPoints() : MerchantBL.getMerchantInstance().getCustomerSavingsAmount());
    }

    private void getUpiDowntime(UpiProfile upiProfile, final StringJoiner stringJoiner) {
        upiProfile.getRespDetails().getProfileDetail().getBankAccounts().forEach(new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.XbU7b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                InstrumentActivity.fdmP9GD(stringJoiner, (VpaBankAccountDetail) obj);
            }
        });
    }

    private void initCancelPaymentRetentionSheet(final Boolean bool) {
        CancelPaymentRetentionSheet cancelPaymentRetentionSheet = CancelPaymentRetentionSheet.getInstance(new CancelPaymentRetentionSheet.ICancelPaymentRetention() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.6
            @Override // net.one97.paytm.nativesdk.transcation.CancelPaymentRetentionSheet.ICancelPaymentRetention
            public void crossClicked() {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getCancelPaymentRetentionEventsParams("payment_gateway", SDKConstants.RETENTION_PROCEED_TO_CANCEL, SDKConstants.CROSS_BUTTON, InstrumentActivity.this.getPaymentRetentionSavingOrCashback().toString(), MerchantBL.getMerchantInstance().getAmount(), bool.booleanValue() ? "Y" : "N", "", MerchantBL.getMerchantInstance().getMid()));
            }

            @Override // net.one97.paytm.nativesdk.transcation.CancelPaymentRetentionSheet.ICancelPaymentRetention
            public void proceedToPayment() {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getCancelPaymentRetentionEventsParams("payment_gateway", SDKConstants.RETENTION_BACK_ON_PG, "proceed_to_pay", InstrumentActivity.this.getPaymentRetentionSavingOrCashback().toString(), MerchantBL.getMerchantInstance().getAmount(), bool.booleanValue() ? "Y" : "N", "", MerchantBL.getMerchantInstance().getMid()));
            }

            @Override // net.one97.paytm.nativesdk.transcation.CancelPaymentRetentionSheet.ICancelPaymentRetention
            public void cancelTransaction() {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getCancelPaymentRetentionEventsParams("payment_gateway", SDKConstants.RETENTION_PROCEED_TO_CANCEL, SDKConstants.CANCEL_PAYMENT_CTA, InstrumentActivity.this.getPaymentRetentionSavingOrCashback().toString(), MerchantBL.getMerchantInstance().getAmount(), bool.booleanValue() ? "Y" : "N", unxpZGuGQEiNMG.yMtqDnR, MerchantBL.getMerchantInstance().getMid()));
                InstrumentActivity.this.callCloseOrder();
            }
        });
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getCancelPaymentRetentionEventsParams("payment_gateway", SDKConstants.RETENTION_SCREEN_DISPLAYED, "", getPaymentRetentionSavingOrCashback().toString(), MerchantBL.getMerchantInstance().getAmount(), bool.booleanValue() ? "Y" : "N", "", MerchantBL.getMerchantInstance().getMid()));
        cancelPaymentRetentionSheet.show(getSupportFragmentManager(), CancelPaymentRetentionSheet.class.getSimpleName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callCloseOrder$4(Object obj) {
        dismissAlertDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getPaymentOption$5(StringJoiner stringJoiner, StringJoiner stringJoiner2, SavedInstruments savedInstruments) {
        getCcDowntime(savedInstruments, stringJoiner);
        getDcDowntime(savedInstruments, stringJoiner2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getPaymentOption$7(final StringJoiner stringJoiner, PaymentModes paymentModes) {
        if ("NET_BANKING".equalsIgnoreCase(paymentModes.getPaymentMode())) {
            paymentModes.getPayChannelOptions().forEach(new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.HicDZW
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.eszJ2B0a.lambda$getPaymentOption$6(stringJoiner, (PayChannelOptions) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(ActivityResult activityResult) {
        activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String();
        resultFromActivity(SDKConstants.REQUEST_CODE_UPI_SET_PIN, activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), activityResult.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(ActivityResult activityResult) {
        activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String();
        resultFromActivity(SDKConstants.REQUEST_CODE_UPI_ONBOARDING, activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), activityResult.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openLoadingSheet() {
        Bundle bundle = new Bundle();
        LoadingInstrumentFragment loadingInstrumentFragment = new LoadingInstrumentFragment();
        bundle.putString(SDKConstants.INTENT, SDKConstants.SELECTED);
        bundle.putLong("start_time", System.currentTimeMillis());
        loadingInstrumentFragment.setArguments(bundle);
        loadingInstrumentFragment.setBottomSheetChangeListener(this);
        getSupportFragmentManager().rtsRj().c1pvtY(R.anim.slide_in_right, 0, 0, 0).yxejkub().eLbhX59K(R.id.fragment_container, loadingInstrumentFragment, LoadingInstrumentFragment.class.getName()).qLLw0g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestGPSAccess() {
        LocationUtils.displayLocationSettingsRequest(this, new OnSuccessListener() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.1
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public void onSuccess(Object obj) {
                etmafb.MY3jR.aXYSYCVY();
            }
        }, new OnFailureListener() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public void onFailure(Exception exc) {
                if (exc instanceof com.google.android.gms.common.api.JQAVH) {
                    try {
                        ((com.google.android.gms.common.api.JQAVH) exc).startResolutionForResult(InstrumentActivity.this, InstrumentActivity.REQUEST_CHECK_SETTINGS);
                    } catch (IntentSender.SendIntentException unused) {
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupWindowInsets() {
        View viewFindViewById = findViewById(android.R.id.content);
        if (viewFindViewById != null) {
            B7egvu.oG3PNj(viewFindViewById, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.nativesdk.instruments.N1vNRFSd
                @Override // androidx.core.view.RNKsLmd
                public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                    return InstrumentActivity.z4RQA(view, hTDmd);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRetryDialog(String str) {
        DialogUtility.showDialog(this, str, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.8
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showWarningSheet(Boolean bool) {
        LinkBasedPaymentWarningBottomSheet linkBasedPaymentWarningBottomSheet = new LinkBasedPaymentWarningBottomSheet();
        linkBasedPaymentWarningBottomSheet.setCancelable(false);
        if (bool.booleanValue()) {
            linkBasedPaymentWarningBottomSheet.show(getSupportFragmentManager(), "warning_alert");
        }
    }

    private void startTimer(final Bundle bundle) {
        this.orderSummaryHandler = new Handler();
        Runnable runnable = new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.10
            @Override // java.lang.Runnable
            public void run() {
                if (InstrumentActivity.this.isFinishing()) {
                    return;
                }
                if (SDKUtility.isLinkPostScreenFlow(bundle)) {
                    SDKUtility.openLinkPostPaymentActivity(InstrumentActivity.this, bundle);
                    return;
                }
                if (PaytmSDK.getCallbackListener() != null) {
                    PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
                }
                InstrumentActivity.this.finish();
            }
        };
        this.orderSummaryRunnable = runnable;
        this.orderSummaryHandler.postDelayed(runnable, 2000L);
    }

    public static /* synthetic */ HTDmd z4RQA(View view, HTDmd hTDmd) {
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.oZ7qYn());
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E2 = hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.eLbhX59K());
        view.setPadding(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E.eLbhX59K, Math.max(n1vNRFSdOsx7Pl0E.zDWsfFRp, n1vNRFSdOsx7Pl0E2.zDWsfFRp));
        return HTDmd.aXYSYCVY;
    }

    public void callCloseOrder() {
        if (DirectPaymentBL.getInstance().isLinkPaymentFlow()) {
            NativeSDKRepository.INSTANCE.getInstance().notifyServerAboutCloseOrder(this, new OnSuccessListener() { // from class: net.one97.paytm.nativesdk.instruments.RFQ3AA8
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.eszJ2B0a.lambda$callCloseOrder$3(obj);
                }
            });
        } else {
            NativeSDKRepository.INSTANCE.getInstance().notifyServerAboutCloseOrder(this, new OnSuccessListener() { // from class: net.one97.paytm.nativesdk.instruments.LNd998w
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.eszJ2B0a.lambda$callCloseOrder$4(obj);
                }
            });
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CLOSE_ORDER, "cancel_payment", "", "", "", "", MerchantBL.getMerchantInstance().getMid(), GAEventUtils.INSTANCE.getGaFlowType()));
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse.getBody() != null) {
                getPaymentOption(cjPayMethodResponse.getBody().getGroupedAddMoneyPayOption(), cjPayMethodResponse.getBody().getMerchantPayOption(), Boolean.valueOf("ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable())));
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public String getChildClassName() {
        return "InstrumentActivity";
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NONE;
    }

    public boolean isDisableUiInteraction() {
        return this.disableUiInteraction;
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BasePGImpl, net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public boolean isUIEnable() {
        return !this.disableUiInteraction;
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BasePGImpl, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == PAYACTIVITY_REQUEST_CODE && i11 == SHOW_ALERT) {
            if (intent != null) {
                enableUiInteraction();
                ViewKeyboardUtils.dismissLoadingSheet(this);
                Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
                while (it2.hasNext()) {
                    Fragment fragmentIQPti = getSupportFragmentManager().iQPti(it2.next());
                    if (fragmentIQPti instanceof BaseInstrumentSheet) {
                        ((BaseInstrumentSheet) fragmentIQPti).onWebViewFinished();
                    }
                }
                return;
            }
            return;
        }
        if (i10 != REQUEST_CHECK_SETTINGS) {
            Fragment fragmentIQPti2 = getSupportFragmentManager().iQPti(InstrumentsSheet.TAG);
            if (fragmentIQPti2 != null) {
                fragmentIQPti2.onActivityResult(i10, i11, intent);
                return;
            }
            return;
        }
        InstrumentActivityViewModel.getInstance().setPermissionAsked(true);
        if (i11 == -1) {
            if (DirectPaymentBL.getInstance().getPostpaidLocationListner() != null) {
                DirectPaymentBL.getInstance().getPostpaidLocationListner().goforPostPaidTransaction();
                return;
            } else {
                InstrumentActivityViewModel.getInstance().updateButtonState();
                return;
            }
        }
        if (i11 != 0) {
            return;
        }
        if (DirectPaymentBL.getInstance().isLinkPaymentFlow() && DirectPaymentBL.getInstance().getPostpaidLocationListner() == null) {
            showWarningSheet(Boolean.TRUE);
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_USER_DENIED));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (isBackPressedHandled()) {
            return;
        }
        DirectPaymentBL.getInstance().setBackPressedOnPGPage(true);
        PayUtility.sendDefaultPaymodeGAEvent();
        PayUtility.sendBackButtonClickedEvent(false, "cashier_page");
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("back_button_clicked", ""));
        }
        if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            dismissAlertDialog();
            return;
        }
        if ((MerchantBL.getMerchantInstance().getCustomerCashbackPoints() > 0.0d && MerchantBL.getMerchantInstance().getCustomerSavingsAmount() == 0.0d) || (MerchantBL.getMerchantInstance().getCustomerSavingsAmount() > 0.0d && MerchantBL.getMerchantInstance().getCustomerCashbackPoints() == 0.0d)) {
            initCancelPaymentRetentionSheet(Boolean.TRUE);
            return;
        }
        if (MerchantBL.getMerchantInstance().getCustomerCashbackPoints() != 0.0d || MerchantBL.getMerchantInstance().getCustomerSavingsAmount() != 0.0d || TextUtils.isEmpty(MerchantBL.getMerchantInstance().getCancellationBottomsheetHeader()) || TextUtils.isEmpty(MerchantBL.getMerchantInstance().getCancellationBottomsheetBody())) {
            DialogUtility.showTwoButtonDialogNew(this, getString(R.string.pg_native_back_press_title), null, getString(R.string.pg_native_yes), getString(R.string.pg_native_no), new SetOnAlertButtonListeners() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.5
                @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
                public void onNegativeClicked() {
                    HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, InstrumentActivity.class.getSimpleName() + SDKConstants.HE_BACK_PRESSED_CANCEL, SDKConstants.EventType.LocalLog);
                    PayUtility.sendCancelPaymentEvent(SDKConstants.GA_BEFORE_PAY_CLICKED, SDKConstants.GA_NO);
                    if (PaymentModeUtils.isNetBankingTransactionProcessing()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_REDIRECTION, SDKConstants.GA_NB_REDIRECTION_BACK_CLICKED_CANCELLED, DirectPaymentBL.getInstance().getBankName()));
                    }
                }

                @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
                public void onPositiveClicked() {
                    HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, InstrumentActivity.class.getSimpleName() + SDKConstants.HE_BACK_PRESSED_OK, SDKConstants.EventType.LocalLog);
                    PayUtility.sendCancelPaymentEvent(SDKConstants.GA_BEFORE_PAY_CLICKED, SDKConstants.GA_YES);
                    if (SDKUtility.isAppInvokeFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_CANCEL_TRANSACTION_CLICKED, SDKConstants.GA_YES));
                    }
                    if (PaymentModeUtils.isNetBankingTransactionProcessing()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_REDIRECTION, SDKConstants.GA_NB_REDIRECTION_BACK_CLICKED_CONFIRMED, DirectPaymentBL.getInstance().getBankName()));
                    }
                    if (DirectPaymentBL.getInstance().isWalletInactiveForNewUserFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.GA_NEW_USER_CANNOT_ONBOARD_EVENT_CATEGORY_ADD_MONEY, SDKConstants.ALL_IN_ONE_SDK, SDKConstants.GA_NEW_USER_CANNOT_USE_BALANCE_DROP_EVENT_ACTION_ADD_MONEY, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, "", ""));
                    }
                    InstrumentActivity.this.callCloseOrder();
                }
            });
        } else {
            initCancelPaymentRetentionSheet(Boolean.FALSE);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BasePGImpl, net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        VMRunner.invoke("4wZwZ6FGVA1O2xDU", new Object[]{this, bundle});
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.transcationStatusSheet = null;
        this.binding = null;
        InstrumentActivityViewModel.clearInstance();
        ViewKeyboardUtils.setChargesAndOfferBottomView(null);
        super.onDestroy();
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BasePGImpl, net.one97.paytm.nativesdk.common.listeners.NetworkUnavailable
    public void onNetworkUnavailable(Request request) {
        super.onNetworkUnavailable(request);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        removeAllCallbacks();
        super.onStop();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(PayFragment.class.getSimpleName());
        if (fragmentIQPti instanceof PayFragment) {
            ((PayFragment) fragmentIQPti).onUserLeaveHint();
        } else if (PaymentModeUtils.isNetBankingTransactionProcessing()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_REDIRECTION, SDKConstants.GA_NB_REDIRECTION_HOME_CLICKED, DirectPaymentBL.getInstance().getBankName()));
        }
    }

    public void openTransparentAppInvokeSheet() {
        removeAllCallbacks();
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(InstrumentsSheet.TAG);
        if (fragmentIQPti != null) {
            if (fragmentIQPti instanceof InstrumentsSheet) {
                ((InstrumentsSheet) fragmentIQPti).refreshUpiView();
            }
        } else {
            getWindow().clearFlags(RedirectTrail.MAX_SERIALIZED_LEN);
            InstrumentsBottomsheet instrumentsBottomsheet = new InstrumentsBottomsheet();
            getSupportFragmentManager().k3b39g5();
            getSupportFragmentManager().rtsRj().eLbhX59K(R.id.fragment_container, instrumentsBottomsheet, InstrumentsBottomsheet.TAG).yxejkub().wtGiK9b(instrumentsBottomsheet).qLLw0g();
        }
    }

    public void removeAllCallbacks() {
        Runnable runnable;
        Handler handler = this.orderSummaryHandler;
        if (handler != null && (runnable = this.orderSummaryRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
        AfGFIA checkLocation = InstrumentActivityViewModel.getInstance().getCheckLocation();
        Boolean bool = Boolean.FALSE;
        checkLocation.postValue(bool);
        InstrumentActivityViewModel.getInstance().getCheckGPSLocation().postValue(bool);
        this.shouldKillActivity = true;
    }

    public void removeAllFragments() {
        Iterator it2 = getSupportFragmentManager().oG3PNj().iterator();
        while (it2.hasNext()) {
            getSupportFragmentManager().rtsRj().rtsRj((Fragment) it2.next()).qLLw0g();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public void resultFromActivity(int i10, int i11, Intent intent) {
        super.resultFromActivity(i10, i11, intent);
        onActivityResult(i10, i11, intent);
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public void saveActivityFromFinish(String str) {
        if (getChildClassName().equalsIgnoreCase(str)) {
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    InstrumentActivity.this.transcationStatusSheet = new TranscationStatusSheet();
                    InstrumentActivity.this.transcationStatusSheet.setCancelable(false);
                    InstrumentActivity.this.transcationStatusSheet.show(InstrumentActivity.this.getSupportFragmentManager(), (String) null);
                }
            }, 200L);
        } else {
            finish();
        }
    }

    public void setDisableUiInteraction(boolean z10) {
        this.disableUiInteraction = z10;
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public boolean shouldKillActivity() {
        return this.shouldKillActivity;
    }

    public void showErrorMsg(String str, String str2, String str3, boolean z10) {
        final View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_error_msg, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_errorMsg);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.tv_action);
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
        if (TextUtils.isEmpty(str2)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(str2);
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.InstrumentActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (InstrumentActivity.this.binding != null) {
                    CustomSnackBar.hideView(InstrumentActivity.this.binding.clContentView, viewInflate);
                }
            }
        });
        if (!z10) {
            viewInflate.setBackgroundColor(SafeColors.color(this, Kc.AAnYcst.backgroundNegativeWeak, R.color.pg_background_negative_weak));
            int i10 = Kc.AAnYcst.textNegativeStrong;
            int i11 = R.color.pg_text_negative_strong;
            textView.setTextColor(SafeColors.color(this, i10, i11));
            textView2.setTextColor(SafeColors.color(this, i10, i11));
            textView3.setVisibility(8);
        }
        viewInflate.setVisibility(8);
        NativeInstrumentBinding nativeInstrumentBinding = this.binding;
        if (nativeInstrumentBinding != null) {
            CustomSnackBar.showView(nativeInstrumentBinding.clContentView, viewInflate, CustomSnackBar.Duration.LENGTH_LONG);
        }
    }

    public void showOrderInfoFragment(Bundle bundle, String str, boolean z10) {
        this.shouldKillActivity = z10;
        removeAllFragments();
        OrderSummaryFragment orderSummaryFragment = new OrderSummaryFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("data", bundle);
        bundle2.putString("STATUS", str);
        orderSummaryFragment.setArguments(bundle2);
        orderSummaryFragment.show(getSupportFragmentManager(), OrderSummaryFragment.TAG);
        startTimer(bundle);
    }

    public void showSuccessTopSnackBar(String str, Long l10) {
        new TopSnackbar().show(this.binding.getRoot(), str, l10.longValue(), Integer.valueOf(SafeColors.color(this, Kc.AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong)), null, Integer.valueOf(R.drawable.success_tick));
    }
}
