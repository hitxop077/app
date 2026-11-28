package net.one97.paytm.nativesdk.linkPayments.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.airbnb.lottie.LottieAnimationView;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SingleLiveEvent;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity;
import net.one97.paytm.nativesdk.databinding.ActivityLinkPostTxnBinding;
import net.one97.paytm.nativesdk.linkPayments.LinkPostViewModel;
import net.one97.paytm.nativesdk.linkPayments.models.P2MPostPaymentDataModel;
import net.one97.paytm.nativesdk.linkPayments.models.P2MTxnInfo;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.transactionsummary.ViewModelFactory;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u001eH\u0014J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u001eH\u0002J\b\u0010(\u001a\u00020\u001eH\u0002J\u0012\u0010)\u001a\u00020\u001e2\b\u0010*\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010+\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010-\u001a\u00020\u001eH\u0002J\u0012\u0010.\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u00100\u001a\u00020\u001eH\u0002J\u0010\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u0012H\u0002J\b\u00103\u001a\u00020\u001eH\u0002J\b\u00104\u001a\u00020\u001eH\u0002J\b\u00105\u001a\u00020\u001eH\u0002J\b\u00106\u001a\u00020\u001eH\u0002J\b\u00107\u001a\u00020\u001eH\u0002J\u001a\u00108\u001a\u00020\u001e2\b\u00109\u001a\u0004\u0018\u00010\u00122\u0006\u0010:\u001a\u00020\u0012H\u0002J\b\u0010;\u001a\u00020\u001eH\u0002J0\u0010<\u001a\u00020\u001e2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010\u00122\b\u0010B\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010C\u001a\u00020\u001eH\u0002J\b\u0010D\u001a\u00020\u001eH\u0002J\b\u0010E\u001a\u00020\u001eH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lnet/one97/paytm/nativesdk/linkPayments/view/LinkPostTxnActivity;", "Lnet/one97/paytm/nativesdk/common/view/activity/ThemedPaytmActivity;", "<init>", "()V", "viewModel", "Lnet/one97/paytm/nativesdk/linkPayments/LinkPostViewModel;", "activity", "getActivity", "()Lnet/one97/paytm/nativesdk/linkPayments/view/LinkPostTxnActivity;", "data", "Lnet/one97/paytm/nativesdk/linkPayments/models/P2MPostPaymentDataModel;", "getData", "()Lnet/one97/paytm/nativesdk/linkPayments/models/P2MPostPaymentDataModel;", "txnInfo", "Lnet/one97/paytm/nativesdk/linkPayments/models/P2MTxnInfo;", "getTxnInfo", "()Lnet/one97/paytm/nativesdk/linkPayments/models/P2MTxnInfo;", "homeApplink", "", "getHomeApplink", "()Ljava/lang/String;", "timer", "Landroid/os/CountDownTimer;", "getTimer", "()Landroid/os/CountDownTimer;", "setTimer", "(Landroid/os/CountDownTimer;)V", "binding", "Lnet/one97/paytm/nativesdk/databinding/ActivityLinkPostTxnBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStop", "initViewModel", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "initClickListeners", "copyClickHandler", "Landroid/view/View$OnClickListener;", "initObservers", "initAmountView", "amount", "initOrderIdView", "orderId", "initMerchantProfile", "initCommentView", "comment", "initSuccessCard", "checkAndRedirect", "payResponse", "initFailureCard", "showClockLoader", "onTxnStatusReceived", "initPendingCard", "initOrderIdLayout", "initStatusMsg", "msg", "fallback", "initEmiOrPcfView", "initLogoOrInitials", "logoView", "Landroid/widget/ImageView;", "initialsView", "Landroid/widget/TextView;", "logoUrl", "name", "playPaySuccessSound", "handleAppEvokeFlow", "onBackPressed", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LinkPostTxnActivity extends ThemedPaytmActivity {
    private ActivityLinkPostTxnBinding binding;
    private CountDownTimer timer;
    private LinkPostViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final String homeApplink = "paytmmp://homepage_primary";
    private final View.OnClickListener copyClickHandler = new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.linkPayments.view.SFMiYa
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LinkPostTxnActivity.copyClickHandler$lambda$3(this.njNibPNp, view);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/linkPayments/view/LinkPostTxnActivity$Companion;", "", "<init>", "()V", "paintWindowBackground", "", "activity", "Landroid/app/Activity;", "paintWindowBackground$nativesdk_release", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void paintWindowBackground$nativesdk_release(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int iColor = SafeColors.color(activity, Kc.AAnYcst.surface1, R.color.pg_surface_1);
            Window window = activity.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(iColor));
            }
        }

        private Companion() {
        }
    }

    private final void checkAndRedirect(final String payResponse) {
        if (TextUtils.isEmpty(payResponse)) {
            return;
        }
        final JSONObject jSONObject = new JSONObject(payResponse);
        if (jSONObject.has(SDKConstants.KEY_REDIRECTION_SUCCESS) || jSONObject.has(SDKConstants.KEY_REDIRECTION_FAILURE) || jSONObject.has(SDKConstants.KEY_REDIRECTION_PENDING)) {
            this.timer = new CountDownTimer() { // from class: net.one97.paytm.nativesdk.linkPayments.view.LinkPostTxnActivity.checkAndRedirect.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(20000L, 1000L);
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    ActivityLinkPostTxnBinding activityLinkPostTxnBinding = LinkPostTxnActivity.this.binding;
                    ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = null;
                    if (activityLinkPostTxnBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLinkPostTxnBinding = null;
                    }
                    LottieAnimationView redirectionWaitingProgressBar = activityLinkPostTxnBinding.redirectionWaitingProgressBar;
                    Intrinsics.checkNotNullExpressionValue(redirectionWaitingProgressBar, "redirectionWaitingProgressBar");
                    ExtensionsKt.stopLoaderAnimation(redirectionWaitingProgressBar);
                    ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = LinkPostTxnActivity.this.binding;
                    if (activityLinkPostTxnBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLinkPostTxnBinding3 = null;
                    }
                    activityLinkPostTxnBinding3.redirectionWaitingLayout.setVisibility(8);
                    ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = LinkPostTxnActivity.this.binding;
                    if (activityLinkPostTxnBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLinkPostTxnBinding4 = null;
                    }
                    activityLinkPostTxnBinding4.redirectionTextView.setVisibility(8);
                    ActivityLinkPostTxnBinding activityLinkPostTxnBinding5 = LinkPostTxnActivity.this.binding;
                    if (activityLinkPostTxnBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityLinkPostTxnBinding2 = activityLinkPostTxnBinding5;
                    }
                    activityLinkPostTxnBinding2.redirectionWaitingProgressBar.setVisibility(8);
                    if (PaytmSDK.getCallbackListener() != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString(SDKConstants.RESPONSE, payResponse);
                        PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
                        PayUtility.killBroadcast(LinkPostTxnActivity.this.getActivity());
                    }
                }

                @Override // android.os.CountDownTimer
                public void onTick(long millisUntilFinished) {
                    String str = "Redirecting you in <b>" + String.valueOf(TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished)) + " seconds</b>";
                    ActivityLinkPostTxnBinding activityLinkPostTxnBinding = LinkPostTxnActivity.this.binding;
                    if (activityLinkPostTxnBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLinkPostTxnBinding = null;
                    }
                    activityLinkPostTxnBinding.redirectionTextView.setText(Html.fromHtml(str));
                }
            };
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding = this.binding;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = null;
            if (activityLinkPostTxnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding = null;
            }
            activityLinkPostTxnBinding.tvShare.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.linkPayments.view.HicDZW
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LinkPostTxnActivity.checkAndRedirect$lambda$14(jSONObject, payResponse, this, view);
                }
            });
            CountDownTimer countDownTimer = this.timer;
            if (countDownTimer != null) {
                countDownTimer.start();
            }
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
            if (activityLinkPostTxnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding3 = null;
            }
            activityLinkPostTxnBinding3.redirectionWaitingLayout.setVisibility(0);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = this.binding;
            if (activityLinkPostTxnBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding4 = null;
            }
            activityLinkPostTxnBinding4.redirectionTextView.setVisibility(0);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding5 = this.binding;
            if (activityLinkPostTxnBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding5 = null;
            }
            activityLinkPostTxnBinding5.redirectionWaitingProgressBar.setVisibility(0);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding6 = this.binding;
            if (activityLinkPostTxnBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding2 = activityLinkPostTxnBinding6;
            }
            LottieAnimationView redirectionWaitingProgressBar = activityLinkPostTxnBinding2.redirectionWaitingProgressBar;
            Intrinsics.checkNotNullExpressionValue(redirectionWaitingProgressBar, "redirectionWaitingProgressBar");
            ExtensionsKt.startLoaderAnimation(redirectionWaitingProgressBar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndRedirect$lambda$14(JSONObject jSONObject, String str, LinkPostTxnActivity linkPostTxnActivity, View view) {
        if (!jSONObject.has(SDKConstants.KEY_REDIRECTION_SUCCESS) && !jSONObject.has(SDKConstants.KEY_REDIRECTION_FAILURE) && !jSONObject.has(SDKConstants.KEY_REDIRECTION_PENDING)) {
            linkPostTxnActivity.onBackPressed();
            return;
        }
        if (PaytmSDK.getCallbackListener() != null) {
            Bundle bundle = new Bundle();
            bundle.putString(SDKConstants.RESPONSE, str);
            CountDownTimer countDownTimer = linkPostTxnActivity.timer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
            PayUtility.killBroadcast(linkPostTxnActivity.getActivity());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copyClickHandler$lambda$3(LinkPostTxnActivity linkPostTxnActivity, View view) {
        P2MPostPaymentDataModel data = linkPostTxnActivity.getData();
        SDKUtility.copyToClipBoard(linkPostTxnActivity, data != null ? data.getOrderID() : null);
        P2MPostPaymentDataModel data2 = linkPostTxnActivity.getData();
        String orderID = data2 != null ? data2.getOrderID() : null;
        if (orderID == null || orderID.length() == 0) {
            ExtensionsKt.showToast(linkPostTxnActivity, linkPostTxnActivity.getString(R.string.pg_transaction_id_copied));
        } else {
            ExtensionsKt.showToast(linkPostTxnActivity, linkPostTxnActivity.getString(R.string.pg_order_id_copied));
        }
    }

    private final void handleAppEvokeFlow() {
        P2MPostPaymentDataModel data = getData();
        if (data == null || !data.isFromAppEvoke()) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.linkPayments.view.NUIvmoc
            @Override // java.lang.Runnable
            public final void run() {
                LinkPostTxnActivity.handleAppEvokeFlow$lambda$19(this.njNibPNp);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAppEvokeFlow$lambda$19(LinkPostTxnActivity linkPostTxnActivity) {
        linkPostTxnActivity.setResult(-1, new Intent());
        linkPostTxnActivity.finish();
    }

    private final void initAmountView(String amount) {
        ExtensionsKt.runIfTextNotNullAndEmpty(amount, new Function1() { // from class: net.one97.paytm.nativesdk.linkPayments.view.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkPostTxnActivity.initAmountView$lambda$10(this.njNibPNp, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initAmountView$lambda$10(LinkPostTxnActivity linkPostTxnActivity, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String amount = AmountFormatUtils.formatAmount(it2);
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding = null;
        if (StringsKt.contains$default((CharSequence) amount, (CharSequence) ".", false, 2, (Object) null)) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) amount, ".", 0, false, 6, (Object) null);
            String strSubstring = amount.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = amount.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = linkPostTxnActivity.binding;
            if (activityLinkPostTxnBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding2 = null;
            }
            activityLinkPostTxnBinding2.tvTxnAmount.setText(linkPostTxnActivity.getString(R.string.pg_nativesdk_amount, strSubstring));
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = linkPostTxnActivity.binding;
            if (activityLinkPostTxnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding = activityLinkPostTxnBinding3;
            }
            TextView textView = activityLinkPostTxnBinding.tvTxnAmountFraction;
            if (textView != null) {
                ExtensionsKt.safeAssign(textView, strSubstring2);
            }
        } else {
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = linkPostTxnActivity.binding;
            if (activityLinkPostTxnBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding = activityLinkPostTxnBinding4;
            }
            activityLinkPostTxnBinding.tvTxnAmount.setText(linkPostTxnActivity.getString(R.string.pg_nativesdk_amount, amount));
        }
        return Unit.INSTANCE;
    }

    private final void initClickListeners() {
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding = this.binding;
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = null;
        if (activityLinkPostTxnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLinkPostTxnBinding = null;
        }
        activityLinkPostTxnBinding.ivBack.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.linkPayments.view.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onBackPressed();
            }
        });
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
        if (activityLinkPostTxnBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLinkPostTxnBinding3 = null;
        }
        TextView textView = activityLinkPostTxnBinding3.tvCopyTxnId;
        if (textView != null) {
            textView.setOnClickListener(this.copyClickHandler);
        }
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = this.binding;
        if (activityLinkPostTxnBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLinkPostTxnBinding4 = null;
        }
        TextView textView2 = activityLinkPostTxnBinding4.tvCopyFp;
        if (textView2 != null) {
            textView2.setOnClickListener(this.copyClickHandler);
        }
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding5 = this.binding;
        if (activityLinkPostTxnBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLinkPostTxnBinding2 = activityLinkPostTxnBinding5;
        }
        activityLinkPostTxnBinding2.tvShare.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.linkPayments.view.VI3TfJlk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onBackPressed();
            }
        });
    }

    private final void initCommentView(String comment) {
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding = null;
        if (comment != null && !StringsKt.isBlank(comment)) {
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = this.binding;
            if (activityLinkPostTxnBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding = activityLinkPostTxnBinding2;
            }
            ExtensionsKt.safeAssign(activityLinkPostTxnBinding.tvComment, getString(R.string.pg_double_quoted_string, comment));
            return;
        }
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
        if (activityLinkPostTxnBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLinkPostTxnBinding = activityLinkPostTxnBinding3;
        }
        TextView tvComment = activityLinkPostTxnBinding.tvComment;
        Intrinsics.checkNotNullExpressionValue(tvComment, "tvComment");
        ExtensionsKt.gone(tvComment);
    }

    private final void initEmiOrPcfView() {
        String emiMessage;
        P2MPostPaymentDataModel data = getData();
        if (data != null) {
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding = null;
            if (data.isEmi() && (emiMessage = data.getEmiMessage()) != null && emiMessage.length() != 0) {
                ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = this.binding;
                if (activityLinkPostTxnBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityLinkPostTxnBinding = activityLinkPostTxnBinding2;
                }
                TextView textView = activityLinkPostTxnBinding.tvPcf;
                if (textView != null) {
                    ExtensionsKt.safeAssign(textView, data.getEmiMessage());
                    return;
                }
                return;
            }
            if (!data.isPcf() || data.getPcfAmount() <= 0.0d) {
                return;
            }
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
            if (activityLinkPostTxnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding = activityLinkPostTxnBinding3;
            }
            TextView textView2 = activityLinkPostTxnBinding.tvPcf;
            if (textView2 != null) {
                ExtensionsKt.safeAssign(textView2, getString(R.string.pg_wallet_post_txn_convenience_fee_msg, String.valueOf(data.getPcfAmount())));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initFailureCard() {
        P2MPostPaymentDataModel data = getData();
        if (data != null) {
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding = this.binding;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = null;
            if (activityLinkPostTxnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding = null;
            }
            TextView textView = activityLinkPostTxnBinding.tvComment;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
            if (activityLinkPostTxnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding3 = null;
            }
            LottieAnimationView lottieAnimationView = activityLinkPostTxnBinding3.lavSuccess;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = this.binding;
            if (activityLinkPostTxnBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding4 = null;
            }
            LinearLayout linearLayout = activityLinkPostTxnBinding4.llP2mOrderId;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding5 = this.binding;
            if (activityLinkPostTxnBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding5 = null;
            }
            View view = activityLinkPostTxnBinding5.cardBottom2;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding6 = this.binding;
            if (activityLinkPostTxnBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding6 = null;
            }
            ExtensionsKt.hideViews(textView, lottieAnimationView, linearLayout, view, activityLinkPostTxnBinding6.tvRepeatPayment);
            onTxnStatusReceived();
            initMerchantProfile();
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding7 = this.binding;
            if (activityLinkPostTxnBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding7 = null;
            }
            TextView textView2 = activityLinkPostTxnBinding7.tvTxnStatus;
            if (textView2 != null) {
                ExtensionsKt.safeAssign(textView2, getString(R.string.pg_payment_failure));
            }
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding8 = this.binding;
            if (activityLinkPostTxnBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding8 = null;
            }
            TextView textView3 = activityLinkPostTxnBinding8.tvTxnDate;
            if (textView3 != null) {
                P2MTxnInfo txnInfo = data.getTxnInfo();
                ExtensionsKt.safeAssign(textView3, txnInfo != null ? txnInfo.getFormattedTxnDate() : null);
            }
            initOrderIdLayout();
            P2MTxnInfo txnInfo2 = data.getTxnInfo();
            String errorMsg = txnInfo2 != null ? txnInfo2.getErrorMsg() : null;
            String string = getString(R.string.pg_msg_post_payment_failed_msg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            initStatusMsg(errorMsg, string);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding9 = this.binding;
            if (activityLinkPostTxnBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding9 = null;
            }
            AppCompatImageView appCompatImageView = activityLinkPostTxnBinding9.ivStatus;
            if (appCompatImageView != null) {
                ExtensionsKt.visible(appCompatImageView);
            }
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding10 = this.binding;
            if (activityLinkPostTxnBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding10 = null;
            }
            activityLinkPostTxnBinding10.ivStatus.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getActivity(), R.drawable.failed_themed));
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding11 = this.binding;
            if (activityLinkPostTxnBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding11 = null;
            }
            TextView tvTxnDate = activityLinkPostTxnBinding11.tvTxnDate;
            Intrinsics.checkNotNullExpressionValue(tvTxnDate, "tvTxnDate");
            ViewKeyboardUtils.setMargins(tvTxnDate, 0, ViewKeyboardUtils.dpToPixel(4, getActivity()), 0, 0);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding12 = this.binding;
            if (activityLinkPostTxnBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding12 = null;
            }
            View view2 = activityLinkPostTxnBinding12.cardBottom1;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding13 = this.binding;
            if (activityLinkPostTxnBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding2 = activityLinkPostTxnBinding13;
            }
            TextView tvFailedComment = activityLinkPostTxnBinding2.tvFailedComment;
            Intrinsics.checkNotNullExpressionValue(tvFailedComment, "tvFailedComment");
            ExtensionsKt.visible(tvFailedComment);
            String payResponse = data.getPayResponse();
            if (payResponse == null) {
                payResponse = "";
            }
            checkAndRedirect(payResponse);
        }
    }

    private final void initLogoOrInitials(ImageView logoView, TextView initialsView, String logoUrl, String name) {
        if (logoUrl != null && logoUrl.length() != 0) {
            if (initialsView != null) {
                ExtensionsKt.gone(initialsView);
            }
            if (logoView != null) {
                ExtensionsKt.visible(logoView);
            }
            if (logoView != null) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), logoUrl, null, 2, null), logoView, null, 2, null);
                return;
            }
            return;
        }
        String nameInitials = SDKUtility.getNameInitials(name);
        Intrinsics.checkNotNullExpressionValue(nameInitials, "getNameInitials(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = nameInitials.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (upperCase.length() > 0) {
            if (initialsView != null) {
                initialsView.setText(upperCase);
            }
            if (initialsView != null) {
                ExtensionsKt.visible(initialsView);
            }
            if (logoView != null) {
                ExtensionsKt.gone(logoView);
            }
        }
    }

    private final void initMerchantProfile() {
        P2MPostPaymentDataModel data = getData();
        if (data != null) {
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding = this.binding;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = null;
            if (activityLinkPostTxnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding = null;
            }
            AppCompatImageView appCompatImageView = activityLinkPostTxnBinding.ivProfile;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
            if (activityLinkPostTxnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding3 = null;
            }
            AppCompatTextView appCompatTextView = activityLinkPostTxnBinding3.tvContactInitial;
            String merchantLogoUrl = MerchantBL.getMerchantInstance().getMerchantLogoUrl();
            P2MPostPaymentDataModel data2 = getData();
            initLogoOrInitials(appCompatImageView, appCompatTextView, merchantLogoUrl, data2 != null ? data2.getMerchantDisplayName() : null);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = this.binding;
            if (activityLinkPostTxnBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding4 = null;
            }
            TextView textView = activityLinkPostTxnBinding4.tvMerchantName;
            if (textView != null) {
                String merchantDisplayName = data.getMerchantDisplayName();
                if (merchantDisplayName == null) {
                    merchantDisplayName = "";
                }
                ExtensionsKt.safeAssign(textView, merchantDisplayName);
            }
            initAmountView(data.getTxnAmount());
            String verifiedName = data.getVerifiedName();
            if (verifiedName != null && verifiedName.length() != 0) {
                ActivityLinkPostTxnBinding activityLinkPostTxnBinding5 = this.binding;
                if (activityLinkPostTxnBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityLinkPostTxnBinding2 = activityLinkPostTxnBinding5;
                }
                ExtensionsKt.safeAssign(activityLinkPostTxnBinding2.tvVerifiedName, getString(R.string.pg_p2m_verified_name, data.getVerifiedName()));
                return;
            }
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding6 = this.binding;
            if (activityLinkPostTxnBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding2 = activityLinkPostTxnBinding6;
            }
            TextView tvVerifiedName = activityLinkPostTxnBinding2.tvVerifiedName;
            Intrinsics.checkNotNullExpressionValue(tvVerifiedName, "tvVerifiedName");
            ExtensionsKt.gone(tvVerifiedName);
        }
    }

    private final void initObservers() {
        LinkPostViewModel linkPostViewModel = this.viewModel;
        if (linkPostViewModel != null) {
            linkPostViewModel.getPlaySuccess().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.linkPayments.view.GU39Hcg
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.playPaySuccessSound();
                }
            });
            linkPostViewModel.getOnTxnFailed().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.linkPayments.view.JQAVH
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.initFailureCard();
                }
            });
            linkPostViewModel.getOnTxnSuccess().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.linkPayments.view.Lx1jI
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.initSuccessCard();
                }
            });
            linkPostViewModel.getOnTxnProcessing().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.linkPayments.view.Bv3FS
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.initPendingCard();
                }
            });
            linkPostViewModel.getOnTxnPending().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.linkPayments.view.VVpVRy
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.initPendingCard();
                }
            });
        }
    }

    private final void initOrderIdLayout() {
        String orderID;
        String str;
        P2MPostPaymentDataModel data = getData();
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding = null;
        String orderID2 = data != null ? data.getOrderID() : null;
        if (orderID2 == null || orderID2.length() == 0) {
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = this.binding;
            if (activityLinkPostTxnBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding = activityLinkPostTxnBinding2;
            }
            LinearLayout linearLayout = activityLinkPostTxnBinding.lytOrderIdFp;
            if (linearLayout != null) {
                ExtensionsKt.gone(linearLayout);
                return;
            }
            return;
        }
        P2MPostPaymentDataModel data2 = getData();
        if (data2 == null || (orderID = data2.getOrderID()) == null) {
            orderID = "";
        }
        if (orderID.length() > 8) {
            String string = getString(R.string.pg_native_order_id_text);
            String strSubstring = orderID.substring(0, 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = orderID.substring(8);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            str = string + ": " + strSubstring + " " + strSubstring2;
        } else {
            str = getString(R.string.pg_native_order_id, orderID) + " ";
        }
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
        if (activityLinkPostTxnBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLinkPostTxnBinding3 = null;
        }
        TextView textView = activityLinkPostTxnBinding3.tvOrderIdFp;
        if (textView != null) {
            textView.setText(str);
        }
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = this.binding;
        if (activityLinkPostTxnBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLinkPostTxnBinding = activityLinkPostTxnBinding4;
        }
        LinearLayout linearLayout2 = activityLinkPostTxnBinding.lytOrderIdFp;
        if (linearLayout2 != null) {
            ExtensionsKt.visible(linearLayout2);
        }
    }

    private final void initOrderIdView(String orderId) {
        if (getData() != null) {
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding = null;
            if (orderId == null || StringsKt.isBlank(orderId) || orderId.length() <= 4) {
                ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = this.binding;
                if (activityLinkPostTxnBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityLinkPostTxnBinding = activityLinkPostTxnBinding2;
                }
                LinearLayout llP2mOrderId = activityLinkPostTxnBinding.llP2mOrderId;
                Intrinsics.checkNotNullExpressionValue(llP2mOrderId, "llP2mOrderId");
                ExtensionsKt.gone(llP2mOrderId);
                return;
            }
            String string = getString(R.string.pg_order_id_xx);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strSubstring = orderId.substring(orderId.length() - 5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String str = string + " " + strSubstring;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
            if (activityLinkPostTxnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding3 = null;
            }
            AppCompatTextView appCompatTextView = activityLinkPostTxnBinding3.tvP2mOrderId;
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = this.binding;
            if (activityLinkPostTxnBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding = activityLinkPostTxnBinding4;
            }
            LinearLayout llP2mOrderId2 = activityLinkPostTxnBinding.llP2mOrderId;
            Intrinsics.checkNotNullExpressionValue(llP2mOrderId2, "llP2mOrderId");
            ExtensionsKt.visible(llP2mOrderId2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initPendingCard() {
        P2MPostPaymentDataModel data = getData();
        if (data != null) {
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding = this.binding;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = null;
            if (activityLinkPostTxnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding = null;
            }
            LottieAnimationView lottieAnimationView = activityLinkPostTxnBinding.lavSuccess;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
            if (activityLinkPostTxnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding3 = null;
            }
            TextView textView = activityLinkPostTxnBinding3.tvRepeatPayment;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = this.binding;
            if (activityLinkPostTxnBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding4 = null;
            }
            LinearLayout linearLayout = activityLinkPostTxnBinding4.llP2mOrderId;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding5 = this.binding;
            if (activityLinkPostTxnBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding5 = null;
            }
            ExtensionsKt.hideViews(lottieAnimationView, textView, linearLayout, activityLinkPostTxnBinding5.cardBottom2);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding6 = this.binding;
            if (activityLinkPostTxnBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding6 = null;
            }
            ConstraintLayout constraintLayout = activityLinkPostTxnBinding6.llPrimaryInfo;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding7 = this.binding;
            if (activityLinkPostTxnBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding7 = null;
            }
            LinearLayout linearLayout2 = activityLinkPostTxnBinding7.llSecondaryInfo;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding8 = this.binding;
            if (activityLinkPostTxnBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding8 = null;
            }
            ExtensionsKt.showViews(constraintLayout, linearLayout2, activityLinkPostTxnBinding8.cardBottom1);
            onTxnStatusReceived();
            initMerchantProfile();
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding9 = this.binding;
            if (activityLinkPostTxnBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding9 = null;
            }
            TextView textView2 = activityLinkPostTxnBinding9.tvTxnStatus;
            if (textView2 != null) {
                ExtensionsKt.safeAssign(textView2, getString(R.string.pg_wallet_payment_under_process));
            }
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding10 = this.binding;
            if (activityLinkPostTxnBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding10 = null;
            }
            TextView textView3 = activityLinkPostTxnBinding10.tvTxnDate;
            if (textView3 != null) {
                P2MTxnInfo txnInfo = data.getTxnInfo();
                ExtensionsKt.safeAssign(textView3, txnInfo != null ? txnInfo.getFormattedTxnDate() : null);
            }
            initOrderIdLayout();
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding11 = this.binding;
            if (activityLinkPostTxnBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding11 = null;
            }
            TextView tvTxnDate = activityLinkPostTxnBinding11.tvTxnDate;
            Intrinsics.checkNotNullExpressionValue(tvTxnDate, "tvTxnDate");
            ViewKeyboardUtils.setMargins(tvTxnDate, 0, ViewKeyboardUtils.dpToPixel(4, getActivity()), 0, 0);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding12 = this.binding;
            if (activityLinkPostTxnBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding12 = null;
            }
            AppCompatImageView appCompatImageView = activityLinkPostTxnBinding12.ivStatus;
            if (appCompatImageView != null) {
                ActivityLinkPostTxnBinding activityLinkPostTxnBinding13 = this.binding;
                if (activityLinkPostTxnBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLinkPostTxnBinding13 = null;
                }
                appCompatImageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(activityLinkPostTxnBinding13.ivStatus.getContext(), R.drawable.pending_themed));
            }
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding14 = this.binding;
            if (activityLinkPostTxnBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding14 = null;
            }
            AppCompatImageView appCompatImageView2 = activityLinkPostTxnBinding14.ivStatus;
            if (appCompatImageView2 != null) {
                ExtensionsKt.visible(appCompatImageView2);
            }
            P2MTxnInfo txnInfo2 = data.getTxnInfo();
            String errorMsg = txnInfo2 != null ? txnInfo2.getErrorMsg() : null;
            String string = getString(R.string.pg_payment_pending_desc_msg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            initStatusMsg(errorMsg, string);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding15 = this.binding;
            if (activityLinkPostTxnBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding2 = activityLinkPostTxnBinding15;
            }
            View view = activityLinkPostTxnBinding2.cardBottom1;
            if (view != null) {
                view.setVisibility(4);
            }
            String payResponse = data.getPayResponse();
            if (payResponse == null) {
                payResponse = "";
            }
            checkAndRedirect(payResponse);
        }
    }

    private final void initStatusMsg(String msg, String fallback) {
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding = null;
        if (msg == null || msg.length() == 0) {
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = this.binding;
            if (activityLinkPostTxnBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding = activityLinkPostTxnBinding2;
            }
            TextView textView = activityLinkPostTxnBinding.tvFailedComment;
            if (textView != null) {
                ExtensionsKt.safeAssign(textView, fallback);
                return;
            }
            return;
        }
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
        if (activityLinkPostTxnBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLinkPostTxnBinding = activityLinkPostTxnBinding3;
        }
        TextView textView2 = activityLinkPostTxnBinding.tvFailedComment;
        if (textView2 != null) {
            ExtensionsKt.safeAssign(textView2, msg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSuccessCard() {
        P2MPostPaymentDataModel data = getData();
        if (data != null) {
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding = this.binding;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = null;
            if (activityLinkPostTxnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding = null;
            }
            ConstraintLayout constraintLayout = activityLinkPostTxnBinding.llPrimaryInfo;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
            if (activityLinkPostTxnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding3 = null;
            }
            LinearLayout linearLayout = activityLinkPostTxnBinding3.llSecondaryInfo;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = this.binding;
            if (activityLinkPostTxnBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding4 = null;
            }
            LottieAnimationView lottieAnimationView = activityLinkPostTxnBinding4.lavSuccess;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding5 = this.binding;
            if (activityLinkPostTxnBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding5 = null;
            }
            View view = activityLinkPostTxnBinding5.cardBottom2;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding6 = this.binding;
            if (activityLinkPostTxnBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding6 = null;
            }
            ExtensionsKt.showViews(constraintLayout, linearLayout, lottieAnimationView, view, activityLinkPostTxnBinding6.cardBottom1);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding7 = this.binding;
            if (activityLinkPostTxnBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding7 = null;
            }
            AppCompatImageView appCompatImageView = activityLinkPostTxnBinding7.ivStatus;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding8 = this.binding;
            if (activityLinkPostTxnBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding8 = null;
            }
            TextView textView = activityLinkPostTxnBinding8.tvFailedComment;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding9 = this.binding;
            if (activityLinkPostTxnBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding9 = null;
            }
            ExtensionsKt.hideViews(appCompatImageView, textView, activityLinkPostTxnBinding9.tvTryAgain);
            onTxnStatusReceived();
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding10 = this.binding;
            if (activityLinkPostTxnBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding10 = null;
            }
            RelativeLayout relativeLayout = activityLinkPostTxnBinding10.statusCard;
            if (relativeLayout != null) {
                ActivityLinkPostTxnBinding activityLinkPostTxnBinding11 = this.binding;
                if (activityLinkPostTxnBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLinkPostTxnBinding11 = null;
                }
                Context context = activityLinkPostTxnBinding11.statusCard.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                relativeLayout.setBackgroundColor(SafeColors.color(context, Kc.AAnYcst.backgroundPrimaryWeak, R.color.pg_background_primary_weak));
            }
            initMerchantProfile();
            initCommentView(data.getComment());
            initEmiOrPcfView();
            initOrderIdLayout();
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding12 = this.binding;
            if (activityLinkPostTxnBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding12 = null;
            }
            TextView tvTxnStatus = activityLinkPostTxnBinding12.tvTxnStatus;
            Intrinsics.checkNotNullExpressionValue(tvTxnStatus, "tvTxnStatus");
            ExtensionsKt.gone(tvTxnStatus);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding13 = this.binding;
            if (activityLinkPostTxnBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding13 = null;
            }
            TextView textView2 = activityLinkPostTxnBinding13.tvTxnDate;
            if (textView2 != null) {
                P2MTxnInfo txnInfo = data.getTxnInfo();
                ExtensionsKt.safeAssign(textView2, txnInfo != null ? txnInfo.getFormattedTxnDate() : null);
            }
            initOrderIdView(data.getOrderID());
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding14 = this.binding;
            if (activityLinkPostTxnBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding2 = activityLinkPostTxnBinding14;
            }
            LottieAnimationView lottieAnimationView2 = activityLinkPostTxnBinding2.lavSuccess;
            if (lottieAnimationView2 != null) {
                ExtensionsKt.initAnimation(lottieAnimationView2);
            }
            String payResponse = data.getPayResponse();
            if (payResponse == null) {
                payResponse = "";
            }
            checkAndRedirect(payResponse);
        }
    }

    private final void initViewModel(Intent intent) {
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        LinkPostViewModel linkPostViewModel = (LinkPostViewModel) new KpPYc30(this, new ViewModelFactory(application, NativeSDKRepository.INSTANCE.getInstance())).eszJ2B0a(LinkPostViewModel.class);
        this.viewModel = linkPostViewModel;
        if (linkPostViewModel != null) {
            linkPostViewModel.initData(intent);
        }
    }

    private final void onTxnStatusReceived() {
        SingleLiveEvent<Integer> onTxnProcessing;
        LinkPostViewModel linkPostViewModel = this.viewModel;
        if (linkPostViewModel != null && (onTxnProcessing = linkPostViewModel.getOnTxnProcessing()) != null) {
            onTxnProcessing.removeObservers(this);
        }
        handleAppEvokeFlow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playPaySuccessSound() {
        LinkPostViewModel linkPostViewModel = this.viewModel;
        if (linkPostViewModel == null || !linkPostViewModel.getShouldPlaySound()) {
            return;
        }
        SDKUtility.playSuccessSound(this);
        LinkPostViewModel linkPostViewModel2 = this.viewModel;
        if (linkPostViewModel2 != null) {
            linkPostViewModel2.setShouldPlaySound(false);
        }
    }

    private final void showClockLoader() {
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding = this.binding;
        if (activityLinkPostTxnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLinkPostTxnBinding = null;
        }
        TextView textView = activityLinkPostTxnBinding.tvFailedComment;
        if (textView != null) {
            ExtensionsKt.safeAssign(textView, getString(R.string.pg_wallet_p2m_processing_payment_description));
        }
    }

    public final P2MPostPaymentDataModel getData() {
        LinkPostViewModel linkPostViewModel = this.viewModel;
        if (linkPostViewModel != null) {
            return linkPostViewModel.getModel();
        }
        return null;
    }

    public final String getHomeApplink() {
        return this.homeApplink;
    }

    public final CountDownTimer getTimer() {
        return this.timer;
    }

    public final P2MTxnInfo getTxnInfo() {
        P2MPostPaymentDataModel data = getData();
        if (data != null) {
            return data.getTxnInfo();
        }
        return null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().openScreenViaDeeplink(getActivity(), this.homeApplink);
            PaytmSDK.getCallbackListener().onTransactionResponse(null);
        }
        PayUtility.killBroadcast(this);
        finish();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLinkPostTxnBinding activityLinkPostTxnBindingInflate = ActivityLinkPostTxnBinding.inflate(getLayoutInflater());
        this.binding = activityLinkPostTxnBindingInflate;
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding = null;
        if (activityLinkPostTxnBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLinkPostTxnBindingInflate = null;
        }
        setContentView(activityLinkPostTxnBindingInflate.getRoot());
        SdkThemeUtils.applyStatusBar(this);
        INSTANCE.paintWindowBackground$nativesdk_release(this);
        ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = this.binding;
        if (activityLinkPostTxnBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLinkPostTxnBinding = activityLinkPostTxnBinding2;
        }
        ViewKeyboardUtils.setPaytmHeaderLogo(activityLinkPostTxnBinding.paytmLogo);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.uTIfLNK0();
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNull(intent);
        initViewModel(intent);
        initObservers();
        initClickListeners();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding = this.binding;
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding2 = null;
            if (activityLinkPostTxnBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding = null;
            }
            LottieAnimationView redirectionWaitingProgressBar = activityLinkPostTxnBinding.redirectionWaitingProgressBar;
            Intrinsics.checkNotNullExpressionValue(redirectionWaitingProgressBar, "redirectionWaitingProgressBar");
            ExtensionsKt.stopLoaderAnimation(redirectionWaitingProgressBar);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding3 = this.binding;
            if (activityLinkPostTxnBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding3 = null;
            }
            activityLinkPostTxnBinding3.redirectionWaitingLayout.setVisibility(8);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding4 = this.binding;
            if (activityLinkPostTxnBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLinkPostTxnBinding4 = null;
            }
            activityLinkPostTxnBinding4.redirectionTextView.setVisibility(8);
            ActivityLinkPostTxnBinding activityLinkPostTxnBinding5 = this.binding;
            if (activityLinkPostTxnBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLinkPostTxnBinding2 = activityLinkPostTxnBinding5;
            }
            activityLinkPostTxnBinding2.redirectionWaitingProgressBar.setVisibility(8);
        }
    }

    public final void setTimer(CountDownTimer countDownTimer) {
        this.timer = countDownTimer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkPostTxnActivity getActivity() {
        return this;
    }
}
