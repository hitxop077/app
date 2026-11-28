package net.one97.paytm.nativesdk.walletOtp.view;

import Kc.AAnYcst;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RNKsLmd;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.RFQ3AA8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.WltOtpBottomSheetBinding;
import net.one97.paytm.nativesdk.walletOtp.DependencyComponent;
import net.one97.paytm.nativesdk.walletOtp.IOTPEventDispatcher;
import net.one97.paytm.nativesdk.walletOtp.model.WalletOtpResponse;
import net.one97.paytm.nativesdk.walletOtp.view.SubscriptionOtpBottomSheet;
import net.one97.paytm.nativesdk.walletOtp.viewmodel.WalletOtpBsheetVM;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J!\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u0011J\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/view/SubscriptionOtpBottomSheet;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "Lnet/one97/paytm/nativesdk/walletOtp/view/OtpView$OtpViewWatcher;", "<init>", "()V", "", "addBottomSheetBehaviour", "registerObserver", "", "isError", "", "text", "setNotification", "(ZLjava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "otp", "onOtpClickedValidated", "(Ljava/lang/String;)V", "onResendOtpClicked", "", "resendCount", "I", "Lnet/one97/paytm/nativesdk/walletOtp/view/OtpView;", "mOtpView", "Lnet/one97/paytm/nativesdk/walletOtp/view/OtpView;", "mRootView", "Landroid/view/View;", "Lnet/one97/paytm/nativesdk/walletOtp/viewmodel/WalletOtpBsheetVM;", "mViewModel", "Lnet/one97/paytm/nativesdk/walletOtp/viewmodel/WalletOtpBsheetVM;", "getMViewModel$nativesdk_release", "()Lnet/one97/paytm/nativesdk/walletOtp/viewmodel/WalletOtpBsheetVM;", "setMViewModel$nativesdk_release", "(Lnet/one97/paytm/nativesdk/walletOtp/viewmodel/WalletOtpBsheetVM;)V", "Lnet/one97/paytm/nativesdk/walletOtp/IOTPEventDispatcher;", "validateOtpEvent", "Lnet/one97/paytm/nativesdk/walletOtp/IOTPEventDispatcher;", "Lnet/one97/paytm/nativesdk/databinding/WltOtpBottomSheetBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/WltOtpBottomSheetBinding;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubscriptionOtpBottomSheet extends RFQ3AA8 implements OtpView.OtpViewWatcher {
    private WltOtpBottomSheetBinding binding;
    private OtpView mOtpView;
    private View mRootView;
    public WalletOtpBsheetVM mViewModel;
    private int resendCount;
    private IOTPEventDispatcher validateOtpEvent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/view/SubscriptionOtpBottomSheet$Companion;", "", "<init>", "()V", "newInstance", "Lnet/one97/paytm/nativesdk/walletOtp/view/SubscriptionOtpBottomSheet;", "otpEventSubscriber", "Lnet/one97/paytm/nativesdk/walletOtp/IOTPEventDispatcher;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final SubscriptionOtpBottomSheet newInstance(IOTPEventDispatcher otpEventSubscriber) {
            Intrinsics.checkNotNullParameter(otpEventSubscriber, "otpEventSubscriber");
            SubscriptionOtpBottomSheet subscriptionOtpBottomSheet = new SubscriptionOtpBottomSheet();
            subscriptionOtpBottomSheet.validateOtpEvent = otpEventSubscriber;
            return subscriptionOtpBottomSheet;
        }

        private Companion() {
        }
    }

    private final void addBottomSheetBehaviour() {
        View view = this.mRootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        ((View) parent).setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent));
    }

    @JvmStatic
    public static final SubscriptionOtpBottomSheet newInstance(IOTPEventDispatcher iOTPEventDispatcher) {
        return INSTANCE.newInstance(iOTPEventDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            bottomSheetDialog.getBehavior().setState(3);
            viewFindViewById.getParent().getParent().requestLayout();
        }
    }

    private final void registerObserver() {
        getMViewModel$nativesdk_release().getMWalletOtpResponse().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: eg.VVpVRy
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                SubscriptionOtpBottomSheet.registerObserver$lambda$4(this.njNibPNp, (WalletOtpResponse) obj);
            }
        });
        getMViewModel$nativesdk_release().getMWalletValidateOtpResponse().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: eg.SFMiYa
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                SubscriptionOtpBottomSheet.registerObserver$lambda$9(this.njNibPNp, (WalletOtpResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$4(final SubscriptionOtpBottomSheet subscriptionOtpBottomSheet, WalletOtpResponse walletOtpResponse) {
        String string;
        if (walletOtpResponse == null || walletOtpResponse.getBody() == null || walletOtpResponse.getBody().getResultInfo() == null) {
            return;
        }
        String resultCode = walletOtpResponse.getBody().getResultInfo().getResultCode();
        Intrinsics.checkNotNull(resultCode);
        String resultMsg = walletOtpResponse.getBody().getResultInfo().getResultMsg();
        if (TextUtils.isEmpty(resultMsg)) {
            resultMsg = subscriptionOtpBottomSheet.getString(R.string.pg_native_some_error_occured);
        }
        if (TextUtils.isEmpty(resultCode)) {
            return;
        }
        if (!Intrinsics.areEqual(resultCode, WebLogin.RESPONSE_CODE_SUCCESS) && !Intrinsics.areEqual(resultCode, "02")) {
            subscriptionOtpBottomSheet.setNotification(true, resultMsg);
            return;
        }
        subscriptionOtpBottomSheet.getMViewModel$nativesdk_release().setHasWalletOtpSent(true);
        OtpView otpView = subscriptionOtpBottomSheet.mOtpView;
        WltOtpBottomSheetBinding wltOtpBottomSheetBinding = null;
        if (otpView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
            otpView = null;
        }
        otpView.startOtpDetection(subscriptionOtpBottomSheet.getContext());
        String ssoMobileNumber = MerchantBL.getMerchantInstance().getSsoMobileNumber();
        if (TextUtils.isEmpty(ssoMobileNumber)) {
            string = subscriptionOtpBottomSheet.getResources().getString(R.string.pg_subs_please_enter_otp);
            Intrinsics.checkNotNull(string);
        } else {
            string = subscriptionOtpBottomSheet.getResources().getString(R.string.pg_subs_please_enter_otp) + " " + ssoMobileNumber;
        }
        WltOtpBottomSheetBinding wltOtpBottomSheetBinding2 = subscriptionOtpBottomSheet.binding;
        if (wltOtpBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wltOtpBottomSheetBinding2 = null;
        }
        TextView tvEnterOtpLabel = wltOtpBottomSheetBinding2.tvEnterOtpLabel;
        Intrinsics.checkNotNullExpressionValue(tvEnterOtpLabel, "tvEnterOtpLabel");
        ExtensionsKt.visible(tvEnterOtpLabel);
        WltOtpBottomSheetBinding wltOtpBottomSheetBinding3 = subscriptionOtpBottomSheet.binding;
        if (wltOtpBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            wltOtpBottomSheetBinding = wltOtpBottomSheetBinding3;
        }
        wltOtpBottomSheetBinding.tvEnterOtpLabel.setText(string);
        subscriptionOtpBottomSheet.setNotification(false, subscriptionOtpBottomSheet.getResources().getString(R.string.pg_otp_sent));
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: eg.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                SubscriptionOtpBottomSheet.registerObserver$lambda$4$lambda$3(this.njNibPNp);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$4$lambda$3(SubscriptionOtpBottomSheet subscriptionOtpBottomSheet) {
        View view = subscriptionOtpBottomSheet.mRootView;
        if (view != null) {
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            }
            WltOtpBottomSheetBinding wltOtpBottomSheetBinding = subscriptionOtpBottomSheet.binding;
            WltOtpBottomSheetBinding wltOtpBottomSheetBinding2 = null;
            if (wltOtpBottomSheetBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                wltOtpBottomSheetBinding = null;
            }
            if (wltOtpBottomSheetBinding.tvNotificationRibbon != null) {
                WltOtpBottomSheetBinding wltOtpBottomSheetBinding3 = subscriptionOtpBottomSheet.binding;
                if (wltOtpBottomSheetBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    wltOtpBottomSheetBinding2 = wltOtpBottomSheetBinding3;
                }
                TextView tvNotificationRibbon = wltOtpBottomSheetBinding2.tvNotificationRibbon;
                Intrinsics.checkNotNullExpressionValue(tvNotificationRibbon, "tvNotificationRibbon");
                ExtensionsKt.gone(tvNotificationRibbon);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void registerObserver$lambda$9(SubscriptionOtpBottomSheet subscriptionOtpBottomSheet, WalletOtpResponse walletOtpResponse) {
        OtpView otpView;
        OtpView otpView2;
        OtpView otpView3;
        if (walletOtpResponse != null) {
            OtpView otpView4 = subscriptionOtpBottomSheet.mOtpView;
            OtpView otpView5 = null;
            OtpView otpView6 = null;
            OtpView otpView7 = null;
            IOTPEventDispatcher iOTPEventDispatcher = null;
            if (otpView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
                otpView4 = null;
            }
            otpView4.hideOtpViewProgress();
            if (walletOtpResponse.getBody() == null || walletOtpResponse.getBody().getResultInfo() == null) {
                return;
            }
            String resultMsg = walletOtpResponse.getBody().getResultInfo().getResultMsg();
            if (TextUtils.isEmpty(resultMsg)) {
                resultMsg = subscriptionOtpBottomSheet.getString(R.string.pg_native_some_error_occured);
            }
            if (walletOtpResponse.getBody().getResultInfo().equals("F")) {
                if (!TextUtils.isEmpty(walletOtpResponse.getBody().getResultInfo().getResultMsg())) {
                    final String resultMsg2 = walletOtpResponse.getBody().getResultInfo().getResultMsg();
                    DialogUtility.showDialog(subscriptionOtpBottomSheet.getContext(), resultMsg2, new DialogInterface.OnClickListener() { // from class: eg.W7Cnq5
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i10) {
                            SubscriptionOtpBottomSheet.registerObserver$lambda$9$lambda$5(resultMsg2, dialogInterface, i10);
                        }
                    });
                    return;
                } else {
                    final String string = subscriptionOtpBottomSheet.getString(R.string.pg_native_some_error_occured);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    DialogUtility.showDialog(subscriptionOtpBottomSheet.getContext(), string, new DialogInterface.OnClickListener() { // from class: eg.GU39Hcg
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i10) {
                            SubscriptionOtpBottomSheet.registerObserver$lambda$9$lambda$6(string, dialogInterface, i10);
                        }
                    });
                    return;
                }
            }
            String resultCode = walletOtpResponse.getBody().getResultInfo().getResultCode();
            if (!TextUtils.isEmpty(resultCode) && resultCode != null) {
                switch (resultCode.hashCode()) {
                    case -1173931575:
                        if (resultCode.equals("00000900")) {
                            OtpView otpView8 = subscriptionOtpBottomSheet.mOtpView;
                            if (otpView8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
                            } else {
                                otpView5 = otpView8;
                            }
                            otpView5.hideOtpViewProgress();
                            DialogUtility.showDialog(subscriptionOtpBottomSheet.getContext(), resultMsg, new DialogInterface.OnClickListener() { // from class: eg.JQAVH
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i10) {
                                    SubscriptionOtpBottomSheet.registerObserver$lambda$9$lambda$8(dialogInterface, i10);
                                }
                            });
                        }
                        break;
                    case 1537:
                        if (resultCode.equals(WebLogin.RESPONSE_CODE_SUCCESS)) {
                            subscriptionOtpBottomSheet.setNotification(false, walletOtpResponse.getBody().getResultInfo().getResultMsg());
                            DirectPaymentBL.getInstance().setPaytmOtpValidated(true);
                            IOTPEventDispatcher iOTPEventDispatcher2 = subscriptionOtpBottomSheet.validateOtpEvent;
                            if (iOTPEventDispatcher2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("validateOtpEvent");
                            } else {
                                iOTPEventDispatcher = iOTPEventDispatcher2;
                            }
                            iOTPEventDispatcher.subscriptionOtpValidated();
                            subscriptionOtpBottomSheet.dismiss();
                        }
                        break;
                    case 51511:
                        if (resultCode.equals("403")) {
                            otpView = subscriptionOtpBottomSheet.mOtpView;
                            if (otpView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
                                otpView = null;
                            }
                            otpView.otpError(true);
                            otpView2 = subscriptionOtpBottomSheet.mOtpView;
                            if (otpView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
                            } else {
                                otpView7 = otpView2;
                            }
                            otpView7.hideOtpViewProgress();
                        }
                        break;
                    case 51605:
                        if (resultCode.equals("434")) {
                            otpView3 = subscriptionOtpBottomSheet.mOtpView;
                            if (otpView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
                            } else {
                                otpView6 = otpView3;
                            }
                            otpView6.hideOtpViewProgress();
                            DialogUtility.showDialog(subscriptionOtpBottomSheet.getContext(), resultMsg, new DialogInterface.OnClickListener() { // from class: eg.HicDZW
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i10) {
                                    SubscriptionOtpBottomSheet.registerObserver$lambda$9$lambda$7(dialogInterface, i10);
                                }
                            });
                        }
                        break;
                    case 52503:
                        if (resultCode.equals("513")) {
                            otpView = subscriptionOtpBottomSheet.mOtpView;
                            if (otpView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
                                otpView = null;
                            }
                            otpView.otpError(true);
                            otpView2 = subscriptionOtpBottomSheet.mOtpView;
                            if (otpView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
                            } else {
                                otpView7 = otpView2;
                            }
                            otpView7.hideOtpViewProgress();
                        }
                        break;
                    case 54399:
                        if (resultCode.equals("708")) {
                            otpView3 = subscriptionOtpBottomSheet.mOtpView;
                            if (otpView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
                            } else {
                                otpView6 = otpView3;
                            }
                            otpView6.hideOtpViewProgress();
                            DialogUtility.showDialog(subscriptionOtpBottomSheet.getContext(), resultMsg, new DialogInterface.OnClickListener() { // from class: eg.HicDZW
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i10) {
                                    SubscriptionOtpBottomSheet.registerObserver$lambda$9$lambda$7(dialogInterface, i10);
                                }
                            });
                        }
                        break;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$9$lambda$5(String str, DialogInterface dialogInterface, int i10) {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onTransactionCancel(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$9$lambda$6(String str, DialogInterface dialogInterface, int i10) {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onTransactionCancel(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$9$lambda$7(DialogInterface dialogInterface, int i10) {
        PaytmSDK.getCallbackListener().onTransactionCancel("Maximum otp reached for user");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$9$lambda$8(DialogInterface dialogInterface, int i10) {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onSessionExpire(new CustomVolleyError());
        }
    }

    private final void setNotification(boolean isError, String text) {
        WltOtpBottomSheetBinding wltOtpBottomSheetBinding = this.binding;
        WltOtpBottomSheetBinding wltOtpBottomSheetBinding2 = null;
        if (wltOtpBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wltOtpBottomSheetBinding = null;
        }
        TextView tvNotificationRibbon = wltOtpBottomSheetBinding.tvNotificationRibbon;
        Intrinsics.checkNotNullExpressionValue(tvNotificationRibbon, "tvNotificationRibbon");
        ExtensionsKt.visible(tvNotificationRibbon);
        if (isError) {
            Context context = getContext();
            if (context != null) {
                WltOtpBottomSheetBinding wltOtpBottomSheetBinding3 = this.binding;
                if (wltOtpBottomSheetBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    wltOtpBottomSheetBinding3 = null;
                }
                wltOtpBottomSheetBinding3.tvNotificationRibbon.setBackgroundColor(SafeColors.color(context, AAnYcst.backgroundNegativeStrong, R.color.pg_background_negative_strong));
            }
        } else {
            Context context2 = getContext();
            if (context2 != null) {
                WltOtpBottomSheetBinding wltOtpBottomSheetBinding4 = this.binding;
                if (wltOtpBottomSheetBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    wltOtpBottomSheetBinding4 = null;
                }
                wltOtpBottomSheetBinding4.tvNotificationRibbon.setBackgroundColor(SafeColors.color(context2, AAnYcst.backgroundPositiveStrong, R.color.pg_background_positive_strong));
            }
        }
        WltOtpBottomSheetBinding wltOtpBottomSheetBinding5 = this.binding;
        if (wltOtpBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            wltOtpBottomSheetBinding2 = wltOtpBottomSheetBinding5;
        }
        wltOtpBottomSheetBinding2.tvNotificationRibbon.setText(text);
    }

    public final WalletOtpBsheetVM getMViewModel$nativesdk_release() {
        WalletOtpBsheetVM walletOtpBsheetVM = this.mViewModel;
        if (walletOtpBsheetVM != null) {
            return walletOtpBsheetVM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Context applicationContext;
        Resources resources;
        super.onActivityCreated(savedInstanceState);
        addBottomSheetBehaviour();
        DependencyComponent.INSTANCE.inject$nativesdk_release(this);
        registerObserver();
        OtpView otpView = this.mOtpView;
        WltOtpBottomSheetBinding wltOtpBottomSheetBinding = null;
        if (otpView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
            otpView = null;
        }
        otpView.setOtpCalllback(this);
        if (NetworkUrlUtils.isNetworkAvailable(getContext())) {
            getMViewModel$nativesdk_release().sendWalletOtp();
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams("", SDKConstants.GA_SUBS_SEND_OTP, "Verify_OTP_page"));
        } else {
            FragmentActivity activity = getActivity();
            setNotification(true, (activity == null || (applicationContext = activity.getApplicationContext()) == null || (resources = applicationContext.getResources()) == null) ? null : resources.getString(R.string.pg_no_internet));
        }
        WltOtpBottomSheetBinding wltOtpBottomSheetBinding2 = this.binding;
        if (wltOtpBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            wltOtpBottomSheetBinding = wltOtpBottomSheetBinding2;
        }
        TextView textView = wltOtpBottomSheetBinding.imgCancel;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: eg.U080F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.dismissAllowingStateLoss();
                }
            });
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.DialogStyle);
        setCancelable(false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        WltOtpBottomSheetBinding wltOtpBottomSheetBindingInflate = WltOtpBottomSheetBinding.inflate(inflater);
        this.binding = wltOtpBottomSheetBindingInflate;
        if (wltOtpBottomSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wltOtpBottomSheetBindingInflate = null;
        }
        this.mRootView = wltOtpBottomSheetBindingInflate.getRoot();
        WltOtpBottomSheetBinding wltOtpBottomSheetBinding = this.binding;
        if (wltOtpBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wltOtpBottomSheetBinding = null;
        }
        this.mOtpView = wltOtpBottomSheetBinding.bsOtpView;
        View view = this.mRootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.walletOtp.view.OtpView.OtpViewWatcher
    public void onOtpClickedValidated(String otp) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        if (!NetworkUrlUtils.isNetworkAvailable(getContext())) {
            DialogUtility.showNoInternetDialog(getContext(), new DialogInterface.OnClickListener() { // from class: eg.Lx1jI
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        getMViewModel$nativesdk_release().validateWalletOtp(otp);
        OtpView otpView = this.mOtpView;
        if (otpView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOtpView");
            otpView = null;
        }
        otpView.showOtpViewProgress();
    }

    @Override // net.one97.paytm.nativesdk.walletOtp.view.OtpView.OtpViewWatcher
    public void onResendOtpClicked() {
        if (this.resendCount < 5) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams("click on Pay CTA_ResendOTP", SDKConstants.GA_SUBS_RESEND_OTP, "Verify_OTP_page"));
            getMViewModel$nativesdk_release().sendWalletOtp();
        } else {
            Handler handler = new Handler();
            setNotification(true, getResources().getString(R.string.pg_subs_resend_maximum_limit));
            handler.postDelayed(new Runnable() { // from class: eg.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.resendCount = 0;
                }
            }, 10000L);
        }
        this.resendCount++;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: eg.N1vNRFSd
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    SubscriptionOtpBottomSheet.onViewCreated$lambda$1(dialogInterface);
                }
            });
        }
    }

    public final void setMViewModel$nativesdk_release(WalletOtpBsheetVM walletOtpBsheetVM) {
        Intrinsics.checkNotNullParameter(walletOtpBsheetVM, "<set-?>");
        this.mViewModel = walletOtpBsheetVM;
    }
}
