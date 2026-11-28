package com.paytm.paicommon.network;

import Ac.HicDZW;
import android.content.Context;
import com.google.gson.Gson;
import com.paytm.network.ApiRequestPriority;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.paicommon.O5Z56VT6;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Result;
import kotlin.UByte;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p282j6.Bv3FS;
import p466p6.ApiResponse;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: com.paytm.paicommon.network.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1183MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ p6.LNd998w.MY3jR njNibPNp;
        public final /* synthetic */ Class pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ Ref.ObjectRef xINpNt2d;
        public final /* synthetic */ Continuation zYD7SXW6;

        public C1183MY3jR(p6.LNd998w.MY3jR mY3jR, String str, String str2, Continuation continuation, Ref.ObjectRef objectRef, String str3, String str4, Class cls) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
            this.zYD7SXW6 = continuation;
            this.xINpNt2d = objectRef;
            this.fdmP9GD = str3;
            this.vskcqLTQ = str4;
            this.pz7TsV = cls;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkResponse networkResponse;
            byte[] bArr;
            ApiResponse apiResponse = new ApiResponse(null, null, null, null, null, null, null, null, 255, null);
            apiResponse.qLLw0g(networkCustomError != null ? networkCustomError.getAlertMessage() : null);
            apiResponse.q1ORKN(Integer.valueOf(i10));
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = bv3FS.zDWsfFRp(this.njNibPNp);
            p466p6.LNd998w lNd998w = p466p6.LNd998w.eszJ2B0a;
            c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + lNd998w.eLbhX59K(this.njNibPNp) + ") pai_network: Response code: " + apiResponse.getResponseCode() + " URL: " + this.vo5p9AUA + this.gmzPK + " RESPONSE : " + apiResponse.getResponse(), new Object[0]);
            if (networkCustomError != null && (networkResponse = networkCustomError.networkResponse) != null && (bArr = networkResponse.data) != null) {
                p6.LNd998w.MY3jR mY3jR = this.njNibPNp;
                Ref.ObjectRef objectRef = this.xINpNt2d;
                String str = new String(bArr, Charsets.UTF_8);
                bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ") pai_network:  statusCode : " + apiResponse.getResponseCode() + " & ErrorMessage :" + str, new Object[0]);
                String str2 = (String) objectRef.element;
                if (str2 != null) {
                    com.paytm.paicommon.util.LNd998w.eszJ2B0a.eszJ2B0a(mY3jR, str2, str);
                }
            }
            MY3jR.eszJ2B0a.dUI84(i10, apiResponse);
            this.zYD7SXW6.resumeWith(Result.m429constructorimpl(apiResponse));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytm.paicommon.network.NetworkModelSample");
            AAnYcst aAnYcst = (AAnYcst) iJRPaytmDataModel;
            String jsonData = aAnYcst.getJsonData();
            if (jsonData == null) {
                jsonData = "";
            }
            String str = jsonData;
            p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = Bv3FS.eszJ2B0a.zDWsfFRp(this.njNibPNp);
            String strELbhX59K = p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.njNibPNp);
            NetworkResponse networkResponse = aAnYcst.getNetworkResponse();
            int i10 = networkResponse != null ? networkResponse.statusCode : 0;
            c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + strELbhX59K + ") pai_network: Response code: " + i10 + " URL: " + this.vo5p9AUA + this.gmzPK + " RESPONSE : " + str, new Object[0]);
            Continuation continuation = this.zYD7SXW6;
            MY3jR mY3jR = MY3jR.eszJ2B0a;
            NetworkResponse networkResponse2 = aAnYcst.getNetworkResponse();
            continuation.resumeWith(Result.m429constructorimpl(mY3jR.osx7Pl0E(str, networkResponse2 != null ? networkResponse2.statusCode : 0, this.fdmP9GD, this.vskcqLTQ, new RFQ3AA8(new Gson()), this.pz7TsV, this.njNibPNp)));
        }
    }

    public final String aXYSYCVY(String method, String str, String str2, String str3, String str4, p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        if (str != null && str4 != null && str3 != null) {
            String strELbhX59K = eLbhX59K(str3, method, str, str2, str4);
            if (strELbhX59K != null) {
                return strELbhX59K;
            }
            Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).aXYSYCVY("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ") Header: skipping HMAC because failed to generate token", new Object[0]);
            return null;
        }
        Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ") Header: skipping HMAC because secret is null: " + (str4 == null) + " or clientName is null:  " + (str3 == null) + " or apiUrl is null:  " + (str == null), new Object[0]);
        return null;
    }

    public final void dUI84(int i10, ApiResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (i10 == 1) {
            response.rjljd6i("Network Error");
            response.uTIfLNK0(Boolean.FALSE);
            return;
        }
        if (i10 == 200) {
            response.rjljd6i(null);
            response.uTIfLNK0(Boolean.TRUE);
            return;
        }
        if (i10 == 202) {
            response.rjljd6i(null);
            response.uTIfLNK0(Boolean.TRUE);
            return;
        }
        if (i10 == 403) {
            response.rjljd6i("Forbidden");
            response.oZ7qYn(Boolean.TRUE);
            response.uTIfLNK0(Boolean.FALSE);
            return;
        }
        if (i10 == 500) {
            response.rjljd6i("Server Error");
            response.uTIfLNK0(Boolean.FALSE);
            return;
        }
        if (i10 == 400) {
            response.rjljd6i("Invalid Request");
            Boolean bool = Boolean.TRUE;
            response.oZ7qYn(bool);
            response.uTIfLNK0(Boolean.FALSE);
            response.dUI84(bool);
            return;
        }
        if (i10 != 401) {
            response.rjljd6i("UnKnown Error");
            response.uTIfLNK0(Boolean.FALSE);
        } else {
            response.rjljd6i("Unauthorized");
            response.oZ7qYn(Boolean.TRUE);
            response.uTIfLNK0(Boolean.FALSE);
        }
    }

    public final String eLbhX59K(String str, String str2, String str3, String str4, String str5) {
        StringBuffer stringBuffer = new StringBuffer(str2);
        try {
            String strDecode = URLDecoder.decode(str3, "UTF8");
            Intrinsics.checkNotNull(strDecode);
            if (StringsKt.endsWith$default(strDecode, "/", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(strDecode);
                strDecode = strDecode.substring(0, strDecode.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strDecode, "substring(...)");
            }
            stringBuffer.append("|");
            stringBuffer.append(strDecode);
            stringBuffer.append("|");
            stringBuffer.append("x-requester");
            stringBuffer.append(SFMiYa.COLON);
            stringBuffer.append(str);
            stringBuffer.append("|");
            if (str4 != null) {
                stringBuffer.append(str4);
            }
            String string = stringBuffer.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String lowerCase = eszJ2B0a(oZ7qYn(str5, string)).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        } catch (UnsupportedEncodingException unused) {
            throw new IllegalArgumentException("unable to calculate request hash");
        } catch (InvalidKeyException unused2) {
            throw new IllegalArgumentException("unable to calculate request hash");
        } catch (NoSuchAlgorithmException unused3) {
            throw new IllegalArgumentException("unable to calculate request hash");
        }
    }

    public final String eszJ2B0a(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        char[] cArr = new char[bytes.length * 2];
        for (int i10 = 0; i10 < bytes.length; i10++) {
            byte b10 = bytes[i10];
            int i11 = i10 * 2;
            cArr[i11] = charArray[(b10 & UByte.MAX_VALUE) >>> 4];
            cArr[i11 + 1] = charArray[b10 & 15];
        }
        return new String(cArr);
    }

    public final byte[] oZ7qYn(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        Charset charsetForName = Charset.forName("UTF8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = str.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
        Charset charsetForName2 = Charset.forName("UTF8");
        Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
        byte[] bytes2 = str2.getBytes(charsetForName2);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes2);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    public final ApiResponse osx7Pl0E(String responseString, int i10, String str, String str2, RFQ3AA8 baseResponseMapper, Class cls, p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        Intrinsics.checkNotNullParameter(baseResponseMapper, "baseResponseMapper");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        ApiResponse apiResponse = new ApiResponse(null, null, null, null, null, null, null, null, 255, null);
        try {
            apiResponse.qLLw0g(baseResponseMapper.eszJ2B0a(responseString, cls, sdkType));
            apiResponse.zPJpxWz(str);
            apiResponse.uYRSwDm(str2);
        } catch (Exception e10) {
            e10.getMessage();
        }
        apiResponse.q1ORKN(Integer.valueOf(i10));
        Integer responseCode = apiResponse.getResponseCode();
        dUI84(responseCode != null ? responseCode.intValue() : 0, apiResponse);
        return apiResponse;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x00ec  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x00ec, please report this as an issue */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.String] */
    public final Object zDWsfFRp(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z10, Class cls, p6.LNd998w.MY3jR mY3jR, boolean z11, boolean z12, boolean z13, String str7, Continuation continuation) {
        HashMap map;
        CJRCommonNetworkCall.MethodType methodType;
        String string;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR2 = p6.LNd998w.MY3jR.SIGNAL;
        bv3FS.zDWsfFRp(mY3jR2).oZ7qYn("endPoints - >>>>>>" + str4 + " secret>>" + str5 + "apiUrl" + str2, new Object[0]);
        HashMap map2 = new HashMap();
        map2.put(SDKConstants.content_type, "application/json");
        map2.put("x-requester", str6);
        if (z10) {
            map2.put("Content-Encoding", "gzip");
        }
        MY3jR mY3jR3 = eszJ2B0a;
        String strAXYSYCVY = mY3jR3.aXYSYCVY(str3, str2, str, str6, str5, mY3jR);
        bv3FS.zDWsfFRp(mY3jR2).oZ7qYn("method - >>>>>>" + str + " secret>>" + str5 + "clientId" + str6, new Object[0]);
        if (strAXYSYCVY != null) {
            map = map2;
            map.put("hash", strAXYSYCVY);
        } else {
            map = map2;
        }
        switch (str3) {
            case "GET":
                methodType = CJRCommonNetworkCall.MethodType.GET;
                break;
            case "PUT":
                methodType = CJRCommonNetworkCall.MethodType.PUT;
                break;
            case "POST":
                methodType = CJRCommonNetworkCall.MethodType.POST;
                break;
            case "DELETE":
                methodType = CJRCommonNetworkCall.MethodType.DELETE;
                break;
            default:
                bv3FS.zDWsfFRp(mY3jR).aXYSYCVY("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ") paytm_network: makeCall Method: " + str3 + " URL: " + str4 + str2 + " RequestBody: " + str + ", error getting methodType", new Object[0]);
                methodType = CJRCommonNetworkCall.MethodType.GET;
                break;
        }
        bv3FS.zDWsfFRp(mY3jR).oZ7qYn("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ") pai_network: makeCall Method: " + str3 + " URL: " + str4 + str2 + " RequestBody: " + str, new Object[0]);
        String strUYRSwDm = com.paytm.paicommon.util.N1vNRFSd.eszJ2B0a.uYRSwDm(mY3jR);
        CJRCommonNetworkCall.VerticalId verticalIdEszJ2B0a = O5Z56VT6.eszJ2B0a.eszJ2B0a(mY3jR);
        bv3FS.zDWsfFRp(mY3jR2).oZ7qYn("endPoints - >>>>>>" + str4 + " is_encrypted>>" + z11 + "sdkType" + mY3jR, new Object[0]);
        if (str7 == null || str7.length() == 0) {
            bv3FS.zDWsfFRp(mY3jR).oZ7qYn("finalUrl is legacy endPoints + apiUrl: " + str4 + str2, new Object[0]);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str4);
            sb2.append(str2);
            string = sb2.toString();
        } else {
            bv3FS.zDWsfFRp(mY3jR).oZ7qYn("finalUrl is from separate pushConfig/serverEndPointFull: " + str7, new Object[0]);
            string = str7;
        }
        if (z11 || ((mY3jR == mY3jR2 && z12) || (mY3jR == p6.LNd998w.MY3jR.PUSH_SIGNAL && z13))) {
            string = str4;
        }
        bv3FS.zDWsfFRp(mY3jR2).oZ7qYn("finalUrl - >>>>>>" + string, new Object[0]);
        CJRCommonNetworkCallBuilder paytmCommonApiListener = new CJRCommonNetworkCallBuilder().setContext(context).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setUrl(string).setScreenName(strUYRSwDm).setVerticalId(verticalIdEszJ2B0a).setModel(new AAnYcst()).setRequestBodyContentType("application/json").setRequestHeaders(map).setRequestBody(str).setDefaultParamsNeeded(false).setShouldAddSiteIdInUrl(false).setGzipRequestBody(z10).setForceReceiveUiThread(false).setType(methodType).enableExtraLogging().setPaytmCommonApiListener(new C1183MY3jR(mY3jR, str4, str2, safeContinuation, objectRef, str, strUYRSwDm, cls));
        if (z11) {
            paytmCommonApiListener.setApiRequestPriority(ApiRequestPriority.HIGH);
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = paytmCommonApiListener.build();
        if (p497q7.LNd998w.dhljW(context)) {
            objectRef.element = cJRCommonNetworkCallBuild.performNetworkRequestWithId();
        } else {
            HicDZW.eLbhX59K("Signal-SDK: No Network");
            ApiResponse apiResponse = new ApiResponse(null, null, null, null, null, null, null, null, 255, null);
            apiResponse.q1ORKN(Boxing.boxInt(-1));
            apiResponse.qLLw0g("No Internet Available Error");
            mY3jR3.dUI84(1, apiResponse);
            safeContinuation.resumeWith(Result.m429constructorimpl(apiResponse));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
