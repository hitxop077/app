package net.one97.paytm.phoenix.provider;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.phoenix.util.ZTkvew3;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jr\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0016`\u0017H\u0016R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixCommonRequestNetworkProvider;", "Lnet/one97/paytm/phoenix/provider/NetworkRequestProvider;", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "networkRequest", "", "url", "context", "Landroid/content/Context;", "headersMap", "", "methodType", "requestBodyObject", "Lorg/json/JSONObject;", "response", "Lnet/one97/paytm/phoenix/provider/NetworkRequestProvider$NetworkRequestResponseListener;", "paramsMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixCommonRequestNetworkProvider implements NetworkRequestProvider {
    public static final int $stable = 0;
    private final String TAG = PhoenixCommonRequestNetworkProvider.class.getName();

    @Override // net.one97.paytm.phoenix.provider.NetworkRequestProvider
    public void networkRequest(String url, Context context, Map<String, String> headersMap, String methodType, JSONObject requestBodyObject, final NetworkRequestProvider.NetworkRequestResponseListener response, HashMap<String, Object> paramsMap) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodType, "methodType");
        Intrinsics.checkNotNullParameter(requestBodyObject, "requestBodyObject");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        CJRCommonNetworkCall.MethodType methodTypeELbhX59K = new ZTkvew3().eLbhX59K(methodType);
        ZTkvew3 zTkvew3 = new ZTkvew3();
        Object obj = paramsMap.get("verticalName");
        paramsMap.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, zTkvew3.zDWsfFRp(obj instanceof String ? (String) obj : null));
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = new ZTkvew3().eszJ2B0a(context, url, new PaytmCommonApiListener() { // from class: net.one97.paytm.phoenix.provider.PhoenixCommonRequestNetworkProvider$networkRequest$request$1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) throws JSONException {
                JSONObject jSONObject;
                Exception e10;
                Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
                Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
                String unused = this.this$0.TAG;
                HashMap map = new HashMap();
                NetworkResponse networkResponse = networkCustomError.networkResponse;
                Map<String, String> map2 = networkResponse != null ? networkResponse.headers : null;
                if (map2 != null) {
                    for (String str : map2.keySet()) {
                        List listListOf = CollectionsKt.listOf(map2.get(str));
                        Intrinsics.checkNotNull(listListOf, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        map.put(str, listListOf);
                    }
                }
                NetworkResponse networkResponse2 = networkCustomError.networkResponse;
                byte[] bArr = networkResponse2 != null ? networkResponse2.data : null;
                JSONObject jSONObject2 = new JSONObject();
                if (bArr != null) {
                    PhoenixCommonRequestNetworkProvider phoenixCommonRequestNetworkProvider = this.this$0;
                    String str2 = new String(bArr, Charsets.UTF_8);
                    String unused2 = phoenixCommonRequestNetworkProvider.TAG;
                    try {
                        jSONObject = new JSONObject(str2);
                        try {
                            Unit unit = Unit.INSTANCE;
                        } catch (Exception e11) {
                            e10 = e11;
                            String unused3 = phoenixCommonRequestNetworkProvider.TAG;
                            e10.getMessage();
                            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, "wrong data format");
                        }
                    } catch (Exception e12) {
                        jSONObject = jSONObject2;
                        e10 = e12;
                    }
                    jSONObject2 = jSONObject;
                }
                response.onErrorResponse(i10, networkCustomError.mErrorType.toString(), jSONObject2.toString());
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel dataModel) {
                Intrinsics.checkNotNullParameter(dataModel, "dataModel");
                String unused = this.this$0.TAG;
                Vi.LNd998w lNd998w = (Vi.LNd998w) dataModel;
                HashMap map = new HashMap();
                Map<String, String> map2 = lNd998w.getNetworkResponse().headers;
                for (String str : map2.keySet()) {
                    List listListOf = CollectionsKt.listOf(map2.get(str));
                    Intrinsics.checkNotNull(listListOf, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    map.put(str, listListOf);
                }
                response.onResponse(lNd998w.getNetworkResponse().statusCode, "Success", lNd998w.getResponseRaw());
            }
        }, headersMap, null, methodTypeELbhX59K, requestBodyObject.toString(), new Vi.LNd998w(), CJRCommonNetworkCall.UserFacing.USER_FACING, MapsKt.toMutableMap(paramsMap));
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.performNetworkRequest();
        }
    }
}
