package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import com.android.volley.NetworkResponse;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.NativePostpaidEligibilityBaseResponse;
import net.one97.paytm.nativesdk.common.model.NativePostpaidEligibilityResponse;
import net.one97.paytm.nativesdk.common.model.UpiCombinationResponse;
import net.one97.paytm.nativesdk.instruments.upipush.model.ProfileData;
import net.one97.paytm.nativesdk.instruments.upipush.model.ResponseDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceMeta;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u00011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\b\u0010\n\u001a\u00020\u0007H\u0007J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u0012\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u0017J*\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007J\b\u0010\u001f\u001a\u00020\u0007H\u0007J\u0012\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001eH\u0007J\u001a\u0010\"\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0014\u0010$\u001a\u0004\u0018\u00010\u00052\b\u0010!\u001a\u0004\u0018\u00010\u001eH\u0007J \u0010%\u001a\u00020&2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(H\u0007J\u0018\u0010)\u001a\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0086@¢\u0006\u0002\u0010*J\u001c\u0010+\u001a\u00020&2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010,\u001a\u0004\u0018\u00010-H\u0007J\u001c\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020\u00072\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/UpiPostpaidEligibilityHelper;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "hasPostpaidUpiInstrument", "", "upiCombinationResponse", "Lnet/one97/paytm/nativesdk/common/model/UpiCombinationResponse;", "hasPostpaidInUpiProfile", "upiProfile", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;", "isPostpaidVpa", "vpa", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "shouldBlockPostpaidVpa", "txnAmount", "", "getPostpaidDisableMessage", "context", "Landroid/content/Context;", "getAvailableLimitForEnabledPostpaid", "(D)Ljava/lang/Double;", "applyPostpaidEligibilityToPromoItem", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "getStoredEligibility", "Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityResponse;", "getEligibilityPayload", "Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityBaseResponse;", "shouldShowPostpaidAvailableLimit", "isPostpaidAccountActive", "payload", "isEligibleForTxnAmount", "isPostpaidInstrumentUsable", "getGreyOutMessage", "fetchPostpaidEligibility", "", "continuation", "Lkotlin/coroutines/Continuation;", "fetchPostpaidEligibilityAsync", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPostpaidEligibilityForBalance", "listener", "Lnet/one97/paytm/nativesdk/Utils/UpiPostpaidEligibilityHelper$PostpaidBalanceFetchListener;", "sendPostpaidEligibilityEvent", "success", "errorCode", "PostpaidBalanceFetchListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPostpaidEligibilityHelper {
    public static final int $stable = 0;
    public static final UpiPostpaidEligibilityHelper INSTANCE = new UpiPostpaidEligibilityHelper();
    private static final String TAG = "UpiPostpaidEligibility";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/UpiPostpaidEligibilityHelper$PostpaidBalanceFetchListener;", "", "onSuccess", "", "onError", "isTimeout", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PostpaidBalanceFetchListener {
        void onError(boolean isTimeout);

        void onSuccess();
    }

    private UpiPostpaidEligibilityHelper() {
    }

    @JvmStatic
    public static final void fetchPostpaidEligibility(Context context, final Continuation<Object> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        if (context == null || !DeviceInfoUtils.isPaytmApp(context) || !hasPostpaidInUpiProfile()) {
            continuation.resumeWith(Result.m429constructorimpl("resumed"));
            return;
        }
        UpiPushCallbackListener upiCallBackListener = PaytmSDK.getUpiCallBackListener();
        if (upiCallBackListener == null) {
            continuation.resumeWith(Result.m429constructorimpl("resumed"));
        } else {
            upiCallBackListener.fetchPostpaidEligibility(context, new UpiPushCallbackListener.PostpaidEligibilityCallback() { // from class: net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper.fetchPostpaidEligibility.1
                @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.PostpaidEligibilityCallback
                public void onError(NetworkResponse networkResponse, boolean isTimeout) {
                    DirectPaymentBL.getInstance().setUpiPostpaidEligibility(null);
                    continuation.resumeWith(Result.m429constructorimpl("resumed"));
                }

                @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.PostpaidEligibilityCallback
                public void onSuccess(String rawResponse, NativePostpaidEligibilityResponse parsedResponse) {
                    Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
                    DirectPaymentBL.getInstance().setUpiPostpaidEligibility(parsedResponse);
                    if (parsedResponse != null) {
                        parsedResponse.isPostpaidEligibilitySuccess();
                    }
                    continuation.resumeWith(Result.m429constructorimpl("resumed"));
                }
            });
        }
    }

    @JvmStatic
    public static final void fetchPostpaidEligibilityForBalance(Context context, final PostpaidBalanceFetchListener listener) {
        if (context == null || listener == null || !DeviceInfoUtils.isPaytmApp(context)) {
            if (listener != null) {
                listener.onError(false);
            }
        } else {
            UpiPushCallbackListener upiCallBackListener = PaytmSDK.getUpiCallBackListener();
            if (upiCallBackListener == null) {
                listener.onError(false);
            } else {
                upiCallBackListener.fetchPostpaidEligibility(context, new UpiPushCallbackListener.PostpaidEligibilityCallback() { // from class: net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper.fetchPostpaidEligibilityForBalance.1
                    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.PostpaidEligibilityCallback
                    public void onError(NetworkResponse networkResponse, boolean isTimeout) {
                        DirectPaymentBL.getInstance().setUpiPostpaidEligibility(null);
                        UpiPostpaidEligibilityHelper.sendPostpaidEligibilityEvent(false, networkResponse != null ? Integer.valueOf(networkResponse.statusCode).toString() : null);
                        listener.onError(isTimeout);
                    }

                    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.PostpaidEligibilityCallback
                    public void onSuccess(String rawResponse, NativePostpaidEligibilityResponse parsedResponse) {
                        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
                        DirectPaymentBL.getInstance().setUpiPostpaidEligibility(parsedResponse);
                        if (parsedResponse == null || !parsedResponse.isPostpaidEligibilitySuccess()) {
                            UpiPostpaidEligibilityHelper.sendPostpaidEligibilityEvent(false, parsedResponse != null ? parsedResponse.getCode() : null);
                            listener.onError(false);
                        } else {
                            UpiPostpaidEligibilityHelper.sendPostpaidEligibilityEvent$default(true, null, 2, null);
                            listener.onSuccess();
                        }
                    }
                });
            }
        }
    }

    @JvmStatic
    public static final Double getAvailableLimitForEnabledPostpaid(double txnAmount) {
        NativePostpaidEligibilityBaseResponse eligibilityPayload = getEligibilityPayload();
        if (eligibilityPayload != null && isPostpaidAccountActive(eligibilityPayload) && isEligibleForTxnAmount(eligibilityPayload, txnAmount)) {
            return eligibilityPayload.getAvailableLimit();
        }
        return null;
    }

    @JvmStatic
    public static final NativePostpaidEligibilityBaseResponse getEligibilityPayload() {
        NativePostpaidEligibilityResponse storedEligibility = getStoredEligibility();
        if (storedEligibility != null) {
            return storedEligibility.eligibilityPayload();
        }
        return null;
    }

    @JvmStatic
    public static final String getGreyOutMessage(NativePostpaidEligibilityBaseResponse payload) {
        String message;
        if (payload == null || (message = payload.getMessage()) == null || StringsKt.isBlank(message)) {
            return null;
        }
        return message;
    }

    @JvmStatic
    public static final String getPostpaidDisableMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String greyOutMessage = getGreyOutMessage(getEligibilityPayload());
        if (greyOutMessage != null) {
            return greyOutMessage;
        }
        String string = context.getString(R.string.pg_native_insufficent_balance);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    public static final NativePostpaidEligibilityResponse getStoredEligibility() {
        return DirectPaymentBL.getInstance().getUpiPostpaidEligibility();
    }

    @JvmStatic
    public static final boolean hasPostpaidInUpiProfile() {
        return hasPostpaidInUpiProfile(DirectPaymentBL.getInstance().getUpiProfile());
    }

    @JvmStatic
    public static final boolean hasPostpaidUpiInstrument(UpiCombinationResponse upiCombinationResponse) {
        List<VpaBankAccountDetail> sourcePaymentInstrumentList;
        if (upiCombinationResponse != null && (sourcePaymentInstrumentList = upiCombinationResponse.getSourcePaymentInstrumentList()) != null) {
            List<VpaBankAccountDetail> list = sourcePaymentInstrumentList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    SourceMeta sourceMeta = ((VpaBankAccountDetail) it2.next()).getSourceMeta();
                    if (sourceMeta != null && sourceMeta.isPostpaidUser()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isEligibleForTxnAmount(NativePostpaidEligibilityBaseResponse payload, double txnAmount) {
        Double usableLimit;
        return (payload == null || (usableLimit = payload.getUsableLimit()) == null || usableLimit.doubleValue() < txnAmount) ? false : true;
    }

    @JvmStatic
    public static final boolean isPostpaidAccountActive(NativePostpaidEligibilityBaseResponse payload) {
        return StringsKt.equals(payload != null ? payload.getAccountStatus() : null, "ACTIVE", true);
    }

    @JvmStatic
    public static final boolean isPostpaidInstrumentUsable(double txnAmount) {
        NativePostpaidEligibilityBaseResponse eligibilityPayload = getEligibilityPayload();
        if (eligibilityPayload == null) {
            return true;
        }
        return isPostpaidAccountActive(eligibilityPayload) && isEligibleForTxnAmount(eligibilityPayload, txnAmount);
    }

    @JvmStatic
    public static final boolean isPostpaidVpa(VpaBankAccountDetail vpa) {
        SourceMeta sourceMeta;
        return (vpa == null || (sourceMeta = vpa.getSourceMeta()) == null || !sourceMeta.isPostpaidUser()) ? false : true;
    }

    @JvmStatic
    public static final void sendPostpaidEligibilityEvent(boolean success, String errorCode) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "upi_postpaid_eligibility_fetch", success ? "Y" : "N", errorCode, null, null, null, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
    }

    public static /* synthetic */ void sendPostpaidEligibilityEvent$default(boolean z10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        sendPostpaidEligibilityEvent(z10, str);
    }

    @JvmStatic
    public static final boolean shouldBlockPostpaidVpa(double txnAmount) {
        if (getEligibilityPayload() == null) {
            return false;
        }
        return !isPostpaidInstrumentUsable(txnAmount);
    }

    @JvmStatic
    public static final boolean shouldShowPostpaidAvailableLimit() {
        return GTMLoader.getBoolean(SDKConstants.KEY_SHOW_UPI_POSTPAID_AVAILABLE_LIMIT, true);
    }

    public final Object fetchPostpaidEligibilityAsync(Context context, Continuation<Object> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        fetchPostpaidEligibility(context, safeContinuation);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @JvmStatic
    public static final String applyPostpaidEligibilityToPromoItem(PromoPayOptionAdapterParam item, VpaBankAccountDetail vpa, double txnAmount, Context context) {
        NativePostpaidEligibilityBaseResponse eligibilityPayload;
        Intrinsics.checkNotNullParameter(item, gVZkz.HGrimcXMbHeLJw);
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isPostpaidVpa(vpa) || (eligibilityPayload = getEligibilityPayload()) == null) {
            return null;
        }
        if (!isPostpaidAccountActive(eligibilityPayload) || !isEligibleForTxnAmount(eligibilityPayload, txnAmount)) {
            item.setVpaDisabled(true);
            return getPostpaidDisableMessage(context);
        }
        Double availableLimitForEnabledPostpaid = getAvailableLimitForEnabledPostpaid(txnAmount);
        if (availableLimitForEnabledPostpaid != null) {
            item.setUpiBankBalance(Double.valueOf(availableLimitForEnabledPostpaid.doubleValue()));
        }
        return null;
    }

    @JvmStatic
    public static final boolean hasPostpaidInUpiProfile(UpiProfile upiProfile) {
        ResponseDetails respDetails;
        ProfileData profileDetail;
        List<VpaBankAccountDetail> bankAccounts;
        if (upiProfile != null && (respDetails = upiProfile.getRespDetails()) != null && (profileDetail = respDetails.getProfileDetail()) != null && (bankAccounts = profileDetail.getBankAccounts()) != null) {
            List<VpaBankAccountDetail> list = bankAccounts;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    SourceMeta sourceMeta = ((VpaBankAccountDetail) it2.next()).getSourceMeta();
                    if (sourceMeta != null && sourceMeta.isPostpaidUser()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
