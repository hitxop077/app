package net.one97.paytm.nativesdk.transcation;

import Tm.Ulw.WLAGPlVMjw;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.VolleyError;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pairip.VMRunner;
import easypay.listeners.AppCallbacks;
import easypay.listeners.AssistBuilderCallBack;
import easypay.manager.AssistMerchantDetails;
import easypay.manager.Constants;
import easypay.manager.PaytmAssist;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.GAEventUtils;
import net.one97.paytm.nativesdk.Utils.LastUsedPaymodeHelper;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NativeOtpHelper;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SharedPreferenceWrapper;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor;
import net.one97.paytm.nativesdk.common.theme.AssistDarkModeSync;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.BaseActivity;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.databinding.ActivityNativePaymentBinding;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.BankForm;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.DisplayFields;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.RiskContent;
import net.one97.paytm.nativesdk.transcation.model.Body;
import net.one97.paytm.nativesdk.transcation.model.OtpApiResponse;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.paytm.nativesdk.transcation.viewmodel.NativePlusPayViewModel;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u008d\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u008d\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010=\u001a\u00020>H\u0014J\u0012\u0010?\u001a\u00020>2\b\u0010@\u001a\u0004\u0018\u00010AH\u0014J\u0010\u0010B\u001a\u00020>2\u0006\u0010C\u001a\u00020AH\u0014J\b\u0010D\u001a\u00020>H\u0002J\u0010\u0010E\u001a\u00020\u00122\u0006\u0010F\u001a\u00020*H\u0002J\u0010\u0010G\u001a\u00020>2\u0006\u0010H\u001a\u00020\u0007H\u0002J\u0010\u0010I\u001a\u00020>2\u0006\u0010J\u001a\u00020KH\u0002J\b\u0010L\u001a\u00020>H\u0014J\b\u0010M\u001a\u00020>H\u0014J\b\u0010N\u001a\u00020>H\u0002J\b\u0010O\u001a\u00020>H\u0002J\u0010\u0010P\u001a\u00020>2\u0006\u00109\u001a\u00020*H\u0002J\u0010\u0010Q\u001a\u00020>2\u0006\u0010R\u001a\u00020SH\u0002J\b\u0010T\u001a\u00020>H\u0002J\b\u0010U\u001a\u00020>H\u0002J\b\u0010V\u001a\u00020>H\u0002J\b\u0010W\u001a\u00020\u0012H\u0002J\b\u0010X\u001a\u00020>H\u0002J\u0012\u0010Y\u001a\u00020>2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0016J\u0010\u0010\\\u001a\u00020>2\u0006\u00108\u001a\u00020*H\u0002J$\u0010]\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120^j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012`_H\u0002J\b\u0010`\u001a\u00020>H\u0002J\b\u0010a\u001a\u00020>H\u0002J\b\u0010b\u001a\u00020>H\u0002J\u0010\u0010c\u001a\u00020\u00122\u0006\u0010d\u001a\u00020\u0007H\u0002J\b\u0010\u0011\u001a\u00020>H\u0002J\b\u0010e\u001a\u00020>H\u0002J\b\u0010f\u001a\u00020>H\u0002J\b\u0010g\u001a\u00020>H\u0002J\b\u0010h\u001a\u00020>H\u0016J\b\u0010i\u001a\u00020>H\u0014J\u0012\u0010j\u001a\u00020>2\b\u0010k\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010l\u001a\u00020>H\u0002J\u0012\u0010m\u001a\u00020>2\b\u0010n\u001a\u0004\u0018\u00010oH\u0002J\b\u0010p\u001a\u00020>H\u0002J\b\u0010q\u001a\u00020>H\u0002J\b\u0010r\u001a\u00020>H\u0002J\u0012\u0010s\u001a\u00020>2\b\u0010t\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010u\u001a\u00020>H\u0002J\u0010\u0010v\u001a\u00020>2\u0006\u0010t\u001a\u00020\u0007H\u0002J\b\u0010w\u001a\u00020>H\u0002J\u0010\u0010x\u001a\u00020>2\u0006\u0010y\u001a\u00020\u0007H\u0002J\u0012\u0010z\u001a\u00020>2\b\u0010{\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010|\u001a\u00020\u0007H\u0016J\b\u0010}\u001a\u00020>H\u0002J\u0018\u0010~\u001a\u00020>2\u0006\u0010R\u001a\u00020S2\u0006\u0010\u007f\u001a\u00020\u0007H\u0002J(\u0010\u0080\u0001\u001a\u00020>2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u00012\b\u0010y\u001a\u0004\u0018\u00010\u00072\u0007\u0010\u0083\u0001\u001a\u00020\u0012H\u0016J\u0014\u0010\u0084\u0001\u001a\u00020>2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010AH\u0016J\t\u0010\u0086\u0001\u001a\u00020>H\u0016J\t\u0010\u0087\u0001\u001a\u00020>H\u0016J\t\u0010\u0088\u0001\u001a\u00020>H\u0002J\t\u0010\u0089\u0001\u001a\u00020>H\u0002J\u0014\u0010\u008a\u0001\u001a\u00020\u00122\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0007H\u0002J\t\u0010\u008c\u0001\u001a\u00020\u0012H\u0016R\u001a\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008e\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/NativePlusPayActivity;", "Lnet/one97/paytm/nativesdk/common/view/activity/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/nativesdk/common/listeners/PayFragmentInteractor;", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "TAG$1", "Ljava/lang/String;", SDKConstants.EXTRA_PROCESSTRANSACTION_INFO, "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;", "mViewModel", "Lnet/one97/paytm/nativesdk/transcation/viewmodel/NativePlusPayViewModel;", "mAlertDialog", "Landroid/app/AlertDialog;", SDKConstants.INTENT_ACTION_DISABLE_UI_INTERATION, "", "assistParams", "Lnet/one97/paytm/nativesdk/paymethods/model/PaytmAssistParams;", SDKConstants.KEY_PAYMODE, "otpHelper", "Lnet/one97/paytm/nativesdk/Utils/NativeOtpHelper;", "getOtpHelper", "()Lnet/one97/paytm/nativesdk/Utils/NativeOtpHelper;", "setOtpHelper", "(Lnet/one97/paytm/nativesdk/Utils/NativeOtpHelper;)V", "objectAnimator", "Landroid/animation/ObjectAnimator;", "isOtpAutoFilled", "isOtpAutoSubmitted", "isOtpManuallyFilled", "isOtpPasted", "paymentInstrument", "Lnet/one97/paytm/nativesdk/transcation/PaymentInstrument;", "timer", "Landroid/os/CountDownTimer;", SDKConstants.KEY_ISSUER_BANK, Constants.EXTRA_BANK_SCHEME, "cardType", "otpLength", "", "getOtpLength", "()I", "setOtpLength", "(I)V", "amount", "", "getAmount", "()Ljava/lang/Double;", "setAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "binding", "Lnet/one97/paytm/nativesdk/databinding/ActivityNativePaymentBinding;", "resendOtpCount", "incorrectOtpCount", "isOtpManuallyEntered", SDKConstants.KEY_GTM_AUTO_SUBMIT_NATIVE_OTP_TIMER, "", "screenRecordingCheck", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "initOtpHelper", "isAutoSubmitAllowedForCustomerId", "percentage", "setOtpTimerText", PaytmDbTables$EventLogColumns.COLUMN_TIME, "blinkAnimation", "tvTapToPause", "Landroid/widget/TextView;", "onStop", "onStart", "addResendObserable", "addSubmitObservable", "sendGAForIncorrectOtp", "postDataOnCallBack", "otpApiResponse", "Lnet/one97/paytm/nativesdk/transcation/model/OtpApiResponse;", "putLastUsedPaymodeInPref", "addCancelObserable", "initUI", "shouldShowAutoSubmit", "setFieldsVisibility", "onClick", "v", "Landroid/view/View;", "sendGAForResendButton", "getTapToPauseCustomerIDHashmap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "payButtonPerformClick", "submitOtp", "showOtpValidationError", "isValidOtp", "otp", SDKConstants.INTENT_ACTION_ENABLE_UI_INTERATION, "showPaymentLoadingState", "hidePaymentLoadingState", "onBackPressed", "onDestroy", "redirectToPaymentOptions", "resultMsg", "backPressCancelTransaction", "callCloseOrder", "nativeSdkRepository", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "dismissAlertDialog", "enableResendButton", "disableResendButton", "showResendOtpSuccessUi", "msg", "hideResendOtpSuccessUi", "showOtpErrorView", "hideOtpErrorView", "showRetryDialog", "errorMsg", "saveActivityFromFinish", "activityName", "getChildClassName", "payOnBankSite", "openAdvancePaytmEmiStatus", "url", "backToCashierPage", "fragment", "Landroidx/fragment/app/Fragment;", "showErrorDialog", "addPayFragment", ScanNPayPaymentsConstants.KEY_BUNDLE, "onWebPageFinish", "addPageVisibleGAEvent", "showPayOnBankLoader", "hidePayOnBankLoader", "isValidItemPasted", TooltipItemAddressModel.TYPE_ITEM, "shouldKillActivity", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativePlusPayActivity extends BaseActivity implements View.OnClickListener, PayFragmentInteractor {
    private static final String TAG = "NativePlusPayActivity";
    private Double amount;
    private PaytmAssistParams assistParams;
    private long autoSubmitNativeOtpTimer;
    private ActivityNativePaymentBinding binding;
    private String cardScheme;
    private String cardType;
    private boolean disableUiInteraction;
    private int incorrectOtpCount;
    private boolean isOtpAutoFilled;
    private boolean isOtpAutoSubmitted;
    private boolean isOtpManuallyEntered;
    private boolean isOtpManuallyFilled;
    private boolean isOtpPasted;
    private String issuerBank;
    private AlertDialog mAlertDialog;
    private NativePlusPayViewModel mViewModel;
    private ObjectAnimator objectAnimator;
    public NativeOtpHelper otpHelper;
    private PaymentInstrument paymentInstrument;
    private String paymode;
    private ProcessTransactionInfo processTransactionInfo;
    private int resendOtpCount;
    private CountDownTimer timer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: TAG$1, reason: from kotlin metadata */
    private final String TAG = NativePlusPayActivity.class.getSimpleName();
    private int otpLength = 6;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/NativePlusPayActivity$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "paintWindowBackground", "", "activity", "Landroid/app/Activity;", "paintWindowBackground$nativesdk_release", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity$addResendObserable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"net/one97/paytm/nativesdk/transcation/NativePlusPayActivity$addResendObserable$1", "Landroidx/lifecycle/RNKsLmd;", "Lnet/one97/paytm/nativesdk/transcation/model/OtpApiResponse;", "otpResponse", "", "onChanged", "(Lnet/one97/paytm/nativesdk/transcation/model/OtpApiResponse;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C27061 implements RNKsLmd {
        public C27061() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        public void onChanged(OtpApiResponse otpResponse) {
            ResultInfo resultInfo;
            Body body;
            NativePlusPayActivity.this.enableResendButton();
            if (((otpResponse == null || (body = otpResponse.getBody()) == null) ? null : body.getResultInfo()) == null) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "resend_otp", "timeout", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                NativePlusPayActivity nativePlusPayActivity = NativePlusPayActivity.this;
                String string = nativePlusPayActivity.getString(R.string.pg_default_resend_otp_failed_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                nativePlusPayActivity.showOtpErrorView(string);
            } else {
                Body body2 = otpResponse.getBody();
                if (body2 != null && (resultInfo = body2.getResultInfo()) != null) {
                    NativePlusPayActivity nativePlusPayActivity2 = NativePlusPayActivity.this;
                    if (Intrinsics.areEqual("0000", resultInfo.getResultCode()) || Intrinsics.areEqual("S", resultInfo.getResultStatus())) {
                        nativePlusPayActivity2.showResendOtpSuccessUi(resultInfo.getResultMsgRegionalSafe());
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "resend_otp", "success", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                    } else {
                        String resultMsgRegionalSafe = resultInfo.getResultMsgRegionalSafe();
                        if (resultMsgRegionalSafe == null) {
                            resultMsgRegionalSafe = nativePlusPayActivity2.getString(R.string.pg_default_resend_otp_failed_msg);
                            Intrinsics.checkNotNullExpressionValue(resultMsgRegionalSafe, "getString(...)");
                        }
                        nativePlusPayActivity2.showOtpErrorView(resultMsgRegionalSafe);
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "resend_otp", "failed", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                    }
                }
            }
            Handler handler = new Handler(Looper.getMainLooper());
            final NativePlusPayActivity nativePlusPayActivity3 = NativePlusPayActivity.this;
            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    NativePlusPayActivity.access$hideOtpErrorView(nativePlusPayActivity3);
                }
            }, 4000L);
        }
    }

    public static final /* synthetic */ void access$hideOtpErrorView(NativePlusPayActivity nativePlusPayActivity) {
        nativePlusPayActivity.hideOtpErrorView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addCancelObserable() {
        NativePlusPayViewModel nativePlusPayViewModel = this.mViewModel;
        if (nativePlusPayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            nativePlusPayViewModel = null;
        }
        AfGFIA otpCancelResponse = nativePlusPayViewModel.getOtpCancelResponse();
        if (otpCancelResponse != null) {
            otpCancelResponse.observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity.addCancelObserable.1
                @Override // androidx.lifecycle.RNKsLmd
                public void onChanged(OtpApiResponse otpResponse) {
                    ResultInfo resultInfo;
                    Body body;
                    ResultInfo resultInfo2;
                    if ((otpResponse == null || (body = otpResponse.getBody()) == null || (resultInfo2 = body.getResultInfo()) == null) ? false : Intrinsics.areEqual(resultInfo2.getRetry(), Boolean.TRUE)) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "cancel_otp", "retry_true", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                        NativePlusPayActivity nativePlusPayActivity = NativePlusPayActivity.this;
                        Body body2 = otpResponse.getBody();
                        nativePlusPayActivity.redirectToPaymentOptions((body2 == null || (resultInfo = body2.getResultInfo()) == null) ? null : resultInfo.getResultMsgRegionalSafe());
                    } else {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "cancel_otp", "retry_false", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                        NativePlusPayActivity.this.backPressCancelTransaction();
                    }
                    AlertDialog alertDialog = NativePlusPayActivity.this.mAlertDialog;
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addResendObserable() {
        NativePlusPayViewModel nativePlusPayViewModel = this.mViewModel;
        if (nativePlusPayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            nativePlusPayViewModel = null;
        }
        AfGFIA otpResendResponse = nativePlusPayViewModel.getOtpResendResponse();
        if (otpResendResponse != null) {
            otpResendResponse.observe(this, new C27061());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addSubmitObservable() {
        NativePlusPayViewModel nativePlusPayViewModel = this.mViewModel;
        if (nativePlusPayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            nativePlusPayViewModel = null;
        }
        AfGFIA otpSubmitResponse = nativePlusPayViewModel.getOtpSubmitResponse();
        if (otpSubmitResponse != null) {
            otpSubmitResponse.observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity.addSubmitObservable.1
                @Override // androidx.lifecycle.RNKsLmd
                public void onChanged(OtpApiResponse otpResponse) {
                    ResultInfo resultInfo;
                    String gaPaymentMethod;
                    String gaPaymentMethod2;
                    Body body;
                    boolean zIsWalletForReactivation = PaymentModeUtils.isWalletForReactivation(DirectPaymentBL.getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey()));
                    String str = "";
                    if (((otpResponse == null || (body = otpResponse.getBody()) == null) ? null : body.getResultInfo()) == null) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.API_TIME_OUT, "otp_submit_api", "direct_otp_page"));
                        NativePlusPayActivity.this.enableUiInteraction();
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "submit_otp", "timeout", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                        PayUtility.sendPayCompleteGAEvent("", NativePlusPayActivity.this.paymentInstrument);
                        NativePlusPayActivity nativePlusPayActivity = NativePlusPayActivity.this;
                        UILoggerUtils.sendPayCompleteUILoggerEvent(nativePlusPayActivity, "Failed", nativePlusPayActivity.paymentInstrument, "", SDKConstants.API_TIME_OUT);
                        PayUtility.finishSdk(NativePlusPayActivity.this, null, null);
                        AssistMerchantDetails.getInstance().setEventInEventMap(SDKConstants.TRANSACTION_STATUS_INITIALS, "timeout_network_error");
                        return;
                    }
                    Body body2 = otpResponse.getBody();
                    if (body2 == null || (resultInfo = body2.getResultInfo()) == null) {
                        return;
                    }
                    NativePlusPayActivity nativePlusPayActivity2 = NativePlusPayActivity.this;
                    if (Intrinsics.areEqual("0000", resultInfo.getResultCode()) || Intrinsics.areEqual("S", resultInfo.getResultStatus())) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "submit_otp", "success", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                        Body body3 = otpResponse.getBody();
                        if ((body3 != null ? body3.getTxnInfo() : null) != null) {
                            nativePlusPayActivity2.postDataOnCallBack(otpResponse);
                            return;
                        }
                        nativePlusPayActivity2.enableUiInteraction();
                        PayUtility.sendPayCompleteGAEvent("", nativePlusPayActivity2.paymentInstrument);
                        UILoggerUtils.sendPayCompleteUILoggerEvent(nativePlusPayActivity2, "Success", nativePlusPayActivity2.paymentInstrument, "", resultInfo.getResultCode());
                        if (zIsWalletForReactivation) {
                            if (DirectPaymentBL.getInstance().isWalletChecked()) {
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_TNX_SUCCESS, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, nativePlusPayActivity2.paymode, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                            } else if (DirectPaymentBL.getInstance().isWalletReactivationFailed()) {
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_2ND_INS_TNX_SUCCESS, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, nativePlusPayActivity2.paymode, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                            }
                        }
                        PayUtility.finishSdk(nativePlusPayActivity2, null, null);
                        AssistMerchantDetails.getInstance().setEventInEventMap(SDKConstants.TRANSACTION_STATUS_INITIALS, "txnInfoNull");
                        return;
                    }
                    if (Intrinsics.areEqual(resultInfo.getResultCode(), "0001")) {
                        nativePlusPayActivity2.incorrectOtpCount++;
                        nativePlusPayActivity2.sendGAForIncorrectOtp(nativePlusPayActivity2.incorrectOtpCount);
                    }
                    Boolean bankRetry = resultInfo.getBankRetry();
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.areEqual(bankRetry, bool)) {
                        if (nativePlusPayActivity2.paymentInstrument != null) {
                            PaymentInstrument paymentInstrument = nativePlusPayActivity2.paymentInstrument;
                            String strFilterUpiPayMethod = PayUtility.filterUpiPayMethod(paymentInstrument != null ? paymentInstrument.getGaPaymentMethod() : null);
                            String resultMsg = resultInfo.getResultMsg();
                            PaymentInstrument paymentInstrument2 = nativePlusPayActivity2.paymentInstrument;
                            if (paymentInstrument2 == null || (gaPaymentMethod2 = paymentInstrument2.getGaPaymentMethod()) == null) {
                                gaPaymentMethod2 = "";
                            }
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.NATIVESDK_PAY_CLICKED_ERROR, strFilterUpiPayMethod, resultMsg, SDKConstants.GA_NATIVE_PLUS, "Failed", "", "", UpiUtils.getUpiSubPaymentType(gaPaymentMethod2)));
                            AssistMerchantDetails.getInstance().setEventInEventMap(SDKConstants.TRANSACTION_STATUS_INITIALS, "bankRetry_" + resultInfo.getResultMsg());
                        }
                        nativePlusPayActivity2.enableUiInteraction();
                        String resultMsgRegionalSafe = resultInfo.getResultMsgRegionalSafe();
                        nativePlusPayActivity2.showRetryDialog(resultMsgRegionalSafe != null ? resultMsgRegionalSafe : "");
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "submit_otp", "retry_true", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                        return;
                    }
                    if (Intrinsics.areEqual(resultInfo.getRetry(), bool)) {
                        if (nativePlusPayActivity2.paymentInstrument != null) {
                            PaymentInstrument paymentInstrument3 = nativePlusPayActivity2.paymentInstrument;
                            String strFilterUpiPayMethod2 = PayUtility.filterUpiPayMethod(paymentInstrument3 != null ? paymentInstrument3.getGaPaymentMethod() : null);
                            String resultMsg2 = resultInfo.getResultMsg();
                            PaymentInstrument paymentInstrument4 = nativePlusPayActivity2.paymentInstrument;
                            if (paymentInstrument4 != null && (gaPaymentMethod = paymentInstrument4.getGaPaymentMethod()) != null) {
                                str = gaPaymentMethod;
                            }
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.NATIVESDK_PAY_CLICKED_ERROR, strFilterUpiPayMethod2, resultMsg2, SDKConstants.GA_NATIVE_PLUS, "Failed", "", "", UpiUtils.getUpiSubPaymentType(str)));
                            AssistMerchantDetails.getInstance().setEventInEventMap(SDKConstants.TRANSACTION_STATUS_INITIALS, "merchantRetry_" + resultInfo.getResultMsg());
                        }
                        nativePlusPayActivity2.enableUiInteraction();
                        nativePlusPayActivity2.redirectToPaymentOptions(resultInfo.getResultMsgRegionalSafe());
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "submit_otp", "retry_true", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                        return;
                    }
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "submit_otp", "retry_false", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                    Body body4 = otpResponse.getBody();
                    if ((body4 != null ? body4.getTxnInfo() : null) != null) {
                        nativePlusPayActivity2.postDataOnCallBack(otpResponse);
                        return;
                    }
                    nativePlusPayActivity2.enableUiInteraction();
                    PayUtility.sendPayCompleteGAEvent(SDKConstants.GA_PAY_COMPLETE_STATUS_FAILURE, nativePlusPayActivity2.paymentInstrument);
                    UILoggerUtils.sendPayCompleteUILoggerEvent(nativePlusPayActivity2, "Failed", nativePlusPayActivity2.paymentInstrument, "", null);
                    if (zIsWalletForReactivation && DirectPaymentBL.getInstance().isWalletReactivationFailed()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_2ND_INS_TNX_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, nativePlusPayActivity2.paymode, DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                    }
                    PayUtility.finishSdk(nativePlusPayActivity2, null, null);
                    AssistMerchantDetails.getInstance().setEventInEventMap(SDKConstants.TRANSACTION_STATUS_INITIALS, "merchantRetryFail_" + resultInfo.getResultMsg());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void backPressCancelTransaction() {
        NativeSDKRepository companion;
        DirectPaymentBL.getInstance().setBackPressedOnPGPage(true);
        try {
            companion = NativeSDKRepository.INSTANCE.getInstance();
        } catch (IllegalStateException unused) {
            NativeSDKRepository.INSTANCE.init(this, DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk());
            companion = null;
        }
        callCloseOrder(companion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void blinkAnimation(TextView tvTapToPause) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setStartOffset(20L);
        alphaAnimation.setRepeatMode(2);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setRepeatCount(-1);
        tvTapToPause.startAnimation(alphaAnimation);
    }

    private final void callCloseOrder(NativeSDKRepository nativeSdkRepository) {
        if (nativeSdkRepository != null) {
            nativeSdkRepository.notifyServerAboutCloseOrder(this, new OnSuccessListener() { // from class: net.one97.paytm.nativesdk.transcation.HicDZW
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.eszJ2B0a.dismissAlertDialog();
                }
            });
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CLOSE_ORDER, "cancel_payment", "", "", "", "", MerchantBL.getMerchantInstance().getMid(), GAEventUtils.INSTANCE.getGaFlowType()));
    }

    private final void disableResendButton() {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.tvResendOtp.setOnClickListener(null);
        ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
        if (activityNativePaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding3 = null;
        }
        activityNativePaymentBinding3.tvResendOtp.setTextColor(SafeColors.color(this, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong));
        ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
        if (activityNativePaymentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding4 = null;
        }
        activityNativePaymentBinding4.tvResendOtp.setAlpha(0.4f);
        ActivityNativePaymentBinding activityNativePaymentBinding5 = this.binding;
        if (activityNativePaymentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding2 = activityNativePaymentBinding5;
        }
        Editable text = activityNativePaymentBinding2.otpEditText.getText();
        if (text != null) {
            text.clear();
        }
    }

    private final void disableUiInteraction() {
        this.disableUiInteraction = true;
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.disableClickView.setClickable(true);
        showPaymentLoadingState();
        ActivityNativePaymentBinding activityNativePaymentBinding2 = this.binding;
        if (activityNativePaymentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding2 = null;
        }
        activityNativePaymentBinding2.payButton.setOnClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissAlertDialog() {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onBackPressedCancelTransaction();
        }
        Intent intent = new Intent("kill");
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).zDWsfFRp(intent);
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableResendButton() {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.tvResendOtp.setOnClickListener(this);
        ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
        if (activityNativePaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding3 = null;
        }
        activityNativePaymentBinding3.tvResendOtp.setTextColor(SafeColors.color(this, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
        ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
        if (activityNativePaymentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding2 = activityNativePaymentBinding4;
        }
        activityNativePaymentBinding2.tvResendOtp.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableUiInteraction() {
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.disableUiInteraction = false;
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.disableClickView.setClickable(false);
        ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
        if (activityNativePaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding2 = activityNativePaymentBinding3;
        }
        activityNativePaymentBinding2.payButton.setOnClickListener(this);
        hidePaymentLoadingState();
    }

    private final HashMap<String, Boolean> getTapToPauseCustomerIDHashmap() {
        String strSMxPLer = C6.AAnYcst.sMxPLer(SharedPreferenceWrapper.getInstance(), SDKConstants.KEY_TAP_2_PAUSE_HASHMAP, null, false, 4, null);
        HashMap<String, Boolean> map = new HashMap<>();
        Type type = new TypeToken<HashMap<String, Boolean>>() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity$getTapToPauseCustomerIDHashmap$typeHashMap$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return strSMxPLer != null ? (HashMap) new Gson().fromJson(strSMxPLer, type) : map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideOtpErrorView() {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        if (activityNativePaymentBinding.rlResendOtpSuccess != null) {
            ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
            if (activityNativePaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding3 = null;
            }
            if (activityNativePaymentBinding3.tvPaymentAmount != null) {
                ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
                if (activityNativePaymentBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding4 = null;
                }
                if (activityNativePaymentBinding4.llOtpErrorView != null) {
                    ActivityNativePaymentBinding activityNativePaymentBinding5 = this.binding;
                    if (activityNativePaymentBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityNativePaymentBinding5 = null;
                    }
                    activityNativePaymentBinding5.rlResendOtpSuccess.setVisibility(8);
                    ActivityNativePaymentBinding activityNativePaymentBinding6 = this.binding;
                    if (activityNativePaymentBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityNativePaymentBinding6 = null;
                    }
                    activityNativePaymentBinding6.tvPaymentAmount.setVisibility(0);
                    ActivityNativePaymentBinding activityNativePaymentBinding7 = this.binding;
                    if (activityNativePaymentBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityNativePaymentBinding2 = activityNativePaymentBinding7;
                    }
                    activityNativePaymentBinding2.llOtpErrorView.setVisibility(8);
                }
            }
        }
    }

    private final void hidePayOnBankLoader() {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        if (activityNativePaymentBinding.ltvLoading1 != null) {
            ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
            if (activityNativePaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding3 = null;
            }
            LottieAnimationView lottieAnimationView = activityNativePaymentBinding3.ltvLoading1;
            Intrinsics.checkNotNull(lottieAnimationView, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.cancelAnimation();
            ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
            if (activityNativePaymentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding4 = null;
            }
            activityNativePaymentBinding4.ltvLoading1.setVisibility(8);
            ActivityNativePaymentBinding activityNativePaymentBinding5 = this.binding;
            if (activityNativePaymentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityNativePaymentBinding2 = activityNativePaymentBinding5;
            }
            activityNativePaymentBinding2.tvGoToBankWebSite.setVisibility(0);
        }
    }

    private final void hidePaymentLoadingState() {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        if (activityNativePaymentBinding.ltvLoading != null) {
            ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
            if (activityNativePaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding3 = null;
            }
            LottieAnimationView lottieAnimationView = activityNativePaymentBinding3.ltvLoading;
            Intrinsics.checkNotNull(lottieAnimationView, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.cancelAnimation();
            ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
            if (activityNativePaymentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding4 = null;
            }
            activityNativePaymentBinding4.payButton.setBackgroundResource(R.drawable.nativesdk_button_click);
            ActivityNativePaymentBinding activityNativePaymentBinding5 = this.binding;
            if (activityNativePaymentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding5 = null;
            }
            activityNativePaymentBinding5.ltvLoading.setVisibility(8);
            ActivityNativePaymentBinding activityNativePaymentBinding6 = this.binding;
            if (activityNativePaymentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityNativePaymentBinding2 = activityNativePaymentBinding6;
            }
            activityNativePaymentBinding2.tvPaySecurely.setVisibility(0);
        }
    }

    private final void hideResendOtpSuccessUi() {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.rlResendOtpSuccess.setVisibility(8);
        ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
        if (activityNativePaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding3 = null;
        }
        activityNativePaymentBinding3.tvPaymentAmount.setVisibility(0);
        ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
        if (activityNativePaymentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding2 = activityNativePaymentBinding4;
        }
        activityNativePaymentBinding2.llOtpErrorView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    public final void initOtpHelper() {
        PaytmAssist.Builder builder;
        String payType;
        String cardType;
        String bankCode;
        net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body;
        RiskContent riskContent;
        PaymentInstrument paymentInstrument = this.paymentInstrument;
        String eventLinkId = null;
        if (paymentInstrument == null) {
            builder = new PaytmAssist.Builder(this, MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        } else {
            if (TextUtils.isEmpty(paymentInstrument != null ? paymentInstrument.getMid() : null)) {
                builder = new PaytmAssist.Builder(this, MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
            } else {
                PaymentInstrument paymentInstrument2 = this.paymentInstrument;
                String mid = paymentInstrument2 != null ? paymentInstrument2.getMid() : null;
                PaymentInstrument paymentInstrument3 = this.paymentInstrument;
                builder = new PaytmAssist.Builder(this, mid, paymentInstrument3 != null ? paymentInstrument3.getOrderId() : null);
            }
        }
        builder.setNativeEnabled(true);
        builder.setAssistEnabled(false);
        String str = this.paymode;
        if (str == null || !Intrinsics.areEqual(str, BaseViewModel.PaymentType.PPB)) {
            builder.setEnableLogging(true);
        } else {
            builder.setEnableLogging(false);
        }
        builder.setBaseUrl(GTMLoader.getString(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL));
        String str2 = "";
        builder.setClientID(GTMLoader.getString(SDKConstants.GTM_PAY_ASSIST_CLIENT_ID, ""));
        builder.setSecretKey(GTMLoader.getString(SDKConstants.GTM_PAY_ASSIST_SECRET_KEY, ""));
        ProcessTransactionInfo processTransactionInfo = this.processTransactionInfo;
        if (processTransactionInfo != null && (body = processTransactionInfo.getBody()) != null && (riskContent = body.getRiskContent()) != null) {
            eventLinkId = riskContent.getEventLinkId();
        }
        builder.setRiskEventLinkId(eventLinkId);
        builder.setUserId(DirectPaymentBL.getInstance().getCustomerId());
        builder.setCallBackListener(new AssistBuilderCallBack() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity.initOtpHelper.1
            @Override // easypay.listeners.AssistBuilderCallBack
            public void onBuilderStartFailure(String s10, Exception throwable) {
                String mid2;
                String mid3 = MerchantBL.getMerchantInstance().getMid();
                if (NativePlusPayActivity.this.paymentInstrument != null) {
                    PaymentInstrument paymentInstrument4 = NativePlusPayActivity.this.paymentInstrument;
                    mid2 = paymentInstrument4 != null ? paymentInstrument4.getMid() : null;
                } else {
                    mid2 = "";
                }
                SDKUtility.logCrashAndException(C27081.class.getSimpleName(), "MID from MerchantBL:" + mid3 + " and mid from payment instrument:" + mid2, throwable);
            }
        });
        PaytmAssistParams paytmAssistParams = this.assistParams;
        if (paytmAssistParams == null || (payType = paytmAssistParams.getPayType()) == null) {
            payType = "";
        }
        builder.setPayType(payType);
        PaytmAssistParams paytmAssistParams2 = this.assistParams;
        if (paytmAssistParams2 == null || (cardType = paytmAssistParams2.getCardType()) == null) {
            cardType = "";
        }
        builder.setCardScheme(cardType);
        PaytmAssistParams paytmAssistParams3 = this.assistParams;
        if (paytmAssistParams3 != null && (bankCode = paytmAssistParams3.getBankCode()) != null) {
            str2 = bankCode;
        }
        builder.setBankName(str2);
        AssistDarkModeSync.applyFromPaytmSdk();
        builder.build();
        PaytmAssist.setSmsListener(new AppCallbacks() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity.initOtpHelper.2
            @Override // easypay.listeners.AppCallbacks
            public void smsReceivedCallback(String p10, boolean p11) {
                LogUtility.d(NativePlusPayActivity.this.TAG, "received otp is " + p10);
                ActivityNativePaymentBinding activityNativePaymentBinding = NativePlusPayActivity.this.binding;
                ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
                if (activityNativePaymentBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding = null;
                }
                Editable text = activityNativePaymentBinding.otpEditText.getText();
                if ((text == null || text.length() != 0) && !p11) {
                    return;
                }
                NativePlusPayActivity.this.isOtpAutoFilled = true;
                ActivityNativePaymentBinding activityNativePaymentBinding3 = NativePlusPayActivity.this.binding;
                if (activityNativePaymentBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding3 = null;
                }
                activityNativePaymentBinding3.otpEditText.setText(p10);
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.GA_DIRECT_OTP_INPUT_ACTION, "auto_fill", ""));
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_AUTOFILL_SUCCESS, "true");
                AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_AUTOFILL_SUCCESS, "true");
                ActivityNativePaymentBinding activityNativePaymentBinding4 = NativePlusPayActivity.this.binding;
                if (activityNativePaymentBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding4 = null;
                }
                activityNativePaymentBinding4.tvSubmitOtpTime.setText("");
                final String string = NativePlusPayActivity.this.getString(qu.N1vNRFSd.submit_time);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (NativePlusPayActivity.this.shouldShowAutoSubmit()) {
                    ActivityNativePaymentBinding activityNativePaymentBinding5 = NativePlusPayActivity.this.binding;
                    if (activityNativePaymentBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityNativePaymentBinding5 = null;
                    }
                    activityNativePaymentBinding5.tvSubmitOtpTime.setVisibility(0);
                    ActivityNativePaymentBinding activityNativePaymentBinding6 = NativePlusPayActivity.this.binding;
                    if (activityNativePaymentBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityNativePaymentBinding6 = null;
                    }
                    activityNativePaymentBinding6.tvTapToPause.setVisibility(0);
                    NativePlusPayActivity nativePlusPayActivity = NativePlusPayActivity.this;
                    ActivityNativePaymentBinding activityNativePaymentBinding7 = nativePlusPayActivity.binding;
                    if (activityNativePaymentBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityNativePaymentBinding2 = activityNativePaymentBinding7;
                    }
                    TextView tvTapToPause = activityNativePaymentBinding2.tvTapToPause;
                    Intrinsics.checkNotNullExpressionValue(tvTapToPause, "tvTapToPause");
                    nativePlusPayActivity.blinkAnimation(tvTapToPause);
                    NativePlusPayActivity nativePlusPayActivity2 = NativePlusPayActivity.this;
                    Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_AUTO_SUBMIT_NATIVE_OTP_TIMER);
                    nativePlusPayActivity2.autoSubmitNativeOtpTimer = num != null ? num.intValue() : 10;
                    NativePlusPayActivity nativePlusPayActivity3 = NativePlusPayActivity.this;
                    final long j10 = nativePlusPayActivity3.autoSubmitNativeOtpTimer * ((long) 1000);
                    final NativePlusPayActivity nativePlusPayActivity4 = NativePlusPayActivity.this;
                    nativePlusPayActivity3.timer = new CountDownTimer(j10) { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity$initOtpHelper$2$smsReceivedCallback$1
                        @Override // android.os.CountDownTimer
                        public void onFinish() {
                            nativePlusPayActivity4.isOtpAutoSubmitted = true;
                            nativePlusPayActivity4.setOtpTimerText("");
                            nativePlusPayActivity4.payButtonPerformClick();
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_AUTO_SUBMIT, nativePlusPayActivity4.issuerBank, nativePlusPayActivity4.cardScheme, nativePlusPayActivity4.cardType));
                            nativePlusPayActivity4.timer = null;
                        }

                        @Override // android.os.CountDownTimer
                        public void onTick(long millisUntilFinished) {
                            String str3;
                            long j11 = millisUntilFinished / ((long) 1000);
                            if (j11 > 1) {
                                str3 = string + " " + j11 + " sec";
                            } else if (j11 == 1) {
                                str3 = string + " " + j11 + " sec";
                            } else {
                                str3 = "";
                            }
                            nativePlusPayActivity4.setOtpTimerText(str3);
                        }
                    }.start();
                }
            }

            @Override // easypay.listeners.AppCallbacks
            public void onApiError(String p10) {
            }

            @Override // easypay.listeners.AppCallbacks
            public void onNetworkError(String p10) {
            }

            @Override // easypay.listeners.AppCallbacks
            public void onTerminateAssistLib(String p10) {
            }

            @Override // easypay.listeners.AppCallbacks
            public void smsNotDetected(String p10) {
            }

            @Override // easypay.listeners.AppCallbacks
            public void onSmsReceived(String p10, String p11) {
            }
        });
        PaytmAssist.startAssist();
        AssistMerchantDetails assistMerchantDetails = AssistMerchantDetails.getInstance();
        assistMerchantDetails.setEventInEventMap("cardType", this.cardType);
        assistMerchantDetails.setEventInEventMap(Constants.EVENTS_CARD_ISSUER, assistMerchantDetails.getCardScheme());
        assistMerchantDetails.setEventInEventMap(Constants.EVENTS_BANK_NAME, this.issuerBank);
        assistMerchantDetails.setEventInEventMap(Constants.EVENTS_CARD_TRANSACTION, "true");
        assistMerchantDetails.setEventInEventMap("transaction_status", "Initiated");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initUI() {
        net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body;
        BankForm bankForm;
        net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body2;
        BankForm bankForm2;
        DisplayFields displayField;
        ProcessTransactionInfo processTransactionInfo = this.processTransactionInfo;
        ActivityNativePaymentBinding activityNativePaymentBinding = null;
        if (processTransactionInfo != null && (body2 = processTransactionInfo.getBody()) != null && (bankForm2 = body2.getBankForm()) != null && (displayField = bankForm2.getDisplayField()) != null) {
            if (TextUtils.isEmpty(displayField.getHeaderTextRegionalSafe())) {
                ActivityNativePaymentBinding activityNativePaymentBinding2 = this.binding;
                if (activityNativePaymentBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding2 = null;
                }
                activityNativePaymentBinding2.tvPaymentAmount.setVisibility(8);
            } else {
                ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
                if (activityNativePaymentBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding3 = null;
                }
                activityNativePaymentBinding3.tvPaymentAmount.setVisibility(0);
                ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
                if (activityNativePaymentBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding4 = null;
                }
                TextView textView = activityNativePaymentBinding4.tvPaymentAmount;
                String headerTextRegionalSafe = displayField.getHeaderTextRegionalSafe();
                textView.setText(headerTextRegionalSafe != null ? StringsKt.replace$default(headerTextRegionalSafe, "\\u20B9", "₹", false, 4, (Object) null) : null);
            }
            if (TextUtils.isEmpty(displayField.getBankLogo())) {
                ActivityNativePaymentBinding activityNativePaymentBinding5 = this.binding;
                if (activityNativePaymentBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding5 = null;
                }
                activityNativePaymentBinding5.ivBankLogo.setVisibility(8);
            } else {
                ActivityNativePaymentBinding activityNativePaymentBinding6 = this.binding;
                if (activityNativePaymentBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding6 = null;
                }
                activityNativePaymentBinding6.ivBankLogo.setVisibility(0);
                try {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), displayField.getBankLogo(), null, 2, null);
                    ActivityNativePaymentBinding activityNativePaymentBinding7 = this.binding;
                    if (activityNativePaymentBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityNativePaymentBinding7 = null;
                    }
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, activityNativePaymentBinding7.ivBankLogo, null, 2, null);
                } catch (Exception e10) {
                    LogUtility.printStackTrace(this.TAG, e10);
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (TextUtils.isEmpty(displayField.getDescriptionTextRegionalSafe())) {
                ActivityNativePaymentBinding activityNativePaymentBinding8 = this.binding;
                if (activityNativePaymentBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding8 = null;
                }
                activityNativePaymentBinding8.tvOtpMsg.setVisibility(4);
            } else {
                ActivityNativePaymentBinding activityNativePaymentBinding9 = this.binding;
                if (activityNativePaymentBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding9 = null;
                }
                activityNativePaymentBinding9.tvOtpMsg.setVisibility(0);
                ActivityNativePaymentBinding activityNativePaymentBinding10 = this.binding;
                if (activityNativePaymentBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding10 = null;
                }
                activityNativePaymentBinding10.tvOtpMsg.setText(displayField.getDescriptionTextRegionalSafe());
            }
        }
        ActivityNativePaymentBinding activityNativePaymentBinding11 = this.binding;
        if (activityNativePaymentBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding11 = null;
        }
        activityNativePaymentBinding11.otpEditText.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativePlusPayActivity.initUI$lambda$8(this.njNibPNp, view);
            }
        });
        ActivityNativePaymentBinding activityNativePaymentBinding12 = this.binding;
        if (activityNativePaymentBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding12 = null;
        }
        activityNativePaymentBinding12.otpEditText.setInputType(18);
        ActivityNativePaymentBinding activityNativePaymentBinding13 = this.binding;
        if (activityNativePaymentBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding13 = null;
        }
        activityNativePaymentBinding13.otpEditText.setTransformationMethod(new PasswordTransformationMethod() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity.initUI.3
            @Override // android.text.method.PasswordTransformationMethod, android.text.method.TransformationMethod
            public CharSequence getTransformation(CharSequence source, View view) {
                return source == null ? "" : source;
            }
        });
        ActivityNativePaymentBinding activityNativePaymentBinding14 = this.binding;
        if (activityNativePaymentBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding14 = null;
        }
        activityNativePaymentBinding14.otpEditText.requestFocus();
        ProcessTransactionInfo processTransactionInfo2 = this.processTransactionInfo;
        DisplayFields displayField2 = (processTransactionInfo2 == null || (body = processTransactionInfo2.getBody()) == null || (bankForm = body.getBankForm()) == null) ? null : bankForm.getDisplayField();
        if (displayField2 != null) {
            if (displayField2.getOtpLength() != null) {
                this.otpLength = AmountFormatUtils.parseInt(displayField2.getOtpLength());
                ActivityNativePaymentBinding activityNativePaymentBinding15 = this.binding;
                if (activityNativePaymentBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding15 = null;
                }
                activityNativePaymentBinding15.otpEditText.setMaxLength(this.otpLength);
            } else {
                ActivityNativePaymentBinding activityNativePaymentBinding16 = this.binding;
                if (activityNativePaymentBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding16 = null;
                }
                activityNativePaymentBinding16.otpEditText.setMaxLength(this.otpLength);
            }
            if (displayField2.getAmount() != null) {
                String amount = displayField2.getAmount();
                this.amount = amount != null ? StringsKt.toDoubleOrNull(amount) : null;
            }
        }
        Map<String, Object> nativeOtpEventParams = AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_AUTO_LENGHT, this.issuerBank, this.cardScheme, this.cardType);
        nativeOtpEventParams.put("event_label4", String.valueOf(this.otpLength));
        AnalyticsEventUtils.sendGaEvents(nativeOtpEventParams);
        ActivityNativePaymentBinding activityNativePaymentBinding17 = this.binding;
        if (activityNativePaymentBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding17 = null;
        }
        activityNativePaymentBinding17.otpEditText.setOnKeyListener(new View.OnKeyListener() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity.initUI.6
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View v10, int keyCode, KeyEvent event) {
                if (keyCode == 66) {
                    NativePlusPayActivity.this.hideKeyboard();
                    ActivityNativePaymentBinding activityNativePaymentBinding18 = NativePlusPayActivity.this.binding;
                    if (activityNativePaymentBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityNativePaymentBinding18 = null;
                    }
                    activityNativePaymentBinding18.otpEditText.setActive(false);
                }
                return false;
            }
        });
        ActivityNativePaymentBinding activityNativePaymentBinding18 = this.binding;
        if (activityNativePaymentBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding18 = null;
        }
        activityNativePaymentBinding18.otpEditText.setOnTextChangedListener(new OtpEditText.OnTextChangedListener() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity.initUI.7
            @Override // net.one97.paytm.nativesdk.transcation.OtpEditText.OnTextChangedListener
            public void onTextChanged() {
                ActivityNativePaymentBinding activityNativePaymentBinding19 = NativePlusPayActivity.this.binding;
                ActivityNativePaymentBinding activityNativePaymentBinding20 = null;
                if (activityNativePaymentBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding19 = null;
                }
                activityNativePaymentBinding19.tvInvalidOtpText.setVisibility(8);
                NativePlusPayActivity.this.hideOtpErrorView();
                IntRange intRangeUntil = RangesKt.until(1, NativePlusPayActivity.this.getOtpLength() - 1);
                ActivityNativePaymentBinding activityNativePaymentBinding21 = NativePlusPayActivity.this.binding;
                if (activityNativePaymentBinding21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding21 = null;
                }
                Editable text = activityNativePaymentBinding21.otpEditText.getText();
                Integer numValueOf = text != null ? Integer.valueOf(text.length()) : null;
                if (numValueOf != null && intRangeUntil.contains(numValueOf.intValue())) {
                    AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_OTP_MANUALLY_REQUESTED, "true");
                    AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_OTP_MANUALLY_REQUESTED, "true");
                    NativePlusPayActivity.this.isOtpManuallyFilled = true;
                }
                ActivityNativePaymentBinding activityNativePaymentBinding22 = NativePlusPayActivity.this.binding;
                if (activityNativePaymentBinding22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityNativePaymentBinding22 = null;
                }
                Editable text2 = activityNativePaymentBinding22.otpEditText.getText();
                Intrinsics.checkNotNull(text2);
                if (text2.length() >= NativePlusPayActivity.this.getOtpLength()) {
                    NativePlusPayActivity.this.hideKeyboard();
                    ActivityNativePaymentBinding activityNativePaymentBinding23 = NativePlusPayActivity.this.binding;
                    if (activityNativePaymentBinding23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityNativePaymentBinding23 = null;
                    }
                    activityNativePaymentBinding23.otpEditText.setActive(false);
                    if (!NativePlusPayActivity.this.isOtpAutoFilled && !NativePlusPayActivity.this.isOtpPasted) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.GA_DIRECT_OTP_INPUT_ACTION, "manual_input", ""));
                    }
                    if (!NativePlusPayActivity.this.isOtpAutoFilled && NativePlusPayActivity.this.shouldShowAutoSubmit()) {
                        NativePlusPayActivity.this.isOtpAutoSubmitted = true;
                        NativePlusPayActivity.this.payButtonPerformClick();
                    }
                }
                ActivityNativePaymentBinding activityNativePaymentBinding24 = NativePlusPayActivity.this.binding;
                if (activityNativePaymentBinding24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityNativePaymentBinding20 = activityNativePaymentBinding24;
                }
                Editable text3 = activityNativePaymentBinding20.otpEditText.getText();
                if (text3 == null || text3.length() != 0) {
                    return;
                }
                NativePlusPayActivity.this.isOtpAutoFilled = false;
                NativePlusPayActivity.this.isOtpPasted = false;
            }

            @Override // net.one97.paytm.nativesdk.transcation.OtpEditText.OnTextChangedListener
            public void onTextPasted() {
                ClipDescription primaryClipDescription;
                try {
                    Object systemService = NativePlusPayActivity.this.getSystemService("clipboard");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                    ClipboardManager clipboardManager = (ClipboardManager) systemService;
                    if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null && primaryClipDescription.hasMimeType("text/plain")) {
                        ClipData primaryClip = clipboardManager.getPrimaryClip();
                        ActivityNativePaymentBinding activityNativePaymentBinding19 = null;
                        ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                        String strValueOf = String.valueOf(itemAt != null ? itemAt.getText() : null);
                        if (strValueOf.length() != 0 && !NativePlusPayActivity.this.isValidItemPasted(strValueOf)) {
                            NativePlusPayActivity.this.showOtpValidationError();
                        }
                        ActivityNativePaymentBinding activityNativePaymentBinding20 = NativePlusPayActivity.this.binding;
                        if (activityNativePaymentBinding20 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityNativePaymentBinding19 = activityNativePaymentBinding20;
                        }
                        Editable text = activityNativePaymentBinding19.otpEditText.getText();
                        Intrinsics.checkNotNull(text);
                        if (text.length() == NativePlusPayActivity.this.getOtpLength()) {
                            NativePlusPayActivity.this.isOtpPasted = true;
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.GA_DIRECT_OTP_INPUT_ACTION, "copy_paste", ""));
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_COPYPASTE, NativePlusPayActivity.this.issuerBank, NativePlusPayActivity.this.cardScheme, NativePlusPayActivity.this.cardType));
                        }
                    }
                } catch (Exception e11) {
                    LogUtility.printStackTrace(NativePlusPayActivity.this.TAG, e11);
                }
            }
        });
        setFieldsVisibility();
        ActivityNativePaymentBinding activityNativePaymentBinding19 = this.binding;
        if (activityNativePaymentBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding19 = null;
        }
        activityNativePaymentBinding19.tvGoToBankWebSite.setOnClickListener(this);
        ActivityNativePaymentBinding activityNativePaymentBinding20 = this.binding;
        if (activityNativePaymentBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding20 = null;
        }
        activityNativePaymentBinding20.tvResendOtp.setOnClickListener(this);
        ActivityNativePaymentBinding activityNativePaymentBinding21 = this.binding;
        if (activityNativePaymentBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding21 = null;
        }
        activityNativePaymentBinding21.payButton.setOnClickListener(this);
        ActivityNativePaymentBinding activityNativePaymentBinding22 = this.binding;
        if (activityNativePaymentBinding22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding22 = null;
        }
        activityNativePaymentBinding22.tvTapToPause.setOnClickListener(this);
        ActivityNativePaymentBinding activityNativePaymentBinding23 = this.binding;
        if (activityNativePaymentBinding23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding = activityNativePaymentBinding23;
        }
        activityNativePaymentBinding.ivBack.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$8(NativePlusPayActivity nativePlusPayActivity, View view) {
        ActivityNativePaymentBinding activityNativePaymentBinding = nativePlusPayActivity.binding;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.otpEditText.setActive(true);
    }

    private final boolean isAutoSubmitAllowedForCustomerId(int percentage) {
        if (percentage == 0) {
            return false;
        }
        if (percentage == 100) {
            return true;
        }
        String customerId = DirectPaymentBL.getInstance().getCustomerId();
        if (customerId != null && TextUtils.isDigitsOnly(customerId)) {
            String customerId2 = DirectPaymentBL.getInstance().getCustomerId();
            Intrinsics.checkNotNullExpressionValue(customerId2, "getCustomerId(...)");
            long j10 = 100;
            long j11 = Long.parseLong(customerId2) % j10;
            int i10 = (int) (j11 + (j10 & (((j11 ^ j10) & ((-j11) | j11)) >> 63)));
            if (1 <= i10 && i10 <= percentage) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidItemPasted(String item) {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        Editable text = activityNativePaymentBinding.otpEditText.getText();
        Intrinsics.checkNotNull(text);
        if (text.length() == this.otpLength) {
            return true;
        }
        if (item != null) {
            int iMin = Math.min(item.length(), this.otpLength);
            for (int i10 = 0; i10 < iMin; i10++) {
                if (Character.isDigit(item.charAt(i10))) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean isValidOtp(String otp) {
        return otp.length() == this.otpLength;
    }

    private final void openAdvancePaytmEmiStatus(OtpApiResponse otpApiResponse, String url) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(SDKConstants.EXTRA_NEW_FLOW, true);
        bundle.putBoolean(SDKConstants.KEY_ISPAYTMEMIADVANCEFLOW, true);
        bundle.putString(SDKConstants.KEY_PAYTM_EMI_SHOW_ADVANCE_EMI_STATUS_URL, url);
        Body body = otpApiResponse.getBody();
        ActivityNativePaymentBinding activityNativePaymentBinding = null;
        Object txnInfo = body != null ? body.getTxnInfo() : null;
        Intrinsics.checkNotNull(txnInfo, "null cannot be cast to non-null type java.io.Serializable");
        bundle.putSerializable(SDKConstants.KEY_ADVANCE_PAYTM_EMI_TRANSACTION_INFO, (Serializable) txnInfo);
        bundle.putBoolean(SDKConstants.KEY_IS_REDIRECTION_FROM_NATIVE, true);
        addPayFragment(bundle);
        this.disableUiInteraction = true;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = this.binding;
        if (activityNativePaymentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding = activityNativePaymentBinding2;
        }
        activityNativePaymentBinding.disableClickView.setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void payButtonPerformClick() {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        if (isValidOtp(String.valueOf(activityNativePaymentBinding.otpEditText.getText()))) {
            submitOtp();
        } else {
            showOtpValidationError();
            this.isOtpAutoSubmitted = false;
        }
    }

    private final void payOnBankSite() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(SDKConstants.EXTRA_NEW_FLOW, true);
        NativePlusPayViewModel nativePlusPayViewModel = this.mViewModel;
        ActivityNativePaymentBinding activityNativePaymentBinding = null;
        if (nativePlusPayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            nativePlusPayViewModel = null;
        }
        bundle.putSerializable(SDKConstants.EXTRA_BANK_FORM_ITEM, nativePlusPayViewModel.getDirectFormItemMap().get(DirectFormItemType.PAYONBANK));
        PaytmAssistParams paytmAssistParams = this.assistParams;
        bundle.putString(SDKConstants.PAY_TYPE, paytmAssistParams != null ? paytmAssistParams.getPayType() : null);
        PaytmAssistParams paytmAssistParams2 = this.assistParams;
        bundle.putString("BANK_CODE", paytmAssistParams2 != null ? paytmAssistParams2.getBankCode() : null);
        PaytmAssistParams paytmAssistParams3 = this.assistParams;
        bundle.putString("cardType", paytmAssistParams3 != null ? paytmAssistParams3.getCardType() : null);
        bundle.putString(SDKConstants.KEY_PAYMODE, this.paymode);
        bundle.putBoolean(SDKConstants.KEY_IS_REDIRECTION_FROM_NATIVE, true);
        addPayFragment(bundle);
        showPayOnBankLoader();
        this.disableUiInteraction = true;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = this.binding;
        if (activityNativePaymentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding = activityNativePaymentBinding2;
        }
        activityNativePaymentBinding.disableClickView.setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postDataOnCallBack(OtpApiResponse otpApiResponse) {
        String str = "";
        Gson gson = new Gson();
        Body body = otpApiResponse.getBody();
        try {
            JSONObject jSONObject = new JSONObject(gson.toJson(body != null ? body.getTxnInfo() : null));
            jSONObject.getString(SDKConstants.TXN_ID);
            if (jSONObject.has("STATUS")) {
                String string = jSONObject.getString("STATUS");
                if (Intrinsics.areEqual(string, "TXN_SUCCESS")) {
                    putLastUsedPaymodeInPref();
                }
                AssistMerchantDetails.getInstance().setEventInEventMap("transaction_status", string);
            }
            if (jSONObject.has(SDKConstants.RESPMSG)) {
                AssistMerchantDetails.getInstance().setEventInEventMap(SDKConstants.TRANSACTION_RESPONSE_MSG, jSONObject.getString(SDKConstants.RESPMSG));
            }
            String string2 = jSONObject.getString(SDKConstants.TXN_ID);
            PayUtility.sendPayCompleteGAEvent(jSONObject.optString(SDKConstants.GA_RESPCODE, SDKConstants.GA_PAY_COMPLETE_STATUS_UNKNOWN), this.paymentInstrument);
            UILoggerUtils.sendPayCompleteUILoggerEvent(this, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN, this.paymentInstrument, "", null);
            str = string2;
        } catch (JSONException unused) {
            UILoggerUtils.sendPayCompleteUILoggerEvent(this, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN, this.paymentInstrument, "", null);
            PayUtility.sendPayCompleteGAEvent("", this.paymentInstrument);
        }
        AssistMerchantDetails.getInstance().setTransactionId(str);
        Body body2 = otpApiResponse.getBody();
        String callBackUrl = body2 != null ? body2.getCallBackUrl() : null;
        if (callBackUrl != null && StringsKt.contains$default((CharSequence) callBackUrl, (CharSequence) SDKConstants.ADVANCE_PAYTM_EMI_STATUS, false, 2, (Object) null)) {
            openAdvancePaytmEmiStatus(otpApiResponse, callBackUrl);
            return;
        }
        if (MerchantBL.getMerchantInstance().ismWebAppInvoke()) {
            Gson gson2 = new Gson();
            Body body3 = otpApiResponse.getBody();
            PayUtility.finishSdk(this, gson2.toJson(body3 != null ? body3.getTxnInfo() : null), null);
            return;
        }
        ProcessTransactionInfo processTransactionInfo = new ProcessTransactionInfo(otpApiResponse.getHead(), new net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body());
        net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body4 = processTransactionInfo.getBody();
        if (body4 != null) {
            body4.setCallBackUrl(callBackUrl);
        }
        net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body5 = processTransactionInfo.getBody();
        if (body5 != null) {
            Body body6 = otpApiResponse.getBody();
            body5.setTxnInfo(body6 != null ? body6.getTxnInfo() : null);
        }
        Gson gson3 = new Gson();
        Body body7 = otpApiResponse.getBody();
        PayUtility.finishSdk(this, gson3.toJson(body7 != null ? body7.getTxnInfo() : null), null);
        NativeSDKRepository.INSTANCE.getInstance().postDataOnCallBack(processTransactionInfo, new NativeSDKRepository.Callback<Object>() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity.postDataOnCallBack.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(Object response) {
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, Object errorInfo) {
            }
        });
    }

    private final void putLastUsedPaymodeInPref() {
        LastUsedPaymodeHelper.INSTANCE.putLastUsedPaymodeInPref(this.paymode, null, this.paymentInstrument);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void redirectToPaymentOptions(String resultMsg) {
        Intent intent = new Intent();
        intent.putExtra("data", resultMsg);
        setResult(InstrumentActivity.SHOW_ALERT, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendGAForIncorrectOtp(int incorrectOtpCount) {
        if (incorrectOtpCount == 1) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_INCORRECT1, this.issuerBank, this.cardScheme, this.cardType));
        } else if (incorrectOtpCount == 2) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_INCORRECT2, this.issuerBank, this.cardScheme, this.cardType));
        } else {
            if (incorrectOtpCount != 3) {
                return;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_INCORRECT3, this.issuerBank, this.cardScheme, this.cardType));
        }
    }

    private final void sendGAForResendButton(int resendOtpCount) {
        if (resendOtpCount == 1) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_RESEND1, this.issuerBank, this.cardScheme, this.cardType));
            return;
        }
        if (resendOtpCount != 2) {
            if (resendOtpCount != 3) {
                return;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_RESEND3, this.issuerBank, this.cardScheme, this.cardType));
        } else {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(WLAGPlVMjw.AvEjsTBswUwjPWR, this.issuerBank, this.cardScheme, this.cardType));
        }
    }

    private final void setFieldsVisibility() {
        NativePlusPayViewModel nativePlusPayViewModel = this.mViewModel;
        ActivityNativePaymentBinding activityNativePaymentBinding = null;
        if (nativePlusPayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            nativePlusPayViewModel = null;
        }
        if (nativePlusPayViewModel.getDirectFormItemMap().get(DirectFormItemType.SUBMIT) != null) {
            ActivityNativePaymentBinding activityNativePaymentBinding2 = this.binding;
            if (activityNativePaymentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding2 = null;
            }
            activityNativePaymentBinding2.payButton.setVisibility(0);
        } else {
            ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
            if (activityNativePaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding3 = null;
            }
            activityNativePaymentBinding3.payButton.setVisibility(8);
        }
        NativePlusPayViewModel nativePlusPayViewModel2 = this.mViewModel;
        if (nativePlusPayViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            nativePlusPayViewModel2 = null;
        }
        if (nativePlusPayViewModel2.getDirectFormItemMap().get(DirectFormItemType.RESEND) != null) {
            ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
            if (activityNativePaymentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding4 = null;
            }
            activityNativePaymentBinding4.tvResendOtp.setVisibility(0);
        } else {
            ActivityNativePaymentBinding activityNativePaymentBinding5 = this.binding;
            if (activityNativePaymentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding5 = null;
            }
            activityNativePaymentBinding5.tvResendOtp.setVisibility(8);
        }
        NativePlusPayViewModel nativePlusPayViewModel3 = this.mViewModel;
        if (nativePlusPayViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            nativePlusPayViewModel3 = null;
        }
        if (nativePlusPayViewModel3.getDirectFormItemMap().get(DirectFormItemType.PAYONBANK) != null) {
            ActivityNativePaymentBinding activityNativePaymentBinding6 = this.binding;
            if (activityNativePaymentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding6 = null;
            }
            activityNativePaymentBinding6.rlFooter.setVisibility(0);
            ActivityNativePaymentBinding activityNativePaymentBinding7 = this.binding;
            if (activityNativePaymentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityNativePaymentBinding = activityNativePaymentBinding7;
            }
            activityNativePaymentBinding.footerSeparator.setVisibility(0);
            return;
        }
        ActivityNativePaymentBinding activityNativePaymentBinding8 = this.binding;
        if (activityNativePaymentBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding8 = null;
        }
        activityNativePaymentBinding8.rlFooter.setVisibility(8);
        ActivityNativePaymentBinding activityNativePaymentBinding9 = this.binding;
        if (activityNativePaymentBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding = activityNativePaymentBinding9;
        }
        activityNativePaymentBinding.footerSeparator.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOtpTimerText(final String time) {
        runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                NativePlusPayActivity.setOtpTimerText$lambda$6(time, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOtpTimerText$lambda$6(String str, NativePlusPayActivity nativePlusPayActivity) {
        ActivityNativePaymentBinding activityNativePaymentBinding = null;
        if (str.length() != 0) {
            ActivityNativePaymentBinding activityNativePaymentBinding2 = nativePlusPayActivity.binding;
            if (activityNativePaymentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityNativePaymentBinding = activityNativePaymentBinding2;
            }
            activityNativePaymentBinding.tvSubmitOtpTime.setText(str);
            return;
        }
        ActivityNativePaymentBinding activityNativePaymentBinding3 = nativePlusPayActivity.binding;
        if (activityNativePaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding3 = null;
        }
        activityNativePaymentBinding3.tvSubmitOtpTime.setText("");
        ActivityNativePaymentBinding activityNativePaymentBinding4 = nativePlusPayActivity.binding;
        if (activityNativePaymentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding4 = null;
        }
        activityNativePaymentBinding4.tvSubmitOtpTime.setVisibility(8);
        ActivityNativePaymentBinding activityNativePaymentBinding5 = nativePlusPayActivity.binding;
        if (activityNativePaymentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding5 = null;
        }
        activityNativePaymentBinding5.tvTapToPause.clearAnimation();
        ActivityNativePaymentBinding activityNativePaymentBinding6 = nativePlusPayActivity.binding;
        if (activityNativePaymentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding = activityNativePaymentBinding6;
        }
        activityNativePaymentBinding.tvTapToPause.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowAutoSubmit() {
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_AUTO_SUBMIT_NATIVE_AMOUNT_CAPPING);
        int iIntValue = num != null ? num.intValue() : 1000;
        Boolean bool = getTapToPauseCustomerIDHashmap().get(DirectPaymentBL.getInstance().getCustomerId());
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (DirectPaymentBL.getInstance().isAutoSubmitNativeOtpEnabled()) {
            Double d10 = this.amount;
            if ((d10 != null ? d10.doubleValue() : 0.0d) <= iIntValue && !zBooleanValue && isAutoSubmitAllowedForCustomerId(DirectPaymentBL.getInstance().autoSubmitCustomerIdControlPercentage())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOtpErrorView(String msg) {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.rlResendOtpSuccess.setVisibility(8);
        ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
        if (activityNativePaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding3 = null;
        }
        activityNativePaymentBinding3.tvPaymentAmount.setVisibility(4);
        ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
        if (activityNativePaymentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding4 = null;
        }
        activityNativePaymentBinding4.llOtpErrorView.setVisibility(0);
        ActivityNativePaymentBinding activityNativePaymentBinding5 = this.binding;
        if (activityNativePaymentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding2 = activityNativePaymentBinding5;
        }
        activityNativePaymentBinding2.tvOtpErrorMsg.setText(Html.fromHtml(msg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOtpValidationError() {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.otpEditText.setError(true);
        ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
        if (activityNativePaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding2 = activityNativePaymentBinding3;
        }
        activityNativePaymentBinding2.otpEditText.requestFocus();
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                NativePlusPayActivity.showOtpValidationError$lambda$14(this.njNibPNp);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOtpValidationError$lambda$14(NativePlusPayActivity nativePlusPayActivity) {
        ActivityNativePaymentBinding activityNativePaymentBinding = nativePlusPayActivity.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        Editable text = activityNativePaymentBinding.otpEditText.getText();
        Intrinsics.checkNotNull(text);
        if (text.length() == 0) {
            ActivityNativePaymentBinding activityNativePaymentBinding3 = nativePlusPayActivity.binding;
            if (activityNativePaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding3 = null;
            }
            activityNativePaymentBinding3.tvInvalidOtpText.setText(nativePlusPayActivity.getString(R.string.pg_empty_otp_error));
        } else {
            ActivityNativePaymentBinding activityNativePaymentBinding4 = nativePlusPayActivity.binding;
            if (activityNativePaymentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding4 = null;
            }
            activityNativePaymentBinding4.tvInvalidOtpText.setText(nativePlusPayActivity.getString(R.string.pg_invalid_otp));
        }
        ActivityNativePaymentBinding activityNativePaymentBinding5 = nativePlusPayActivity.binding;
        if (activityNativePaymentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding2 = activityNativePaymentBinding5;
        }
        activityNativePaymentBinding2.tvInvalidOtpText.setVisibility(0);
    }

    private final void showPayOnBankLoader() {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        if (activityNativePaymentBinding.ltvLoading1 != null) {
            ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
            if (activityNativePaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding3 = null;
            }
            LottieAnimationView lottieAnimationView = activityNativePaymentBinding3.ltvLoading1;
            Intrinsics.checkNotNull(lottieAnimationView, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
            ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
            if (activityNativePaymentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding4 = null;
            }
            activityNativePaymentBinding4.ltvLoading1.setVisibility(0);
            ActivityNativePaymentBinding activityNativePaymentBinding5 = this.binding;
            if (activityNativePaymentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityNativePaymentBinding2 = activityNativePaymentBinding5;
            }
            activityNativePaymentBinding2.tvGoToBankWebSite.setVisibility(4);
        }
    }

    private final void showPaymentLoadingState() {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        if (activityNativePaymentBinding.ltvLoading != null) {
            ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
            if (activityNativePaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding3 = null;
            }
            LottieAnimationView lottieAnimationView = activityNativePaymentBinding3.ltvLoading;
            Intrinsics.checkNotNull(lottieAnimationView, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
            ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
            if (activityNativePaymentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding4 = null;
            }
            activityNativePaymentBinding4.payButton.setBackgroundResource(R.drawable.native_button_onloading);
            ActivityNativePaymentBinding activityNativePaymentBinding5 = this.binding;
            if (activityNativePaymentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativePaymentBinding5 = null;
            }
            activityNativePaymentBinding5.ltvLoading.setVisibility(0);
            ActivityNativePaymentBinding activityNativePaymentBinding6 = this.binding;
            if (activityNativePaymentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityNativePaymentBinding2 = activityNativePaymentBinding6;
            }
            activityNativePaymentBinding2.tvPaySecurely.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showResendOtpSuccessUi(String msg) {
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        ActivityNativePaymentBinding activityNativePaymentBinding2 = null;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.rlResendOtpSuccess.setVisibility(0);
        ActivityNativePaymentBinding activityNativePaymentBinding3 = this.binding;
        if (activityNativePaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding3 = null;
        }
        activityNativePaymentBinding3.tvPaymentAmount.setVisibility(4);
        ActivityNativePaymentBinding activityNativePaymentBinding4 = this.binding;
        if (activityNativePaymentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding4 = null;
        }
        activityNativePaymentBinding4.llOtpErrorView.setVisibility(8);
        ActivityNativePaymentBinding activityNativePaymentBinding5 = this.binding;
        if (activityNativePaymentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding2 = activityNativePaymentBinding5;
        }
        activityNativePaymentBinding2.tvResendOtpSuccess.setText(Html.fromHtml(msg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showRetryDialog(String errorMsg) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_retry, (ViewGroup) null, false);
        if (!TextUtils.isEmpty(errorMsg)) {
            ((TextView) viewInflate.findViewById(R.id.tv_rejection)).setText(errorMsg);
        }
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setView(viewInflate).create();
        ((TextView) viewInflate.findViewById(R.id.tv_okGotIt)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativePlusPayActivity.showRetryDialog$lambda$17(this.njNibPNp, alertDialogCreate, view);
            }
        });
        viewInflate.findViewById(R.id.v_underline).setVisibility(8);
        ((TextView) viewInflate.findViewById(R.id.tv_retry)).setVisibility(8);
        if (alertDialogCreate.getWindow() != null) {
            Window window = alertDialogCreate.getWindow();
            Intrinsics.checkNotNull(window);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        alertDialogCreate.show();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(new Rect());
        Window window2 = alertDialogCreate.getWindow();
        Intrinsics.checkNotNull(window2);
        window2.setLayout(DialogUtility.getDialogWidth(this), -2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRetryDialog$lambda$17(NativePlusPayActivity nativePlusPayActivity, AlertDialog alertDialog, View view) {
        ActivityNativePaymentBinding activityNativePaymentBinding = nativePlusPayActivity.binding;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.otpEditText.setText("");
        alertDialog.dismiss();
    }

    private final void submitOtp() {
        if (!NetworkUrlUtils.isNetworkAvailable(this)) {
            DialogUtility.showNoInternetDialog(this, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.JQAVH
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            enableUiInteraction();
            return;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "submit_otp", "init", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
        disableUiInteraction();
        NativePlusPayViewModel nativePlusPayViewModel = this.mViewModel;
        ActivityNativePaymentBinding activityNativePaymentBinding = null;
        if (nativePlusPayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            nativePlusPayViewModel = null;
        }
        ActivityNativePaymentBinding activityNativePaymentBinding2 = this.binding;
        if (activityNativePaymentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNativePaymentBinding = activityNativePaymentBinding2;
        }
        nativePlusPayViewModel.paySecurely(String.valueOf(activityNativePaymentBinding.otpEditText.getText()), String.valueOf(this.isOtpAutoFilled), String.valueOf(this.isOtpAutoSubmitted));
        AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SUBMITTED, "true");
        AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SUBMIT_BUTTON_CLICKED_MANUALLY, "true");
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void addPayFragment(Bundle bundle) {
        PayFragment payFragment = new PayFragment();
        payFragment.setArguments(bundle);
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        uvR31TdRtsRj.eLbhX59K(R.id.fragment_container, payFragment, PayFragment.class.getSimpleName());
        uvR31TdRtsRj.qLLw0g();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void backToCashierPage(Fragment fragment, String errorMsg, boolean showErrorDialog) {
        hidePayOnBankLoader();
        if (showErrorDialog) {
            redirectToPaymentOptions(errorMsg);
        }
    }

    public final Double getAmount() {
        return this.amount;
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public String getChildClassName() {
        String localClassName = getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return localClassName;
    }

    public final NativeOtpHelper getOtpHelper() {
        NativeOtpHelper nativeOtpHelper = this.otpHelper;
        if (nativeOtpHelper != null) {
            return nativeOtpHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("otpHelper");
        return null;
    }

    public final int getOtpLength() {
        return this.otpLength;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Window window;
        PayUtility.sendBackButtonClickedEvent(true, SDKConstants.GA_NATIVE_PLUS_OTP);
        if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().onBackPressedCancelTransaction();
                return;
            }
            return;
        }
        final View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_back_press, (ViewGroup) null, false);
        this.mAlertDialog = new AlertDialog.Builder(this).setView(viewInflate).create();
        ((TextView) viewInflate.findViewById(R.id.tv_yes)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity.onBackPressed.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v10) {
                Intrinsics.checkNotNullParameter(v10, "v");
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "cancel_otp", "init", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_CANCEL, NativePlusPayActivity.this.issuerBank, NativePlusPayActivity.this.cardScheme, NativePlusPayActivity.this.cardType));
                AssistMerchantDetails.getInstance().OnBackPressClicked(Boolean.TRUE);
                if (!NetworkUrlUtils.isNetworkAvailable(NativePlusPayActivity.this)) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "cancel_otp", tqdchUKWAvwgVj.wNhJgrMQHKPS, SDKConstants.GA_NATIVE_PLUS, "", "", ""));
                    NativePlusPayActivity.this.backPressCancelTransaction();
                    return;
                }
                NativePlusPayViewModel nativePlusPayViewModel = NativePlusPayActivity.this.mViewModel;
                if (nativePlusPayViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    nativePlusPayViewModel = null;
                }
                nativePlusPayViewModel.cancelTransaction();
                ((TextView) viewInflate.findViewById(R.id.tv_no)).setOnClickListener(null);
                PayUtility.sendCancelPaymentEvent(SDKConstants.GA_AFTER_PAY_CLICKED, SDKConstants.GA_YES);
                AlertDialog alertDialog = NativePlusPayActivity.this.mAlertDialog;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                NativePlusPayActivity.this.showProgressDialog(false);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tv_no)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.NativePlusPayActivity.onBackPressed.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v10) {
                Intrinsics.checkNotNullParameter(v10, "v");
                AlertDialog alertDialog = NativePlusPayActivity.this.mAlertDialog;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                PayUtility.sendCancelPaymentEvent(SDKConstants.GA_AFTER_PAY_CLICKED, SDKConstants.GA_NO);
            }
        });
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null && (window = alertDialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        AlertDialog alertDialog2 = this.mAlertDialog;
        Window window2 = alertDialog2 != null ? alertDialog2.getWindow() : null;
        Intrinsics.checkNotNull(window2);
        window2.setLayout((int) (((double) Resources.getSystem().getDisplayMetrics().widthPixels) * 0.7d), -2);
        AlertDialog alertDialog3 = this.mAlertDialog;
        if (alertDialog3 != null) {
            alertDialog3.show();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        NativePlusPayViewModel nativePlusPayViewModel = null;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = R.id.ivBack;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            onBackPressed();
            return;
        }
        int i11 = R.id.tvGoToBankWebSite;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            PaytmAssist.removeAssist();
            if (!NetworkUrlUtils.isNetworkAvailable(this)) {
                DialogUtility.showNoInternetDialog(this, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.N1vNRFSd
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i12) {
                        dialogInterface.dismiss();
                    }
                });
                return;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "go_to_bank", "init", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_PAY_ON_BANK, this.issuerBank, this.cardScheme, this.cardType));
            payOnBankSite();
            return;
        }
        int i12 = R.id.tvResendOtp;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            int i13 = this.resendOtpCount + 1;
            this.resendOtpCount = i13;
            sendGAForResendButton(i13);
            if (!NetworkUrlUtils.isNetworkAvailable(this)) {
                DialogUtility.showNoInternetDialog(this, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.transcation.XbU7b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i14) {
                        dialogInterface.dismiss();
                    }
                });
                return;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_DIRECT_OTP_ACTION, "resend_otp", "init", SDKConstants.GA_NATIVE_PLUS, "", "", ""));
            disableResendButton();
            NativePlusPayViewModel nativePlusPayViewModel2 = this.mViewModel;
            if (nativePlusPayViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                nativePlusPayViewModel = nativePlusPayViewModel2;
            }
            nativePlusPayViewModel.resendOtp();
            return;
        }
        int i14 = R.id.payButton;
        if (numValueOf != null && numValueOf.intValue() == i14) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_SUBMIT, this.issuerBank, this.cardScheme, this.cardType));
            CountDownTimer countDownTimer = this.timer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            payButtonPerformClick();
            return;
        }
        int i15 = R.id.tvTapToPause;
        if (numValueOf != null && numValueOf.intValue() == i15) {
            HashMap<String, Boolean> tapToPauseCustomerIDHashmap = getTapToPauseCustomerIDHashmap();
            tapToPauseCustomerIDHashmap.put(DirectPaymentBL.getInstance().getCustomerId(), Boolean.TRUE);
            SharedPreferenceWrapper.getInstance().wtGiK9b(SDKConstants.KEY_TAP_2_PAUSE_HASHMAP, new Gson().toJson(tapToPauseCustomerIDHashmap), false);
            CountDownTimer countDownTimer2 = this.timer;
            if (countDownTimer2 != null) {
                countDownTimer2.cancel();
            }
            setOtpTimerText("");
        }
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        VMRunner.invoke("NPhElxpB5820OKC4", new Object[]{this, savedInstanceState});
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        PaytmAssist.removeAssist();
        if (this.autoSubmitNativeOtpTimer != 0) {
            Map<String, Object> nativeOtpEventParams = AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_AUTO_TIME, this.issuerBank, this.cardScheme, this.cardType);
            nativeOtpEventParams.put("event_label4", Long.valueOf(this.autoSubmitNativeOtpTimer));
            AnalyticsEventUtils.sendGaEvents(nativeOtpEventParams);
        }
        if (this.isOtpManuallyEntered) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getNativeOtpEventParams(SDKConstants.GA_NATIVE_OTP_MANUAL_ENTERED, this.issuerBank, this.cardScheme, this.cardType));
        }
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, NativePlusPayActivity.class.getSimpleName() + SDKConstants.HE_DESTROYED, SDKConstants.EventType.LocalLog);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putSerializable(SDKConstants.EXTRA_PROCESSTRANSACTION_INFO, this.processTransactionInfo);
        outState.putSerializable(SDKConstants.EXTRA_ASSIST_PARAMS, this.assistParams);
        super.onSaveInstanceState(outState);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void onWebPageFinish() {
        hidePayOnBankLoader();
        this.disableUiInteraction = false;
        ActivityNativePaymentBinding activityNativePaymentBinding = this.binding;
        if (activityNativePaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativePaymentBinding = null;
        }
        activityNativePaymentBinding.disableClickView.setClickable(false);
        ViewKeyboardUtils.dismissLoadingSheet(this);
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public void saveActivityFromFinish(String activityName) {
        if (activityName == null || getLocalClassName() == null || StringsKt.equals(activityName, getChildClassName(), true)) {
            return;
        }
        finish();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public void screenRecordingCheck() {
        getWindow().setFlags(8192, 8192);
    }

    public final void setAmount(Double d10) {
        this.amount = d10;
    }

    public final void setOtpHelper(NativeOtpHelper nativeOtpHelper) {
        Intrinsics.checkNotNullParameter(nativeOtpHelper, "<set-?>");
        this.otpHelper = nativeOtpHelper;
    }

    public final void setOtpLength(int i10) {
        this.otpLength = i10;
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    /* JADX INFO: renamed from: shouldKillActivity */
    public boolean getShouldKillActivity() {
        return true;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void addPageVisibleGAEvent() {
    }
}
