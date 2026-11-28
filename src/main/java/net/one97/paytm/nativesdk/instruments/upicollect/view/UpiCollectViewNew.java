package net.one97.paytm.nativesdk.instruments.upicollect.view;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.provider.ContactsContract;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.VaiTyLF;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.Gson;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import easypay.manager.JavaCoroutine;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.HealthType;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.model.AddNPayConsentAvailability;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.databinding.UpiCollectLayoutNewBinding;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.GridBottomSheetViewModel;
import net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel;
import net.one97.paytm.nativesdk.instruments.upicollect.view.vpalist.VPAListAdapter;
import net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew;
import net.one97.paytm.nativesdk.instruments.upipush.model.MetaData;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiCollectViewNew extends PGBaseView implements UpiCollectListener, UPIErrorBottomSheet.WrongPinListener {
    public static final int PICK_CONTACT = 111;
    public static final int REQUEST_CODE_ALL_APPS = 10;
    public static final int REQUEST_CODE_MONEY_TRANSFER = 50001;
    public static final int REQUEST_CODE_UPI_APP = 187;
    private static final String TAG = "UpiCollectViewNew";
    private String DATA_NAME;
    private BroadcastReceiver broadcastReceiver;
    private AlertDialog dialogFetchDeeplink;
    private boolean isFocusRequested;
    private boolean isUpiAddressSelected;
    private GridBottomSheetViewModel mImplViewModel;
    private long mLastClickTime;
    private PaymentModes paymentModes;
    private Pair<Boolean, Boolean> upiCollectIntentDisability;
    private UpiCollectLayoutNewBinding upiCollectLayoutBinding;
    private UpiCollectViewModelNew upiCollectViewModel;
    private VPAListAdapter vpaListAdapter;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onClick$0() {
            if (!UpiCollectViewNew.this.isUpiIntentEnabled()) {
                return null;
            }
            UpiCollectViewNew.this.upiCollectLayoutBinding.parentHeader.performClick();
            return null;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UpiCollectViewNew.this.upiCollectViewModel.bhimUpiClicked(null);
            JavaCoroutine.INSTANCE.executeOnMainThreadWithDelay(300L, new Function0() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.njNibPNp.lambda$onClick$0();
                }
            });
        }
    }

    public UpiCollectViewNew(Context context, Instruments instruments, PaymentModes paymentModes) {
        super(instruments, context);
        this.isFocusRequested = false;
        this.isUpiAddressSelected = false;
        this.DATA_NAME = "dataName";
        this.mLastClickTime = 0L;
        Boolean bool = Boolean.FALSE;
        this.upiCollectIntentDisability = new Pair<>(bool, bool);
        this.broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (SDKConstants.APP_SELECTED_FROM_UPI_LIST.equalsIgnoreCase(intent.getAction())) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_HANDLE_SELECTED, MerchantBL.getMerchantInstance().getOrderId(), intent.getStringExtra(UpiCollectViewNew.this.DATA_NAME), MerchantBL.getMerchantInstance().getMid()));
                    try {
                        aedbszp.MY3jR.aXYSYCVY(((PaytmBaseView) UpiCollectViewNew.this).context).osx7Pl0E(UpiCollectViewNew.this.broadcastReceiver);
                    } catch (Exception e10) {
                        LogUtility.printStackTrace(UpiCollectViewNew.TAG, e10);
                    }
                    ResolveInfo resolveInfo = (ResolveInfo) intent.getParcelableExtra("dataInfo");
                    if (resolveInfo == null) {
                        return;
                    }
                    UpiCollectViewNew.this.upiCollectViewModel.setSelectedUpiOptionsModel(new UpiOptionsModel(resolveInfo, intent.getStringExtra(UpiCollectViewNew.this.DATA_NAME), resolveInfo.loadIcon(((PaytmBaseView) UpiCollectViewNew.this).context.getPackageManager())));
                }
            }
        };
        this.paymentModes = paymentModes;
    }

    private void checkAndShowEligibilityWarnings(Boolean bool, Boolean bool2, Boolean bool3) {
        if (shouldShowEligibilityWarning(bool, bool2, bool3)) {
            String warningMessage = getWarningMessage(bool, bool2, bool3);
            if (TextUtils.isEmpty(warningMessage)) {
                return;
            }
            showUpiEligibilityWarningMessage(warningMessage);
        }
    }

    private void checkAndShowLimitExhaustedWarnings(Boolean bool, Boolean bool2, Boolean bool3) {
        if (shouldShowLimitExhaustedWarning(bool, bool2, bool3)) {
            String limitWarningMessage = getLimitWarningMessage(bool, bool2, bool3);
            if (TextUtils.isEmpty(limitWarningMessage)) {
                return;
            }
            showUpiLimitWarningMessage(limitWarningMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorAndUpdateLayout(TextInputLayout textInputLayout) {
        textInputLayout.setError(null);
        textInputLayout.setErrorEnabled(false);
        textInputLayout.requestLayout();
        textInputLayout.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVpa() {
        this.upiCollectLayoutBinding.etUpiAddress.setText("");
        this.upiCollectLayoutBinding.etUpiAddress.clearFocus();
    }

    private void disableCollectView() {
        if (!((Boolean) this.upiCollectViewModel.isLimitExhaustUpiCollect().first).booleanValue()) {
            this.upiCollectViewModel.disableMessageCollectVisibility.set(0);
        }
        this.upiCollectLayoutBinding.tvError.setVisibility(8);
        this.upiCollectLayoutBinding.rlvVerifyVpaContainer.setVisibility(8);
        this.upiCollectLayoutBinding.etUpiAddress.setAlpha(0.4f);
        this.upiCollectLayoutBinding.etUpiAddress.setFocusable(false);
        this.upiCollectLayoutBinding.etUpiAddress.setClickable(false);
        this.upiCollectLayoutBinding.etUpiAddress.setEnabled(false);
        clearChargesAndOffer();
        this.upiCollectIntentDisability = new Pair<>(Boolean.TRUE, (Boolean) this.upiCollectIntentDisability.second);
    }

    private void disableIntentView() {
        if (((Boolean) this.upiCollectViewModel.isLimitExhaustUpiIntent().first).booleanValue()) {
            this.upiCollectViewModel.errorMessageIntentVisibility.set(0);
        } else {
            this.upiCollectViewModel.disableMessageIntentVisibility.set(0);
        }
        this.upiCollectLayoutBinding.tvError.setVisibility(8);
        clearChargesAndOffer();
        this.upiCollectIntentDisability = new Pair<>((Boolean) this.upiCollectIntentDisability.first, Boolean.TRUE);
    }

    private HashMap<String, String> getAltUpiAppsName() {
        String str;
        if (DirectPaymentBL.getInstance() == null || DirectPaymentBL.getInstance().getGtmStringValues() == null || !DirectPaymentBL.getInstance().getGtmStringValues().containsKey(SDKConstants.ALT_UPI_INTENT_APP_NAMES) || (str = (String) DirectPaymentBL.getInstance().getGtmStringValues().get(SDKConstants.ALT_UPI_INTENT_APP_NAMES)) == null) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        for (Map.Entry entry : ((Map) new Gson().fromJson(str, Map.class)).entrySet()) {
            map.put((String) entry.getKey(), (String) entry.getValue());
        }
        return map;
    }

    private String getLimitWarningMessage(Boolean bool, Boolean bool2, Boolean bool3) {
        if (bool != null && bool.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCC(this.paymentModes).first).booleanValue() && bool2 != null && bool2.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiPPIWallet(this.paymentModes).first).booleanValue() && bool3 != null && bool3.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCreditLine(this.paymentModes).first).booleanValue()) {
            return this.context.getString(R.string.pg_upi_limit_exhausted_cc_and_wallet_and_credit_line);
        }
        if (bool != null && bool.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCC(this.paymentModes).first).booleanValue() && bool2 != null && bool2.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiPPIWallet(this.paymentModes).first).booleanValue()) {
            return this.context.getString(R.string.pg_upi_limit_exhausted_cc_and_wallet);
        }
        if (bool != null && bool.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCC(this.paymentModes).first).booleanValue() && bool3 != null && bool3.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCreditLine(this.paymentModes).first).booleanValue()) {
            return this.context.getString(R.string.pg_upi_limit_exhausted_cc_and_credit_line);
        }
        if (bool2 != null && bool2.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiPPIWallet(this.paymentModes).first).booleanValue() && bool3 != null && bool3.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCreditLine(this.paymentModes).first).booleanValue()) {
            return this.context.getString(R.string.pg_upi_limit_exhausted_wallet_and_credit_line);
        }
        if (bool != null && bool.booleanValue() && PaymentCalcUtils.isLimitExhaustedUpiCC(this.paymentModes) != null && PaymentCalcUtils.isLimitExhaustedUpiCC(this.paymentModes).first != null && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCC(this.paymentModes).first).booleanValue() && PaymentCalcUtils.isLimitExhaustedUpiCC(this.paymentModes).second != null) {
            return (String) PaymentCalcUtils.isLimitExhaustedUpiCC(this.paymentModes).second;
        }
        if (bool2 == null || !bool2.booleanValue() || PaymentCalcUtils.isLimitExhaustedUpiPPIWallet(this.paymentModes) == null || PaymentCalcUtils.isLimitExhaustedUpiPPIWallet(this.paymentModes).first == null || !((Boolean) PaymentCalcUtils.isLimitExhaustedUpiPPIWallet(this.paymentModes).first).booleanValue() || PaymentCalcUtils.isLimitExhaustedUpiPPIWallet(this.paymentModes).second == null) {
            return (bool3 != null && bool3.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCreditLine(this.paymentModes).first).booleanValue()) ? (String) PaymentCalcUtils.isLimitExhaustedUpiCreditLine(this.paymentModes).second : "";
        }
        return (String) PaymentCalcUtils.isLimitExhaustedUpiPPIWallet(this.paymentModes).second;
    }

    private String getWarningMessage(Boolean bool, Boolean bool2, Boolean bool3) {
        if (bool != null && !bool.booleanValue() && bool2 != null && !bool2.booleanValue() && bool3 != null && !bool3.booleanValue()) {
            return this.context.getString(R.string.pg_upi_note_cc_and_wallet_and_credit_line);
        }
        if (bool != null && !bool.booleanValue() && bool2 != null && !bool2.booleanValue()) {
            return this.context.getString(R.string.pg_upi_note_cc_and_wallet);
        }
        if (bool != null && !bool.booleanValue() && bool3 != null && !bool3.booleanValue()) {
            return this.context.getString(R.string.pg_upi_note_cc_and_credt_line);
        }
        if (bool2 != null && !bool2.booleanValue() && bool3 != null && !bool3.booleanValue()) {
            return this.context.getString(R.string.pg_upi_note_wallet_and_credit_line);
        }
        if (bool != null && !bool.booleanValue() && DirectPaymentBL.getInstance().getUpiCCLimitInfo() != null && DirectPaymentBL.getInstance().getUpiCCLimitInfo().second != null) {
            return (String) DirectPaymentBL.getInstance().getUpiCCLimitInfo().second;
        }
        if (bool2 == null || bool2.booleanValue() || DirectPaymentBL.getInstance().getUpiPPIRemainingLimit() == null || DirectPaymentBL.getInstance().getUpiPPIRemainingLimit().second == null) {
            return (bool3 == null || bool3.booleanValue()) ? "" : (String) DirectPaymentBL.getInstance().getUpiCreditLineRemainingLimit().second;
        }
        return (String) DirectPaymentBL.getInstance().getUpiPPIRemainingLimit().second;
    }

    private void initiateVPALayout() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
        linearLayoutManager.setOrientation(0);
        this.upiCollectLayoutBinding.vpaList.setLayoutManager(linearLayoutManager);
        DirectPaymentBL.getInstance();
        VPAListAdapter vPAListAdapter = new VPAListAdapter(new VPAListAdapter.OnVpaItemClick() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.MY3jR
            @Override // net.one97.paytm.nativesdk.instruments.upicollect.view.vpalist.VPAListAdapter.OnVpaItemClick
            public final void onClick(String str) {
                this.eszJ2B0a.lambda$initiateVPALayout$2(str);
            }
        }, DirectPaymentBL.getVpaTagList());
        this.vpaListAdapter = vPAListAdapter;
        this.upiCollectLayoutBinding.vpaList.setAdapter(vPAListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initiateVPALayout$2(String str) {
        List listAsList = Arrays.asList(this.upiCollectLayoutBinding.etUpiAddress.getText().toString().split("@"));
        if (listAsList.isEmpty()) {
            return;
        }
        String str2 = ((String) listAsList.get(0)) + str;
        this.upiCollectLayoutBinding.etUpiAddress.setText(str2);
        this.upiCollectLayoutBinding.etUpiAddress.setSelection(str2.length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollToBottom$3() {
        UpiCollectLayoutNewBinding upiCollectLayoutNewBinding = this.upiCollectLayoutBinding;
        if (upiCollectLayoutNewBinding != null) {
            this.isFocusRequested = true;
            upiCollectLayoutNewBinding.upiCollectScroll.requestChildFocus(upiCollectLayoutNewBinding.gridParent, upiCollectLayoutNewBinding.llChangesAndOfferDetailUpiId);
            this.upiCollectLayoutBinding.etUpiAddress.requestFocus();
            this.isFocusRequested = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpiAddressUI$0(View view, boolean z10) {
        if (this.isFocusRequested) {
            return;
        }
        if (!z10) {
            this.upiCollectViewModel.vpaListVisibility.set(8);
            this.upiCollectViewModel.setUpiIntentSelected(true);
            return;
        }
        VPAListAdapter vPAListAdapter = this.vpaListAdapter;
        if (vPAListAdapter != null && vPAListAdapter.getVpaList() != null && !this.vpaListAdapter.getVpaList().isEmpty()) {
            this.upiCollectViewModel.vpaListVisibility.set(0);
        }
        UpiCollectViewModelNew upiCollectViewModelNew = this.upiCollectViewModel;
        upiCollectViewModelNew.isUpiIntentAppSelected = false;
        upiCollectViewModelNew.setSelectedUpiOptionsModel(null);
        this.upiCollectViewModel.setUpiIntentSelected(true);
        this.upiCollectViewModel.setNumericCollectSelected(false);
        scrollToBottom(false);
        showUpiIdChargesAndOffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpiAddressUI$1(View view) {
        scrollToBottom(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVPAList(List<String> list) {
        if (list.size() <= 1) {
            this.vpaListAdapter.setList(DirectPaymentBL.getVpaTagList());
            return;
        }
        List<String> vpaTagList = DirectPaymentBL.getVpaTagList();
        String str = list.get(1);
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        if (str != null && str.length() > 0 && str.charAt(0) == 'p') {
            str = "p";
        }
        for (String str2 : vpaTagList) {
            if (str2.contains(str)) {
                arrayList.add(str2);
                z10 = true;
            }
        }
        if (z10) {
            this.vpaListAdapter.setList(arrayList);
        } else {
            this.vpaListAdapter.setList(DirectPaymentBL.getVpaTagList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetUpiCollectEditText(int i10) {
        changeVpaEditTextUi(false, null);
    }

    private void scrollToBottom(boolean z10) {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$scrollToBottom$3();
            }
        }, 200L);
    }

    private void setBottomSheetTitle(String str) {
        this.mImplViewModel.setTitleText(str);
    }

    private void setNPCIHealthData() {
        if (!PaymentModeUtils.isUpiCollectEnabled() && !PaymentModeUtils.isUpiIntentEnabled()) {
            this.upiCollectLayoutBinding.tvError.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
            this.upiCollectLayoutBinding.tvError.setText(this.context.getString(R.string.pg_disable_paymode_error_message));
            this.upiCollectLayoutBinding.tvError.setVisibility(0);
            disableUPIView();
            return;
        }
        MetaData uPIHealth = UpiUtils.getUPIHealth(this.context);
        if (uPIHealth != null && uPIHealth.getNpciHealthCategory() != null && uPIHealth.getNpciHealthCategory().equalsIgnoreCase(HealthType.RED.name())) {
            this.upiCollectLayoutBinding.tvError.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
            this.upiCollectLayoutBinding.tvError.setText(uPIHealth.getNpciHealthMsg());
            this.upiCollectLayoutBinding.tvError.setVisibility(0);
            this.upiCollectLayoutBinding.tvError.setAlpha(0.4f);
            disableUPIView();
            return;
        }
        if (uPIHealth == null || uPIHealth.getNpciHealthCategory() == null || !uPIHealth.getNpciHealthCategory().equalsIgnoreCase(HealthType.YELLOW.name())) {
            this.upiCollectLayoutBinding.tvError.setVisibility(8);
            return;
        }
        this.upiCollectLayoutBinding.tvError.setVisibility(0);
        this.upiCollectLayoutBinding.tvError.setTextAppearance(this.context, R.style.low_success_text);
        this.upiCollectLayoutBinding.tvError.setText(uPIHealth.getNpciHealthMsg());
        this.upiCollectLayoutBinding.tvError.setAlpha(1.0f);
    }

    private void setUpiAddressUI() {
        this.upiCollectLayoutBinding.etUpiAddress.setContentDescription(SDKUtility.wordInAString(this.context.getString(R.string.pg_hint_vpa_address_and_numeric), "ID"));
        this.upiCollectLayoutBinding.etUpiAddress.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.AAnYcst
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                this.njNibPNp.lambda$setUpiAddressUI$0(view, z10);
            }
        });
        this.upiCollectLayoutBinding.etUpiAddress.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$setUpiAddressUI$1(view);
            }
        });
        this.upiCollectLayoutBinding.etUpiAddress.getText().clear();
        this.upiCollectLayoutBinding.etUpiAddress.clearFocus();
        this.upiCollectLayoutBinding.etUpiAddress.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew.4
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setText(ViewKeyboardUtils.getAccessibilityStringWithNumbers(UpiCollectViewNew.this.upiCollectLayoutBinding.etUpiAddress.getText().toString()));
            }
        });
    }

    private void setUpiAppsInstalledUI() {
        ArrayList<UpiOptionsModel> arrayListFilterSortMandateApps = (ArrayList) UpiUtils.getUpiAppsInstalled(this.context);
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && ((DirectPaymentBL.getInstance().getSelectedPaymentMode() == null || !DirectPaymentBL.getInstance().getSelectedPaymentMode().equals("ADDANDPAY") || !DirectPaymentBL.getInstance().isPaytmOtpValidated()) && (arrayListFilterSortMandateApps = SDKUtils.filterSortMandateApps(arrayListFilterSortMandateApps)) != null)) {
            arrayListFilterSortMandateApps = new ArrayList<>(new LinkedHashSet(arrayListFilterSortMandateApps));
        }
        this.upiCollectViewModel.setUpiAppsInstalled(arrayListFilterSortMandateApps);
        if (arrayListFilterSortMandateApps != null && arrayListFilterSortMandateApps.size() == 0 && !this.upiCollectViewModel.isUpiCollectEnabled()) {
            this.upiCollectLayoutBinding.getRoot().setVisibility(8);
        }
        if (arrayListFilterSortMandateApps == null || arrayListFilterSortMandateApps.size() <= 0 || !this.upiCollectViewModel.isUpiIntentEnabled()) {
            return;
        }
        this.upiCollectViewModel.setSelectedUpiOptionsModel(arrayListFilterSortMandateApps.get(0));
    }

    private void setUpiIntentUI() {
        if (!this.upiCollectViewModel.isUpiCollectEnabled() || this.upiCollectViewModel.isUpiIntentEnabled()) {
            return;
        }
        updateProceedButtonBackground(true);
        this.upiCollectViewModel.setUpiIntentSelected(false);
        showUpiIdChargesAndOffer();
    }

    private void setUpiTextListeners() {
        this.upiCollectLayoutBinding.etUpiAddress.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew.5
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                List<String> listAsList = Arrays.asList(UpiCollectViewNew.this.upiCollectLayoutBinding.etUpiAddress.getText().toString().split("@"));
                UpiCollectViewNew.this.refreshVPAList(listAsList);
                UpiCollectViewNew.this.upiCollectViewModel.checkIfPaytmPsp(listAsList);
                UpiCollectViewNew.this.upiCollectViewModel.setVpaVerified(false);
                UpiCollectViewNew.this.upiCollectViewModel.verifiedIconVisibility.set(8);
                UpiCollectViewNew.this.upiCollectViewModel.isUpiCollectVerified.setValue(Boolean.FALSE);
                UpiCollectViewNew.this.upiCollectViewModel.verifiedProgressVisibility.set(8);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                if (UpiCollectViewNew.this.upiCollectLayoutBinding.etUpiAddressTextInputLayout.getError() != null) {
                    UpiCollectViewNew upiCollectViewNew = UpiCollectViewNew.this;
                    upiCollectViewNew.clearErrorAndUpdateLayout(upiCollectViewNew.upiCollectLayoutBinding.etUpiAddressTextInputLayout);
                }
                UpiCollectViewNew.this.resetUpiCollectEditText(R.string.pg_native_check_offers);
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                if (charSequence.length() == 0) {
                    UpiCollectViewNew.this.upiCollectLayoutBinding.etUpiAddress.setTypeface(null, 0);
                } else {
                    UpiCollectViewNew.this.upiCollectLayoutBinding.etUpiAddress.setTypeface(null, 1);
                }
            }
        });
    }

    private boolean shouldShowEligibilityWarning(Boolean bool, Boolean bool2, Boolean bool3) {
        if (bool != null && !bool.booleanValue()) {
            return true;
        }
        if (bool2 == null || bool2.booleanValue()) {
            return (bool3 == null || bool3.booleanValue()) ? false : true;
        }
        return true;
    }

    private boolean shouldShowLimitExhaustedWarning(Boolean bool, Boolean bool2, Boolean bool3) {
        if (bool != null && bool.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCC(this.paymentModes).first).booleanValue()) {
            return true;
        }
        if (bool2 != null && bool2.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiPPIWallet(this.paymentModes).first).booleanValue()) {
            return true;
        }
        return bool3 != null && bool3.booleanValue() && ((Boolean) PaymentCalcUtils.isLimitExhaustedUpiCreditLine(this.paymentModes).first).booleanValue();
    }

    private void showUpiAppChargesAndOffer() {
        this.upiCollectLayoutBinding.llChangesAndOfferDetailUpiId.setVisibility(8);
    }

    private void showUpiEligibilityWarningMessage(String str) {
        this.upiCollectViewModel.upiEligibilityNoteVisibility.set(0);
        this.upiCollectViewModel.upiEligibilityWarningNote.set(str);
    }

    private void showUpiIdChargesAndOffer() {
        this.upiCollectLayoutBinding.llChangesAndOfferDetailUpiId.setVisibility(8);
        ChargesAndOfferDetailView.ChargesAndOfferDataListener changesAndOfferDataListener = this.upiCollectViewModel.getChangesAndOfferDataListener();
        if (changesAndOfferDataListener != null) {
            initializeChargesAndOfferDetailView(this.upiCollectLayoutBinding.llChangesAndOfferDetailUpiId, changesAndOfferDataListener, ViewKeyboardUtils.getChargesAndOfferBottomView(), true);
            this.upiCollectLayoutBinding.llChangesAndOfferDetailUpiId.setVisibility(0);
        }
    }

    private void showUpiLimitWarningMessage(String str) {
        this.upiCollectViewModel.upiLimitNoteVisibility.set(0);
        this.upiCollectViewModel.upiLimitExhaustWarningNote.set(str);
    }

    private void subTextAndLogoVisibility(Boolean bool) {
        if (!bool.booleanValue()) {
            this.upiCollectLayoutBinding.tvSubtext.setVisibility(8);
        } else {
            this.upiCollectLayoutBinding.tvSubtext.setText(this.context.getString(R.string.pg_upi_intent_subtext));
            this.upiCollectLayoutBinding.tvSubtext.setVisibility(0);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public void changeArrowIcon(boolean z10) {
        if (!z10) {
            DirectPaymentBL.getInstance().setPaytmBaseView(null);
            this.upiCollectLayoutBinding.ivRightArrow.animate().rotation(0.0f).setDuration(300L).start();
        } else {
            DirectPaymentBL.getInstance().closeOpnedView();
            DirectPaymentBL.getInstance().setPaytmBaseView(this);
            this.upiCollectLayoutBinding.ivRightArrow.animate().rotation(180.0f).setDuration(300L).start();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public void changeVpaEditTextUi(boolean z10, String str) {
        if (z10) {
            this.upiCollectLayoutBinding.etUpiAddressTextInputLayout.setError(str);
            this.upiCollectLayoutBinding.etUpiAddressTextInputLayout.announceForAccessibility(str);
        } else if (!SDKConstants.VPA_VERIFIED.equalsIgnoreCase(str)) {
            this.upiCollectLayoutBinding.etUpiAddressTextInputLayout.setError(str);
        } else {
            updateProceedButtonBackground(true);
            clearErrorAndUpdateLayout(this.upiCollectLayoutBinding.etUpiAddressTextInputLayout);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public void clearVpaAddress() {
        ((Activity) this.context).runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.clearVpa();
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public void closeKeyboard() {
        try {
            if (ViewKeyboardUtils.hideKeyboard((Activity) this.context)) {
                return;
            }
            ViewKeyboardUtils.hideKeyboard(this.upiCollectLayoutBinding.etUpiAddress, this.context);
        } catch (Exception e10) {
            LogUtility.e(UpiCollectViewNew.class.getSimpleName(), e10.getMessage());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        this.upiCollectLayoutBinding.etUpiAddress.clearFocus();
        this.upiCollectLayoutBinding.etUpiAddress.getText().clear();
        this.upiCollectViewModel.upiEligibilityNoteVisibility.set(8);
        this.upiCollectViewModel.upiLimitNoteVisibility.set(8);
        clearErrorAndUpdateLayout(this.upiCollectLayoutBinding.etUpiAddressTextInputLayout);
        this.upiCollectLayoutBinding.etDummy.requestFocus();
        this.upiCollectViewModel.hideBhimUpi();
        this.upiCollectViewModel.upiCollectVisibility.set(8);
        setSelected(false);
        this.upiCollectLayoutBinding.tvProceedDeductInfo.setVisibility(8);
        this.upiCollectViewModel.setNumericCollectSelected(false);
        this.upiCollectLayoutBinding.upiLinearContainer.setVisibility(8);
        subTextAndLogoVisibility(Boolean.TRUE);
        closeKeyboard();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        this.upiCollectViewModel.updateProceedButtonState(true);
    }

    public void disableUPIView() {
        this.upiCollectViewModel.vpaInputLayoutVisibility.set(8);
        this.upiCollectViewModel.upiCollectVisibility.set(8);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        this.upiCollectViewModel.updateProceedButtonState(false);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public AddNPayConsentAvailability getAddNPayConsentData() {
        return SDKUtils.getAddNPayConsentDataForPayMethod("UPIPUSH");
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public TransactionProcessor getTransactionProcessor() {
        return new TransactionProcessor(this.context, this);
    }

    public PaytmBaseView getUpiCollectView() {
        LayoutInflater layoutInflater = (LayoutInflater) this.context.getSystemService("layout_inflater");
        setGetFocus(false);
        setUpiCollect(true);
        this.upiCollectLayoutBinding = (UpiCollectLayoutNewBinding) androidx.databinding.W7Cnq5.oZ7qYn(layoutInflater, R.layout.upi_collect_layout_new, null, false);
        UpiCollectViewModelNew upiCollectViewModelNew = new UpiCollectViewModelNew(this.context, this.paymentModes, this);
        this.upiCollectViewModel = upiCollectViewModelNew;
        this.upiCollectLayoutBinding.setUpiCollectModel(upiCollectViewModelNew);
        this.view = this.upiCollectLayoutBinding.getRoot();
        showUpiAppChargesAndOffer();
        setUpiTextListeners();
        setUpiAppsInstalledUI();
        setUpiIntentUI();
        this.upiCollectViewModel.vpaInputLayoutVisibility.set(8);
        this.upiCollectViewModel.upiCollectVisibility.set(8);
        this.upiCollectViewModel.setPaySecurelyText();
        setUpiAddressUI();
        initiateVPALayout();
        this.upiCollectViewModel.disableMessageCollectVisibility.set(8);
        this.upiCollectViewModel.disableMessage.set("");
        setNPCIHealthData();
        subTextAndLogoVisibility(Boolean.TRUE);
        this.upiCollectLayoutBinding.gridParent.setOnClickListener(new AnonymousClass3());
        String amountDeductionInfo = SDKUtility.setAmountDeductionInfo(this.context);
        if (amountDeductionInfo != null) {
            this.upiCollectLayoutBinding.tvProceedDeductInfo.setText(amountDeductionInfo);
        }
        if (UpiUtils.isNumericVPADisabled()) {
            this.upiCollectLayoutBinding.etUpiAddressTextInputLayout.setHint(this.context.getString(R.string.pg_hint_upi_address));
        }
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public Object getVerifyResponseModel() {
        return this.upiCollectViewModel.getVerifyResponseModel();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public void hideFetchDeeplinkDialog() {
        AlertDialog alertDialog = this.dialogFetchDeeplink;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public void hideLoaderOnPayButton() {
        onProgressStop();
    }

    public boolean isUpiAddressSelected() {
        if (this.isUpiAddressSelected) {
            return true;
        }
        return this.upiCollectViewModel.isUpiCollectEnabled() && !this.upiCollectViewModel.isUpiIntentEnabled();
    }

    public boolean isUpiCollectEnabled() {
        return this.upiCollectViewModel.isUpiCollectEnabled();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public boolean isUpiCollectSelected() {
        return this.upiCollectLayoutBinding.etUpiAddress.hasFocus();
    }

    public boolean isUpiIntentEnabled() {
        return this.upiCollectViewModel.isUpiIntentEnabled();
    }

    public void makeUpiPushPayment(String str, String str2, String str3, String str4, String str5) {
        UpiCollectViewModelNew upiCollectViewModelNew = this.upiCollectViewModel;
        upiCollectViewModelNew.callMtCommonPayApi(upiCollectViewModelNew.getVpaDetail(), str2, str, str3, false);
    }

    public void onActivityResult(String str, int i10) {
        UpiCollectViewModelNew upiCollectViewModelNew = this.upiCollectViewModel;
        if (upiCollectViewModelNew == null || !upiCollectViewModelNew.isUpiActivityStarted()) {
            return;
        }
        onIntentFlowComplete();
        this.upiCollectViewModel.setUpiActivityStarted(false);
        this.upiCollectViewModel.makeTxnStatusRequest(getTransactionProcessor());
    }

    public void onMPinResetFailed() {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_WRONG_MPIN_RESET_FLOW_STATUS, "Failed", "", "", "", "", MerchantBL.getMerchantInstance().getMid()));
    }

    public void onMPinResetSuccess() {
        Context context = this.context;
        ((InstrumentActivity) context).showSuccessTopSnackBar(context.getString(R.string.pg_upi_pin_set_successfully), 4000L);
        UPIErrorBottomSheet uPIErrorBottomSheet = (UPIErrorBottomSheet) ((InstrumentActivity) this.context).getSupportFragmentManager().iQPti(UPIErrorBottomSheet.class.getSimpleName());
        if (uPIErrorBottomSheet != null) {
            uPIErrorBottomSheet.dismissAllowingStateLoss();
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_WRONG_MPIN_RESET_FLOW_STATUS, "Success", "", "", "", "", MerchantBL.getMerchantInstance().getMid()));
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        this.upiCollectViewModel.isTransactionStated.set(true);
        if (this.upiCollectViewModel.isVpaVerified() && !this.upiCollectViewModel.isProceedButtonClicked.get()) {
            this.upiCollectViewModel.proceedToPay(proceedButtonInfo.getTransactionProcessor());
            return;
        }
        if (this.upiCollectViewModel.isUpiIntentEnabledAndNotSuppress()) {
            UpiCollectViewModelNew upiCollectViewModelNew = this.upiCollectViewModel;
            if (upiCollectViewModelNew.isUpiIntentAppSelected) {
                upiCollectViewModelNew.proceedToPayUpi(false, proceedButtonInfo.getTransactionProcessor());
                return;
            }
        }
        if (this.upiCollectViewModel.isUpiCollectEnabled() && this.upiCollectLayoutBinding.etUpiAddress.hasFocus()) {
            this.upiCollectViewModel.verifyVPA(this.view);
        } else {
            Context context = this.context;
            ViewKeyboardUtils.showErrorInSnackBar(context, context.getString(R.string.pg_please_select_an_option_to_pay), this.context.getString(R.string.pg_no_option_selected), false);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        this.upiCollectViewModel.bhimUpiClicked(null);
        PaytmBaseView.isOnceClicked = true;
    }

    public void openContactsList() {
        if (VVpVRy.eLbhX59K((Activity) this.context, "android.permission.READ_CONTACTS")) {
            pickContact();
        } else {
            VVpVRy.osx7Pl0E((Activity) this.context, "android.permission.READ_CONTACTS", VVpVRy.MY3jR.CONTACTS, "payment_gateway", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY, "payment_gateway", new JQAVH() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew.2
                @Override // com.paytm.utility.permission.JQAVH
                public void onGranted(Context context, ArrayList<String> arrayList) {
                    UpiCollectViewNew.this.pickContact();
                }

                @Override // com.paytm.utility.permission.JQAVH
                public void onReturnFromSettings(List<String> list, List<String> list2) {
                    if (list == null || list.isEmpty()) {
                        return;
                    }
                    UpiCollectViewNew.this.pickContact();
                }
            });
        }
    }

    public void pickContact() {
        ((AppCompatActivity) this.context).startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI), 111);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        this.upiCollectViewModel.refreshLayout();
        this.upiCollectViewModel.setPaySecurelyText();
    }

    public void registerProceedButton() {
        initialize();
    }

    @Override // net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet.WrongPinListener
    public void resetMPin() {
        if (System.currentTimeMillis() - this.mLastClickTime < 1000) {
            return;
        }
        this.mLastClickTime = System.currentTimeMillis();
        UpiUtils.setUpiMPin(this.context, this.upiCollectViewModel.getPrimaryVpa());
        DirectPaymentBL.getInstance().setAccRefId(this.upiCollectViewModel.getPrimaryVpa().getAccRefId());
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_WRONG_MPIN_RESET_CLICK, "", CardEmiUtils.countSavedUpiWithMpinSetForEvent() + "", CardEmiUtils.getTotalSavedCardCountForEvent() + "", "", "", MerchantBL.getMerchantInstance().getMid()));
    }

    @Override // net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet.WrongPinListener
    public void retryTransaction() {
        proceedButtonClicked(true);
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_WRONG_MPIN_RETRY_CLICK, "", CardEmiUtils.countSavedUpiWithMpinSetForEvent() + "", CardEmiUtils.getTotalSavedCardCountForEvent() + "", "", "", MerchantBL.getMerchantInstance().getMid()));
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public void selectView() {
        this.upiCollectLayoutBinding.upiLinearContainer.setVisibility(0);
        subTextAndLogoVisibility(Boolean.FALSE);
        if (SDKUtility.isSubscriptionAmountDeductionInfoApplicable()) {
            this.upiCollectLayoutBinding.tvProceedDeductInfo.setVisibility(0);
        }
        refreshLayout();
        UpiCollectViewModelNew upiCollectViewModelNew = this.upiCollectViewModel;
        upiCollectViewModelNew.upiCollectVisibility.set(upiCollectViewModelNew.isUpiCollectEnabled() ? 0 : 8);
        UpiCollectViewModelNew upiCollectViewModelNew2 = this.upiCollectViewModel;
        upiCollectViewModelNew2.upiIntentSeparatorVisibility.set((upiCollectViewModelNew2.isUpiCollectEnabled() && this.upiCollectViewModel.isUpiIntentEnabledAndNotSuppress()) ? 0 : 8);
        this.upiCollectLayoutBinding.etDummy.requestFocus();
        this.upiCollectLayoutBinding.etUpiAddress.clearFocus();
        if (PaymentModeUtils.isUpiCollectDisable()) {
            this.upiCollectViewModel.disableMessage.set(this.context.getString(R.string.pg_disable_paymode_error_message));
            disableCollectView();
        } else if (((Boolean) this.upiCollectViewModel.isLimitExhaustUpiCollect().first).booleanValue()) {
            disableCollectView();
        }
        if (upiCollectAndIntentBothDisabled()) {
            this.upiCollectViewModel.upiEligibilityNoteVisibility.set(8);
            this.upiCollectViewModel.upiLimitNoteVisibility.set(8);
        }
        PaytmBaseView.isOnceClicked = true;
        checkForScrollTo(this.upiCollectLayoutBinding.getRoot());
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public void showLoaderOnPayButton() {
        showPaymentProgressbar(this.instrumentProceedButton);
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public void showUpiIntent() {
        Boolean boolValueOf = Boolean.valueOf(UpiUtils.getCcOnUpiAllowed(DirectPaymentBL.getInstance().getPaymentFlowAvailable()));
        Boolean boolValueOf2 = Boolean.valueOf(UpiUtils.isAllowed(SDKConstants.UPI_PPIWALLET));
        Boolean boolValueOf3 = Boolean.valueOf(UpiUtils.isAllowed(SDKConstants.UPI_CREDITLINE));
        checkAndShowEligibilityWarnings(boolValueOf, boolValueOf2, boolValueOf3);
        checkAndShowLimitExhaustedWarnings(boolValueOf, boolValueOf2, boolValueOf3);
        if (this.upiCollectViewModel.isUpiIntentEnabled()) {
            this.upiCollectViewModel.vpaInputLayoutVisibility.set(0);
            this.upiCollectViewModel.upiCollectVisibility.set(8);
        } else {
            this.upiCollectViewModel.upiCollectVisibility.set(0);
        }
        this.upiCollectViewModel.checkValidatePromoText(false);
        if (!PaymentModeUtils.isUpiIntentEnabled()) {
            this.upiCollectViewModel.disableMessage.set(this.context.getString(R.string.pg_disable_paymode_error_message));
            disableIntentView();
        } else if (((Boolean) this.upiCollectViewModel.isLimitExhaustUpiIntent().first).booleanValue()) {
            UpiCollectViewModelNew upiCollectViewModelNew = this.upiCollectViewModel;
            upiCollectViewModelNew.intentUserErrorMessage.set((String) upiCollectViewModelNew.isLimitExhaustUpiIntent().second);
            updateProceedButtonBackground(true);
            disableIntentView();
        }
    }

    public boolean upiCollectAndIntentBothDisabled() {
        return (this.upiCollectViewModel.vpaInputLayoutVisibility.get() == 8 || ((Boolean) this.upiCollectIntentDisability.second).booleanValue()) && (this.upiCollectViewModel.upiCollectVisibility.get() == 8 || ((Boolean) this.upiCollectIntentDisability.first).booleanValue());
    }

    public void wrongPinListener(UpiCheckStatusResponse upiCheckStatusResponse) {
        UPIErrorBottomSheet.newInstance(this.upiCollectViewModel.getPrimaryVpa(), upiCheckStatusResponse, this).show(((AppCompatActivity) this.context).getSupportFragmentManager(), UPIErrorBottomSheet.class.getSimpleName());
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_WRONG_MPIN_BOTTOM_DISPLAYED, "", "", "", "", "", MerchantBL.getMerchantInstance().getMid()));
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void getBottomSheetTitle() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicollect.listeners.UpiCollectListener
    public void onIntentFlowComplete() {
    }

    public PaytmBaseView getUpiCollectView(VaiTyLF vaiTyLF, Class cls) {
        this.mImplViewModel = (GridBottomSheetViewModel) new KpPYc30(vaiTyLF).eszJ2B0a(cls);
        return getUpiCollectView();
    }

    @Override // net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet.WrongPinListener
    public void upiBalanceFetched(String str) {
    }
}
