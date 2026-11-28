package net.one97.paytm.phoenix.provider;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.GzipUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.phoenix.util.ZTkvew3;
import net.one97.paytm.utils.FtzTzIH2;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fH\u0016Jl\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0011H\u0016J4\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixHTTPRequestProvider;", "Lnet/one97/paytm/phoenix/provider/PhoenixHttpProvider;", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "logAdditionalNetworkData", "", "requestId", "additionalParams", "", "performRequest", "url", "data", "headersMap", "", "method", "context", "Landroid/content/Context;", "response", "Lnet/one97/paytm/phoenix/provider/PhoenixHttpProvider$PhoenixHttpResponseListener;", "paramsMap", "", "pushWrongDataFormatError", "flowName", "customMessage", "errorMessage", "uri", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixHTTPRequestProvider implements PhoenixHttpProvider {
    public static final int $stable = 0;
    private final String TAG = PhoenixHTTPRequestProvider.class.getName();

    @Override // net.one97.paytm.phoenix.provider.PhoenixHttpProvider
    public void logAdditionalNetworkData(String requestId, Map<String, String> additionalParams) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        for (Map.Entry<String, String> entry : additionalParams.entrySet()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m429constructorimpl((String) mapCreateMapBuilder.put(net.one97.paytm.network.XbU7b.valueOf(entry.getKey()), entry.getValue()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
        net.one97.paytm.network.AAnYcst.eszJ2B0a.aXYSYCVY(requestId, MapsKt.build(mapCreateMapBuilder));
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixHttpProvider
    public String performRequest(final String url, String data, Map<String, String> headersMap, String method, final Context context, final PhoenixHttpProvider.PhoenixHttpResponseListener response, Map<String, Object> paramsMap) {
        Intrinsics.checkNotNullParameter(response, "response");
        Object obj = paramsMap != null ? paramsMap.get("enableIpv6") : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        Boolean bool2 = Boolean.TRUE;
        Intrinsics.areEqual(bool, bool2);
        Object obj2 = paramsMap != null ? paramsMap.get("enableOkhttp") : null;
        Intrinsics.areEqual(obj2 instanceof Boolean ? (Boolean) obj2 : null, bool2);
        Object obj3 = paramsMap != null ? paramsMap.get("enableNetworkSwitch") : null;
        Intrinsics.areEqual(obj3 instanceof Boolean ? (Boolean) obj3 : null, bool2);
        Object obj4 = paramsMap != null ? paramsMap.get("setZrt") : null;
        Intrinsics.areEqual(obj4 instanceof Boolean ? (Boolean) obj4 : null, bool2);
        Object obj5 = paramsMap != null ? paramsMap.get("setApt") : null;
        Intrinsics.areEqual(obj5 instanceof Boolean ? (Boolean) obj5 : null, bool2);
        Object obj6 = paramsMap != null ? paramsMap.get("setNonce") : null;
        String str = obj6 instanceof String ? (String) obj6 : null;
        boolean z10 = str == null || StringsKt.isBlank(str);
        CJRCommonNetworkCall.MethodType methodTypeELbhX59K = new ZTkvew3().eLbhX59K(method);
        Object obj7 = paramsMap != null ? paramsMap.get("handleGzipErrorResponse") : null;
        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Boolean");
        final boolean zBooleanValue = ((Boolean) obj7).booleanValue();
        if (paramsMap != null) {
            paramsMap.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, paramsMap.get("verticalName"));
        }
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = new ZTkvew3().eszJ2B0a(context, url, new PaytmCommonApiListener() { // from class: net.one97.paytm.phoenix.provider.PhoenixHTTPRequestProvider$performRequest$request$1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel dataModel) {
                Intrinsics.checkNotNullParameter(dataModel, "dataModel");
                HashMap<String, List<String>> map = new HashMap<>();
                Map<String, String> map2 = dataModel.getNetworkResponse().headers;
                for (String str2 : map2.keySet()) {
                    List<String> listListOf = CollectionsKt.listOf(map2.get(str2));
                    Intrinsics.checkNotNull(listListOf, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    map.put(str2, listListOf);
                }
                String unused = this.this$0.TAG;
                if (!(dataModel instanceof Vi.LNd998w)) {
                    String unused2 = this.this$0.TAG;
                    response.onResponse(net.one97.paytm.phoenix.plugin.N1vNRFSd.njNibPNp.eszJ2B0a(), NetworkCustomError.ErrorType.ParsingError.toString(), "", map);
                } else {
                    Vi.LNd998w lNd998w = (Vi.LNd998w) dataModel;
                    response.onResponse(lNd998w.getNetworkResponse().statusCode, "Success", lNd998w.getResponseRaw(), map);
                }
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) throws JSONException {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
                Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
                HashMap<String, List<String>> map = new HashMap<>();
                NetworkResponse networkResponse = networkCustomError.networkResponse;
                Map<String, String> map2 = networkResponse != null ? networkResponse.headers : null;
                if (map2 != null) {
                    for (String str2 : map2.keySet()) {
                        List<String> listListOf = CollectionsKt.listOf(map2.get(str2));
                        Intrinsics.checkNotNull(listListOf, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        map.put(str2, listListOf);
                    }
                }
                NetworkResponse networkResponse2 = networkCustomError.networkResponse;
                byte[] bArr = networkResponse2 != null ? networkResponse2.data : null;
                JSONObject jSONObject2 = new JSONObject();
                if (bArr != null) {
                    boolean z11 = zBooleanValue;
                    PhoenixHTTPRequestProvider phoenixHTTPRequestProvider = this.this$0;
                    String str3 = url;
                    Context context2 = context;
                    if (z11 && map2 != null && map2.containsKey("content-encoding") && StringsKt.equals$default(map2.get("content-encoding"), "gzip", false, 2, null)) {
                        jSONObject = new JSONObject(GzipUtils.convertString(GzipUtils.convertReader(bArr)));
                    } else {
                        try {
                            String str4 = new String(bArr, Charsets.UTF_8);
                            String unused = phoenixHTTPRequestProvider.TAG;
                            jSONObject = new JSONObject(str4);
                            try {
                                Unit unit = Unit.INSTANCE;
                            } catch (Exception e10) {
                                e = e10;
                                jSONObject2 = jSONObject;
                                String unused2 = phoenixHTTPRequestProvider.TAG;
                                e.getMessage();
                                phoenixHTTPRequestProvider.pushWrongDataFormatError(jGfEYZZVjlBl.VEqSZcXKeVv, "Exception while parsing data. Wrong data format", e.getMessage(), str3, context2);
                                jSONObject2.put(AddMoneyConstants.THIRD_PARTY_ERROR, "wrong data format");
                            }
                        } catch (Exception e11) {
                            e = e11;
                        }
                    }
                    jSONObject2 = jSONObject;
                }
                response.onResponse(i10, networkCustomError.mErrorType.toString(), jSONObject2.toString(), map);
            }
        }, headersMap, null, methodTypeELbhX59K, data, new Vi.LNd998w(), CJRCommonNetworkCall.UserFacing.USER_FACING, paramsMap);
        if (Intrinsics.areEqual(paramsMap.get("enableAdditionalLogging"), bool2)) {
            if (cJRCommonNetworkCallEszJ2B0a != null) {
                return cJRCommonNetworkCallEszJ2B0a.performNetworkRequestWithId();
            }
            return null;
        }
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.performNetworkRequest();
        }
        return null;
    }

    public final void pushWrongDataFormatError(String flowName, String customMessage, String errorMessage, String uri, Context context) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        HashMap map = new HashMap();
        map.put("flowName", flowName);
        map.put("customMessage", customMessage);
        map.put("errorMessage", errorMessage);
        map.put("uri", uri);
        FtzTzIH2.aXYSYCVY(map, context);
    }
}
