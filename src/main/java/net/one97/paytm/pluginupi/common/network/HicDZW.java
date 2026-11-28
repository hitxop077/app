package net.one97.paytm.pluginupi.common.network;

import android.content.Context;
import android.text.TextUtils;
import com.android.volley.Header;
import com.android.volley.Response;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.NetworkRetryPolicy;
import com.paytm.network.RetryIntervalPolicy;
import com.paytm.network.RetryTimeoutPolicy;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.utils.BgOcqi;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONObject;
import p497q7.SFMiYa;
import p557s7.Timeouts;
import p688wj.O5Z56VT6;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static final String aXYSYCVY = "MT_SDK";
    public static final String eLbhX59K = "PulseEventTimeTracking";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final /* synthetic */ Context gmzPK;
        public String njNibPNp = "";
        public final /* synthetic */ U080F vo5p9AUA;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId zYD7SXW6;

        public AAnYcst(U080F u080f, Context context, CJRCommonNetworkCall.VerticalId verticalId) {
            this.vo5p9AUA = u080f;
            this.gmzPK = context;
            this.zYD7SXW6 = verticalId;
        }

        public String eszJ2B0a() {
            return this.njNibPNp;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            O0DWnU.aXYSYCVY(HicDZW.aXYSYCVY, "handleErrorCode called p0 " + i10 + " p1 " + iJRPaytmDataModel + " p2 " + networkCustomError);
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            lx1jI.yxejkub(this.gmzPK, i10, networkCustomError);
            O0DWnU.eszJ2B0a(HicDZW.eLbhX59K, "In UpiNetworkRequestHandler: " + System.currentTimeMillis() + ", url: " + this.vo5p9AUA.getUrl());
            if (networkCustomError != null) {
                NetworkResponse networkResponse = networkCustomError.networkResponse;
                if (networkResponse == null) {
                    U080F u080f = this.vo5p9AUA;
                    N1vNRFSd n1vNRFSd = new N1vNRFSd(new com.android.volley.NetworkResponse(networkCustomError.getStatusCode(), (byte[]) null, true, System.currentTimeMillis(), (List<Header>) null));
                    NetworkCustomError.ErrorType errorType = networkCustomError.getErrorType();
                    if (errorType != null) {
                        n1vNRFSd.setmErrorType(errorType);
                    }
                    String url = networkCustomError.getUrl();
                    if (url != null) {
                        n1vNRFSd.setUrl(url);
                    }
                    String alertMessage = networkCustomError.getAlertMessage();
                    if (alertMessage != null) {
                        n1vNRFSd.setAlertMessage(alertMessage);
                    }
                    String alertTitle = networkCustomError.getAlertTitle();
                    if (alertTitle != null) {
                        n1vNRFSd.setmAlertTitle(alertTitle);
                    }
                    n1vNRFSd.setRequestSent(networkCustomError.isRequestSent());
                    n1vNRFSd.setStatusCode(networkCustomError.getStatusCode());
                    Response.ErrorListener errorListener = u080f.getErrorListener();
                    if (errorListener != null) {
                        errorListener.onErrorResponse(n1vNRFSd);
                    }
                    String unused = HicDZW.aXYSYCVY;
                    networkCustomError.isRequestSent();
                    NetworkCustomError.ErrorType errorType2 = networkCustomError.getErrorType();
                    networkCustomError.getAlertMessage();
                    networkCustomError.getStatusCode();
                    Objects.toString(errorType2);
                } else if (networkResponse != null) {
                    U080F u080f2 = this.vo5p9AUA;
                    N1vNRFSd n1vNRFSd2 = new N1vNRFSd(new com.android.volley.NetworkResponse(networkResponse.statusCode, networkResponse.data, networkResponse.notModified, networkResponse.networkTimeMs, lx1jI.rtsRj(networkResponse)));
                    try {
                        n1vNRFSd2.setRawErrorCode(networkCustomError.getErrorCode());
                    } catch (Exception e10) {
                        BgOcqi.eszJ2B0a.aXYSYCVY(HicDZW.aXYSYCVY, "Error mapping networkCustomError", e10, TuplesKt.to("errorCode", Integer.valueOf(networkCustomError.getErrorCode())));
                    }
                    n1vNRFSd2.setRequestSent(networkCustomError.isRequestSent());
                    Response.ErrorListener errorListener2 = u080f2.getErrorListener();
                    if (errorListener2 != null) {
                        errorListener2.onErrorResponse(n1vNRFSd2);
                    }
                    String unused2 = HicDZW.aXYSYCVY;
                    n1vNRFSd2.isRequestSent();
                    NetworkCustomError.ErrorType errorType3 = n1vNRFSd2.getmErrorType();
                    n1vNRFSd2.getAlertMessage();
                    n1vNRFSd2.getStatusCode();
                    Objects.toString(errorType3);
                }
            } else {
                N1vNRFSd n1vNRFSd3 = new N1vNRFSd(new com.android.volley.NetworkResponse(i10, (byte[]) null, true, System.currentTimeMillis(), (List<Header>) null));
                n1vNRFSd3.setRequestSent(true);
                n1vNRFSd3.setStatusCode(i10);
                Response.ErrorListener errorListener3 = this.vo5p9AUA.getErrorListener();
                if (errorListener3 != null) {
                    errorListener3.onErrorResponse(n1vNRFSd3);
                }
            }
            HicDZW.eszJ2B0a.zPJpxWz(iJRPaytmDataModel, networkCustomError, this.zYD7SXW6.name(), this.vo5p9AUA.getUrl(), this.gmzPK, this.vo5p9AUA, eszJ2B0a());
        }

        @Override // net.one97.paytm.pluginupi.common.network.HicDZW.MY3jR
        public void neHFWC(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.njNibPNp = str;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            Object tag = this.vo5p9AUA.getTag();
            if (tag != null && true == tag.equals("combination_api")) {
                O0DWnU.eszJ2B0a("EAS_CONFIG", "Request response success for " + eszJ2B0a());
            }
            O0DWnU.aXYSYCVY(HicDZW.aXYSYCVY, "onApiSuccess called " + iJRPaytmDataModel);
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            lx1jI.jAM6dcNA(iJRPaytmDataModel);
            lx1jI.rJCQt16(this.gmzPK, iJRPaytmDataModel);
            O0DWnU.eszJ2B0a(HicDZW.eLbhX59K, "In UpiNetworkRequestHandler: " + System.currentTimeMillis() + ", url: " + this.vo5p9AUA.getUrl());
            Response.Listener<IJRPaytmDataModel> successListener = this.vo5p9AUA.getSuccessListener();
            if (successListener != null) {
                successListener.onResponse(iJRPaytmDataModel);
            }
            HicDZW.eszJ2B0a.zPJpxWz(iJRPaytmDataModel, null, this.zYD7SXW6.name(), this.vo5p9AUA.getUrl(), this.gmzPK, this.vo5p9AUA, eszJ2B0a());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR extends PaytmCommonApiListener {
        void neHFWC(String str);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01ca A[Catch: Exception -> 0x01d1, TryCatch #6 {Exception -> 0x01d1, blocks: (B:108:0x01c6, B:110:0x01ca, B:114:0x01d4), top: B:184:0x01c6, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:119:0x0251 A[Catch: Exception -> 0x00c6, TRY_LEAVE, TryCatch #3 {Exception -> 0x00c6, blocks: (B:35:0x00aa, B:37:0x00c3, B:41:0x00cd, B:43:0x00ee, B:53:0x0109, B:57:0x011b, B:59:0x0124, B:63:0x0133, B:65:0x013b, B:68:0x0143, B:70:0x0149, B:74:0x0153, B:75:0x0163, B:117:0x01ec, B:119:0x0251, B:125:0x026d, B:126:0x0280, B:128:0x028a, B:130:0x0294, B:132:0x02a8, B:133:0x02b9, B:135:0x02bf, B:136:0x02d1, B:137:0x02da, B:139:0x02e0, B:141:0x02ed, B:143:0x02f5, B:155:0x031b, B:157:0x032d, B:146:0x02fc, B:142:0x02f1, B:116:0x01da, B:106:0x01b3, B:55:0x0112, B:44:0x00f1, B:46:0x00f5, B:122:0x0258, B:108:0x01c6, B:110:0x01ca, B:114:0x01d4), top: B:179:0x00aa, inners: #0, #6 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0280 A[Catch: Exception -> 0x00c6, TryCatch #3 {Exception -> 0x00c6, blocks: (B:35:0x00aa, B:37:0x00c3, B:41:0x00cd, B:43:0x00ee, B:53:0x0109, B:57:0x011b, B:59:0x0124, B:63:0x0133, B:65:0x013b, B:68:0x0143, B:70:0x0149, B:74:0x0153, B:75:0x0163, B:117:0x01ec, B:119:0x0251, B:125:0x026d, B:126:0x0280, B:128:0x028a, B:130:0x0294, B:132:0x02a8, B:133:0x02b9, B:135:0x02bf, B:136:0x02d1, B:137:0x02da, B:139:0x02e0, B:141:0x02ed, B:143:0x02f5, B:155:0x031b, B:157:0x032d, B:146:0x02fc, B:142:0x02f1, B:116:0x01da, B:106:0x01b3, B:55:0x0112, B:44:0x00f1, B:46:0x00f5, B:122:0x0258, B:108:0x01c6, B:110:0x01ca, B:114:0x01d4), top: B:179:0x00aa, inners: #0, #6 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x028a A[Catch: Exception -> 0x00c6, TryCatch #3 {Exception -> 0x00c6, blocks: (B:35:0x00aa, B:37:0x00c3, B:41:0x00cd, B:43:0x00ee, B:53:0x0109, B:57:0x011b, B:59:0x0124, B:63:0x0133, B:65:0x013b, B:68:0x0143, B:70:0x0149, B:74:0x0153, B:75:0x0163, B:117:0x01ec, B:119:0x0251, B:125:0x026d, B:126:0x0280, B:128:0x028a, B:130:0x0294, B:132:0x02a8, B:133:0x02b9, B:135:0x02bf, B:136:0x02d1, B:137:0x02da, B:139:0x02e0, B:141:0x02ed, B:143:0x02f5, B:155:0x031b, B:157:0x032d, B:146:0x02fc, B:142:0x02f1, B:116:0x01da, B:106:0x01b3, B:55:0x0112, B:44:0x00f1, B:46:0x00f5, B:122:0x0258, B:108:0x01c6, B:110:0x01ca, B:114:0x01d4), top: B:179:0x00aa, inners: #0, #6 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02f1 A[Catch: Exception -> 0x00c6, TryCatch #3 {Exception -> 0x00c6, blocks: (B:35:0x00aa, B:37:0x00c3, B:41:0x00cd, B:43:0x00ee, B:53:0x0109, B:57:0x011b, B:59:0x0124, B:63:0x0133, B:65:0x013b, B:68:0x0143, B:70:0x0149, B:74:0x0153, B:75:0x0163, B:117:0x01ec, B:119:0x0251, B:125:0x026d, B:126:0x0280, B:128:0x028a, B:130:0x0294, B:132:0x02a8, B:133:0x02b9, B:135:0x02bf, B:136:0x02d1, B:137:0x02da, B:139:0x02e0, B:141:0x02ed, B:143:0x02f5, B:155:0x031b, B:157:0x032d, B:146:0x02fc, B:142:0x02f1, B:116:0x01da, B:106:0x01b3, B:55:0x0112, B:44:0x00f1, B:46:0x00f5, B:122:0x0258, B:108:0x01c6, B:110:0x01ca, B:114:0x01d4), top: B:179:0x00aa, inners: #0, #6 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02fb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x02fc A[Catch: Exception -> 0x00c6, TryCatch #3 {Exception -> 0x00c6, blocks: (B:35:0x00aa, B:37:0x00c3, B:41:0x00cd, B:43:0x00ee, B:53:0x0109, B:57:0x011b, B:59:0x0124, B:63:0x0133, B:65:0x013b, B:68:0x0143, B:70:0x0149, B:74:0x0153, B:75:0x0163, B:117:0x01ec, B:119:0x0251, B:125:0x026d, B:126:0x0280, B:128:0x028a, B:130:0x0294, B:132:0x02a8, B:133:0x02b9, B:135:0x02bf, B:136:0x02d1, B:137:0x02da, B:139:0x02e0, B:141:0x02ed, B:143:0x02f5, B:155:0x031b, B:157:0x032d, B:146:0x02fc, B:142:0x02f1, B:116:0x01da, B:106:0x01b3, B:55:0x0112, B:44:0x00f1, B:46:0x00f5, B:122:0x0258, B:108:0x01c6, B:110:0x01ca, B:114:0x01d4), top: B:179:0x00aa, inners: #0, #6 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0304  */
    /* JADX WARN: Code duplicated, block: B:150:0x0307  */
    /* JADX WARN: Code duplicated, block: B:152:0x030b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0318  */
    /* JADX WARN: Code duplicated, block: B:157:0x032d A[Catch: Exception -> 0x00c6, TRY_LEAVE, TryCatch #3 {Exception -> 0x00c6, blocks: (B:35:0x00aa, B:37:0x00c3, B:41:0x00cd, B:43:0x00ee, B:53:0x0109, B:57:0x011b, B:59:0x0124, B:63:0x0133, B:65:0x013b, B:68:0x0143, B:70:0x0149, B:74:0x0153, B:75:0x0163, B:117:0x01ec, B:119:0x0251, B:125:0x026d, B:126:0x0280, B:128:0x028a, B:130:0x0294, B:132:0x02a8, B:133:0x02b9, B:135:0x02bf, B:136:0x02d1, B:137:0x02da, B:139:0x02e0, B:141:0x02ed, B:143:0x02f5, B:155:0x031b, B:157:0x032d, B:146:0x02fc, B:142:0x02f1, B:116:0x01da, B:106:0x01b3, B:55:0x0112, B:44:0x00f1, B:46:0x00f5, B:122:0x0258, B:108:0x01c6, B:110:0x01ca, B:114:0x01d4), top: B:179:0x00aa, inners: #0, #6 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0354  */
    /* JADX WARN: Code duplicated, block: B:165:0x0360 A[Catch: Exception -> 0x0352, TryCatch #5 {Exception -> 0x0352, blocks: (B:159:0x0344, B:163:0x0356, B:165:0x0360, B:166:0x036f), top: B:183:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x037b  */
    /* JADX WARN: Code duplicated, block: B:184:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final Unit q1ORKN(IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, String str, Context context, U080F u080f, String str2, String str3) {
        String str4;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E;
        String strValueOf;
        String strName;
        String str5;
        NetworkResponse networkResponse;
        Integer numValueOf;
        String strValueOf2;
        String str6;
        String strGbFHS2;
        List listEmptyList;
        String str7;
        String str8;
        ArrayList arrayListArrayListOf;
        String string;
        List listSplit$default;
        try {
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            try {
                if (rfq3aa8Osx7Pl0E2 == null || !rfq3aa8Osx7Pl0E2.fk0tr()) {
                    return Unit.INSTANCE;
                }
                JSONObject jSONObject = new JSONObject();
                if (iJRPaytmDataModel != null) {
                    String strQLLw0g = Lx1jI.eszJ2B0a.qLLw0g(iJRPaytmDataModel);
                    if (!TextUtils.isEmpty(strQLLw0g)) {
                        jSONObject = new JSONObject(strQLLw0g);
                    }
                    NetworkResponse networkResponse2 = iJRPaytmDataModel.getNetworkResponse();
                    strValueOf = String.valueOf(networkResponse2 != null ? Integer.valueOf(networkResponse2.statusCode) : null);
                } else {
                    strValueOf = null;
                }
                jSONObject.toString();
                if (networkCustomError != null) {
                    strValueOf = String.valueOf(networkCustomError.getStatusCode());
                    strName = networkCustomError.getErrorType().name();
                } else {
                    strName = "";
                }
                if (iJRPaytmDataModel == null && networkCustomError == null) {
                    strValueOf = "NA";
                    strName = "NA";
                }
                Lx1jI lx1jI = Lx1jI.eszJ2B0a;
                String str9 = strName;
                List listPfHToxF = UpiGTMLoader.pv6OM().pfHToxF("gtm_key_seq_num_array", CollectionsKt.listOf((Object[]) new String[]{"SeqNo", SDKConstants.SEQUENCE_NUMBER, "requestId"}));
                Intrinsics.checkNotNullExpressionValue(listPfHToxF, "getJsonArrayFromGTM(...)");
                Object objUTIfLNK0 = lx1jI.uTIfLNK0(jSONObject, listPfHToxF);
                String str10 = objUTIfLNK0 instanceof String ? (String) objUTIfLNK0 : "SeqNA";
                try {
                    List listPfHToxF2 = UpiGTMLoader.pv6OM().pfHToxF("gtm_key_resp_code_array", CollectionsKt.listOf((Object[]) new String[]{"respCode", "response", "rc"}));
                    Intrinsics.checkNotNullExpressionValue(listPfHToxF2, "getJsonArrayFromGTM(...)");
                    Object objUTIfLNK1 = lx1jI.uTIfLNK0(jSONObject, listPfHToxF2);
                    String str11 = objUTIfLNK1 instanceof String ? (String) objUTIfLNK1 : "respCodeNA";
                    List listPfHToxF3 = UpiGTMLoader.pv6OM().pfHToxF("gtm_key_status_code_array", CollectionsKt.listOf((Object[]) new String[]{"status", "success"}));
                    Intrinsics.checkNotNullExpressionValue(listPfHToxF3, "getJsonArrayFromGTM(...)");
                    Object objUTIfLNK2 = lx1jI.uTIfLNK0(jSONObject, listPfHToxF3);
                    if (objUTIfLNK2 instanceof String) {
                        str5 = (String) objUTIfLNK2;
                    } else if (objUTIfLNK2 instanceof Boolean) {
                        str5 = ((Boolean) objUTIfLNK2).booleanValue() ? "SUCCESS" : "FAILURE";
                    } else {
                        str5 = "StatusNA";
                    }
                    String strC1pvtY = ((str == null || !StringsKt.contains$default((CharSequence) str, (CharSequence) "list-account", false, 2, (Object) null)) && !StringsKt.contains$default((CharSequence) str, (CharSequence) "link-bank-account", false, 2, (Object) null)) ? "" : Gyx10a.eszJ2B0a.c1pvtY(context);
                    String strZDWsfFRp = lx1jI.zDWsfFRp(str);
                    if (str9.length() != 0) {
                        str5 = str9;
                    }
                    if (Intrinsics.areEqual(str11, "1006")) {
                        String strOZ7qYn = lx1jI.oZ7qYn(iJRPaytmDataModel);
                        if (strOZ7qYn == null) {
                            strOZ7qYn = "";
                        }
                        if (StringsKt.isBlank(strOZ7qYn) || strOZ7qYn.length() == 0) {
                            lx1jI.oyaOvpOs(strZDWsfFRp, context.getString(p363lp.GU39Hcg.upi_deb_failure_reason_for_header), context.getString(p363lp.GU39Hcg.upi_deb_failure_sub_reason_for_header));
                        }
                    }
                    String strIvfTYNl = lx1jI.ivfTYNl(u080f);
                    try {
                        Object tag = u080f.getTag();
                        try {
                            if (!StringsKt.equals$default(tag instanceof String ? (String) tag : null, SDKConstants.GA_LABEL_LITE_PAY_FLOW, false, 2, null)) {
                                Object tag2 = u080f.getTag();
                                try {
                                    if (!StringsKt.equals$default(tag2 instanceof String ? (String) tag2 : null, SDKConstants.GA_LABEL_COMMON_PAY_FLOW, false, 2, null)) {
                                        if (networkCustomError != null) {
                                            try {
                                                networkResponse = networkCustomError.networkResponse;
                                                if (networkResponse != null) {
                                                    numValueOf = Integer.valueOf(networkResponse.previousErrorCode);
                                                } else {
                                                    numValueOf = null;
                                                }
                                                strValueOf2 = String.valueOf(numValueOf);
                                            } catch (Exception e10) {
                                                BgOcqi.eszJ2B0a.aXYSYCVY(aXYSYCVY, "Error mapping eventLabel4 from previousErrorCode", e10, TuplesKt.to("flow", "error_handling"));
                                                strValueOf2 = null;
                                            }
                                            str6 = "eventCategory: api_tracking_pulse, eventAction: " + strZDWsfFRp + ", eventLabel: " + str5 + ", eventLabel2: " + strValueOf + ", eventLabel3: " + str11 + ", eventLabel4: " + strValueOf2 + ", eventLabel5: " + strC1pvtY + ",  eventLabel6: " + strIvfTYNl + ", eventLabel7: " + str2 + ", seqNo: " + str10;
                                            if (UpiGTMLoader.pv6OM().pz7TsV() || str3.length() == 0) {
                                                strGbFHS2 = UpiGTMLoader.pv6OM().gbFHS2();
                                                if (strGbFHS2 != null || (string = StringsKt.trim((CharSequence) strGbFHS2).toString()) == null || (listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                                                    listEmptyList = CollectionsKt.emptyList();
                                                } else {
                                                    List list = listSplit$default;
                                                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                                    Iterator it2 = list.iterator();
                                                    while (it2.hasNext()) {
                                                        arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
                                                    }
                                                    listEmptyList = new ArrayList();
                                                    for (Object obj : arrayList) {
                                                        if (!StringsKt.isBlank((String) obj)) {
                                                            listEmptyList.add(obj);
                                                        }
                                                    }
                                                }
                                                if (str5.length() != 0 || !listEmptyList.contains(str5)) {
                                                    if (strValueOf == null) {
                                                        str7 = "";
                                                    } else {
                                                        str7 = strValueOf;
                                                    }
                                                    if (strValueOf2 == null) {
                                                        str8 = "";
                                                    } else {
                                                        str8 = strValueOf2;
                                                    }
                                                    arrayListArrayListOf = CollectionsKt.arrayListOf(str5, str7, str11, str8, strC1pvtY, strIvfTYNl, str2);
                                                    if (UpiGTMLoader.pv6OM().fdmP9GD()) {
                                                        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                                                        p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
                                                        p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.ImplicitEvent;
                                                        String simpleName = HicDZW.class.getSimpleName();
                                                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                                                        O5Z56VT6.zDWsfFRp(o5z56vt6, context, hicDZW, gU39Hcg, simpleName, p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("PulseEventInfo", str6), null, 64, null);
                                                    }
                                                    if (UpiGTMLoader.pv6OM().vskcqLTQ()) {
                                                        Qq2TyU2J.ivfTYNl(context, "api_tracking_pulse", strZDWsfFRp, arrayListArrayListOf, "", "", str2);
                                                    }
                                                }
                                            } else {
                                                try {
                                                    net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().yxejkub(str3, CollectionsKt.arrayListOf(str11, strIvfTYNl));
                                                } catch (Exception e11) {
                                                    BgOcqi.eszJ2B0a.aXYSYCVY(aXYSYCVY, "addExtraDataToHawkeye skipped: host not ready", e11, TuplesKt.to("flow", "pulse_async"));
                                                }
                                                strGbFHS2 = UpiGTMLoader.pv6OM().gbFHS2();
                                                if (strGbFHS2 != null) {
                                                    listEmptyList = CollectionsKt.emptyList();
                                                } else {
                                                    listEmptyList = CollectionsKt.emptyList();
                                                }
                                                if (str5.length() != 0) {
                                                }
                                                if (strValueOf == null) {
                                                    str7 = "";
                                                } else {
                                                    str7 = strValueOf;
                                                }
                                                if (strValueOf2 == null) {
                                                    str8 = "";
                                                } else {
                                                    str8 = strValueOf2;
                                                }
                                                arrayListArrayListOf = CollectionsKt.arrayListOf(str5, str7, str11, str8, strC1pvtY, strIvfTYNl, str2);
                                                if (UpiGTMLoader.pv6OM().fdmP9GD()) {
                                                    O5Z56VT6 o5z56vt7 = O5Z56VT6.eszJ2B0a;
                                                    p688wj.HicDZW hicDZW2 = p688wj.HicDZW.LOCAL;
                                                    p688wj.GU39Hcg gU39Hcg2 = p688wj.GU39Hcg.ImplicitEvent;
                                                    String simpleName2 = HicDZW.class.getSimpleName();
                                                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                                                    O5Z56VT6.zDWsfFRp(o5z56vt7, context, hicDZW2, gU39Hcg2, simpleName2, p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("PulseEventInfo", str6), null, 64, null);
                                                }
                                                if (UpiGTMLoader.pv6OM().vskcqLTQ()) {
                                                    Qq2TyU2J.ivfTYNl(context, "api_tracking_pulse", strZDWsfFRp, arrayListArrayListOf, "", "", str2);
                                                }
                                            }
                                        } else {
                                            numValueOf = null;
                                            strValueOf2 = String.valueOf(numValueOf);
                                            str6 = "eventCategory: api_tracking_pulse, eventAction: " + strZDWsfFRp + ", eventLabel: " + str5 + ", eventLabel2: " + strValueOf + ", eventLabel3: " + str11 + ", eventLabel4: " + strValueOf2 + ", eventLabel5: " + strC1pvtY + ",  eventLabel6: " + strIvfTYNl + ", eventLabel7: " + str2 + ", seqNo: " + str10;
                                            if (UpiGTMLoader.pv6OM().pz7TsV()) {
                                                strGbFHS2 = UpiGTMLoader.pv6OM().gbFHS2();
                                                if (strGbFHS2 != null) {
                                                    listEmptyList = CollectionsKt.emptyList();
                                                } else {
                                                    listEmptyList = CollectionsKt.emptyList();
                                                }
                                                if (str5.length() != 0) {
                                                }
                                                if (strValueOf == null) {
                                                    str7 = "";
                                                } else {
                                                    str7 = strValueOf;
                                                }
                                                if (strValueOf2 == null) {
                                                    str8 = "";
                                                } else {
                                                    str8 = strValueOf2;
                                                }
                                                arrayListArrayListOf = CollectionsKt.arrayListOf(str5, str7, str11, str8, strC1pvtY, strIvfTYNl, str2);
                                                if (UpiGTMLoader.pv6OM().fdmP9GD()) {
                                                    O5Z56VT6 o5z56vt8 = O5Z56VT6.eszJ2B0a;
                                                    p688wj.HicDZW hicDZW3 = p688wj.HicDZW.LOCAL;
                                                    p688wj.GU39Hcg gU39Hcg3 = p688wj.GU39Hcg.ImplicitEvent;
                                                    String simpleName3 = HicDZW.class.getSimpleName();
                                                    Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                                                    O5Z56VT6.zDWsfFRp(o5z56vt8, context, hicDZW3, gU39Hcg3, simpleName3, p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("PulseEventInfo", str6), null, 64, null);
                                                }
                                                if (UpiGTMLoader.pv6OM().vskcqLTQ()) {
                                                    Qq2TyU2J.ivfTYNl(context, "api_tracking_pulse", strZDWsfFRp, arrayListArrayListOf, "", "", str2);
                                                }
                                            } else {
                                                strGbFHS2 = UpiGTMLoader.pv6OM().gbFHS2();
                                                if (strGbFHS2 != null) {
                                                    listEmptyList = CollectionsKt.emptyList();
                                                } else {
                                                    listEmptyList = CollectionsKt.emptyList();
                                                }
                                                if (str5.length() != 0) {
                                                }
                                                if (strValueOf == null) {
                                                    str7 = "";
                                                } else {
                                                    str7 = strValueOf;
                                                }
                                                if (strValueOf2 == null) {
                                                    str8 = "";
                                                } else {
                                                    str8 = strValueOf2;
                                                }
                                                arrayListArrayListOf = CollectionsKt.arrayListOf(str5, str7, str11, str8, strC1pvtY, strIvfTYNl, str2);
                                                if (UpiGTMLoader.pv6OM().fdmP9GD()) {
                                                    O5Z56VT6 o5z56vt9 = O5Z56VT6.eszJ2B0a;
                                                    p688wj.HicDZW hicDZW4 = p688wj.HicDZW.LOCAL;
                                                    p688wj.GU39Hcg gU39Hcg4 = p688wj.GU39Hcg.ImplicitEvent;
                                                    String simpleName4 = HicDZW.class.getSimpleName();
                                                    Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
                                                    O5Z56VT6.zDWsfFRp(o5z56vt9, context, hicDZW4, gU39Hcg4, simpleName4, p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("PulseEventInfo", str6), null, 64, null);
                                                }
                                                if (UpiGTMLoader.pv6OM().vskcqLTQ()) {
                                                    Qq2TyU2J.ivfTYNl(context, "api_tracking_pulse", strZDWsfFRp, arrayListArrayListOf, "", "", str2);
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    BgOcqi.eszJ2B0a.aXYSYCVY(aXYSYCVY, "Error mapping eventLabel from networkCustomError", e, TuplesKt.to("flow", "error_handling"));
                                }
                                return Unit.INSTANCE;
                            }
                            if (strValueOf != null && strValueOf.equals("-1") && networkCustomError != null) {
                                strValueOf = String.valueOf(networkCustomError.getErrorCode());
                            }
                        } catch (Exception e13) {
                            e = e13;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                    if (networkCustomError != null) {
                        networkResponse = networkCustomError.networkResponse;
                        if (networkResponse != null) {
                            numValueOf = Integer.valueOf(networkResponse.previousErrorCode);
                        } else {
                            numValueOf = null;
                        }
                        strValueOf2 = String.valueOf(numValueOf);
                        str6 = "eventCategory: api_tracking_pulse, eventAction: " + strZDWsfFRp + ", eventLabel: " + str5 + ", eventLabel2: " + strValueOf + ", eventLabel3: " + str11 + ", eventLabel4: " + strValueOf2 + ", eventLabel5: " + strC1pvtY + ",  eventLabel6: " + strIvfTYNl + ", eventLabel7: " + str2 + ", seqNo: " + str10;
                        if (UpiGTMLoader.pv6OM().pz7TsV()) {
                            strGbFHS2 = UpiGTMLoader.pv6OM().gbFHS2();
                            if (strGbFHS2 != null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (str5.length() != 0) {
                            }
                            if (strValueOf == null) {
                                str7 = "";
                            } else {
                                str7 = strValueOf;
                            }
                            if (strValueOf2 == null) {
                                str8 = "";
                            } else {
                                str8 = strValueOf2;
                            }
                            arrayListArrayListOf = CollectionsKt.arrayListOf(str5, str7, str11, str8, strC1pvtY, strIvfTYNl, str2);
                            if (UpiGTMLoader.pv6OM().fdmP9GD()) {
                                O5Z56VT6 o5z56vt10 = O5Z56VT6.eszJ2B0a;
                                p688wj.HicDZW hicDZW5 = p688wj.HicDZW.LOCAL;
                                p688wj.GU39Hcg gU39Hcg5 = p688wj.GU39Hcg.ImplicitEvent;
                                String simpleName5 = HicDZW.class.getSimpleName();
                                Intrinsics.checkNotNullExpressionValue(simpleName5, "getSimpleName(...)");
                                O5Z56VT6.zDWsfFRp(o5z56vt10, context, hicDZW5, gU39Hcg5, simpleName5, p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("PulseEventInfo", str6), null, 64, null);
                            }
                            if (UpiGTMLoader.pv6OM().vskcqLTQ()) {
                                Qq2TyU2J.ivfTYNl(context, "api_tracking_pulse", strZDWsfFRp, arrayListArrayListOf, "", "", str2);
                            }
                        } else {
                            strGbFHS2 = UpiGTMLoader.pv6OM().gbFHS2();
                            if (strGbFHS2 != null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (str5.length() != 0) {
                            }
                            if (strValueOf == null) {
                                str7 = "";
                            } else {
                                str7 = strValueOf;
                            }
                            if (strValueOf2 == null) {
                                str8 = "";
                            } else {
                                str8 = strValueOf2;
                            }
                            arrayListArrayListOf = CollectionsKt.arrayListOf(str5, str7, str11, str8, strC1pvtY, strIvfTYNl, str2);
                            if (UpiGTMLoader.pv6OM().fdmP9GD()) {
                                O5Z56VT6 o5z56vt11 = O5Z56VT6.eszJ2B0a;
                                p688wj.HicDZW hicDZW6 = p688wj.HicDZW.LOCAL;
                                p688wj.GU39Hcg gU39Hcg6 = p688wj.GU39Hcg.ImplicitEvent;
                                String simpleName6 = HicDZW.class.getSimpleName();
                                Intrinsics.checkNotNullExpressionValue(simpleName6, "getSimpleName(...)");
                                O5Z56VT6.zDWsfFRp(o5z56vt11, context, hicDZW6, gU39Hcg6, simpleName6, p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("PulseEventInfo", str6), null, 64, null);
                            }
                            if (UpiGTMLoader.pv6OM().vskcqLTQ()) {
                                Qq2TyU2J.ivfTYNl(context, "api_tracking_pulse", strZDWsfFRp, arrayListArrayListOf, "", "", str2);
                            }
                        }
                    } else {
                        numValueOf = null;
                        strValueOf2 = String.valueOf(numValueOf);
                        str6 = "eventCategory: api_tracking_pulse, eventAction: " + strZDWsfFRp + ", eventLabel: " + str5 + ", eventLabel2: " + strValueOf + ", eventLabel3: " + str11 + ", eventLabel4: " + strValueOf2 + ", eventLabel5: " + strC1pvtY + ",  eventLabel6: " + strIvfTYNl + ", eventLabel7: " + str2 + ", seqNo: " + str10;
                        if (UpiGTMLoader.pv6OM().pz7TsV()) {
                            strGbFHS2 = UpiGTMLoader.pv6OM().gbFHS2();
                            if (strGbFHS2 != null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (str5.length() != 0) {
                            }
                            if (strValueOf == null) {
                                str7 = "";
                            } else {
                                str7 = strValueOf;
                            }
                            if (strValueOf2 == null) {
                                str8 = "";
                            } else {
                                str8 = strValueOf2;
                            }
                            arrayListArrayListOf = CollectionsKt.arrayListOf(str5, str7, str11, str8, strC1pvtY, strIvfTYNl, str2);
                            if (UpiGTMLoader.pv6OM().fdmP9GD()) {
                                O5Z56VT6 o5z56vt12 = O5Z56VT6.eszJ2B0a;
                                p688wj.HicDZW hicDZW7 = p688wj.HicDZW.LOCAL;
                                p688wj.GU39Hcg gU39Hcg7 = p688wj.GU39Hcg.ImplicitEvent;
                                String simpleName7 = HicDZW.class.getSimpleName();
                                Intrinsics.checkNotNullExpressionValue(simpleName7, "getSimpleName(...)");
                                O5Z56VT6.zDWsfFRp(o5z56vt12, context, hicDZW7, gU39Hcg7, simpleName7, p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("PulseEventInfo", str6), null, 64, null);
                            }
                            if (UpiGTMLoader.pv6OM().vskcqLTQ()) {
                                Qq2TyU2J.ivfTYNl(context, "api_tracking_pulse", strZDWsfFRp, arrayListArrayListOf, "", "", str2);
                            }
                        } else {
                            strGbFHS2 = UpiGTMLoader.pv6OM().gbFHS2();
                            if (strGbFHS2 != null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (str5.length() != 0) {
                            }
                            if (strValueOf == null) {
                                str7 = "";
                            } else {
                                str7 = strValueOf;
                            }
                            if (strValueOf2 == null) {
                                str8 = "";
                            } else {
                                str8 = strValueOf2;
                            }
                            arrayListArrayListOf = CollectionsKt.arrayListOf(str5, str7, str11, str8, strC1pvtY, strIvfTYNl, str2);
                            if (UpiGTMLoader.pv6OM().fdmP9GD()) {
                                O5Z56VT6 o5z56vt13 = O5Z56VT6.eszJ2B0a;
                                p688wj.HicDZW hicDZW8 = p688wj.HicDZW.LOCAL;
                                p688wj.GU39Hcg gU39Hcg8 = p688wj.GU39Hcg.ImplicitEvent;
                                String simpleName8 = HicDZW.class.getSimpleName();
                                Intrinsics.checkNotNullExpressionValue(simpleName8, "getSimpleName(...)");
                                O5Z56VT6.zDWsfFRp(o5z56vt13, context, hicDZW8, gU39Hcg8, simpleName8, p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("PulseEventInfo", str6), null, 64, null);
                            }
                            if (UpiGTMLoader.pv6OM().vskcqLTQ()) {
                                Qq2TyU2J.ivfTYNl(context, "api_tracking_pulse", strZDWsfFRp, arrayListArrayListOf, "", "", str2);
                            }
                        }
                    }
                } catch (Exception e15) {
                    e = e15;
                    str4 = "PulseEventInfo";
                    rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                    if (rfq3aa8Osx7Pl0E != null) {
                        rfq3aa8Osx7Pl0E.rJCQt16(aXYSYCVY, str4, e);
                    }
                }
                return Unit.INSTANCE;
            } catch (Exception e16) {
                e = e16;
            }
        } catch (Exception e17) {
            e = e17;
            str4 = "PulseEventInfo";
        }
        rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            rfq3aa8Osx7Pl0E.rJCQt16(aXYSYCVY, str4, e);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void rjljd6i(HicDZW hicDZW, Context context, U080F u080f, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing, int i10, int i11, boolean z10, boolean z11, String str, NetworkRetryPolicy networkRetryPolicy, int i12, Object obj) {
        hicDZW.oZ7qYn(context, u080f, (i12 & 4) != 0 ? CJRCommonNetworkCall.VerticalId.TPAP_UPI : verticalId, (i12 & 8) != 0 ? CJRCommonNetworkCall.UserFacing.USER_FACING : userFacing, (i12 & 16) != 0 ? -1 : i10, (i12 & 32) != 0 ? -1 : i11, (i12 & 64) != 0 ? true : z10, (i12 & 128) != 0 ? true : z11, (i12 & 256) != 0 ? null : str, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : networkRetryPolicy);
    }

    public final void dUI84(Context context, U080F requestModel, CJRCommonNetworkCall.VerticalId vertical, CJRCommonNetworkCall.UserFacing userFacing, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        rjljd6i(this, context, requestModel, vertical, userFacing, i10, i11, z10, false, null, null, 896, null);
    }

    public final void ivfTYNl(Context context, U080F requestModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        rjljd6i(this, context, requestModel, null, null, 0, 0, false, false, null, null, 1020, null);
    }

    /* JADX WARN: Code duplicated, block: B:196:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:198:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:200:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:221:0x01bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0118  */
    /* JADX WARN: Code duplicated, block: B:43:0x0122  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127  */
    /* JADX WARN: Code duplicated, block: B:47:0x0130  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f5  */
    public final void oZ7qYn(Context context, U080F requestModel, CJRCommonNetworkCall.VerticalId vertical, CJRCommonNetworkCall.UserFacing userFacing, int i10, int i11, boolean z10, boolean z11, String str, NetworkRetryPolicy networkRetryPolicy) {
        MY3jR mY3jR;
        RetryIntervalPolicy retryIntervalPolicy;
        RetryTimeoutPolicy retryTimeoutPolicy;
        NetworkRetryPolicy networkRetryPolicy2;
        ECK8f eCK8f;
        boolean z12;
        int iOptInt;
        Object tag;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        requestModel.setUrl(zDWsfFRp(requestModel.getUrl(), "clVersion", p539rk.W7Cnq5.uTIfLNK0()));
        String str3 = aXYSYCVY;
        O0DWnU.eszJ2B0a(str3, "Url is -> " + requestModel.getUrl());
        O0DWnU.eszJ2B0a(str3, "isDefaultParamsNeeded:: " + z11);
        Lx1jI.eszJ2B0a.mTWLV(context, requestModel);
        int iHtsFy = UpiGTMLoader.pv6OM().htsFy();
        int iZlPyDfl = UpiGTMLoader.pv6OM().zlPyDfl();
        int iOFBLnx7 = UpiGTMLoader.pv6OM().oFBLnx7();
        String strOG3PNj = UpiGTMLoader.pv6OM().oG3PNj();
        List listSplit$default = strOG3PNj != null ? StringsKt.split$default((CharSequence) strOG3PNj, new String[]{","}, false, 0, 6, (Object) null) : null;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        cJRCommonNetworkCallBuilder.appendSimSubscriptionId(z10);
        cJRCommonNetworkCallBuilder.setContext(context);
        cJRCommonNetworkCallBuilder.setUserFacing(userFacing);
        cJRCommonNetworkCallBuilder.enableRetryCount(true);
        List list = listSplit$default;
        if (list != null && !list.isEmpty()) {
            List list2 = listSplit$default;
            Object tag2 = requestModel.getTag();
            if (CollectionsKt.contains(list2, tag2 instanceof String ? (String) tag2 : null)) {
                cJRCommonNetworkCallBuilder.setSendDeviceFingerprint(true);
            }
        }
        Object tag3 = requestModel.getTag();
        String str4 = tag3 instanceof String ? (String) tag3 : null;
        if (str4 != null && str4.length() != 0) {
            Object tag4 = requestModel.getTag();
            if (StringsKt.equals$default(tag4 instanceof String ? (String) tag4 : null, SDKConstants.GA_LABEL_LITE_PAY_FLOW, false, 2, null)) {
                eCK8f = ECK8f.eszJ2B0a;
                if (eCK8f.zDWsfFRp(context, "allow_no_network")) {
                    z12 = true;
                    cJRCommonNetworkCallBuilder.allowNoNetwork(true);
                } else {
                    z12 = true;
                }
                if (eCK8f.zDWsfFRp(context, "retry_debit_api")) {
                    cJRCommonNetworkCallBuilder.retryNonIdempotentRequestWithoutSideEffectsOnTimeout(z12);
                }
            } else {
                Object tag5 = requestModel.getTag();
                if (StringsKt.equals$default(tag5 instanceof String ? (String) tag5 : null, SDKConstants.GA_LABEL_COMMON_PAY_FLOW, false, 2, null)) {
                    eCK8f = ECK8f.eszJ2B0a;
                    if (eCK8f.zDWsfFRp(context, "allow_no_network")) {
                        z12 = true;
                        cJRCommonNetworkCallBuilder.allowNoNetwork(true);
                    } else {
                        z12 = true;
                    }
                    if (eCK8f.zDWsfFRp(context, "retry_debit_api")) {
                        cJRCommonNetworkCallBuilder.retryNonIdempotentRequestWithoutSideEffectsOnTimeout(z12);
                    }
                }
            }
            Object tag6 = requestModel.getTag();
            if (StringsKt.equals$default(tag6 instanceof String ? (String) tag6 : null, SDKConstants.GA_LABEL_LITE_PAY_FLOW, false, 2, null)) {
                iOptInt = new JSONObject(requestModel.getRequestBody()).optInt("amount", 0);
                tag = requestModel.getTag();
                if (tag instanceof String) {
                    str2 = (String) tag;
                } else {
                    str2 = null;
                }
                if (StringsKt.equals$default(str2, "CollectAuth", false, 2, null)) {
                    iOptInt = new JSONObject(requestModel.getRequestBody()).optInt("requested-amount", 0);
                }
                if (ECK8f.eszJ2B0a.zDWsfFRp(context, "token_integrity")) {
                    cJRCommonNetworkCallBuilder.setSendIntegrityToken(true);
                }
            } else {
                Object tag7 = requestModel.getTag();
                if (StringsKt.equals$default(tag7 instanceof String ? (String) tag7 : null, SDKConstants.GA_LABEL_COMMON_PAY_FLOW, false, 2, null)) {
                    iOptInt = new JSONObject(requestModel.getRequestBody()).optInt("amount", 0);
                    tag = requestModel.getTag();
                    if (tag instanceof String) {
                        str2 = (String) tag;
                    } else {
                        str2 = null;
                    }
                    if (StringsKt.equals$default(str2, "CollectAuth", false, 2, null)) {
                        iOptInt = new JSONObject(requestModel.getRequestBody()).optInt("requested-amount", 0);
                    }
                    if (ECK8f.eszJ2B0a.zDWsfFRp(context, "token_integrity")) {
                        cJRCommonNetworkCallBuilder.setSendIntegrityToken(true);
                    }
                } else {
                    Object tag8 = requestModel.getTag();
                    if (StringsKt.equals$default(tag8 instanceof String ? (String) tag8 : null, "CollectAuth", false, 2, null)) {
                        try {
                            iOptInt = new JSONObject(requestModel.getRequestBody()).optInt("amount", 0);
                        } catch (Exception e10) {
                            BgOcqi bgOcqi = BgOcqi.eszJ2B0a;
                            String str5 = aXYSYCVY;
                            Object tag9 = requestModel.getTag();
                            bgOcqi.aXYSYCVY(str5, "JSON parse failed for amount", e10, TuplesKt.to(Item.KEY_TAG, tag9 instanceof String ? (String) tag9 : null));
                            iOptInt = 0;
                        }
                        tag = requestModel.getTag();
                        if (tag instanceof String) {
                            str2 = (String) tag;
                        } else {
                            str2 = null;
                        }
                        if (StringsKt.equals$default(str2, "CollectAuth", false, 2, null)) {
                            try {
                                iOptInt = new JSONObject(requestModel.getRequestBody()).optInt("requested-amount", 0);
                            } catch (Exception e11) {
                                BgOcqi bgOcqi2 = BgOcqi.eszJ2B0a;
                                String str6 = aXYSYCVY;
                                Object tag10 = requestModel.getTag();
                                bgOcqi2.aXYSYCVY(str6, "JSON parse failed for requested-amount", e11, TuplesKt.to(Item.KEY_TAG, tag10 instanceof String ? (String) tag10 : null));
                            }
                        }
                        if (ECK8f.eszJ2B0a.zDWsfFRp(context, "token_integrity") && iOptInt >= UpiGTMLoader.pv6OM().rE2D9ww()) {
                            cJRCommonNetworkCallBuilder.setSendIntegrityToken(true);
                        }
                    }
                }
            }
        }
        cJRCommonNetworkCallBuilder.enableExtraLogging();
        cJRCommonNetworkCallBuilder.setVerticalId(vertical);
        cJRCommonNetworkCallBuilder.setScreenName(context.getClass().getSimpleName());
        cJRCommonNetworkCallBuilder.setModel(requestModel.getModel());
        cJRCommonNetworkCallBuilder.setUrl(requestModel.getUrl());
        cJRCommonNetworkCallBuilder.setType(requestModel.getType());
        cJRCommonNetworkCallBuilder.setRequestQueryParamsMap(requestModel.getParams());
        cJRCommonNetworkCallBuilder.setRequestBody(requestModel.getRequestBody());
        cJRCommonNetworkCallBuilder.setRequestHeaders(requestModel.getHeaders());
        cJRCommonNetworkCallBuilder.setDefaultParamsNeeded(true);
        if (str != null) {
            cJRCommonNetworkCallBuilder.setVolleyCacheKey(str);
        }
        Timeouts timeoutsRJCQt16 = p557s7.XbU7b.eszJ2B0a.rJCQt16(requestModel.getUrl());
        if (timeoutsRJCQt16 != null) {
            String retryIntervalStratergy = timeoutsRJCQt16.getRetryIntervalStratergy();
            if (retryIntervalStratergy == null || retryIntervalStratergy.length() == 0) {
                retryIntervalPolicy = null;
            } else {
                String retryIntervalStratergy2 = timeoutsRJCQt16.getRetryIntervalStratergy();
                Integer retryAfter = timeoutsRJCQt16.getRetryAfter();
                long jIntValue = retryAfter != null ? retryAfter.intValue() : 0L;
                Integer retryIntervalMultiplier = timeoutsRJCQt16.getRetryIntervalMultiplier();
                retryIntervalPolicy = new RetryIntervalPolicy(retryIntervalStratergy2, jIntValue, retryIntervalMultiplier != null ? retryIntervalMultiplier.intValue() : 0.0f);
            }
            String retryTimeoutStratergy = timeoutsRJCQt16.getRetryTimeoutStratergy();
            if (retryTimeoutStratergy == null || retryTimeoutStratergy.length() == 0) {
                retryTimeoutPolicy = null;
            } else {
                String retryTimeoutStratergy2 = timeoutsRJCQt16.getRetryTimeoutStratergy();
                Integer connectTimeout = timeoutsRJCQt16.getConnectTimeout();
                long jIntValue2 = connectTimeout != null ? connectTimeout.intValue() : iHtsFy;
                Integer writeTimeout = timeoutsRJCQt16.getWriteTimeout();
                long jIntValue3 = writeTimeout != null ? writeTimeout.intValue() : iOFBLnx7;
                Integer readTimeout = timeoutsRJCQt16.getReadTimeout();
                long jIntValue4 = readTimeout != null ? readTimeout.intValue() : iZlPyDfl;
                Integer retryTimeoutMultiplier = timeoutsRJCQt16.getRetryTimeoutMultiplier();
                retryTimeoutPolicy = new RetryTimeoutPolicy(retryTimeoutStratergy2, jIntValue2, jIntValue3, jIntValue4, retryTimeoutMultiplier != null ? retryTimeoutMultiplier.intValue() : 0.0f);
            }
            if (retryIntervalPolicy != null) {
                O0DWnU.eszJ2B0a(aXYSYCVY, "Setting RetryIntervalPolicy -> retryIntervalStratergy :: " + timeoutsRJCQt16.getRetryIntervalStratergy() + " retryAfter :: " + timeoutsRJCQt16.getRetryAfter() + " retryIntervalMultiplier ::" + timeoutsRJCQt16.getRetryIntervalMultiplier());
            }
            if (retryTimeoutPolicy != null) {
                O0DWnU.eszJ2B0a(aXYSYCVY, "Setting RetryTimeoutPolicy -> connect :: " + timeoutsRJCQt16.getConnectTimeout() + " write :: " + timeoutsRJCQt16.getWriteTimeout() + " read ::" + timeoutsRJCQt16.getReadTimeout() + " retryTimeoutStratergy :: " + timeoutsRJCQt16.getRetryTimeoutStratergy() + " retryTimeoutMultiplier :: " + timeoutsRJCQt16.getRetryTimeoutMultiplier());
            } else {
                O0DWnU.eszJ2B0a(aXYSYCVY, "Setting RetryTimeoutPolicy -> connect :: " + timeoutsRJCQt16.getConnectTimeout() + " write :: " + timeoutsRJCQt16.getWriteTimeout() + " read ::" + timeoutsRJCQt16.getReadTimeout() + " maxNumRetries :: " + timeoutsRJCQt16.getMaxNumRetries() + " backoffMultiplier :: " + timeoutsRJCQt16.getBackoffMultiplier());
            }
            if (!(retryIntervalPolicy == null && retryTimeoutPolicy == null) && ECK8f.eszJ2B0a.zDWsfFRp(context, "new_retry_policy")) {
                Integer maxNumRetries = timeoutsRJCQt16.getMaxNumRetries();
                networkRetryPolicy2 = new NetworkRetryPolicy(maxNumRetries != null ? maxNumRetries.intValue() : 1, retryIntervalPolicy, retryTimeoutPolicy);
            } else {
                Integer connectTimeout2 = timeoutsRJCQt16.getConnectTimeout();
                int iIntValue = connectTimeout2 != null ? connectTimeout2.intValue() : iHtsFy;
                Integer writeTimeout2 = timeoutsRJCQt16.getWriteTimeout();
                if (writeTimeout2 != null) {
                    iOFBLnx7 = writeTimeout2.intValue();
                }
                int i12 = iOFBLnx7;
                Integer readTimeout2 = timeoutsRJCQt16.getReadTimeout();
                int iIntValue2 = readTimeout2 != null ? readTimeout2.intValue() : iZlPyDfl;
                Integer maxNumRetries2 = timeoutsRJCQt16.getMaxNumRetries();
                int iIntValue3 = maxNumRetries2 != null ? maxNumRetries2.intValue() : 1;
                Float backoffMultiplier = timeoutsRJCQt16.getBackoffMultiplier();
                networkRetryPolicy2 = new NetworkRetryPolicy(iIntValue, i12, iIntValue2, iIntValue3, backoffMultiplier != null ? backoffMultiplier.floatValue() : 1.0f);
            }
            cJRCommonNetworkCallBuilder.setRetryPolicy(networkRetryPolicy2);
            O0DWnU.eszJ2B0a(aXYSYCVY, "Setting retry policy " + networkRetryPolicy2);
            Unit unit = Unit.INSTANCE;
            mY3jR = null;
        } else {
            Object tag11 = requestModel.getTag();
            mY3jR = null;
            if (!StringsKt.equals$default(tag11 instanceof String ? (String) tag11 : null, SDKConstants.GA_LABEL_LITE_PAY_FLOW, false, 2, null)) {
                Object tag12 = requestModel.getTag();
                StringsKt.equals$default(tag12 instanceof String ? (String) tag12 : null, SDKConstants.GA_LABEL_COMMON_PAY_FLOW, false, 2, null);
            }
            String str7 = aXYSYCVY;
            O0DWnU.eszJ2B0a(str7, "Timeout is null :: " + i11 + " Default timeout :: " + i10);
            if (networkRetryPolicy != null) {
                O0DWnU.eszJ2B0a(str7, "Setting retry policy from function parameter as -> connect :: " + networkRetryPolicy.getConnectTimeout() + " write :: " + networkRetryPolicy.getWriteTimeout() + " read ::" + networkRetryPolicy.getReadTimeout() + " retries :: " + networkRetryPolicy.getMaximumRetryCount() + " backoff :: " + networkRetryPolicy.getBackoffMultiplier());
                if (cJRCommonNetworkCallBuilder.setRetryPolicy(new NetworkRetryPolicy(networkRetryPolicy.getConnectTimeout(), networkRetryPolicy.getWriteTimeout(), networkRetryPolicy.getReadTimeout(), networkRetryPolicy.getMaximumRetryCount(), networkRetryPolicy.getBackoffMultiplier())) == null) {
                    if (i11 != -1) {
                        cJRCommonNetworkCallBuilder.setRetryCount(i11);
                    }
                    if (i10 != -1) {
                        cJRCommonNetworkCallBuilder.setTimeOut(i10);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            } else {
                if (i11 != -1) {
                    cJRCommonNetworkCallBuilder.setRetryCount(i11);
                }
                if (i10 != -1) {
                    cJRCommonNetworkCallBuilder.setTimeOut(i10);
                }
                Unit unit3 = Unit.INSTANCE;
            }
        }
        cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(new AAnYcst(requestModel, context, vertical));
        try {
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = cJRCommonNetworkCallBuilder.build();
            cJRCommonNetworkCallBuild.setTag(requestModel.getTag());
            String strPerformNetworkRequestWithId = cJRCommonNetworkCallBuild.performNetworkRequestWithId();
            PaytmCommonApiListener paytmCommonApiListener = cJRCommonNetworkCallBuilder.getPaytmCommonApiListener();
            MY3jR mY3jR2 = paytmCommonApiListener instanceof MY3jR ? (MY3jR) paytmCommonApiListener : mY3jR;
            if (mY3jR2 != null) {
                mY3jR2.neHFWC(strPerformNetworkRequestWithId);
            }
            Object tag13 = requestModel.getTag();
            if (tag13 == null || true != tag13.equals("combination_api")) {
                return;
            }
            O0DWnU.eszJ2B0a("EAS_CONFIG", "Submitted Request " + strPerformNetworkRequestWithId);
        } catch (Exception e12) {
            e12.getMessage();
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(context, e12, "UpiPluginNetworkRequestHandler.performRequest", "network_request_perform_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
            Response.ErrorListener errorListener = requestModel.getErrorListener();
            if (errorListener != null) {
                errorListener.onErrorResponse(new N1vNRFSd(e12));
            }
        }
    }

    public final void osx7Pl0E(Context context, U080F requestModel, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i(this, context, requestModel, vertical, null, 0, 0, false, false, null, null, 1016, null);
    }

    public final void qLLw0g(final IJRPaytmDataModel iJRPaytmDataModel, final NetworkCustomError networkCustomError, final String str, final String str2, final Context context, final U080F u080f, final String str3) {
        ThreadsKt.thread$default(true, false, null, null, 0, new Function0() { // from class: net.one97.paytm.pluginupi.common.network.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HicDZW.q1ORKN(iJRPaytmDataModel, networkCustomError, str2, context, u080f, str, str3);
            }
        }, 30, null);
    }

    public final String zDWsfFRp(String str, String str2, String str3) {
        if (StringsKt.isBlank(str) || str3 == null || StringsKt.isBlank(str3) || str2 == null || StringsKt.isBlank(str2)) {
            return str;
        }
        return str + (StringsKt.contains$default((CharSequence) str, (CharSequence) "?", false, 2, (Object) null) ? "&" : "?") + str2 + SFMiYa.EQUAL_TO + str3;
    }

    public final void zPJpxWz(IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, String verticalName, String url, Context context, U080F requestModel, String networkRequestId) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(networkRequestId, "networkRequestId");
        if (UpiGTMLoader.pv6OM().gzG2nSGx()) {
            qLLw0g(iJRPaytmDataModel, networkCustomError, verticalName, url, context, requestModel, networkRequestId);
        }
    }
}
