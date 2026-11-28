package com.paytmbank.ppssdk.view.fragments;

import M8.Ctz0A;
import M8.O4Wup9pT;
import M8.PxxW8Q1;
import M8.RNKsLmd;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RkdvoZ;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.RFQ3AA8;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.model.BankPPPSMetaInfo;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSTimeline;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTimeLineNodeStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.view.fragments.BankPPSMinimalisticBottomSheetDialogFragment;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import g13xi.W7Cnq5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\bJ\u0019\u0010\"\u001a\u00020!2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003R\u0014\u0010&\u001a\u00020%8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020%8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010)\u001a\u00020%8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010*\u001a\u00020%8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006?²\u0006\f\u0010>\u001a\u00020=8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/paytmbank/ppssdk/view/fragments/BankPPSMinimalisticBottomSheetDialogFragment;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "", "getIntentData", "", "getBottomSheetDialogHeight", "()I", "Lcom/paytmbank/ppssdk/model/BankPPSTxnMeta;", "getListFailedState", "()Lcom/paytmbank/ppssdk/model/BankPPSTxnMeta;", "getList", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "getTheme", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onPause", "", "TXN_META_DATA", "Ljava/lang/String;", "FORMATTED_DATE", "IS_DIALOG_CANCELABLE", "POST_UI_MODEL", "bankPPSTxnMetaData", "Lcom/paytmbank/ppssdk/model/BankPPSTxnMeta;", "formatedDate", "", "isDialogCancelable", "Z", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "postUiModel", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;", "eventViewModel", "Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;", "Lcom/paytmbank/ppssdk/R0;", "analyticsViewModel", "Lcom/paytmbank/ppssdk/R0;", "mContext", "Landroid/content/Context;", "Companion", "Lcom/paytmbank/ppssdk/model/BankPPSBalanceState;", "bankPPSBalanceState", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSMinimalisticBottomSheetDialogFragment extends RFQ3AA8 {
    private static final int BOTTOM_SHEET_HEIGHT_PERCENT = 92;
    public static final String TAG = "BankPPSMinimalisticBottomSheetDialogFragment";
    private R0 analyticsViewModel;
    private BankPPSTxnMeta bankPPSTxnMetaData;
    private BankPPSPostTxnEventSharedViewModelBankPPS eventViewModel;
    private String formatedDate;
    private Context mContext;
    private BankPPSPostTransactionUIDataModel postUiModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final String TXN_META_DATA = "TXN_META_DATA";
    private final String FORMATTED_DATE = "FORMATTED_DATE";
    private final String IS_DIALOG_CANCELABLE = "IS_DIALOG_CANCELABLE";
    private final String POST_UI_MODEL = "POST_UI_MODEL";
    private boolean isDialogCancelable = true;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/paytmbank/ppssdk/view/fragments/BankPPSMinimalisticBottomSheetDialogFragment$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "BOTTOM_SHEET_HEIGHT_PERCENT", "", "newInstance", "Lcom/paytmbank/ppssdk/view/fragments/BankPPSMinimalisticBottomSheetDialogFragment;", "formattedDate", "bankPPSTxnMetaDta", "Lcom/paytmbank/ppssdk/model/BankPPSTxnMeta;", "isCancelable", "", "data", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BankPPSMinimalisticBottomSheetDialogFragment newInstance(String formattedDate, BankPPSTxnMeta bankPPSTxnMetaDta, boolean isCancelable, BankPPSPostTransactionUIDataModel data) {
            Intrinsics.checkNotNullParameter(bankPPSTxnMetaDta, "bankPPSTxnMetaDta");
            Intrinsics.checkNotNullParameter(data, "data");
            BankPPSMinimalisticBottomSheetDialogFragment bankPPSMinimalisticBottomSheetDialogFragment = new BankPPSMinimalisticBottomSheetDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(bankPPSMinimalisticBottomSheetDialogFragment.TXN_META_DATA, bankPPSTxnMetaDta);
            bundle.putString(bankPPSMinimalisticBottomSheetDialogFragment.FORMATTED_DATE, formattedDate);
            bundle.putBoolean(bankPPSMinimalisticBottomSheetDialogFragment.IS_DIALOG_CANCELABLE, isCancelable);
            bundle.putParcelable(bankPPSMinimalisticBottomSheetDialogFragment.POST_UI_MODEL, data);
            bankPPSMinimalisticBottomSheetDialogFragment.setArguments(bundle);
            return bankPPSMinimalisticBottomSheetDialogFragment;
        }

        private Companion() {
        }
    }

    private final int getBottomSheetDialogHeight() {
        return (Resources.getSystem().getDisplayMetrics().heightPixels * 8) / 100;
    }

    private final void getIntentData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.bankPPSTxnMetaData = (BankPPSTxnMeta) arguments.getParcelable(this.TXN_META_DATA);
            this.formatedDate = arguments.getString(this.FORMATTED_DATE, "");
            this.isDialogCancelable = arguments.getBoolean(this.IS_DIALOG_CANCELABLE, true);
            this.postUiModel = (BankPPSPostTransactionUIDataModel) arguments.getParcelable(this.POST_UI_MODEL);
            R0 r10 = this.analyticsViewModel;
            if (r10 != null) {
                R0.wsnPLH(r10, getContext(), BankMTPpsConstants.BANK_PPS_HAWK_PPS_FLOW_BOTTOM_SHEET, "fun-- getIntentData() #### Data = " + this.postUiModel, this.postUiModel);
            }
        }
    }

    private final BankPPSTxnMeta getList() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 < 4; i10++) {
            if (i10 == 1) {
                arrayList.add(new BankPPSTimeline("https://static-ite.paytmbank.com/upi/images/status-logo/success.png", "Payment Started by <b>Reshma Nilesh Patne<b>", null, CollectionsKt.arrayListOf(new BankPPSCTA("2", "Need Help?", BankPPSCTAType.DEFAULT, BankPPSCTAAction.NEED_HELP, BankPPSCTATheme.LINK, "")), BankPPSTimeLineNodeStatus.SUCCESS));
            } else if (i10 != 2) {
                arrayList.add(new BankPPSTimeline("https://static-ite.paytmbank.com/upi/images/status-logo/success.png", "Money sent to", "Money transferred", null, BankPPSTimeLineNodeStatus.SUCCESS));
            } else {
                arrayList.add(new BankPPSTimeline("https://static-ite.paytmbank.com/upi/images/status-logo/success.png", "Money transferred from Reshma Nilesh Patne's State Bank Of India A/c - 3729", null, CollectionsKt.arrayListOf(new BankPPSCTA("2", "Check Balance", BankPPSCTAType.DEFAULT, "CHECK_BALANCE", BankPPSCTATheme.CIRCULAR_RECT_HALLOW, "")), BankPPSTimeLineNodeStatus.SUCCESS));
            }
        }
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo = new BankPPSTxnReferenceInfo("324535364666", "You can check the status of this bank with your bank(HDFC Bank) using this upi ref id.", "", null, null, true, null, 88, null);
        ArrayList arrayList2 = new ArrayList();
        List list = CollectionsKt.toList(arrayList);
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<com.paytmbank.ppssdk.model.BankPPSTimeline>");
        return new BankPPSTxnMeta("Payment Details", bankPPSTxnReferenceInfo, arrayList2, (ArrayList) list, BankPPSUITheme.UNIFIEDSHEET);
    }

    private final BankPPSTxnMeta getListFailedState() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 < 5; i10++) {
            if (i10 == 1) {
                arrayList.add(new BankPPPSMetaInfo("Don't worry, money has not been deducted. You can reset your PIN or try again after 24 hours.", new BankPPSCTA("2", "Need Help?", BankPPSCTAType.INLINE, BankPPSCTAAction.NEED_HELP, BankPPSCTATheme.LINK, "")));
            } else if (i10 == 2) {
                arrayList.add(new BankPPPSMetaInfo("", new BankPPSCTA("2", "Reset Pin", BankPPSCTAType.DEFAULT, BankPPSCTAAction.RESET_MPIN_CTA_ACTION, BankPPSCTATheme.RECT_DEFAULT, "")));
            } else if (i10 != 3) {
                arrayList.add(new BankPPPSMetaInfo("", new BankPPSCTA("2", SFMiYa.EDIT_DONE, BankPPSCTAType.INLINE, null, BankPPSCTATheme.LINK, "", 8, null)));
            } else {
                arrayList.add(new BankPPPSMetaInfo("", new BankPPSCTA("2", "Pay with another A/C", BankPPSCTAType.DEFAULT, BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION, BankPPSCTATheme.RECT_HALLOW, "")));
            }
        }
        return new BankPPSTxnMeta("Number of wrong PIN attempts exceeded", new BankPPSTxnReferenceInfo("324535364666", "You can check the status of this bank with your bank(HDFC Bank) using this  ref id.", "UPI Ref NO.", null, null, true, null, 88, null), arrayList, new ArrayList(), BankPPSUITheme.MINIMILISTIC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$5(BankPPSMinimalisticBottomSheetDialogFragment bankPPSMinimalisticBottomSheetDialogFragment, BottomSheetDialog bottomSheetDialog, DialogInterface dialogInterface) {
        if (bankPPSMinimalisticBottomSheetDialogFragment.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(W7Cnq5.design_bottom_sheet);
            if (frameLayout != null) {
                Context context = bankPPSMinimalisticBottomSheetDialogFragment.getContext();
                if (context != null) {
                    frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, PxxW8Q1.bank_pps_transparent));
                }
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setFitToContents(true);
                bottomSheetBehaviorFrom.setHideable(true);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                bottomSheetBehaviorFrom.setDraggable(true);
                bankPPSMinimalisticBottomSheetDialogFragment.setCancelable(bankPPSMinimalisticBottomSheetDialogFragment.isDialogCancelable);
            }
            bottomSheetDialog.setCanceledOnTouchOutside(bankPPSMinimalisticBottomSheetDialogFragment.isDialogCancelable);
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return O4Wup9pT.Theme_NoWiredStrapInNavigationBar;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
        super.onAttach(context);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.eventViewModel = (BankPPSPostTxnEventSharedViewModelBankPPS) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(BankPPSPostTxnEventSharedViewModelBankPPS.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.analyticsViewModel = (R0) new KpPYc30(fragmentActivityRequireActivity2).eszJ2B0a(R0.class);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getIntentData();
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.postUiModel;
        if (bankPPSPostTransactionUIDataModel != null) {
            bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus();
        }
        if (this.analyticsViewModel != null) {
            Context context = this.mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.postUiModel;
            BankPPSTxnMeta bankPPSTxnMeta = this.bankPPSTxnMetaData;
            boolean z10 = (bankPPSTxnMeta != null ? bankPPSTxnMeta.getBankPPSUITheme() : null) == BankPPSUITheme.MINIMILISTIC;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("bottom_sheet_impression", "eventDescription");
            Ctz0A ctz0AEszJ2B0a = new Ctz0A("bottom_sheet_impression").eLbhX59K("event_action", "bottom_sheet_impression").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getSource() : null));
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            Ctz0A ctz0AAXYSYCVY = ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel2)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel2), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel2), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel2), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel2), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel2), 5).aXYSYCVY(bankMTPpsUtils.getSourcePosition(bankPPSPostTransactionUIDataModel2), 6);
            if (z10) {
                ctz0AAXYSYCVY.eLbhX59K("event_value", bankMTPpsUtils.getMetaInfoCTAs(bankPPSPostTransactionUIDataModel2));
                ctz0AAXYSYCVY.eLbhX59K("event_value_2", bankMTPpsUtils.getMetaInfoLabels(bankPPSPostTransactionUIDataModel2));
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: P8.MY3jR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                BankPPSMinimalisticBottomSheetDialogFragment.onCreateDialog$lambda$5(this.eszJ2B0a, bottomSheetDialog, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        composeView.setViewCompositionStrategy(new A1EmNsWL.LNd998w(viewLifecycleOwner));
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1933093165, true, new M8.RkdvoZ(this, composeView)));
        return composeView;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.eventViewModel;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.showBottomSheet(false);
        }
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new RNKsLmd(this, null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        Dialog dialog;
        Window window;
        super.onPause();
        if (getDialog() == null || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(-1);
    }
}
