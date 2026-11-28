package net.one97.paytm.phoenix.provider;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.util.ZTkvew3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J,\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0096\u0001\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182&\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001aj\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\u001b2.\u0010\u001c\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u001aj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u0001`\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006#"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProvider;", "<init>", "()V", "checkConsentStatus", "", "clientId", "", "activity", "Landroid/content/Context;", "consentData", "Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProvider$RevokeConsentProviderListener;", "clearCacheForMiniApp", "aId", "updateConsentStatus", "isConsentFlow", "", "consentErrorHandling", "p2", "Lcom/paytm/network/model/NetworkCustomError;", "networkHit", "context", "url", "methodType", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "qParams", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "callback", "Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProviderImpl$ApiHitCallback;", ScanNPayPaymentsConstants.BODY, "ApiHitCallback", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixRevokeConsentProviderImpl implements PhoenixRevokeConsentProvider {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProviderImpl$ApiHitCallback;", "", "onApiSuccess", "", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "onApiFailure", "p2", "Lcom/paytm/network/model/NetworkCustomError;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ApiHitCallback {
        void onApiFailure(IJRPaytmDataModel model, NetworkCustomError p10);

        void onApiSuccess(IJRPaytmDataModel model);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void consentErrorHandling(NetworkCustomError p10) {
        NetworkResponse networkResponse;
        byte[] bArr;
        if (p10 == null || (networkResponse = p10.networkResponse) == null || (bArr = networkResponse.data) == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
            jSONObject.optString("message");
            if (jSONObject.has("code")) {
                Objects.toString(jSONObject.get("code"));
                Object obj = jSONObject.get("code");
                if (!Intrinsics.areEqual(obj, "ER_4500") && !Intrinsics.areEqual(obj, "ER_4501") && !Intrinsics.areEqual(obj, "ER_4003") && !Intrinsics.areEqual(obj, "ER_4002") && !Intrinsics.areEqual(obj, "ER_5009")) {
                    Intrinsics.areEqual(obj, "ER_5005");
                }
            }
        } catch (JSONException e10) {
            e10.getMessage();
        }
    }

    private final void networkHit(Context context, String url, CJRCommonNetworkCall.MethodType methodType, HashMap<String, String> headers, HashMap<String, String> qParams, IJRPaytmDataModel model, final ApiHitCallback callback, String body) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("setDefaultParamsNeeded", Boolean.TRUE);
        linkedHashMap.put("timeOut", 180000);
        linkedHashMap.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, CJRCommonNetworkCall.VerticalId.f809H5);
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = new ZTkvew3().eszJ2B0a(context, url, new PaytmCommonApiListener() { // from class: net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProviderImpl$networkHit$request$1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int p10, IJRPaytmDataModel p11, NetworkCustomError p12) {
                callback.onApiFailure(p11, p12);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel model2) {
                callback.onApiSuccess(model2);
            }
        }, headers, qParams, methodType, body, model, CJRCommonNetworkCall.UserFacing.SILENT, linkedHashMap);
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.performNetworkRequest();
        }
    }

    public static /* synthetic */ void networkHit$default(PhoenixRevokeConsentProviderImpl phoenixRevokeConsentProviderImpl, Context context, String str, CJRCommonNetworkCall.MethodType methodType, HashMap map, HashMap map2, IJRPaytmDataModel iJRPaytmDataModel, ApiHitCallback apiHitCallback, String str2, int i10, Object obj) {
        phoenixRevokeConsentProviderImpl.networkHit(context, str, methodType, map, map2, iJRPaytmDataModel, apiHitCallback, (i10 & 128) != 0 ? null : str2);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider
    public void checkConsentStatus(String clientId, Context activity, final PhoenixRevokeConsentProvider.RevokeConsentProviderListener consentData) {
        Intrinsics.checkNotNullParameter(consentData, "consentData");
        HashMap map = new HashMap();
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(activity));
        map.put("client_id", clientId);
        BgOcqi.eLbhX59K(activity);
        HashMap map2 = new HashMap();
        map2.put("locale=", SDKConstants.GA_LABEL_ENG_LANG);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = true;
        networkHit$default(this, activity, net.one97.paytm.phoenix.util.SFMiYa.eszJ2B0a.eLbhX59K(), CJRCommonNetworkCall.MethodType.GET, map, map2, new Vi.LNd998w(), new ApiHitCallback() { // from class: net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProviderImpl.checkConsentStatus.1
            @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProviderImpl.ApiHitCallback
            public void onApiFailure(IJRPaytmDataModel model, NetworkCustomError p10) throws JSONException {
                NetworkResponse networkResponse;
                byte[] bArr;
                if (model != null) {
                    model.getNetworkResponse();
                }
                booleanRef.element = false;
                String str = null;
                if (p10 != null && (networkResponse = p10.networkResponse) != null && (bArr = networkResponse.data) != null) {
                    JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
                    if (jSONObject.has("code")) {
                        Object obj = jSONObject.get("code");
                        if (obj instanceof String) {
                            str = (String) obj;
                        }
                    }
                }
                consentData.getConsentData(booleanRef2.element, booleanRef.element, str);
                this.consentErrorHandling(p10);
            }

            @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProviderImpl.ApiHitCallback
            public void onApiSuccess(IJRPaytmDataModel model) {
                if (model == null || !(model instanceof Vi.LNd998w)) {
                    return;
                }
                booleanRef.element = true;
                JSONObject jSONObject = new JSONObject(((Vi.LNd998w) model).getResponseRaw());
                jSONObject.toString();
                Object objOpt = jSONObject.opt("response");
                JSONObject jSONObject2 = objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
                if (jSONObject2 != null) {
                    booleanRef2.element = jSONObject2.optBoolean("consentGiven");
                }
                PhoenixRevokeConsentProvider.RevokeConsentProviderListener.DefaultImpls.getConsentData$default(consentData, booleanRef2.element, booleanRef.element, null, 4, null);
            }
        }, null, 128, null);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider
    public void clearCacheForMiniApp(String aId, Context activity) {
        Intrinsics.checkNotNullParameter(aId, "aId");
        net.one97.paytm.h5.provider.RFQ3AA8.eszJ2B0a.yxejkub(aId);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider
    public void updateConsentStatus(String clientId, Context activity, boolean isConsentFlow, final PhoenixRevokeConsentProvider.RevokeConsentProviderListener consentData) {
        Intrinsics.checkNotNullParameter(consentData, "consentData");
        HashMap<String, String> map = new HashMap<>();
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(activity));
        map.put("client_id", clientId);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        String string = new JSONObject().put("consent", isConsentFlow).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        networkHit(activity, net.one97.paytm.phoenix.util.SFMiYa.eszJ2B0a.qLLw0g(), CJRCommonNetworkCall.MethodType.POST, map, null, new p654vd.MY3jR(), new ApiHitCallback() { // from class: net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProviderImpl.updateConsentStatus.1
            @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProviderImpl.ApiHitCallback
            public void onApiFailure(IJRPaytmDataModel model, NetworkCustomError p10) {
                byte[] bArr;
                if (model != null) {
                    model.getNetworkResponse();
                }
                booleanRef.element = false;
                String str = null;
                if (p10 != null) {
                    try {
                        NetworkResponse networkResponse = p10.networkResponse;
                        if (networkResponse != null && (bArr = networkResponse.data) != null) {
                            JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
                            if (jSONObject.has("code")) {
                                Object obj = jSONObject.get("code");
                                if (obj instanceof String) {
                                    str = (String) obj;
                                }
                            }
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                }
                PhoenixRevokeConsentProvider.RevokeConsentProviderListener.DefaultImpls.getConsentData$default(consentData, false, booleanRef.element, str, 1, null);
                this.consentErrorHandling(p10);
            }

            @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProviderImpl.ApiHitCallback
            public void onApiSuccess(IJRPaytmDataModel model) {
                if (model == null || !(model instanceof p654vd.MY3jR)) {
                    return;
                }
                int i10 = ((p654vd.MY3jR) model).getNetworkResponse().statusCode;
                booleanRef.element = true;
                PhoenixRevokeConsentProvider.RevokeConsentProviderListener.DefaultImpls.getConsentData$default(consentData, false, true, null, 5, null);
            }
        }, string);
    }
}
