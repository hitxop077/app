package net.one97.paytm.nativesdk.Utils;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.model.BottomSheet;
import net.one97.paytm.nativesdk.paymethods.model.Message;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo;
import net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/UPIErrorBottomSheetUtils;", "", "<init>", "()V", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPIErrorBottomSheetUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "UPIErrorBottomSheetUtils";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0007J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J4\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0007J2\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u001c2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0018\u0010'\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020#2\u0006\u0010(\u001a\u00020\u0005H\u0002J(\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/UPIErrorBottomSheetUtils$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "isUpiCirclePaymentMode", "", "paymentMode", "getApiBottomSheetTitle", "response", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "getApiBottomSheetFirstSubtitle", "isWrongMpinResultCode", SDKConstants.GA_KEY_RESULT_CODE, "isInsufficientBalanceResultCode", "getCheckStatusAmountSlabForGa", "getUpiCheckStatusBottomSheetErrorPair", "Landroid/util/Pair;", "checkStatus", "getRespMessageFromProcessTransaction", "errorInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;", "runAfterUpiCheckStatus", "", "context", "Landroid/content/Context;", SDKConstants.UPI_LITE_VPA_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "isUpiCircle", SDKConstants.EXTRA_PROCESSTRANSACTION_INFO, "tryShowCircleUPIErrorBottomSheet", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "interactor", "Lnet/one97/paytm/nativesdk/common/listeners/ActivityInteractor;", "vpa", "model", "onFailureMessage", "tryNotifyUpiErrorWithDefaultSubtitle", "defaultSubtitle", "sendUpiCheckStatusFailureAnalytics", "gaMethod", "mid", "gaFlowType", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String getApiBottomSheetFirstSubtitle$lambda$2(String str) {
            String string;
            if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || string.length() <= 0) {
                return null;
            }
            return string;
        }

        private final void tryNotifyUpiErrorWithDefaultSubtitle(ActivityInteractor interactor, String defaultSubtitle) {
            try {
                interactor.enableUiAndHidePaymentsLoader();
                interactor.onPaymentFailed(defaultSubtitle, null, null);
            } catch (Exception e10) {
                String message = e10.getMessage();
                if (message == null) {
                    message = e10.toString();
                }
                LogUtility.e(UPIErrorBottomSheetUtils.TAG, "UPI error fallback UI: " + message);
            }
        }

        private final void tryShowCircleUPIErrorBottomSheet(AppCompatActivity activity, ActivityInteractor interactor, VpaBankAccountDetail vpa, UpiCheckStatusResponse model, String onFailureMessage) {
            try {
                UPIErrorBottomSheet uPIErrorBottomSheetNewInstance = UPIErrorBottomSheet.INSTANCE.newInstance(vpa, model, null);
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                uPIErrorBottomSheetNewInstance.show(supportFragmentManager, UPIErrorBottomSheet.class.getSimpleName());
            } catch (IllegalStateException e10) {
                String message = e10.getMessage();
                if (message == null) {
                    message = e10.toString();
                }
                LogUtility.e(UPIErrorBottomSheetUtils.TAG, "UPIErrorBottomSheet show: " + message);
                interactor.onPaymentFailed(onFailureMessage, null, null);
            }
        }

        @JvmStatic
        public final String getApiBottomSheetFirstSubtitle(UpiCheckStatusResponse response) {
            List<String> listEmptyList;
            BottomSheet bottomSheet;
            Message message;
            if (response == null || (bottomSheet = response.getBottomSheet()) == null || (message = bottomSheet.getMessage()) == null || (listEmptyList = message.getSubTitle()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return (String) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(listEmptyList), new Function1() { // from class: net.one97.paytm.nativesdk.Utils.AXWzg4r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UPIErrorBottomSheetUtils.Companion.getApiBottomSheetFirstSubtitle$lambda$2((String) obj);
                }
            }));
        }

        @JvmStatic
        public final String getApiBottomSheetTitle(UpiCheckStatusResponse response) {
            BottomSheet bottomSheet;
            Message message;
            String title;
            String string;
            if (response == null || (bottomSheet = response.getBottomSheet()) == null || (message = bottomSheet.getMessage()) == null || (title = message.getTitle()) == null || (string = StringsKt.trim((CharSequence) title).toString()) == null || string.length() <= 0) {
                return null;
            }
            return string;
        }

        @JvmStatic
        public final String getCheckStatusAmountSlabForGa(UpiCheckStatusResponse response) {
            String amount;
            if (response != null && (amount = response.getAmount()) != null) {
                try {
                    return AnalyticsEventUtils.getTransactionAmountSlab(Double.parseDouble(amount));
                } catch (Exception unused) {
                }
            }
            return "";
        }

        @JvmStatic
        public final String getRespMessageFromProcessTransaction(ProcessTransactionInfo errorInfo) {
            Body body;
            Object txnInfo;
            String string;
            if (errorInfo != null && (body = errorInfo.getBody()) != null && (txnInfo = body.getTxnInfo()) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(new Gson().toJson(txnInfo));
                    return (!jSONObject.has(SDKConstants.RESPMSG) || (string = jSONObject.getString(SDKConstants.RESPMSG)) == null) ? "" : string;
                } catch (Exception unused) {
                }
            }
            return "";
        }

        @JvmStatic
        public final Pair<String, String> getUpiCheckStatusBottomSheetErrorPair(UpiCheckStatusResponse checkStatus) {
            Intrinsics.checkNotNullParameter(checkStatus, "checkStatus");
            Pair<String, String> upiCheckStatusBottomSheetErrors = UpiUtils.INSTANCE.getUpiCheckStatusBottomSheetErrors(checkStatus);
            String str = (String) upiCheckStatusBottomSheetErrors.first;
            if (str == null) {
                str = "";
            }
            String str2 = (String) upiCheckStatusBottomSheetErrors.second;
            return new Pair<>(str, str2 != null ? str2 : "");
        }

        @JvmStatic
        public final boolean isInsufficientBalanceResultCode(String resultCode) {
            Intrinsics.checkNotNullParameter(resultCode, "resultCode");
            if (TextUtils.isEmpty(resultCode)) {
                return false;
            }
            return StringsKt.contains$default((CharSequence) GTMLoader.getString(SDKConstants.GTM_INSUFFICIENT_BALANCE_ERROR_CODE_ID, "U29-Z9,U30-Z9,UM8-Z9,UM1-Z9, Z9"), (CharSequence) resultCode, false, 2, (Object) null);
        }

        @JvmStatic
        public final boolean isUpiCirclePaymentMode(String paymentMode) {
            return StringsKt.equals(SDKConstants.KEY_UPI_CIRCLE, paymentMode, true);
        }

        @JvmStatic
        public final boolean isWrongMpinResultCode(String resultCode) {
            Intrinsics.checkNotNullParameter(resultCode, "resultCode");
            if (TextUtils.isEmpty(resultCode)) {
                return false;
            }
            return StringsKt.contains$default((CharSequence) GTMLoader.getString(SDKConstants.GTM_WRONG_MPIN_ERROR_CODE_ID, "U30-ZM,UM8-ZM,U29-ZM,U31-ZM,ZM"), (CharSequence) resultCode, false, 2, (Object) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        public final void runAfterUpiCheckStatus(Context context, VpaBankAccountDetail vpaDetail, boolean isUpiCircle, UpiCheckStatusResponse checkStatus, ProcessTransactionInfo processTransactionInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(checkStatus, "checkStatus");
            ActivityInteractor activityInteractor = context instanceof ActivityInteractor ? (ActivityInteractor) context : null;
            if (activityInteractor == null) {
                return;
            }
            String string = context.getString(R.string.pg_default_bottomsheet_subtitle);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            try {
                if (!isUpiCircle) {
                    if (checkStatus.getTxnStatus() == null || !StringsKt.equals(checkStatus.getTxnStatus(), "FAILURE", true)) {
                        checkStatus.setDefaultMessage(getRespMessageFromProcessTransaction(processTransactionInfo));
                    }
                    activityInteractor.wrongPinEnteredListener(checkStatus);
                    activityInteractor.enableUiAndHidePaymentsLoader();
                    return;
                }
                try {
                    checkStatus.setDefaultMessage(string);
                    checkStatus.setCustomErrorTitle(context.getString(R.string.pg_default_bottomsheet_tile));
                    activityInteractor.enableUiAndHidePaymentsLoader();
                    if (!(context instanceof AppCompatActivity)) {
                        activityInteractor.onPaymentFailed(string, null, null);
                    } else if (((Activity) context).isFinishing() || ((Activity) context).isDestroyed()) {
                        activityInteractor.onPaymentFailed(string, null, null);
                    } else {
                        tryShowCircleUPIErrorBottomSheet((AppCompatActivity) context, activityInteractor, vpaDetail, checkStatus, string);
                    }
                } catch (Exception e10) {
                    e = e10;
                    Exception exc = e;
                    String message = exc.getMessage();
                    if (message == null) {
                        message = exc.toString();
                    }
                    LogUtility.e(UPIErrorBottomSheetUtils.TAG, "runAfterUpiCheckStatus: " + message);
                    tryNotifyUpiErrorWithDefaultSubtitle(activityInteractor, string);
                }
            } catch (Exception e11) {
                e = e11;
            }
        }

        @JvmStatic
        public final void sendUpiCheckStatusFailureAnalytics(String gaMethod, UpiCheckStatusResponse checkStatus, String mid, String gaFlowType) {
            Intrinsics.checkNotNullParameter(gaMethod, "gaMethod");
            Intrinsics.checkNotNullParameter(checkStatus, "checkStatus");
            Intrinsics.checkNotNullParameter(mid, "mid");
            Intrinsics.checkNotNullParameter(gaFlowType, "gaFlowType");
            try {
                Pair<String, String> upiCheckStatusBottomSheetErrorPair = getUpiCheckStatusBottomSheetErrorPair(checkStatus);
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_CHECK_STATUS_API_RESPONSE, SDKConstants.GA_LABEL_CHECK_STATUS_TRX_FAILURE, gaMethod, checkStatus.getRc() != null ? checkStatus.getRc() : "", (String) upiCheckStatusBottomSheetErrorPair.first, (String) upiCheckStatusBottomSheetErrorPair.second, mid, gaFlowType));
            } catch (Exception e10) {
                String message = e10.getMessage();
                if (message == null) {
                    message = e10.toString();
                }
                LogUtility.e(UPIErrorBottomSheetUtils.TAG, "UPI check-status failure GA: " + message);
            }
        }

        private Companion() {
        }
    }

    private UPIErrorBottomSheetUtils() {
    }

    @JvmStatic
    public static final String getApiBottomSheetFirstSubtitle(UpiCheckStatusResponse upiCheckStatusResponse) {
        return INSTANCE.getApiBottomSheetFirstSubtitle(upiCheckStatusResponse);
    }

    @JvmStatic
    public static final String getApiBottomSheetTitle(UpiCheckStatusResponse upiCheckStatusResponse) {
        return INSTANCE.getApiBottomSheetTitle(upiCheckStatusResponse);
    }

    @JvmStatic
    public static final String getCheckStatusAmountSlabForGa(UpiCheckStatusResponse upiCheckStatusResponse) {
        return INSTANCE.getCheckStatusAmountSlabForGa(upiCheckStatusResponse);
    }

    @JvmStatic
    public static final String getRespMessageFromProcessTransaction(ProcessTransactionInfo processTransactionInfo) {
        return INSTANCE.getRespMessageFromProcessTransaction(processTransactionInfo);
    }

    @JvmStatic
    public static final Pair<String, String> getUpiCheckStatusBottomSheetErrorPair(UpiCheckStatusResponse upiCheckStatusResponse) {
        return INSTANCE.getUpiCheckStatusBottomSheetErrorPair(upiCheckStatusResponse);
    }

    @JvmStatic
    public static final boolean isInsufficientBalanceResultCode(String str) {
        return INSTANCE.isInsufficientBalanceResultCode(str);
    }

    @JvmStatic
    public static final boolean isUpiCirclePaymentMode(String str) {
        return INSTANCE.isUpiCirclePaymentMode(str);
    }

    @JvmStatic
    public static final boolean isWrongMpinResultCode(String str) {
        return INSTANCE.isWrongMpinResultCode(str);
    }

    @JvmStatic
    public static final void runAfterUpiCheckStatus(Context context, VpaBankAccountDetail vpaBankAccountDetail, boolean z10, UpiCheckStatusResponse upiCheckStatusResponse, ProcessTransactionInfo processTransactionInfo) {
        INSTANCE.runAfterUpiCheckStatus(context, vpaBankAccountDetail, z10, upiCheckStatusResponse, processTransactionInfo);
    }

    @JvmStatic
    public static final void sendUpiCheckStatusFailureAnalytics(String str, UpiCheckStatusResponse upiCheckStatusResponse, String str2, String str3) {
        INSTANCE.sendUpiCheckStatusFailureAnalytics(str, upiCheckStatusResponse, str2, str3);
    }
}
