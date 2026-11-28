package com.paytmbank.walletnew.utilitycommon;

import Ac.HicDZW;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.CLofV;
import com.paytmbank.walletnew.FeF6us;
import com.paytmbank.walletnew.H4Rr41;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.Ln4GY;
import com.paytmbank.walletnew.M5kWDf;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.Y5srJb1;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.p2b.listener.P2bAddMoneyInteractionListener;
import com.paytmbank.walletnew.p2b.listener.P2bHelperListener;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.JmXmcSi;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 implements P2bAddMoneyInteractionListener, H4Rr41 {
    public static final MY3jR Companion = new MY3jR(null);
    private static final int GET_ORDER_DETAILS_TIME_GAP = 5000;
    private static final int PAYMENT_STATUS_CHECK_TIMEOUT = 120000;
    private static final String TAG = "P2BHelperBase";
    private JmXmcSi dialog;
    private boolean isPaymentStatusCheckTimeOut;
    private Activity mActivity;
    private FeF6us mOTPDialog;
    private String mOrderID;
    private P2bHelperListener mP2bHelperListener;
    private Dialog mProgressDialog;
    private ProgressDialog mProgressDialogPaymentStatus;
    private String mOperationType = SFMiYa.ORDER_SUMMARY_P2P_TRANSFER;
    private final Bundle bundle = new Bundle();
    private boolean isShowLoader = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements DialogInterface.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int i10) {
            Activity mActivity;
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            dialog.dismiss();
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            if (!rfq3aa8.isFromMainActivity(rfq3aa8.getMActivity()) || (mActivity = RFQ3AA8.this.getMActivity()) == null) {
                return;
            }
            mActivity.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements PBNetworkCommonApiListener {
        public LNd998w() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            RFQ3AA8.this.onErrorResponse(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            RFQ3AA8.this.onResponse(pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Dialog eszJ2B0a(Activity activity) {
            if (activity != null) {
                try {
                    Dialog dialog = new Dialog(activity);
                    dialog.requestWindowFeature(1);
                    dialog.setCancelable(false);
                    View viewInflate = activity.getLayoutInflater().inflate(UpCEL.p2b_lyt_progress_bar, (ViewGroup) null);
                    Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                    dialog.setContentView(viewInflate);
                    return dialog;
                } catch (Exception e10) {
                    if (Lx1jI.jAM6dcNA) {
                        e10.printStackTrace();
                    }
                }
            }
            return null;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements PBNetworkCommonApiListener {
        public N1vNRFSd() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            RFQ3AA8.this.onErrorResponse(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof PBOrderSummary) {
                RFQ3AA8.this.onResponse(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.utilitycommon.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1301RFQ3AA8 implements PBNetworkCommonApiListener {
        public C1301RFQ3AA8() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            RFQ3AA8.this.onErrorResponse(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            RFQ3AA8.this.onResponse(pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements PBNetworkCommonApiListener {
        public XbU7b() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            RFQ3AA8.this.onErrorResponse(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            RFQ3AA8.this.onResponse(pBNetworkDataModel);
        }
    }

    public static final void a(RFQ3AA8 rfq3aa8) {
        rfq3aa8.isPaymentStatusCheckTimeOut = true;
        Lx1jI.cSLNcU(TAG, "PaymentStatusCheckTimeOut");
    }

    public static final void d(RFQ3AA8 rfq3aa8, View view) {
        JmXmcSi jmXmcSi = rfq3aa8.dialog;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
        Activity activity = rfq3aa8.mActivity;
        if ((activity != null ? activity.getIntent() : null) != null) {
            Activity activity2 = rfq3aa8.mActivity;
            Intent intent = activity2 != null ? activity2.getIntent() : null;
            Intrinsics.checkNotNull(intent);
            if (intent.hasExtra(ScanNPayPaymentsConstants.PAYMENT_MODE)) {
                Y9.RFQ3AA8.aXYSYCVY().oZ7qYn(rfq3aa8.bundle);
            }
        }
    }

    public static final void e(RFQ3AA8 rfq3aa8, View view) {
        JmXmcSi jmXmcSi = rfq3aa8.dialog;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
        Activity activity = rfq3aa8.mActivity;
        if ((activity != null ? activity.getIntent() : null) != null) {
            Activity activity2 = rfq3aa8.mActivity;
            Intent intent = activity2 != null ? activity2.getIntent() : null;
            Intrinsics.checkNotNull(intent);
            if (intent.hasExtra(ScanNPayPaymentsConstants.PAYMENT_MODE)) {
                Y9.RFQ3AA8.aXYSYCVY().oZ7qYn(rfq3aa8.bundle);
            }
        }
    }

    public static final void g(RFQ3AA8 rfq3aa8, View view) {
        JmXmcSi jmXmcSi = rfq3aa8.dialog;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
        Activity activity = rfq3aa8.mActivity;
        if ((activity != null ? activity.getIntent() : null) != null) {
            Activity activity2 = rfq3aa8.mActivity;
            Intent intent = activity2 != null ? activity2.getIntent() : null;
            Intrinsics.checkNotNull(intent);
            if (intent.hasExtra(ScanNPayPaymentsConstants.PAYMENT_MODE)) {
                Y9.RFQ3AA8.aXYSYCVY().oZ7qYn(rfq3aa8.bundle);
            }
        }
    }

    public abstract void addMoney();

    public final void b() {
        try {
            ProgressDialog progressDialog = this.mProgressDialogPaymentStatus;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (progressDialog.isShowing()) {
                    ProgressDialog progressDialog2 = this.mProgressDialogPaymentStatus;
                    Intrinsics.checkNotNull(progressDialog2);
                    progressDialog2.dismiss();
                }
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public final Unit c() {
        Activity activity;
        if (this.isPaymentStatusCheckTimeOut || (activity = this.mActivity) == null) {
            b();
            onAddMoneyPaymentDelayed();
        } else {
            i iVar = i.eszJ2B0a;
            String str = this.mOrderID;
            Intrinsics.checkNotNull(str);
            iVar.rtsRj(activity, str, TAG, new N1vNRFSd());
        }
        return Unit.INSTANCE;
    }

    public final void checkPaymentStatus(String str) {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            this.mOrderID = str;
            this.isPaymentStatusCheckTimeOut = false;
            new Handler().postDelayed(new Runnable() { // from class: o9.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    com.paytmbank.walletnew.utilitycommon.RFQ3AA8.a(this.njNibPNp);
                }
            }, 120000L);
            f();
            c();
        }
    }

    public final void f() {
        ProgressDialog progressDialog;
        Resources resources;
        Activity activity = this.mActivity;
        if (activity != null) {
            Boolean boolValueOf = Boolean.valueOf(activity.isFinishing());
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                return;
            }
            try {
                if (this.mProgressDialogPaymentStatus == null) {
                    ProgressDialog progressDialog2 = new ProgressDialog(this.mActivity);
                    this.mProgressDialogPaymentStatus = progressDialog2;
                    progressDialog2.setProgressStyle(0);
                    ProgressDialog progressDialog3 = this.mProgressDialogPaymentStatus;
                    if (progressDialog3 != null) {
                        Activity activity2 = this.mActivity;
                        progressDialog3.setMessage((activity2 == null || (resources = activity2.getResources()) == null) ? null : resources.getString(KOcix7AQ.p2b_paytm_cash_addition_confirmation_message));
                    }
                    ProgressDialog progressDialog4 = this.mProgressDialogPaymentStatus;
                    if (progressDialog4 != null) {
                        progressDialog4.setCancelable(false);
                    }
                    ProgressDialog progressDialog5 = this.mProgressDialogPaymentStatus;
                    if (progressDialog5 != null) {
                        progressDialog5.setCanceledOnTouchOutside(false);
                    }
                }
                ProgressDialog progressDialog6 = this.mProgressDialogPaymentStatus;
                Intrinsics.checkNotNull(progressDialog6);
                if (progressDialog6.isShowing() || (progressDialog = this.mProgressDialogPaymentStatus) == null) {
                    return;
                }
                progressDialog.show();
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public final Activity getMActivity() {
        return this.mActivity;
    }

    public final String getMOperationType() {
        return this.mOperationType;
    }

    public final P2bHelperListener getMP2bHelperListener() {
        return this.mP2bHelperListener;
    }

    public final Unit getWalletSSotoken() {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (!activity.isFinishing()) {
                if (Lx1jI.eGN7m5(this.mActivity)) {
                    String strZDWsfFRp = VVpVRy.zDWsfFRp(this.mActivity);
                    Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getSSOToken(...)");
                    if (TextUtils.isEmpty(strZDWsfFRp)) {
                        Activity activity2 = this.mActivity;
                        if (activity2 != null) {
                            Intrinsics.checkNotNull(activity2);
                            if (!activity2.isFinishing()) {
                                onRequestComplete();
                                b();
                            }
                        }
                        P2bListenerProvider.INSTANCE.getP2bInteractionListener().showSessionTimeoutAlert(this.mActivity, null, null, null, false, false);
                    } else {
                        onRequestStart();
                        P2bListenerProvider.INSTANCE.getP2bInteractionListener().fetchWalletSSOToken(strZDWsfFRp, this.mActivity, new XbU7b());
                    }
                } else {
                    onNetworkError();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void hideProgressDialog() {
        Dialog dialog;
        try {
            Dialog dialog2 = this.mProgressDialog;
            if (dialog2 != null) {
                Intrinsics.checkNotNull(dialog2);
                if (!dialog2.isShowing() || (dialog = this.mProgressDialog) == null) {
                    return;
                }
                dialog.dismiss();
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public final boolean instanceOfTransferToBank(Activity activity) {
        return activity != null && (activity instanceof SendMoneyToBankActivity);
    }

    public final boolean isFromMainActivity(Activity activity) {
        if (activity != null) {
            return P2bListenerProvider.INSTANCE.getP2bInteractionListener().checkIsMainActivity(activity);
        }
        return false;
    }

    public final boolean isShowLoader() {
        return this.isShowLoader;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.P2bAddMoneyInteractionListener
    public void onAddMoneyInvalidAmountEntered(String str) {
        Activity activity;
        if (TextUtils.isEmpty(str) || (activity = this.mActivity) == null) {
            return;
        }
        Intrinsics.checkNotNull(activity);
        if (activity.isFinishing()) {
            return;
        }
        Activity activity2 = this.mActivity;
        Intrinsics.checkNotNull(activity2);
        CLofV.uTIfLNK0(activity2, activity2.getString(KOcix7AQ.p2b_error_title), str);
    }

    public final void onAddMoneyPaymentCancelled() {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            b();
            onRequestComplete();
        }
    }

    public final void onAddMoneyPaymentDelayed() {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            b();
            new AlertDialog.Builder(this.mActivity).setTitle(KOcix7AQ.p2b_wallet_add_money_delayed_title).setMessage(KOcix7AQ.p2b_wallet_add_money_delayed_message).setPositiveButton(KOcix7AQ.p2b_wallet_add_money_delayed_positive_button, new AAnYcst()).show();
        }
    }

    public final void onAddMoneyPaymentFailed() {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            b();
            onRequestComplete();
            final JmXmcSi jmXmcSi = new JmXmcSi(this.mActivity);
            jmXmcSi.setTitle(KOcix7AQ.p2b_wallet_add_money_failure_title);
            Activity activity2 = this.mActivity;
            jmXmcSi.zDWsfFRp(activity2 != null ? activity2.getString(KOcix7AQ.p2b_wallet_add_money_failure_message) : null);
            Activity activity3 = this.mActivity;
            jmXmcSi.eLbhX59K(-1, activity3 != null ? activity3.getString(KOcix7AQ.p2b_wallet_add_money_failure_positive_button) : null, new View.OnClickListener() { // from class: o9.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.paytmbank.walletnew.utilitycommon.RFQ3AA8.a(jmXmcSi, this, view);
                }
            });
            Activity activity4 = this.mActivity;
            jmXmcSi.eLbhX59K(-2, activity4 != null ? activity4.getString(KOcix7AQ.p2b_wallet_add_money_failure_negative_button) : null, new View.OnClickListener() { // from class: o9.U080F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.paytmbank.walletnew.utilitycommon.RFQ3AA8.a(jmXmcSi, view);
                }
            });
            jmXmcSi.show();
        }
    }

    public abstract void onAddMoneyPaymentSuccess(String str);

    @Override // com.paytmbank.walletnew.p2b.listener.P2bAddMoneyInteractionListener
    public void onAddMoneyRequestComplete() {
        P2bHelperListener p2bHelperListener = this.mP2bHelperListener;
        if (p2bHelperListener != null) {
            p2bHelperListener.onSendMoneyRequestComplete();
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.P2bAddMoneyInteractionListener
    public void onAddMoneyRequestStart() {
        P2bHelperListener p2bHelperListener = this.mP2bHelperListener;
        if (p2bHelperListener != null) {
            p2bHelperListener.onSendMoneyRequestStart();
        }
    }

    public final void onAttachToFragment(Activity activity, String operationType, P2bHelperListener p2bHelperListener) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        this.mActivity = activity;
        this.mP2bHelperListener = p2bHelperListener;
        P2bListenerProvider.INSTANCE.getP2bInteractionListener().onAttachToFragmentForAddMoneyP2b(activity, this);
        if (TextUtils.isEmpty(operationType)) {
            return;
        }
        this.mOperationType = operationType;
    }

    public final void onDetachFromFragment() {
        this.mActivity = null;
        this.mP2bHelperListener = null;
        P2bListenerProvider.INSTANCE.getP2bInteractionListener().onDetachFromFragment();
    }

    public final void onErrorResponse(PBNetworkCustomError pBNetworkCustomError) {
        Resources resources;
        Resources resources2;
        Resources resources3;
        Resources resources4;
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            b();
            onRequestComplete();
            String string = null;
            try {
                if (pBNetworkCustomError == null) {
                    Activity activity2 = this.mActivity;
                    String str = ((activity2 == null || (resources2 = activity2.getResources()) == null) ? null : resources2.getString(KOcix7AQ.network_error_message)) + " " + ((String) null);
                    Activity activity3 = this.mActivity;
                    if (activity3 != null && (resources = activity3.getResources()) != null) {
                        string = resources.getString(KOcix7AQ.network_error_heading);
                    }
                    Lx1jI.iu8f9oI(activity3, string, str);
                    return;
                }
                if (pBNetworkCustomError.getStatusCode() == 410 || pBNetworkCustomError.getStatusCode() == 401 || pBNetworkCustomError.getStatusCode() == 403) {
                    P2bHelperListener p2bHelperListener = this.mP2bHelperListener;
                    if (p2bHelperListener != null) {
                        p2bHelperListener.onSessionTimeOut();
                        return;
                    }
                    return;
                }
                if (pBNetworkCustomError.getMessage() != null) {
                    Boolean boolCheckErrorCode = P2bListenerProvider.INSTANCE.getP2bInteractionListener().checkErrorCode(this.mActivity, pBNetworkCustomError);
                    Intrinsics.checkNotNull(boolCheckErrorCode);
                    if (boolCheckErrorCode.booleanValue()) {
                        return;
                    }
                    if (pBNetworkCustomError.getMessage() != null && StringsKt.equals(pBNetworkCustomError.getMessage(), "parsing_error", true)) {
                        Activity activity4 = this.mActivity;
                        String url = pBNetworkCustomError.getUrl();
                        int statusCode = pBNetworkCustomError.getStatusCode();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(statusCode);
                        Lx1jI.dalcauvV(activity4, url, sb2.toString());
                        return;
                    }
                    Activity activity5 = this.mActivity;
                    String string2 = (activity5 == null || (resources4 = activity5.getResources()) == null) ? null : resources4.getString(KOcix7AQ.network_error_message);
                    String str2 = string2 + " " + pBNetworkCustomError.getUrl();
                    Activity activity6 = this.mActivity;
                    if (activity6 != null && (resources3 = activity6.getResources()) != null) {
                        string = resources3.getString(KOcix7AQ.network_error_heading);
                    }
                    Lx1jI.iu8f9oI(activity6, string, str2);
                }
            } catch (Resources.NotFoundException e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.printStackTrace();
                }
            } catch (Exception e11) {
                if (Lx1jI.jAM6dcNA) {
                    e11.printStackTrace();
                }
            }
        }
    }

    public final void onNetworkError() {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            onRequestComplete();
            Activity activity2 = this.mActivity;
            String string = activity2 != null ? activity2.getString(KOcix7AQ.p2b_no_connection) : null;
            Activity activity3 = this.mActivity;
            CLofV.uTIfLNK0(activity2, string, activity3 != null ? activity3.getString(KOcix7AQ.p2b_no_internet) : null);
        }
    }

    @Override // com.paytmbank.walletnew.H4Rr41
    public void onOtpEntered(String otp, String state) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        Intrinsics.checkNotNullParameter(state, "state");
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            if (!Lx1jI.eGN7m5(this.mActivity)) {
                onNetworkError();
                return;
            }
            onRequestStart();
            i iVar = i.eszJ2B0a;
            Activity activity2 = this.mActivity;
            Intrinsics.checkNotNull(activity2);
            iVar.q1ORKN(activity2, state, otp, this.mOperationType, TAG, new C1301RFQ3AA8());
        }
    }

    public final void onRequestComplete() {
        P2bHelperListener p2bHelperListener = this.mP2bHelperListener;
        if (p2bHelperListener != null) {
            p2bHelperListener.onSendMoneyRequestComplete();
        }
        hideProgressDialog();
    }

    public final void onRequestStart() {
        P2bHelperListener p2bHelperListener = this.mP2bHelperListener;
        if (p2bHelperListener != null) {
            p2bHelperListener.onSendMoneyRequestStart();
        }
        if (this.isShowLoader) {
            showProgressDialog();
        }
    }

    @Override // com.paytmbank.walletnew.H4Rr41
    public void onResendOtpClicked(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            if (!Lx1jI.eGN7m5(this.mActivity)) {
                onNetworkError();
                return;
            }
            i iVar = i.eszJ2B0a;
            Activity activity2 = this.mActivity;
            Intrinsics.checkNotNull(activity2);
            iVar.oyaOvpOs(activity2, state, this.mOperationType, TAG, new LNd998w());
        }
    }

    public void onResponse(PBNetworkDataModel pBNetworkDataModel) {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            onRequestComplete();
            if (pBNetworkDataModel instanceof Ln4GY) {
                a((Ln4GY) pBNetworkDataModel);
                return;
            }
            if (pBNetworkDataModel instanceof Y5srJb1) {
                a((Y5srJb1) pBNetworkDataModel);
            } else if (pBNetworkDataModel instanceof M5kWDf) {
                a((M5kWDf) pBNetworkDataModel);
            } else if (pBNetworkDataModel instanceof PBOrderSummary) {
                a((PBOrderSummary) pBNetworkDataModel);
            }
        }
    }

    public final void onSmsReceived(String str, String str2) {
        FeF6us feF6us;
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing() || (feF6us = this.mOTPDialog) == null) {
                return;
            }
            Intrinsics.checkNotNull(feF6us);
            if (feF6us.isShowing()) {
                String strG6RGH0 = Lx1jI.g6RGH0(str, str2);
                Intrinsics.checkNotNullExpressionValue(strG6RGH0, "getOtpFromSms(...)");
                FeF6us feF6us2 = this.mOTPDialog;
                if (feF6us2 != null) {
                    feF6us2.aXYSYCVY(strG6RGH0);
                }
            }
        }
    }

    public final void onVolleyError(PBNetworkCustomError pBNetworkCustomError) {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            b();
            onRequestComplete();
            if (pBNetworkCustomError == null) {
                Activity activity2 = this.mActivity;
                Toast.makeText(activity2, activity2 != null ? activity2.getString(KOcix7AQ.p2b_something_went_wrong_please_try) : null, 0).show();
                return;
            }
            int statusCode = pBNetworkCustomError.getStatusCode();
            if (statusCode != 401 && statusCode != 403 && statusCode != 410) {
                Activity activity3 = this.mActivity;
                Toast.makeText(activity3, activity3 != null ? activity3.getString(KOcix7AQ.p2b_something_went_wrong_please_try) : null, 0).show();
            } else {
                P2bHelperListener p2bHelperListener = this.mP2bHelperListener;
                if (p2bHelperListener != null) {
                    p2bHelperListener.onSessionTimeOut();
                }
            }
        }
    }

    public final void setMActivity(Activity activity) {
        this.mActivity = activity;
    }

    public final void setMOperationType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mOperationType = str;
    }

    public final void setMP2bHelperListener(P2bHelperListener p2bHelperListener) {
        this.mP2bHelperListener = p2bHelperListener;
    }

    public final void setShowLoader(boolean z10) {
        this.isShowLoader = z10;
    }

    public abstract void showInsufficientBalanceDialog(String str, String str2);

    public final void showProgressDialog() {
        Dialog dialog;
        try {
            if (this.mProgressDialog == null) {
                this.mProgressDialog = Companion.eszJ2B0a(this.mActivity);
            }
            Dialog dialog2 = this.mProgressDialog;
            if (dialog2 != null) {
                Intrinsics.checkNotNull(dialog2);
                if (dialog2.isShowing() || (dialog = this.mProgressDialog) == null) {
                    return;
                }
                dialog.show();
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public final void a(String str, String str2, String str3) {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (!activity.isFinishing()) {
                FeF6us feF6us = new FeF6us(this.mActivity, str, str2, str3, this);
                this.mOTPDialog = feF6us;
                feF6us.setCanceledOnTouchOutside(false);
                FeF6us feF6us2 = this.mOTPDialog;
                if (feF6us2 != null) {
                    feF6us2.show();
                }
            }
        }
    }

    public final void d() {
        b();
        onAddMoneyPaymentFailed();
    }

    public final void e() {
        Lx1jI.cSLNcU(TAG, "getOrderDetails timer start");
        new Handler().postDelayed(new Runnable() { // from class: o9.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                com.paytmbank.walletnew.utilitycommon.RFQ3AA8.c(this.njNibPNp);
            }
        }, SprintConfig.DEFAULT_CACHE_TIMEOUT);
    }

    public static final void b(JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public static final void b(RFQ3AA8 rfq3aa8) {
        FeF6us feF6us;
        FeF6us feF6us2 = rfq3aa8.mOTPDialog;
        if (feF6us2 != null) {
            Intrinsics.checkNotNull(feF6us2);
            if (!feF6us2.isShowing() || (feF6us = rfq3aa8.mOTPDialog) == null) {
                return;
            }
            feF6us.eLbhX59K(true);
        }
    }

    public static final void c(RFQ3AA8 rfq3aa8, View view) {
        JmXmcSi jmXmcSi = rfq3aa8.dialog;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
        Activity activity = rfq3aa8.mActivity;
        Intrinsics.checkNotNull(activity);
        if (activity.getIntent() != null) {
            Activity activity2 = rfq3aa8.mActivity;
            Intrinsics.checkNotNull(activity2);
            Intent intent = activity2.getIntent();
            Intrinsics.checkNotNull(intent);
            if (intent.hasExtra(ScanNPayPaymentsConstants.PAYMENT_MODE)) {
                Y9.RFQ3AA8.aXYSYCVY().oZ7qYn(rfq3aa8.bundle);
            }
        }
    }

    public final void a(String str, String str2) {
        Resources resources;
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            final JmXmcSi jmXmcSi = new JmXmcSi(this.mActivity);
            Activity activity2 = this.mActivity;
            String string = null;
            jmXmcSi.setTitle(activity2 != null ? activity2.getString(KOcix7AQ.p2b_unverified_wallet_title) : null);
            Activity activity3 = this.mActivity;
            jmXmcSi.zDWsfFRp(activity3 != null ? activity3.getString(KOcix7AQ.p2b_unverified_wallet_message) : null);
            Activity activity4 = this.mActivity;
            if (activity4 != null && (resources = activity4.getResources()) != null) {
                string = resources.getString(KOcix7AQ.p2b_i_understand);
            }
            jmXmcSi.eLbhX59K(-3, string, new View.OnClickListener() { // from class: o9.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.paytmbank.walletnew.utilitycommon.RFQ3AA8.b(jmXmcSi, view);
                }
            });
            jmXmcSi.setCancelable(true);
            jmXmcSi.show();
        }
    }

    public static final void b(RFQ3AA8 rfq3aa8, View view) {
        Activity activity;
        JmXmcSi jmXmcSi = rfq3aa8.dialog;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
        Activity activity2 = rfq3aa8.mActivity;
        Intrinsics.checkNotNull(activity2);
        if (activity2.getIntent() != null) {
            Activity activity3 = rfq3aa8.mActivity;
            Intent intent = activity3 != null ? activity3.getIntent() : null;
            Intrinsics.checkNotNull(intent);
            if (intent.hasExtra(ScanNPayPaymentsConstants.PAYMENT_MODE)) {
                Y9.RFQ3AA8.aXYSYCVY().oZ7qYn(rfq3aa8.bundle);
                return;
            }
        }
        Activity activity4 = rfq3aa8.mActivity;
        if (activity4 != null) {
            Intrinsics.checkNotNull(activity4);
            if (activity4.isFinishing() || (activity = rfq3aa8.mActivity) == null) {
                return;
            }
            activity.finish();
        }
    }

    public static final void c(RFQ3AA8 rfq3aa8) {
        Lx1jI.cSLNcU(TAG, "getOrderDetails time out");
        rfq3aa8.c();
    }

    public static final void f(RFQ3AA8 rfq3aa8, View view) {
        JmXmcSi jmXmcSi = rfq3aa8.dialog;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
        Activity activity = rfq3aa8.mActivity;
        if ((activity != null ? activity.getIntent() : null) != null) {
            Activity activity2 = rfq3aa8.mActivity;
            Intent intent = activity2 != null ? activity2.getIntent() : null;
            Intrinsics.checkNotNull(intent);
            if (intent.hasExtra(ScanNPayPaymentsConstants.PAYMENT_MODE)) {
                Y9.RFQ3AA8.aXYSYCVY().oZ7qYn(rfq3aa8.bundle);
            }
        }
    }

    public final void b(PBOrderSummary pBOrderSummary) {
        b();
        try {
            onAddMoneyPaymentSuccess(pBOrderSummary.getOrderedCartList().get(0).getFullFillmentOject().getTxnGuid());
        } catch (Exception e10) {
            d();
            HicDZW.zDWsfFRp(e10);
        }
    }

    public static final void a(JmXmcSi jmXmcSi, RFQ3AA8 rfq3aa8, View view) {
        jmXmcSi.dismiss();
        rfq3aa8.addMoney();
    }

    public static final void a(JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public final void a(Y5srJb1 y5srJb1) {
        FeF6us feF6us;
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing() || y5srJb1 == null || (feF6us = this.mOTPDialog) == null) {
                return;
            }
            Intrinsics.checkNotNull(feF6us);
            if (feF6us.isShowing()) {
                String strA = y5srJb1.a();
                Intrinsics.checkNotNullExpressionValue(strA, "getStatusMessage(...)");
                String statusCode = y5srJb1.getStatusCode();
                Intrinsics.checkNotNullExpressionValue(statusCode, "getStatusCode(...)");
                int length = statusCode.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.compare((int) statusCode.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                if (StringsKt.equals(statusCode.subSequence(i10, length + 1).toString(), CJRWalletConstants.RESEND_OTP_STATUS_CODE_SUCCESS, true)) {
                    FeF6us feF6us2 = this.mOTPDialog;
                    if (feF6us2 != null) {
                        feF6us2.oZ7qYn();
                    }
                    new Handler().postDelayed(new Runnable() { // from class: o9.Lx1jI
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.paytmbank.walletnew.utilitycommon.RFQ3AA8.b(this.njNibPNp);
                        }
                    }, SprintConfig.DEFAULT_CACHE_TIMEOUT);
                    return;
                }
                FeF6us feF6us3 = this.mOTPDialog;
                if (feF6us3 != null) {
                    feF6us3.ivfTYNl(strA);
                }
                FeF6us feF6us4 = this.mOTPDialog;
                if (feF6us4 != null) {
                    feF6us4.eLbhX59K(true);
                }
            }
        }
    }

    public final void unregisterReceiver() {
    }

    @Override // com.paytmbank.walletnew.p2b.listener.P2bAddMoneyInteractionListener
    public void onAddMoneyVerifyResponse(String str) {
    }

    public final void a(Ln4GY ln4GY) {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            a();
            if (ln4GY == null || ln4GY.c() == null) {
                return;
            }
            String heading = (ln4GY.a() == null || ln4GY.a().getHeading() == null) ? "" : ln4GY.a().getHeading();
            String strD = ln4GY.d() != null ? ln4GY.d() : "";
            String strB = ln4GY.b() != null ? ln4GY.b() : "";
            String strC = ln4GY.c() != null ? ln4GY.c() : "";
            String state = ln4GY.a() != null ? ln4GY.a().getState() : null;
            try {
                if (ln4GY.a() != null && ln4GY.a().getwalletSysTransactionID() != null) {
                    String str = ln4GY.a().getwalletSysTransactionID();
                    Intrinsics.checkNotNullExpressionValue(str, "getwalletSysTransactionID(...)");
                    this.bundle.putString(ScanNPayPaymentsConstants.RESULT_DATA, str);
                }
                if (ln4GY.d() != null) {
                    this.bundle.putString(ScanNPayPaymentsConstants.RESULT_DATA_MESSAGE, ln4GY.d());
                }
                if (ln4GY.a() != null && ln4GY.a().getHeading() != null) {
                    this.bundle.putString(ScanNPayPaymentsConstants.RESULT_DATA__RESPONSE_TITLE, ln4GY.a().getHeading());
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (StringsKt.equals(strB, "SUCCESS", true) && StringsKt.equals(strC, CJRWalletConstants.SEND_MONEY_STATUS_CODE_SUCCESS, true)) {
                Activity activity2 = this.mActivity;
                Intrinsics.checkNotNull(activity2);
                if (activity2.getIntent() != null) {
                    Activity activity3 = this.mActivity;
                    Intrinsics.checkNotNull(activity3);
                    Intent intent = activity3.getIntent();
                    Intrinsics.checkNotNull(intent);
                    if (intent.hasExtra(ScanNPayPaymentsConstants.PAYMENT_MODE)) {
                        this.bundle.putSerializable(ScanNPayPaymentsConstants.POST_PAYMENT_SCREEN_DATA, ln4GY);
                        Y9.RFQ3AA8.aXYSYCVY().oZ7qYn(this.bundle);
                        return;
                    }
                }
                P2bHelperListener p2bHelperListener = this.mP2bHelperListener;
                if (p2bHelperListener != null) {
                    p2bHelperListener.onMoneySent(ln4GY);
                    return;
                }
                return;
            }
            if (StringsKt.equals(strB, "FAILURE", true)) {
                if (StringsKt.equals(strC, CJRWalletConstants.SEND_MONEY_STATUS_CODE_INSUFFICIENT_BALANCE, true)) {
                    showInsufficientBalanceDialog(heading, strD);
                    return;
                }
                if (StringsKt.equals(CJRWalletConstants.ADD_BENEFICIARY_CODE, strC, true)) {
                    P2bHelperListener p2bHelperListener2 = this.mP2bHelperListener;
                    if (p2bHelperListener2 != null) {
                        p2bHelperListener2.onMoneySent(ln4GY);
                        return;
                    }
                    return;
                }
                if (instanceOfTransferToBank(this.mActivity)) {
                    Activity activity4 = this.mActivity;
                    Intrinsics.checkNotNull(activity4);
                    if (!activity4.isFinishing()) {
                        P2bHelperListener p2bHelperListener3 = this.mP2bHelperListener;
                        if (p2bHelperListener3 != null) {
                            p2bHelperListener3.onMoneySent(ln4GY);
                            return;
                        }
                        return;
                    }
                }
                a(heading, strD, new View.OnClickListener() { // from class: o9.O5Z56VT6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        com.paytmbank.walletnew.utilitycommon.RFQ3AA8.a(this.njNibPNp, view);
                    }
                });
                return;
            }
            if (StringsKt.equals(strB, "PENDING", true)) {
                if (StringsKt.equals(strC, CJRWalletConstants.SEND_MONEY_STATUS_CODE_OTP, true)) {
                    a(heading, strD, state);
                    return;
                }
                if (StringsKt.equals(strC, CJRWalletConstants.SEND_MONEY_STATUS_CODE_CONSENT_SUCCESS, true)) {
                    a(heading, strD, new View.OnClickListener() { // from class: o9.AXWzg4r
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            com.paytmbank.walletnew.utilitycommon.RFQ3AA8.b(this.njNibPNp, view);
                        }
                    });
                    return;
                }
                if (instanceOfTransferToBank(this.mActivity)) {
                    Activity activity5 = this.mActivity;
                    Intrinsics.checkNotNull(activity5);
                    if (!activity5.isFinishing()) {
                        P2bHelperListener p2bHelperListener4 = this.mP2bHelperListener;
                        if (p2bHelperListener4 != null) {
                            p2bHelperListener4.onMoneySent(ln4GY);
                            return;
                        }
                        return;
                    }
                }
                a(heading, strD, new View.OnClickListener() { // from class: o9.JmXmcSi
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        com.paytmbank.walletnew.utilitycommon.RFQ3AA8.c(this.njNibPNp, view);
                    }
                });
                return;
            }
            if (StringsKt.equals(strB, "CONSENT", true)) {
                a(heading, strD);
            } else {
                a(heading, strD, new View.OnClickListener() { // from class: o9.Jg4Z0Io9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        com.paytmbank.walletnew.utilitycommon.RFQ3AA8.d(this.njNibPNp, view);
                    }
                });
            }
        }
    }

    public static final void a(RFQ3AA8 rfq3aa8, View view) {
        JmXmcSi jmXmcSi = rfq3aa8.dialog;
        if (jmXmcSi != null) {
            jmXmcSi.dismiss();
        }
        Y9.RFQ3AA8.aXYSYCVY().ivfTYNl(rfq3aa8.bundle);
        Activity activity = rfq3aa8.mActivity;
        if ((activity != null ? activity.getIntent() : null) != null) {
            Activity activity2 = rfq3aa8.mActivity;
            Intent intent = activity2 != null ? activity2.getIntent() : null;
            Intrinsics.checkNotNull(intent);
            if (intent.hasExtra(ScanNPayPaymentsConstants.PAYMENT_MODE)) {
                Y9.RFQ3AA8.aXYSYCVY().oZ7qYn(rfq3aa8.bundle);
            }
        }
    }

    public final void a(String str, String str2, View.OnClickListener onClickListener) {
        Resources resources;
        JmXmcSi jmXmcSi = new JmXmcSi(this.mActivity);
        this.dialog = jmXmcSi;
        jmXmcSi.setTitle(str);
        JmXmcSi jmXmcSi2 = this.dialog;
        if (jmXmcSi2 != null) {
            jmXmcSi2.zDWsfFRp(str2);
        }
        JmXmcSi jmXmcSi3 = this.dialog;
        if (jmXmcSi3 != null) {
            Activity activity = this.mActivity;
            jmXmcSi3.eLbhX59K(-3, (activity == null || (resources = activity.getResources()) == null) ? null : resources.getString(KOcix7AQ.f2581ok), onClickListener);
        }
        JmXmcSi jmXmcSi4 = this.dialog;
        if (jmXmcSi4 != null) {
            jmXmcSi4.setCancelable(true);
        }
        JmXmcSi jmXmcSi5 = this.dialog;
        if (jmXmcSi5 != null) {
            jmXmcSi5.show();
        }
    }

    public final void a(M5kWDf m5kWDf) {
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing() || m5kWDf == null || m5kWDf.c() == null) {
                return;
            }
            String heading = (m5kWDf.a() == null || m5kWDf.a().getHeading() == null) ? "" : m5kWDf.a().getHeading();
            String strD = m5kWDf.d() != null ? m5kWDf.d() : "";
            String strB = m5kWDf.b() != null ? m5kWDf.b() : "";
            String strC = m5kWDf.c() != null ? m5kWDf.c() : "";
            try {
                if (m5kWDf.a() != null && m5kWDf.a().getwalletSysTransactionID() != null) {
                    String str = m5kWDf.a().getwalletSysTransactionID();
                    Intrinsics.checkNotNullExpressionValue(str, "getwalletSysTransactionID(...)");
                    this.bundle.putString(ScanNPayPaymentsConstants.RESULT_DATA, str);
                }
                if (m5kWDf.d() != null) {
                    this.bundle.putString(ScanNPayPaymentsConstants.RESULT_DATA_MESSAGE, m5kWDf.d());
                }
                if (m5kWDf.a() != null && m5kWDf.a().getHeading() != null) {
                    this.bundle.putString(ScanNPayPaymentsConstants.RESULT_DATA__RESPONSE_TITLE, m5kWDf.a().getHeading());
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (StringsKt.equals(strB, "SUCCESS", true) && StringsKt.equals(strC, CJRWalletConstants.SEND_MONEY_STATUS_CODE_SUCCESS, true)) {
                a();
                P2bHelperListener p2bHelperListener = this.mP2bHelperListener;
                if (p2bHelperListener != null) {
                    p2bHelperListener.onMoneySent(m5kWDf);
                    return;
                }
                return;
            }
            if (StringsKt.equals(strB, "FAILURE", true)) {
                a();
                if (StringsKt.equals(strC, CJRWalletConstants.SEND_MONEY_STATUS_CODE_INSUFFICIENT_BALANCE, true)) {
                    showInsufficientBalanceDialog(heading, strD);
                    return;
                }
                if (instanceOfTransferToBank(this.mActivity)) {
                    Activity activity2 = this.mActivity;
                    Intrinsics.checkNotNull(activity2);
                    if (!activity2.isFinishing()) {
                        P2bHelperListener p2bHelperListener2 = this.mP2bHelperListener;
                        if (p2bHelperListener2 != null) {
                            p2bHelperListener2.onMoneySent(m5kWDf);
                            return;
                        }
                        return;
                    }
                }
                a(heading, strD, new View.OnClickListener() { // from class: o9.VI3TfJlk
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        com.paytmbank.walletnew.utilitycommon.RFQ3AA8.e(this.njNibPNp, view);
                    }
                });
                return;
            }
            if (StringsKt.equals(strB, "PENDING", true)) {
                if (!StringsKt.equals(strC, CJRWalletConstants.VALIDATE_TRANSACTION_STATUS_CODE_OTP_REQUIRED_1, true) && !StringsKt.equals(strC, CJRWalletConstants.VALIDATE_TRANSACTION_STATUS_CODE_OTP_REQUIRED_2, true)) {
                    a();
                    if (instanceOfTransferToBank(this.mActivity)) {
                        Activity activity3 = this.mActivity;
                        Intrinsics.checkNotNull(activity3);
                        if (!activity3.isFinishing()) {
                            P2bHelperListener p2bHelperListener3 = this.mP2bHelperListener;
                            if (p2bHelperListener3 != null) {
                                p2bHelperListener3.onMoneySent(m5kWDf);
                                return;
                            }
                            return;
                        }
                    }
                    a(heading, strD, new View.OnClickListener() { // from class: o9.Gyx10a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            com.paytmbank.walletnew.utilitycommon.RFQ3AA8.f(this.njNibPNp, view);
                        }
                    });
                    P2bHelperListener p2bHelperListener4 = this.mP2bHelperListener;
                    if (p2bHelperListener4 != null) {
                        p2bHelperListener4.onMoneySent(m5kWDf);
                        return;
                    }
                    return;
                }
                FeF6us feF6us = this.mOTPDialog;
                if (feF6us != null) {
                    Intrinsics.checkNotNull(feF6us);
                    if (feF6us.isShowing()) {
                        FeF6us feF6us2 = this.mOTPDialog;
                        if (feF6us2 != null) {
                            feF6us2.ivfTYNl(strD);
                        }
                        FeF6us feF6us3 = this.mOTPDialog;
                        if (feF6us3 != null) {
                            feF6us3.osx7Pl0E(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            a();
            a(heading, strD, new View.OnClickListener() { // from class: o9.NUIvmoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.paytmbank.walletnew.utilitycommon.RFQ3AA8.g(this.njNibPNp, view);
                }
            });
        }
    }

    public final void a(PBOrderSummary pBOrderSummary) {
        if (pBOrderSummary != null && pBOrderSummary.getOrderedCartList() != null && pBOrderSummary.getOrderedCartList().size() > 0) {
            int orderStatus = pBOrderSummary.getOrderStatus();
            String itemStatus = pBOrderSummary.getOrderedCartList().get(0).getItemStatus();
            Intrinsics.checkNotNullExpressionValue(itemStatus, "getItemStatus(...)");
            if (2 != orderStatus) {
                if (4 != orderStatus && 8 != orderStatus) {
                    e();
                    return;
                } else {
                    d();
                    return;
                }
            }
            if (!StringsKt.equals(SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL, itemStatus, true) && !StringsKt.equals("7", itemStatus, true)) {
                if (!StringsKt.equals("2", itemStatus, true) && !StringsKt.equals("5", itemStatus, true) && !StringsKt.equals("15", itemStatus, true)) {
                    if (StringsKt.equals("6", itemStatus, true) || StringsKt.equals("8", itemStatus, true) || StringsKt.equals("18", itemStatus, true)) {
                        d();
                        return;
                    }
                    return;
                }
                e();
                return;
            }
            b(pBOrderSummary);
            return;
        }
        b();
    }

    public final void a() {
        FeF6us feF6us;
        FeF6us feF6us2;
        Activity activity = this.mActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing() || (feF6us = this.mOTPDialog) == null) {
                return;
            }
            Intrinsics.checkNotNull(feF6us);
            if (!feF6us.isShowing() || (feF6us2 = this.mOTPDialog) == null) {
                return;
            }
            feF6us2.dismiss();
        }
    }
}
