package com.paytm.paymentsettings.merchantSubscriptions.view;

import android.app.AlertDialog;
import android.app.Application;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.FtRxP0tp;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.paymentsettings.common.data.PaymentSettingsCallBacks;
import com.paytm.paymentsettings.common.data.PaymentSettingsHelper;
import com.paytm.paymentsettings.merchantSubscriptions.viewmodel.ActiveSubscriptionViewModel;
import com.paytm.utility.RoboTextView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J#\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J!\u0010\u0015\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003J\u0019\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010)\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b*\u0010\u001aJ\u0017\u0010+\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0014¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010\u0003R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0018\u00105\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108¨\u0006:"}, d2 = {"Lcom/paytm/paymentsettings/merchantSubscriptions/view/ActiveSubscriptionActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "startObservingVariables", "Lu6/MY3jR;", TooltipItemAddressModel.TYPE_ITEM, "", "state", "startCancelConfirmationFragment", "(Lu6/MY3jR;Ljava/lang/String;)V", "callSubscriptionAPI", "", "requestValue", "showNetworkDialog", "(I)V", "startActiveSubscriptionFragment", "merchantName", "", "isSuccess", "showStatusToast", "(Ljava/lang/String;Z)V", "title", "message", "showAlert", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/fragment/app/Fragment;", "fragment", Item.KEY_TAG, "addFragment", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "showSessionTimeoutAlert", "dismissDialog", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "actionType", "callEditSubscriptionAPI", "(Ljava/lang/String;)V", "otp", "callAuthorisedEditSubscriptionAPI", "startActiveSubscriptionDetailFragment", "(Lu6/MY3jR;)V", "onDestroy", "onBackPressed", "Lcom/paytm/paymentsettings/merchantSubscriptions/viewmodel/ActiveSubscriptionViewModel;", "mViewModel", "Lcom/paytm/paymentsettings/merchantSubscriptions/viewmodel/ActiveSubscriptionViewModel;", "mActionType", "Ljava/lang/String;", "mState", "mOtp", "Landroid/app/AlertDialog;", "networkDialog", "Landroid/app/AlertDialog;", "alertDialog", "paymentsettings_debug"}, k = 1, mv = {1, 4, 0})
public final class ActiveSubscriptionActivity extends PaytmActivity {
    private HashMap _$_findViewCache;
    private AlertDialog alertDialog;
    private String mActionType;
    private String mOtp;
    private String mState;
    private ActiveSubscriptionViewModel mViewModel;
    private AlertDialog networkDialog;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements DialogInterface.OnClickListener {
        public final /* synthetic */ int vo5p9AUA;

        public AAnYcst(int i10) {
            this.vo5p9AUA = i10;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            if (!p497q7.Lx1jI.eGN7m5(ActiveSubscriptionActivity.this)) {
                ActiveSubscriptionActivity.this.showNetworkDialog(this.vo5p9AUA);
                return;
            }
            int i11 = this.vo5p9AUA;
            if (i11 == 1) {
                ActiveSubscriptionActivity.this.callSubscriptionAPI();
                return;
            }
            if (i11 == 2) {
                ActiveSubscriptionActivity activeSubscriptionActivity = ActiveSubscriptionActivity.this;
                activeSubscriptionActivity.callEditSubscriptionAPI(activeSubscriptionActivity.mActionType);
            } else {
                if (i11 != 3) {
                    return;
                }
                ActiveSubscriptionActivity activeSubscriptionActivity2 = ActiveSubscriptionActivity.this;
                activeSubscriptionActivity2.callAuthorisedEditSubscriptionAPI(activeSubscriptionActivity2.mState, ActiveSubscriptionActivity.this.mOtp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements RNKsLmd {
        public Bv3FS() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            AfGFIA mCurrentSelectedItem;
            ActiveSubscriptionActivity activeSubscriptionActivity = ActiveSubscriptionActivity.this;
            ActiveSubscriptionViewModel activeSubscriptionViewModel = activeSubscriptionActivity.mViewModel;
            activeSubscriptionActivity.startCancelConfirmationFragment((activeSubscriptionViewModel == null || (mCurrentSelectedItem = activeSubscriptionViewModel.getMCurrentSelectedItem()) == null) ? null : (p617u6.MY3jR) mCurrentSelectedItem.getValue(), str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements RNKsLmd {
        public GU39Hcg() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(NetworkCustomError networkCustomError) {
            if (networkCustomError != null) {
                ActiveSubscriptionActivity activeSubscriptionActivity = ActiveSubscriptionActivity.this;
                String alertTitle = networkCustomError.getAlertTitle();
                if (alertTitle == null) {
                    alertTitle = ActiveSubscriptionActivity.this.getString(p526r6.N1vNRFSd.error);
                    Intrinsics.checkExpressionValueIsNotNull(alertTitle, "getString(R.string.error)");
                }
                String alertMessage = networkCustomError.getAlertMessage();
                if (alertMessage == null) {
                    alertMessage = ActiveSubscriptionActivity.this.getString(p526r6.N1vNRFSd.something_went_wrong);
                    Intrinsics.checkExpressionValueIsNotNull(alertMessage, "getString(R.string.something_went_wrong)");
                }
                activeSubscriptionActivity.showAlert(alertTitle, alertMessage);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements RNKsLmd {
        public HicDZW() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            Fragment fragmentIQPti = ActiveSubscriptionActivity.this.getSupportFragmentManager().iQPti("activeSubscription");
            if (fragmentIQPti == null || !fragmentIQPti.isAdded()) {
                return;
            }
            ((p647v6.N1vNRFSd) fragmentIQPti).k1LND7E1(!bool.booleanValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements RNKsLmd {
        public JQAVH() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            ActiveSubscriptionActivity activeSubscriptionActivity = ActiveSubscriptionActivity.this;
            String string = activeSubscriptionActivity.getString(p526r6.N1vNRFSd.error);
            Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.error)");
            String string2 = ActiveSubscriptionActivity.this.getString(p526r6.N1vNRFSd.something_went_wrong);
            Intrinsics.checkExpressionValueIsNotNull(string2, "getString(R.string.something_went_wrong)");
            activeSubscriptionActivity.showAlert(string, string2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements View.OnClickListener {
        public final /* synthetic */ AlertDialog gmzPK;
        public final /* synthetic */ boolean vo5p9AUA;

        public LNd998w(boolean z10, AlertDialog alertDialog) {
            this.vo5p9AUA = z10;
            this.gmzPK = alertDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.vo5p9AUA) {
                this.gmzPK.dismiss();
            } else {
                ActiveSubscriptionActivity.this.callEditSubscriptionAPI(p497q7.SFMiYa.CANCEL_BUTTON_ORDER_SUMMARY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements RNKsLmd {
        public Lx1jI() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ActiveSubscriptionViewModel.MY3jR mY3jR) {
            AfGFIA mCurrentSelectedItem;
            p617u6.MY3jR mY3jR2;
            AfGFIA mCurrentSelectedItem2;
            p617u6.MY3jR mY3jR3;
            if (mY3jR != null) {
                int i10 = p647v6.MY3jR.eszJ2B0a[mY3jR.ordinal()];
                String merchantName = null;
                if (i10 == 1) {
                    ActiveSubscriptionActivity activeSubscriptionActivity = ActiveSubscriptionActivity.this;
                    ActiveSubscriptionViewModel activeSubscriptionViewModel = activeSubscriptionActivity.mViewModel;
                    if (activeSubscriptionViewModel != null && (mCurrentSelectedItem = activeSubscriptionViewModel.getMCurrentSelectedItem()) != null && (mY3jR2 = (p617u6.MY3jR) mCurrentSelectedItem.getValue()) != null) {
                        merchantName = mY3jR2.getMerchantName();
                    }
                    activeSubscriptionActivity.showStatusToast(merchantName, false);
                    return;
                }
                if (i10 != 2) {
                    if (i10 != 3) {
                        return;
                    }
                    ActiveSubscriptionActivity.this.showStatusToast("", false);
                    return;
                }
                ActiveSubscriptionActivity activeSubscriptionActivity2 = ActiveSubscriptionActivity.this;
                ActiveSubscriptionViewModel activeSubscriptionViewModel2 = activeSubscriptionActivity2.mViewModel;
                if (activeSubscriptionViewModel2 != null && (mCurrentSelectedItem2 = activeSubscriptionViewModel2.getMCurrentSelectedItem()) != null && (mY3jR3 = (p617u6.MY3jR) mCurrentSelectedItem2.getValue()) != null) {
                    merchantName = mY3jR3.getMerchantName();
                }
                activeSubscriptionActivity2.showStatusToast(merchantName, true);
                FragmentManager supportFragmentManager = ActiveSubscriptionActivity.this.getSupportFragmentManager();
                Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
                for (int iCNOKsX = supportFragmentManager.cNOKsX(); iCNOKsX != 0; iCNOKsX--) {
                    ActiveSubscriptionActivity.this.getSupportFragmentManager().fJF5ikJ();
                }
                ActiveSubscriptionActivity.this.startActiveSubscriptionFragment();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AlertDialog alertDialog = ActiveSubscriptionActivity.this.alertDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            ActiveSubscriptionActivity.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Runnable {
        public final /* synthetic */ AlertDialog njNibPNp;

        public N1vNRFSd(AlertDialog alertDialog) {
            this.njNibPNp = alertDialog;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.njNibPNp.isShowing()) {
                this.njNibPNp.dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements View.OnClickListener {
        public final /* synthetic */ AlertDialog njNibPNp;

        public RFQ3AA8(AlertDialog alertDialog) {
            this.njNibPNp = alertDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.njNibPNp.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements RNKsLmd {
        public SFMiYa() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean it2) {
            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
            if (it2.booleanValue()) {
                ActiveSubscriptionActivity.this.showSessionTimeoutAlert();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements RNKsLmd {
        public VVpVRy() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean it2) {
            Fragment fragmentIQPti = ActiveSubscriptionActivity.this.getSupportFragmentManager().iQPti("cancelConfirmation");
            if (!(fragmentIQPti instanceof p647v6.XbU7b)) {
                fragmentIQPti = null;
            }
            p647v6.XbU7b xbU7b = (p647v6.XbU7b) fragmentIQPti;
            if (xbU7b != null) {
                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                xbU7b.mEx3H(it2.booleanValue());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements RNKsLmd {
        public W7Cnq5() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                p497q7.Lx1jI.um2Aw(ActiveSubscriptionActivity.this);
            } else {
                ActiveSubscriptionActivity activeSubscriptionActivity = ActiveSubscriptionActivity.this;
                p497q7.Lx1jI.eexffCIX(activeSubscriptionActivity, activeSubscriptionActivity.getString(p526r6.N1vNRFSd.please_wait_subscriptions));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RNKsLmd {
        public XbU7b() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List list) {
            Fragment fragmentIQPti = ActiveSubscriptionActivity.this.getSupportFragmentManager().iQPti("activeSubscription");
            if (fragmentIQPti == null || !fragmentIQPti.isAdded()) {
                return;
            }
            ((p647v6.N1vNRFSd) fragmentIQPti).fNlKEW8(list);
        }
    }

    private final void addFragment(Fragment fragment, String tag) {
        getSupportFragmentManager().rtsRj().n84TFkA9(p526r6.RFQ3AA8.fl_active_subscription_list_as, fragment, tag).oZ7qYn(null).qLLw0g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callSubscriptionAPI() {
        if (!p497q7.Lx1jI.eGN7m5(this)) {
            showNetworkDialog(1);
            return;
        }
        ActiveSubscriptionViewModel activeSubscriptionViewModel = this.mViewModel;
        if (activeSubscriptionViewModel != null) {
            activeSubscriptionViewModel.ueK9oLv();
        }
    }

    private final void dismissDialog() {
        AlertDialog alertDialog = this.networkDialog;
        if (alertDialog != null) {
            if (alertDialog != null) {
                alertDialog.isShowing();
            }
            AlertDialog alertDialog2 = this.networkDialog;
            if (alertDialog2 != null) {
                alertDialog2.dismiss();
            }
        }
        AlertDialog alertDialog3 = this.alertDialog;
        if (alertDialog3 != null) {
            if (alertDialog3 != null) {
                alertDialog3.isShowing();
            }
            AlertDialog alertDialog4 = this.alertDialog;
            if (alertDialog4 != null) {
                alertDialog4.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAlert(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater layoutInflater = getLayoutInflater();
        Intrinsics.checkExpressionValueIsNotNull(layoutInflater, "this.layoutInflater");
        View viewInflate = layoutInflater.inflate(p526r6.LNd998w.layout_sucess_otp_dialog, (ViewGroup) null);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "inflater.inflate(R.layou…_sucess_otp_dialog, null)");
        View viewFindViewById = viewInflate.findViewById(p526r6.RFQ3AA8.dialog_title);
        if (viewFindViewById == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
        }
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(p526r6.RFQ3AA8.sucess_msg);
        if (viewFindViewById2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
        }
        TextView textView2 = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(p526r6.RFQ3AA8.sucess_number);
        if (viewFindViewById3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
        }
        View viewFindViewById4 = viewInflate.findViewById(p526r6.RFQ3AA8.seperator);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "view.findViewById(R.id.seperator)");
        ((TextView) viewFindViewById3).setVisibility(8);
        viewFindViewById4.setVisibility(8);
        textView.setText(title);
        textView2.setText(message);
        View viewFindViewById5 = viewInflate.findViewById(p526r6.RFQ3AA8.btn_ok);
        if (viewFindViewById5 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.Button");
        }
        Button button = (Button) viewFindViewById5;
        button.setText(p526r6.N1vNRFSd.f4160ok);
        builder.setCancelable(false);
        builder.setView(viewInflate);
        this.alertDialog = builder.show();
        button.setOnClickListener(new MY3jR());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNetworkDialog(int requestValue) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(p526r6.N1vNRFSd.no_connection_subscriptions));
        builder.setMessage(getString(p526r6.N1vNRFSd.no_internet_subscriptions));
        builder.setPositiveButton(getString(p526r6.N1vNRFSd.network_retry_yes_subscriptions), new AAnYcst(requestValue));
        this.networkDialog = builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSessionTimeoutAlert() {
        PaymentSettingsCallBacks paymentSettingsCallBacksAXYSYCVY = PaymentSettingsHelper.INSTANCE.aXYSYCVY();
        if (paymentSettingsCallBacksAXYSYCVY != null) {
            paymentSettingsCallBacksAXYSYCVY.showSessionTimeoutAlert(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showStatusToast(String merchantName, boolean isSuccess) {
        if (StringsKt.equals$default(merchantName, "", false, 2, null)) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this, p526r6.XbU7b.TransparentDialog);
        LayoutInflater layoutInflater = getLayoutInflater();
        Intrinsics.checkExpressionValueIsNotNull(layoutInflater, "layoutInflater");
        View viewInflate = layoutInflater.inflate(p526r6.LNd998w.layout_subscription_toast, (ViewGroup) null);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "inflater.inflate(R.layou…subscription_toast, null)");
        builder.setView(viewInflate);
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkExpressionValueIsNotNull(alertDialogCreate, "builder.create()");
        View viewFindViewById = viewInflate.findViewById(p526r6.RFQ3AA8.tv_toast_text);
        if (viewFindViewById == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.paytm.utility.RoboTextView");
        }
        RoboTextView roboTextView = (RoboTextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(p526r6.RFQ3AA8.tv_toast_retry_text);
        if (viewFindViewById2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.paytm.utility.RoboTextView");
        }
        RoboTextView roboTextView2 = (RoboTextView) viewFindViewById2;
        if (isSuccess) {
            roboTextView.setText(getString(p526r6.N1vNRFSd.subscription_successfully_cancelled, merchantName));
            roboTextView.setTextColor(Color.parseColor("#000000"));
            roboTextView2.setText(getString(p526r6.N1vNRFSd.subscription_ok));
            roboTextView2.setBackgroundResource(p526r6.AAnYcst.bg_rounded_rectangle_transparent_black);
            roboTextView2.setTextColor(Color.parseColor("#000000"));
            roboTextView2.setOnClickListener(new RFQ3AA8(alertDialogCreate));
            viewInflate.setBackgroundColor(Color.parseColor("#fff5e5"));
            alertDialogCreate.show();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                layoutParams.copyFrom(window.getAttributes());
                layoutParams.gravity = 8388663;
                window.setAttributes(layoutParams);
            }
        } else {
            roboTextView.setText(getString(p526r6.N1vNRFSd.subscription_failed_to_cancel, merchantName));
            roboTextView.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
            roboTextView2.setText(getString(p526r6.N1vNRFSd.subscription_retry));
            roboTextView2.setBackgroundResource(p526r6.AAnYcst.bg_rounded_rectangle_transparent_white);
            viewInflate.setBackgroundColor(Color.parseColor("#ff585d"));
            alertDialogCreate.show();
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            Window window2 = alertDialogCreate.getWindow();
            if (window2 != null) {
                layoutParams2.copyFrom(window2.getAttributes());
                layoutParams2.gravity = 8388663;
                window2.setAttributes(layoutParams2);
            }
        }
        roboTextView2.setOnClickListener(new LNd998w(isSuccess, alertDialogCreate));
        Handler handler = new Handler();
        if (isFinishing()) {
            return;
        }
        handler.postDelayed(new N1vNRFSd(alertDialogCreate), 8000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startActiveSubscriptionFragment() {
        callSubscriptionAPI();
        addFragment(p647v6.N1vNRFSd.INSTANCE.eszJ2B0a(), "activeSubscription");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCancelConfirmationFragment(p617u6.MY3jR item, String state) {
        String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(this);
        ActiveSubscriptionViewModel activeSubscriptionViewModel = this.mViewModel;
        String otpSentText = activeSubscriptionViewModel != null ? activeSubscriptionViewModel.getOtpSentText() : null;
        Toast.makeText(this, TextUtils.isEmpty(otpSentText) ? "Otp would be sent on your number " : Intrinsics.stringPlus(otpSentText, strJQ1un5PA), 0).show();
        ActiveSubscriptionViewModel activeSubscriptionViewModel2 = this.mViewModel;
        if (activeSubscriptionViewModel2 == null) {
            Intrinsics.throwNpe();
        }
        if (activeSubscriptionViewModel2.getMResendOtpRequested()) {
            ActiveSubscriptionViewModel activeSubscriptionViewModel3 = this.mViewModel;
            if (activeSubscriptionViewModel3 == null) {
                Intrinsics.throwNpe();
            }
            activeSubscriptionViewModel3.xaBTL6e(false);
        }
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti("cancelConfirmation");
        if (fragmentIQPti == null || !fragmentIQPti.isVisible()) {
            addFragment(p647v6.XbU7b.INSTANCE.eszJ2B0a(item, state, this.mViewModel), "cancelConfirmation");
        }
    }

    private final void startObservingVariables() {
        ZKBAd zKBAdMO2eijT;
        ZKBAd zKBAdHk3cm;
        ZKBAd zKBAdZnIff;
        ZKBAd zKBAdKHUok5hr;
        ZKBAd zKBAdBbHLTg0;
        ZKBAd zKBAdPYrsb;
        ZKBAd zKBAdP5ixf7A;
        ZKBAd zKBAdVZ7b2;
        ZKBAd zKBAdVY04b;
        ActiveSubscriptionViewModel activeSubscriptionViewModel = this.mViewModel;
        if (activeSubscriptionViewModel != null && (zKBAdVY04b = activeSubscriptionViewModel.vY04b()) != null) {
            zKBAdVY04b.observe(this, new XbU7b());
        }
        ActiveSubscriptionViewModel activeSubscriptionViewModel2 = this.mViewModel;
        if (activeSubscriptionViewModel2 != null && (zKBAdVZ7b2 = activeSubscriptionViewModel2.vZ7b2()) != null) {
            zKBAdVZ7b2.observe(this, new W7Cnq5());
        }
        ActiveSubscriptionViewModel activeSubscriptionViewModel3 = this.mViewModel;
        if (activeSubscriptionViewModel3 != null && (zKBAdP5ixf7A = activeSubscriptionViewModel3.p5ixf7A()) != null) {
            zKBAdP5ixf7A.observe(this, new GU39Hcg());
        }
        ActiveSubscriptionViewModel activeSubscriptionViewModel4 = this.mViewModel;
        if (activeSubscriptionViewModel4 != null && (zKBAdPYrsb = activeSubscriptionViewModel4.pYrsb()) != null) {
            zKBAdPYrsb.observe(this, new HicDZW());
        }
        ActiveSubscriptionViewModel activeSubscriptionViewModel5 = this.mViewModel;
        if (activeSubscriptionViewModel5 != null && (zKBAdBbHLTg0 = activeSubscriptionViewModel5.bbHLTg0()) != null) {
            zKBAdBbHLTg0.observe(this, new JQAVH());
        }
        ActiveSubscriptionViewModel activeSubscriptionViewModel6 = this.mViewModel;
        if (activeSubscriptionViewModel6 != null && (zKBAdKHUok5hr = activeSubscriptionViewModel6.kHUok5hr()) != null) {
            zKBAdKHUok5hr.observe(this, new Lx1jI());
        }
        ActiveSubscriptionViewModel activeSubscriptionViewModel7 = this.mViewModel;
        if (activeSubscriptionViewModel7 != null && (zKBAdZnIff = activeSubscriptionViewModel7.znIff()) != null) {
            zKBAdZnIff.observe(this, new Bv3FS());
        }
        ActiveSubscriptionViewModel activeSubscriptionViewModel8 = this.mViewModel;
        if (activeSubscriptionViewModel8 != null && (zKBAdHk3cm = activeSubscriptionViewModel8.hk3cm()) != null) {
            zKBAdHk3cm.observe(this, new VVpVRy());
        }
        ActiveSubscriptionViewModel activeSubscriptionViewModel9 = this.mViewModel;
        if (activeSubscriptionViewModel9 == null || (zKBAdMO2eijT = activeSubscriptionViewModel9.mO2eijT()) == null) {
            return;
        }
        zKBAdMO2eijT.observe(this, new SFMiYa());
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i10) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i10);
        this._$_findViewCache.put(Integer.valueOf(i10), viewFindViewById);
        return viewFindViewById;
    }

    public final void callAuthorisedEditSubscriptionAPI(String state, String otp) {
        if (!p497q7.Lx1jI.eGN7m5(this)) {
            showNetworkDialog(3);
            return;
        }
        this.mState = state;
        this.mOtp = otp;
        ActiveSubscriptionViewModel activeSubscriptionViewModel = this.mViewModel;
        if (activeSubscriptionViewModel != null) {
            activeSubscriptionViewModel.pRC4y(state, otp);
        }
    }

    public final void callEditSubscriptionAPI(String actionType) {
        if (!p497q7.Lx1jI.eGN7m5(this)) {
            showNetworkDialog(2);
            return;
        }
        this.mActionType = actionType;
        ActiveSubscriptionViewModel activeSubscriptionViewModel = this.mViewModel;
        if (activeSubscriptionViewModel != null) {
            activeSubscriptionViewModel.n40GqHTQ(actionType);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        if (supportFragmentManager.cNOKsX() == 1) {
            finish();
        } else {
            getSupportFragmentManager().fJF5ikJ();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(p526r6.LNd998w.activity_active_subscription);
        p556s6.MY3jR mY3jR = p556s6.MY3jR.aXYSYCVY;
        mY3jR.eszJ2B0a(this);
        Application application = getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "this.application");
        this.mViewModel = (ActiveSubscriptionViewModel) FtRxP0tp.zDWsfFRp(this, mY3jR.zDWsfFRp(this, application)).eszJ2B0a(ActiveSubscriptionViewModel.class);
        startObservingVariables();
        startActiveSubscriptionFragment();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        dismissDialog();
        super.onDestroy();
    }

    public final void startActiveSubscriptionDetailFragment(p617u6.MY3jR item) {
        AfGFIA mCurrentSelectedItem;
        p647v6.LNd998w lNd998wEszJ2B0a = p647v6.LNd998w.INSTANCE.eszJ2B0a(item);
        ActiveSubscriptionViewModel activeSubscriptionViewModel = this.mViewModel;
        if (activeSubscriptionViewModel != null && (mCurrentSelectedItem = activeSubscriptionViewModel.getMCurrentSelectedItem()) != null) {
            mCurrentSelectedItem.postValue(item);
        }
        addFragment(lNd998wEszJ2B0a, "activeSubscriptionDetail");
    }
}
