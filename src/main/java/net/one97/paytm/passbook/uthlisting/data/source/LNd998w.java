package net.one97.paytm.passbook.uthlisting.data.source;

import Hg.PaymentHistoryResponse;
import Hg.ReconApiModel;
import android.content.Context;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.network.ApiRequestPriority;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.passbook.utility.GTMLoader;
import org.json.JSONObject;
import p477pi.HicDZW;
import p477pi.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w implements net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;

        public AAnYcst(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (iJRPaytmDataModel instanceof PaymentHistoryResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                if (networkCustomError == null) {
                    networkCustomError = new NetworkCustomError();
                }
                continuation.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, iJRPaytmDataModel, networkCustomError)));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof PaymentHistoryResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(iJRPaytmDataModel)));
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthlisting.data.source.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1786LNd998w implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;

        public C1786LNd998w(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (iJRPaytmDataModel instanceof PaymentHistoryResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                if (networkCustomError == null) {
                    networkCustomError = new NetworkCustomError();
                }
                continuation.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, iJRPaytmDataModel, networkCustomError)));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof PaymentHistoryResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(iJRPaytmDataModel)));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;

        public MY3jR(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (iJRPaytmDataModel instanceof ReconApiModel) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                if (networkCustomError == null) {
                    networkCustomError = new NetworkCustomError();
                }
                continuation.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, iJRPaytmDataModel, networkCustomError)));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof ReconApiModel) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(iJRPaytmDataModel)));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;

        public RFQ3AA8(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (iJRPaytmDataModel instanceof PaymentHistoryResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                if (networkCustomError == null) {
                    networkCustomError = new NetworkCustomError();
                }
                continuation.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, iJRPaytmDataModel, networkCustomError)));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof PaymentHistoryResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(iJRPaytmDataModel)));
            }
        }
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8
    public Object aXYSYCVY(JSONObject jSONObject, String str, String str2, Continuation continuation) {
        String string;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        String str3 = GTMLoader.eszJ2B0a.hOufK() + "?pthVersion=103";
        HashMap map = new HashMap();
        map.put("Authorization", "{userToken=" + str + "}");
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.put("client", "androidapp");
        map.put("userId", str2);
        MY3jR mY3jR = new MY3jR(safeContinuation);
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName = Reflection.getOrCreateKotlinClass(net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.class).getSimpleName();
        String str4 = "";
        p597th.RFQ3AA8 rfq3aa8RtsRj = new p597th.RFQ3AA8(applicationContext, str3, methodType, userFacing, simpleName == null ? "" : simpleName, new ReconApiModel(0, 0, false, false, null, 31, null), mY3jR).rtsRj(map);
        if (jSONObject != null && (string = jSONObject.toString()) != null) {
            str4 = string;
        }
        rfq3aa8RtsRj.jAM6dcNA(str4).oZ7qYn();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8
    public Object eLbhX59K(JsonObject jsonObject, String str, String str2, String str3, String str4, ApiRequestPriority apiRequestPriority, Continuation continuation) {
        String string;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        if (jsonObject != null) {
            jsonObject.addProperty(CJRConstants.PAGE_SIZE, SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL);
        }
        HashMap map = new HashMap();
        map.put("Authorization", "{userToken=" + str + "}");
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.put("client", "androidapp");
        map.put("userId", str3);
        String str5 = "";
        if (str4 != null && str4.length() != 0) {
            map.put("openSource", str4 == null ? "" : str4);
        }
        String str6 = str2 + "?pthVersion=103";
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(safeContinuation);
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName = Reflection.getOrCreateKotlinClass(net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.class).getSimpleName();
        p597th.RFQ3AA8 rfq3aa8RtsRj = new p597th.RFQ3AA8(applicationContext, str6, methodType, userFacing, simpleName == null ? "" : simpleName, new PaymentHistoryResponse(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null), rfq3aa8).rtsRj(map);
        if (jsonObject != null && (string = jsonObject.toString()) != null) {
            str5 = string;
        }
        rfq3aa8RtsRj.jAM6dcNA(str5).rJCQt16(apiRequestPriority).oZ7qYn();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8
    public Object eszJ2B0a(String str, JsonObject jsonObject, String str2, String str3, String str4, Continuation continuation) {
        JsonElement jsonElement;
        String string;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        String str5 = (str == null ? GTMLoader.eszJ2B0a.rOicYIrx() : str) + "?pthVersion=103&openSource=" + str4;
        HashMap map = new HashMap();
        map.put("Authorization", "{userToken=" + str2 + "}");
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.put("client", "androidapp");
        map.put("userId", str3);
        C1786LNd998w c1786LNd998w = new C1786LNd998w(safeContinuation);
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName = Reflection.getOrCreateKotlinClass(net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.class).getSimpleName();
        String str6 = "";
        p597th.RFQ3AA8 rfq3aa8RtsRj = new p597th.RFQ3AA8(applicationContext, str5, methodType, userFacing, simpleName == null ? "" : simpleName, new PaymentHistoryResponse(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null), c1786LNd998w).rtsRj(map);
        if (jsonObject != null && (string = jsonObject.toString()) != null) {
            str6 = string;
        }
        String strRjljd6i = rfq3aa8RtsRj.jAM6dcNA(str6).dUI84().rjljd6i();
        try {
            if (GTMLoader.eszJ2B0a.mbqfW()) {
                net.one97.paytm.passbook.AAnYcst.aXYSYCVY().logAdditionalNetworkLog(strRjljd6i, String.valueOf((jsonObject == null || (jsonElement = jsonObject.get("invalidateVersion")) == null) ? null : Boxing.boxInt(jsonElement.getAsInt())), String.valueOf(HicDZW.eszJ2B0a.rJCQt16()));
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8
    public Object zDWsfFRp(JsonObject jsonObject, String str, HashMap map, String str2, String str3, String str4, String str5, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        HashMap map2 = new HashMap();
        map2.put("Authorization", "{userToken=" + str2 + "}");
        map2.put("Content-Type", "application/json");
        map2.put("Accept-Encoding", "gzip");
        map2.put("client", "androidapp");
        map2.put("userId", str3);
        JsonObject jsonObject2 = jsonObject == null ? new JsonObject() : jsonObject;
        Objects.toString(jsonObject);
        if (!jsonObject2.has(CJRConstants.PAGE_NO)) {
            jsonObject2.addProperty(CJRConstants.PAGE_NO, Boxing.boxInt(1));
        }
        jsonObject2.addProperty(CJRConstants.PAGE_SIZE, Boxing.boxInt(20));
        if (map != null && !map.isEmpty()) {
            try {
                Lx1jI.eszJ2B0a.ivfTYNl(jsonObject2, map);
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
            jsonObject2.addProperty("filterApplied", Boxing.boxBoolean(true));
        } else if (str != null) {
            jsonObject2.addProperty("filterApplied", Boxing.boxBoolean(true));
            jsonObject2.addProperty(p524r4.HicDZW.KEY_TXN_CATEGORY, str);
        }
        String str6 = str4 + "?pthVersion=103";
        if (str5 != null && str5.length() != 0) {
            str6 = str6 + "&openSource=" + str5;
        }
        String str7 = str6;
        AAnYcst aAnYcst = new AAnYcst(safeContinuation);
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName = Reflection.getOrCreateKotlinClass(net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        p597th.RFQ3AA8 rfq3aa8RtsRj = new p597th.RFQ3AA8(applicationContext, str7, methodType, userFacing, simpleName, new PaymentHistoryResponse(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null), aAnYcst).rtsRj(map2);
        String string = jsonObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        rfq3aa8RtsRj.jAM6dcNA(string).oZ7qYn();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
