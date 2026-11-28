package p319kc;

import android.content.Context;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.GzipUtils;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.phoenix.provider.PhoenixHttpProvider;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 implements PhoenixHttpProvider {
    public final String eszJ2B0a = W7Cnq5.class.getName();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ PhoenixHttpProvider.PhoenixHttpResponseListener vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        public MY3jR(PhoenixHttpProvider.PhoenixHttpResponseListener phoenixHttpResponseListener, boolean z10, String str) {
            this.vo5p9AUA = phoenixHttpResponseListener;
            this.gmzPK = z10;
            this.zYD7SXW6 = str;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel PBNetworkDataModel, PBNetworkCustomError networkCustomError) throws JSONException {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(PBNetworkDataModel, "PBNetworkDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            HashMap<String, List<String>> map = new HashMap<>();
            PBNetworkResponse pBNetworkResponse = networkCustomError.networkResponse;
            Map<String, String> map2 = pBNetworkResponse != null ? pBNetworkResponse.headers : null;
            if (map2 != null) {
                for (String str : map2.keySet()) {
                    List<String> listListOf = CollectionsKt.listOf(map2.get(str));
                    Intrinsics.checkNotNull(listListOf, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    map.put(str, listListOf);
                }
            }
            PBNetworkResponse pBNetworkResponse2 = networkCustomError.networkResponse;
            byte[] bArr = pBNetworkResponse2 != null ? pBNetworkResponse2.data : null;
            JSONObject jSONObject2 = new JSONObject();
            if (bArr != null) {
                boolean z10 = this.gmzPK;
                W7Cnq5 w7Cnq5 = W7Cnq5.this;
                String str2 = this.zYD7SXW6;
                if (z10 && map2 != null && map2.containsKey("content-encoding") && StringsKt.equals$default(map2.get("content-encoding"), "gzip", false, 2, null)) {
                    jSONObject = new JSONObject(GzipUtils.convertString(GzipUtils.convertReader(bArr)));
                } else {
                    try {
                        String str3 = new String(bArr, Charsets.UTF_8);
                        String unused = w7Cnq5.eszJ2B0a;
                        jSONObject = new JSONObject(str3);
                        try {
                            Unit unit = Unit.INSTANCE;
                        } catch (Exception e10) {
                            e = e10;
                            jSONObject2 = jSONObject;
                            String unused2 = w7Cnq5.eszJ2B0a;
                            e.getMessage();
                            PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
                            pBHawkEyePayload.setVerticalName(PBCommonNetworkCall.VerticalId.PB_H5.toString());
                            pBHawkEyePayload.setFlownName("Phoenix_Http_Bridge_Wrong_data_format");
                            pBHawkEyePayload.setCustomMessage("Exception while parsing data. Wrong data format");
                            pBHawkEyePayload.setErrorMsg(e.getMessage());
                            pBHawkEyePayload.setUri(str2);
                            CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                            if (cJRJarvisApplicationAXYSYCVY != null) {
                                PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, PBHawkeyeErrorHandler.EventType.LocalError.getStringValue(), cJRJarvisApplicationAXYSYCVY, true);
                            }
                            jSONObject2.put(AddMoneyConstants.THIRD_PARTY_ERROR, "wrong data format");
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
                jSONObject2 = jSONObject;
            }
            this.vo5p9AUA.onResponse(i10, networkCustomError.mErrorType.toString(), jSONObject2.toString(), map);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel dataModel) {
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            HashMap<String, List<String>> map = new HashMap<>();
            Map<String, String> map2 = dataModel.getNetworkResponse().headers;
            for (String str : map2.keySet()) {
                List<String> listListOf = CollectionsKt.listOf(map2.get(str));
                Intrinsics.checkNotNull(listListOf, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                map.put(str, listListOf);
            }
            String unused = W7Cnq5.this.eszJ2B0a;
            if (!(dataModel instanceof GU39Hcg)) {
                String unused2 = W7Cnq5.this.eszJ2B0a;
                this.vo5p9AUA.onResponse(N1vNRFSd.njNibPNp.eszJ2B0a(), NetworkCustomError.ErrorType.ParsingError.toString(), "", map);
            } else {
                GU39Hcg gU39Hcg = (GU39Hcg) dataModel;
                this.vo5p9AUA.onResponse(gU39Hcg.getNetworkResponse().statusCode, "Success", gU39Hcg.getResponseRaw(), map);
            }
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixHttpProvider
    public void logAdditionalNetworkData(String requestId, Map additionalParams) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixHttpProvider
    public String performRequest(String str, String str2, Map map, String str3, Context context, PhoenixHttpProvider.PhoenixHttpResponseListener response, Map map2) {
        Intrinsics.checkNotNullParameter(response, "response");
        PBCommonNetworkCall.MethodType methodTypeAXYSYCVY = new HicDZW().aXYSYCVY(str3);
        Object obj = map2 != null ? map2.get("handleGzipErrorResponse") : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        map2.put(SFMiYa.CST_NEW_FLOW_VERTICAL_ID, map2.get("verticalName"));
        PBCommonNetworkCall pBCommonNetworkCallEszJ2B0a = new HicDZW().eszJ2B0a(context, str, new MY3jR(response, zBooleanValue, str), map, null, methodTypeAXYSYCVY, str2, new GU39Hcg(), PBCommonNetworkCall.UserFacing.USER_FACING, map2);
        if (pBCommonNetworkCallEszJ2B0a != null) {
            pBCommonNetworkCallEszJ2B0a.performNetworkRequest();
        }
        return null;
    }
}
