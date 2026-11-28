package net.one97.paytm.ups.network;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.ups.exception.UpsException;
import net.one97.paytm.ups.network.model.consent.ConsentStatus;
import net.one97.paytm.ups.network.model.consent.ConsentUpdateResponse;
import net.one97.paytm.ups.network.model.consent.MultiPutConsentResponse;
import net.one97.paytm.ups.sdk.UpsSdkInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J:\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0016JD\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0002J0\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00172\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J0\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00172\u0006\u0010\u0010\u001a\u00020\u000fH\u0002JA\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001fH\u0000¢\u0006\u0002\b R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lnet/one97/paytm/ups/network/UpsNetwork;", "Lnet/one97/paytm/ups/network/UpsNetworkHelper;", "<init>", "()V", "upsSdkInterface", "Lnet/one97/paytm/ups/sdk/UpsSdkInterface;", "initUpsSdkHelper", "", "putConsentNetworkCall", "Lcom/paytm/network/CJRCommonNetworkCall;", "context", "Landroid/content/Context;", "responseHandler", "Lcom/paytm/network/listener/PaytmCommonApiListener;", ScanNPayPaymentsConstants.BODY, "", "requestId", "multiPut", "forceReceiveOnUiThread", "putConsentNetworkCallInternal", "url", "getConsentNetworkCall", "consentKeys", "", "getConsentNetworkCallInternal", "getNetworkCallBuilder", "Lcom/paytm/network/CJRCommonNetworkCallBuilder;", "listener", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "headers", "", "getNetworkCallBuilder$ups_sdk_release", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpsNetwork implements UpsNetworkHelper {
    public static final UpsNetwork INSTANCE = new UpsNetwork();
    private static UpsSdkInterface upsSdkInterface;

    private UpsNetwork() {
    }

    private final CJRCommonNetworkCall getConsentNetworkCallInternal(Context context, PaytmCommonApiListener responseHandler, List<String> consentKeys, String requestId) {
        UpsSdkInterface upsSdkInterface2 = upsSdkInterface;
        UpsSdkInterface upsSdkInterface3 = null;
        if (upsSdkInterface2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
            upsSdkInterface2 = null;
        }
        String str = upsSdkInterface2.getProvider().getUpsSdkUrlV1() + "?preferenceKeys=" + CollectionsKt.joinToString$default(consentKeys, null, null, null, 0, null, null, 63, null);
        HashMap map = new HashMap();
        UpsSdkInterface upsSdkInterface4 = upsSdkInterface;
        if (upsSdkInterface4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
            upsSdkInterface4 = null;
        }
        String sSOToken = upsSdkInterface4.getSSOToken();
        Intrinsics.checkNotNull(sSOToken);
        map.put("sso-token", sSOToken);
        UpsSdkInterface upsSdkInterface5 = upsSdkInterface;
        if (upsSdkInterface5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
            upsSdkInterface5 = null;
        }
        map.put("appVersion", upsSdkInterface5.getProvider().getAppVersion());
        UpsSdkInterface upsSdkInterface6 = upsSdkInterface;
        if (upsSdkInterface6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
        } else {
            upsSdkInterface3 = upsSdkInterface6;
        }
        map.put("deviceId", upsSdkInterface3.getProvider().getDeviceId());
        map.put("requestId", requestId);
        HashMap map2 = new HashMap();
        CJRCommonNetworkCallBuilder networkCallBuilder$ups_sdk_release = getNetworkCallBuilder$ups_sdk_release(context, str, responseHandler, new ConsentStatus(null, null, null, 7, null), map);
        networkCallBuilder$ups_sdk_release.setType(CJRCommonNetworkCall.MethodType.GET);
        networkCallBuilder$ups_sdk_release.setDefaultParamsNeeded(false);
        networkCallBuilder$ups_sdk_release.setForceReceiveUiThread(false);
        networkCallBuilder$ups_sdk_release.setDefaultParamsNeeded(false);
        networkCallBuilder$ups_sdk_release.setRequestQueryParamsMap(map2);
        return networkCallBuilder$ups_sdk_release.build();
    }

    private final CJRCommonNetworkCall putConsentNetworkCallInternal(Context context, PaytmCommonApiListener responseHandler, String body, String requestId, String url, boolean multiPut, boolean forceReceiveOnUiThread) {
        HashMap map = new HashMap();
        UpsSdkInterface upsSdkInterface2 = upsSdkInterface;
        UpsSdkInterface upsSdkInterface3 = null;
        if (upsSdkInterface2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
            upsSdkInterface2 = null;
        }
        String sSOToken = upsSdkInterface2.getSSOToken();
        Intrinsics.checkNotNull(sSOToken);
        map.put("sso-token", sSOToken);
        UpsSdkInterface upsSdkInterface4 = upsSdkInterface;
        if (upsSdkInterface4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
            upsSdkInterface4 = null;
        }
        map.put("appVersion", upsSdkInterface4.getProvider().getAppVersion());
        UpsSdkInterface upsSdkInterface5 = upsSdkInterface;
        if (upsSdkInterface5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
        } else {
            upsSdkInterface3 = upsSdkInterface5;
        }
        map.put("deviceId", upsSdkInterface3.getProvider().getDeviceId());
        map.put("requestId", requestId);
        map.put("Content-Type", "application/json");
        CJRCommonNetworkCallBuilder networkCallBuilder$ups_sdk_release = getNetworkCallBuilder$ups_sdk_release(context, url, responseHandler, multiPut ? new MultiPutConsentResponse(null, null, null, 7, null) : new ConsentUpdateResponse(null, null, null, 7, null), map);
        networkCallBuilder$ups_sdk_release.setType(CJRCommonNetworkCall.MethodType.PUT);
        networkCallBuilder$ups_sdk_release.setRequestQueryParamsMap(new HashMap());
        networkCallBuilder$ups_sdk_release.setRequestBody(body);
        networkCallBuilder$ups_sdk_release.setDefaultParamsNeeded(false);
        networkCallBuilder$ups_sdk_release.setForceReceiveUiThread(forceReceiveOnUiThread);
        return networkCallBuilder$ups_sdk_release.build();
    }

    public static /* synthetic */ CJRCommonNetworkCall putConsentNetworkCallInternal$default(UpsNetwork upsNetwork, Context context, PaytmCommonApiListener paytmCommonApiListener, String str, String str2, String str3, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        return upsNetwork.putConsentNetworkCallInternal(context, paytmCommonApiListener, str, str2, str3, z10, z11);
    }

    @Override // net.one97.paytm.ups.network.UpsNetworkHelper
    public CJRCommonNetworkCall getConsentNetworkCall(Context context, PaytmCommonApiListener responseHandler, List<String> consentKeys, String requestId) throws UpsException.UpsNotInitializedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        UpsSdkInterface upsSdkInterface2 = upsSdkInterface;
        if (upsSdkInterface2 == null) {
            throw new UpsException.UpsNotInitializedException("UpsSdkInterface is not initialized.", null, 2, null);
        }
        if (upsSdkInterface2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
            upsSdkInterface2 = null;
        }
        if (upsSdkInterface2.isLoggedIn()) {
            return getConsentNetworkCallInternal(context, responseHandler, consentKeys, requestId);
        }
        return null;
    }

    public final CJRCommonNetworkCallBuilder getNetworkCallBuilder$ups_sdk_release(Context context, String url, PaytmCommonApiListener listener, IJRPaytmDataModel model, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(headers, "headers");
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        cJRCommonNetworkCallBuilder.setContext(context);
        cJRCommonNetworkCallBuilder.setUrl(url);
        cJRCommonNetworkCallBuilder.setRequestHeaders(headers);
        cJRCommonNetworkCallBuilder.setModel(model);
        cJRCommonNetworkCallBuilder.setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
        cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(listener);
        cJRCommonNetworkCallBuilder.setScreenName("UpsSdk");
        CJRCommonNetworkCallBuilder verticalId = cJRCommonNetworkCallBuilder.setVerticalId(CJRCommonNetworkCall.VerticalId.SMS);
        Intrinsics.checkNotNullExpressionValue(verticalId, "with(...)");
        return verticalId;
    }

    public final boolean initUpsSdkHelper(UpsSdkInterface upsSdkInterface2) throws UpsException.UpsNotInitializedException {
        if (upsSdkInterface2 == null) {
            throw new UpsException.UpsNotInitializedException("UpsSdkInterface is NULL.", null, 2, null);
        }
        upsSdkInterface = upsSdkInterface2;
        return true;
    }

    @Override // net.one97.paytm.ups.network.UpsNetworkHelper
    public CJRCommonNetworkCall putConsentNetworkCall(Context context, PaytmCommonApiListener responseHandler, String body, String requestId, boolean multiPut, boolean forceReceiveOnUiThread) throws UpsException.UpsNotInitializedException {
        String upsSdkUrlV1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        UpsSdkInterface upsSdkInterface2 = upsSdkInterface;
        UpsSdkInterface upsSdkInterface3 = null;
        if (upsSdkInterface2 == null) {
            throw new UpsException.UpsNotInitializedException("UpsSdkInterface is not initialized.", null, 2, null);
        }
        if (upsSdkInterface2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
            upsSdkInterface2 = null;
        }
        if (!upsSdkInterface2.isLoggedIn()) {
            return null;
        }
        UpsSdkInterface upsSdkInterface4 = upsSdkInterface;
        if (multiPut) {
            if (upsSdkInterface4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
            } else {
                upsSdkInterface3 = upsSdkInterface4;
            }
            upsSdkUrlV1 = upsSdkInterface3.getProvider().getUpsSdkUrlV2();
        } else {
            if (upsSdkInterface4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upsSdkInterface");
            } else {
                upsSdkInterface3 = upsSdkInterface4;
            }
            upsSdkUrlV1 = upsSdkInterface3.getProvider().getUpsSdkUrlV1();
        }
        return putConsentNetworkCallInternal(context, responseHandler, body, requestId, upsSdkUrlV1, multiPut, forceReceiveOnUiThread);
    }
}
