package net.one97.paytm.nativesdk.instruments.paytmIntent.view;

import Kc.AAnYcst;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.W7Cnq5;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.databinding.PaytmIntentLayoutBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.paytmIntent.listeners.PaytmIntentViewListener;
import net.one97.paytm.nativesdk.instruments.paytmIntent.view.PaytmIntentView;
import net.one97.paytm.nativesdk.instruments.paytmIntent.viewmodel.PaytmIntentViewModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.MetaData;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u001cH\u0002J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0018H\u0016J\b\u0010%\u001a\u00020\u001cH\u0002J\b\u0010&\u001a\u00020\u001cH\u0002J\b\u0010'\u001a\u00020\u001cH\u0002J\b\u0010(\u001a\u00020\u001cH\u0016J\b\u0010)\u001a\u00020\u0004H\u0016J\b\u0010*\u001a\u00020\u001cH\u0016J\b\u0010+\u001a\u00020\u001cH\u0016J\b\u0010,\u001a\u00020\u001cH\u0016J\u0016\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201J\b\u00102\u001a\u00020\u001cH\u0016J\b\u00103\u001a\u000204H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/paytmIntent/view/PaytmIntentView;", "Lnet/one97/paytm/nativesdk/instruments/PGBaseView;", "Lnet/one97/paytm/nativesdk/instruments/paytmIntent/listeners/PaytmIntentViewListener;", "mContext", "Landroid/content/Context;", "instrument", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/Instruments;Lnet/one97/paytm/nativesdk/common/model/PaymentModes;)V", "getMContext", "()Landroid/content/Context;", "getInstrument", "()Lnet/one97/paytm/nativesdk/instruments/Instruments;", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "layoutBinding", "Lnet/one97/paytm/nativesdk/databinding/PaytmIntentLayoutBinding;", "viewModel", "Lnet/one97/paytm/nativesdk/instruments/paytmIntent/viewmodel/PaytmIntentViewModel;", "mLastClickTime", "", "isLayoutManuallyClicked", "", "getPaytmIntentView", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "setNpciHealth", "", "clickOnLayout", "sendAccessibilityEvent", "onProceedButtonClicked", "proceedButtonInfo", "Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;", "closeView", "openAutoInstrument", "isDefaultSelection", "selectedView", "enableView", "disableView", "deselectView", "getContext", "hideLoaderOnPayButton", "enableProceedButton", "disableProceedButton", "updateActivityResult", "status", "", CJRWalletConstants.REQUEST_CODE, "", "refreshLayout", "getTransactionProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmIntentView extends PGBaseView implements PaytmIntentViewListener {
    private static ResolveInfo resolveInfoPaytm;
    private final Instruments instrument;
    private boolean isLayoutManuallyClicked;
    private PaytmIntentLayoutBinding layoutBinding;
    private final Context mContext;
    private long mLastClickTime;
    private final PaymentModes paymentModes;
    private PaytmIntentViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/paytmIntent/view/PaytmIntentView$Companion;", "", "<init>", "()V", "resolveInfoPaytm", "Landroid/content/pm/ResolveInfo;", "isPaytmIntentSupported", "", "context", "Landroid/content/Context;", "checkIfPaytmInIntentApps", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean checkIfPaytmInIntentApps(Context context) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.DEEP_LINK_UPI_MANDATE_QUERY : SDKConstants.DEEP_LINK_UPI_QUERY));
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                if (Intrinsics.areEqual(resolveInfo.activityInfo.packageName, "net.one97.paytm")) {
                    PaytmIntentView.resolveInfoPaytm = resolveInfo;
                    return true;
                }
            }
            return false;
        }

        public final boolean isPaytmIntentSupported(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            boolean z10 = !MerchantBL.getMerchantInstance().isTpapUpiFlow() && !PaymentCalcUtils.isUpiOverAllLimitExhaust() && PaymentModeUtils.isUpiIntentEnabled() && DeviceInfoUtils.isPaytmApp(context) && checkIfPaytmInIntentApps(context);
            DirectPaymentBL.getInstance().setPaytmIntentSupported(z10);
            return z10;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmIntentView(Context mContext, Instruments instruments, PaymentModes paymentModes) {
        super(instruments, mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.instrument = instruments;
        this.paymentModes = paymentModes;
        this.isLayoutManuallyClicked = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clickOnLayout() {
        DirectPaymentBL.getInstance().closeOpnedView();
        setSelected(true);
        PaytmIntentViewModel paytmIntentViewModel = this.viewModel;
        if (paytmIntentViewModel != null) {
            paytmIntentViewModel.setSelected(true);
        }
        enableView();
        selectedView();
        enableProceedButton();
        if (this.isLayoutManuallyClicked) {
            PayUtility.sendDefaultPaymodeGAEvent();
            PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
            PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
        }
        sendAccessibilityEvent();
        this.isLayoutManuallyClicked = true;
    }

    private final void disableView() {
        PaytmIntentLayoutBinding paytmIntentLayoutBinding = this.layoutBinding;
        PaytmIntentLayoutBinding paytmIntentLayoutBinding2 = null;
        if (paytmIntentLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding = null;
        }
        paytmIntentLayoutBinding.llTopLayout.setVisibility(0);
        setDisabled(true);
        PaytmIntentViewModel paytmIntentViewModel = this.viewModel;
        if (paytmIntentViewModel != null) {
            paytmIntentViewModel.setDisable(true);
        }
        PaytmIntentLayoutBinding paytmIntentLayoutBinding3 = this.layoutBinding;
        if (paytmIntentLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding3 = null;
        }
        paytmIntentLayoutBinding3.rbCheck.setChecked(false);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding4 = this.layoutBinding;
        if (paytmIntentLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding4 = null;
        }
        paytmIntentLayoutBinding4.llTopLayout.setClickable(false);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding5 = this.layoutBinding;
        if (paytmIntentLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding5 = null;
        }
        paytmIntentLayoutBinding5.rbCheck.setAlpha(0.4f);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding6 = this.layoutBinding;
        if (paytmIntentLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding6 = null;
        }
        paytmIntentLayoutBinding6.txtPrimaryInfo.setAlpha(0.4f);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding7 = this.layoutBinding;
        if (paytmIntentLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
        } else {
            paytmIntentLayoutBinding2 = paytmIntentLayoutBinding7;
        }
        paytmIntentLayoutBinding2.ivPaytmIntentIcon.setAlpha(0.4f);
        clearChargesAndOffer();
    }

    private final void enableView() {
        PaytmIntentLayoutBinding paytmIntentLayoutBinding = this.layoutBinding;
        PaytmIntentLayoutBinding paytmIntentLayoutBinding2 = null;
        if (paytmIntentLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding = null;
        }
        paytmIntentLayoutBinding.llTopLayout.setVisibility(0);
        setDisabled(false);
        PaytmIntentViewModel paytmIntentViewModel = this.viewModel;
        if (paytmIntentViewModel != null) {
            paytmIntentViewModel.setDisable(false);
        }
        if (isSelected()) {
            PaytmIntentLayoutBinding paytmIntentLayoutBinding3 = this.layoutBinding;
            if (paytmIntentLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                paytmIntentLayoutBinding3 = null;
            }
            paytmIntentLayoutBinding3.rbCheck.setChecked(true);
        } else {
            PaytmIntentLayoutBinding paytmIntentLayoutBinding4 = this.layoutBinding;
            if (paytmIntentLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                paytmIntentLayoutBinding4 = null;
            }
            paytmIntentLayoutBinding4.rbCheck.setChecked(false);
        }
        PaytmIntentLayoutBinding paytmIntentLayoutBinding5 = this.layoutBinding;
        if (paytmIntentLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding5 = null;
        }
        paytmIntentLayoutBinding5.llTopLayout.setClickable(true);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding6 = this.layoutBinding;
        if (paytmIntentLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding6 = null;
        }
        paytmIntentLayoutBinding6.llTopLayout.setAlpha(1.0f);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding7 = this.layoutBinding;
        if (paytmIntentLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding7 = null;
        }
        paytmIntentLayoutBinding7.rbCheck.setAlpha(1.0f);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding8 = this.layoutBinding;
        if (paytmIntentLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding8 = null;
        }
        paytmIntentLayoutBinding8.txtPrimaryInfo.setAlpha(1.0f);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding9 = this.layoutBinding;
        if (paytmIntentLayoutBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
        } else {
            paytmIntentLayoutBinding2 = paytmIntentLayoutBinding9;
        }
        paytmIntentLayoutBinding2.ivPaytmIntentIcon.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onProceedButtonClicked$lambda$2(DialogInterface dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    private final void selectedView() {
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding = this.layoutBinding;
        if (paytmIntentLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding = null;
        }
        checkForScrollTo(paytmIntentLayoutBinding.getRoot());
        PaytmBaseView.isOnceClicked = true;
    }

    private final void sendAccessibilityEvent() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: ag.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                PaytmIntentView.sendAccessibilityEvent$lambda$1(this.njNibPNp);
            }
        }, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendAccessibilityEvent$lambda$1(PaytmIntentView paytmIntentView) {
        PaytmIntentLayoutBinding paytmIntentLayoutBinding = paytmIntentView.layoutBinding;
        PaytmIntentLayoutBinding paytmIntentLayoutBinding2 = null;
        if (paytmIntentLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding = null;
        }
        paytmIntentLayoutBinding.llTopLayout.sendAccessibilityEvent(8);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding3 = paytmIntentView.layoutBinding;
        if (paytmIntentLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
        } else {
            paytmIntentLayoutBinding2 = paytmIntentLayoutBinding3;
        }
        LinearLayout linearLayout = paytmIntentLayoutBinding2.llTopLayout;
        Context context = paytmIntentView.context;
        linearLayout.setContentDescription(context.getString(R.string.pg_instrument_selected, context.getString(R.string.pg_paytm_upi)));
    }

    private final void setNpciHealth() {
        String npciHealthCategory;
        String npciHealthCategory2;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        MetaData uPIHealth = UpiUtils.getUPIHealth(context);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding = null;
        if (uPIHealth != null && (npciHealthCategory2 = uPIHealth.getNpciHealthCategory()) != null && StringsKt.equals(npciHealthCategory2, "RED", true)) {
            PaytmIntentLayoutBinding paytmIntentLayoutBinding2 = this.layoutBinding;
            if (paytmIntentLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                paytmIntentLayoutBinding2 = null;
            }
            TextView textView = paytmIntentLayoutBinding2.tvError;
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            textView.setTextColor(SafeColors.color(context2, AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
            PaytmIntentLayoutBinding paytmIntentLayoutBinding3 = this.layoutBinding;
            if (paytmIntentLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                paytmIntentLayoutBinding3 = null;
            }
            paytmIntentLayoutBinding3.tvError.setText(uPIHealth.getNpciHealthMsg());
            PaytmIntentLayoutBinding paytmIntentLayoutBinding4 = this.layoutBinding;
            if (paytmIntentLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                paytmIntentLayoutBinding4 = null;
            }
            paytmIntentLayoutBinding4.tvError.setVisibility(0);
            PaytmIntentLayoutBinding paytmIntentLayoutBinding5 = this.layoutBinding;
            if (paytmIntentLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            } else {
                paytmIntentLayoutBinding = paytmIntentLayoutBinding5;
            }
            paytmIntentLayoutBinding.tvError.setAlpha(0.4f);
            disableView();
            return;
        }
        if (uPIHealth == null || (npciHealthCategory = uPIHealth.getNpciHealthCategory()) == null || !StringsKt.equals(npciHealthCategory, "YELLOW", true)) {
            PaytmIntentLayoutBinding paytmIntentLayoutBinding6 = this.layoutBinding;
            if (paytmIntentLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            } else {
                paytmIntentLayoutBinding = paytmIntentLayoutBinding6;
            }
            paytmIntentLayoutBinding.tvError.setVisibility(8);
            return;
        }
        PaytmIntentLayoutBinding paytmIntentLayoutBinding7 = this.layoutBinding;
        if (paytmIntentLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding7 = null;
        }
        paytmIntentLayoutBinding7.tvError.setVisibility(0);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding8 = this.layoutBinding;
        if (paytmIntentLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding8 = null;
        }
        TextView textView2 = paytmIntentLayoutBinding8.tvError;
        Context context3 = this.context;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        textView2.setTextColor(SafeColors.color(context3, AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong));
        PaytmIntentLayoutBinding paytmIntentLayoutBinding9 = this.layoutBinding;
        if (paytmIntentLayoutBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding9 = null;
        }
        paytmIntentLayoutBinding9.tvError.setText(uPIHealth.getNpciHealthMsg());
        PaytmIntentLayoutBinding paytmIntentLayoutBinding10 = this.layoutBinding;
        if (paytmIntentLayoutBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding10 = null;
        }
        TextView textView3 = paytmIntentLayoutBinding10.tvError;
        Context context4 = this.context;
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        textView3.setBackgroundColor(SafeColors.color(context4, AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak));
        PaytmIntentLayoutBinding paytmIntentLayoutBinding11 = this.layoutBinding;
        if (paytmIntentLayoutBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding11 = null;
        }
        TextView textView4 = paytmIntentLayoutBinding11.tvError;
        Context context5 = this.context;
        Intrinsics.checkNotNullExpressionValue(context5, "context");
        int iConvertDpToPixel = ViewKeyboardUtils.convertDpToPixel(context5, 9);
        Context context6 = this.context;
        Intrinsics.checkNotNullExpressionValue(context6, "context");
        int iConvertDpToPixel2 = ViewKeyboardUtils.convertDpToPixel(context6, 4);
        Context context7 = this.context;
        Intrinsics.checkNotNullExpressionValue(context7, "context");
        int iConvertDpToPixel3 = ViewKeyboardUtils.convertDpToPixel(context7, 8);
        Context context8 = this.context;
        Intrinsics.checkNotNullExpressionValue(context8, "context");
        textView4.setPadding(iConvertDpToPixel, iConvertDpToPixel2, iConvertDpToPixel3, ViewKeyboardUtils.convertDpToPixel(context8, 4));
        PaytmIntentLayoutBinding paytmIntentLayoutBinding12 = this.layoutBinding;
        if (paytmIntentLayoutBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding12 = null;
        }
        paytmIntentLayoutBinding12.tvError.setTextSize(2, 12.0f);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding13 = this.layoutBinding;
        if (paytmIntentLayoutBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
        } else {
            paytmIntentLayoutBinding = paytmIntentLayoutBinding13;
        }
        paytmIntentLayoutBinding.tvError.setAlpha(1.0f);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        setSelected(false);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding = this.layoutBinding;
        if (paytmIntentLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding = null;
        }
        paytmIntentLayoutBinding.rbCheck.setChecked(false);
        PaytmIntentViewModel paytmIntentViewModel = this.viewModel;
        if (paytmIntentViewModel != null) {
            paytmIntentViewModel.setSelected(false);
        }
        this.isDefaultSelect = false;
        clearChargesAndOffer();
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmIntent.listeners.PaytmIntentViewListener
    public void deselectView() {
        closeView();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        PaytmIntentViewModel paytmIntentViewModel = this.viewModel;
        if (paytmIntentViewModel != null) {
            paytmIntentViewModel.updateProceedButtonState(true);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        PaytmIntentViewModel paytmIntentViewModel = this.viewModel;
        if (paytmIntentViewModel != null) {
            paytmIntentViewModel.updateProceedButtonState(false);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.instruments.paytmIntent.listeners.PaytmIntentViewListener
    public Context getContext() {
        Context context = super.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final Instruments getInstrument() {
        return this.instrument;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final PaymentModes getPaymentModes() {
        return this.paymentModes;
    }

    public final PaytmBaseView getPaytmIntentView() {
        Object systemService = this.context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        PaytmIntentLayoutBinding paytmIntentLayoutBinding = null;
        this.layoutBinding = (PaytmIntentLayoutBinding) W7Cnq5.oZ7qYn((LayoutInflater) systemService, R.layout.paytm_intent_layout, null, false);
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.viewModel = new PaytmIntentViewModel(context, this, resolveInfoPaytm);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding2 = this.layoutBinding;
        if (paytmIntentLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding2 = null;
        }
        paytmIntentLayoutBinding2.setViewModel(this.viewModel);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding3 = this.layoutBinding;
        if (paytmIntentLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding3 = null;
        }
        paytmIntentLayoutBinding3.llTopLayout.setOnClickListener(new View.OnClickListener() { // from class: ag.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.clickOnLayout();
            }
        });
        PaytmIntentLayoutBinding paytmIntentLayoutBinding4 = this.layoutBinding;
        if (paytmIntentLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding4 = null;
        }
        paytmIntentLayoutBinding4.llChargesAndOfferDetailPaytmUpi.setVisibility(8);
        PaytmIntentViewModel paytmIntentViewModel = this.viewModel;
        ChargesAndOfferDetailView.ChargesAndOfferDataListener changesAndOfferDataListener = paytmIntentViewModel != null ? paytmIntentViewModel.getChangesAndOfferDataListener() : null;
        if (changesAndOfferDataListener != null) {
            PaytmIntentLayoutBinding paytmIntentLayoutBinding5 = this.layoutBinding;
            if (paytmIntentLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                paytmIntentLayoutBinding5 = null;
            }
            ChargesAndOfferDetailView llChargesAndOfferDetailPaytmUpi = paytmIntentLayoutBinding5.llChargesAndOfferDetailPaytmUpi;
            Intrinsics.checkNotNullExpressionValue(llChargesAndOfferDetailPaytmUpi, "llChargesAndOfferDetailPaytmUpi");
            initializeChargesAndOfferDetailView(llChargesAndOfferDetailPaytmUpi, changesAndOfferDataListener, ViewKeyboardUtils.getChargesAndOfferBottomView(), true);
            PaytmIntentLayoutBinding paytmIntentLayoutBinding6 = this.layoutBinding;
            if (paytmIntentLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
                paytmIntentLayoutBinding6 = null;
            }
            paytmIntentLayoutBinding6.llChargesAndOfferDetailPaytmUpi.setVisibility(0);
        }
        PaytmIntentLayoutBinding paytmIntentLayoutBinding7 = this.layoutBinding;
        if (paytmIntentLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding7 = null;
        }
        paytmIntentLayoutBinding7.rbCheck.setClickable(false);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding8 = this.layoutBinding;
        if (paytmIntentLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding8 = null;
        }
        paytmIntentLayoutBinding8.rbCheck.setEnabled(false);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding9 = this.layoutBinding;
        if (paytmIntentLayoutBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding9 = null;
        }
        paytmIntentLayoutBinding9.rbCheck.setFocusable(false);
        PaytmIntentLayoutBinding paytmIntentLayoutBinding10 = this.layoutBinding;
        if (paytmIntentLayoutBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
            paytmIntentLayoutBinding10 = null;
        }
        paytmIntentLayoutBinding10.rbCheck.setFocusableInTouchMode(false);
        setNpciHealth();
        PaytmIntentLayoutBinding paytmIntentLayoutBinding11 = this.layoutBinding;
        if (paytmIntentLayoutBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBinding");
        } else {
            paytmIntentLayoutBinding = paytmIntentLayoutBinding11;
        }
        this.view = paytmIntentLayoutBinding.getRoot();
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmIntent.listeners.PaytmIntentViewListener
    public TransactionProcessor getTransactionProcessor() {
        return new TransactionProcessor(this.context, this);
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmIntent.listeners.PaytmIntentViewListener
    public void hideLoaderOnPayButton() {
        onProgressStop();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        Intrinsics.checkNotNullParameter(proceedButtonInfo, "proceedButtonInfo");
        if (System.currentTimeMillis() - this.mLastClickTime < 1000) {
            return;
        }
        this.mLastClickTime = System.currentTimeMillis();
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: ag.RFQ3AA8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    PaytmIntentView.onProceedButtonClicked$lambda$2(dialogInterface, i10);
                }
            });
            return;
        }
        PaytmIntentViewModel paytmIntentViewModel = this.viewModel;
        if (paytmIntentViewModel != null) {
            paytmIntentViewModel.makePaytmIntentPayment(proceedButtonInfo.getTransactionProcessor());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean isDefaultSelection) {
        PayUtility.sendDefaultPaymodeGAEvent();
        PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
        PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
        this.isLayoutManuallyClicked = false;
        this.isDefaultSelect = isDefaultSelection;
        clickOnLayout();
        checkValidatePromoText(false);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        PaytmIntentViewModel paytmIntentViewModel = this.viewModel;
        if (paytmIntentViewModel != null) {
            paytmIntentViewModel.refreshLayout();
        }
        PaytmIntentViewModel paytmIntentViewModel2 = this.viewModel;
        if (paytmIntentViewModel2 != null) {
            paytmIntentViewModel2.setPaySecurelyText();
        }
    }

    public final void updateActivityResult(String status, int requestCode) {
        Intrinsics.checkNotNullParameter(status, "status");
        PaytmIntentViewModel paytmIntentViewModel = this.viewModel;
        if (paytmIntentViewModel != null) {
            paytmIntentViewModel.makeTxnStatusRequest(getTransactionProcessor());
        }
    }
}
