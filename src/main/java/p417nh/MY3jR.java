package p417nh;

import android.content.Context;
import com.google.gson.JsonObject;
import com.paytm.network.ApiRequestPriority;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Reflection;
import p386mh.HideUnHideResponse;
import p597th.AAnYcst;
import p597th.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR implements p476ph.MY3jR {

    /* JADX INFO: renamed from: nh.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2131MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;

        public C2131MY3jR(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (iJRPaytmDataModel instanceof HideUnHideResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                AAnYcst.MY3jR mY3jR = AAnYcst.zDWsfFRp;
                if (networkCustomError == null) {
                    networkCustomError = new NetworkCustomError();
                }
                continuation.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, iJRPaytmDataModel, networkCustomError)));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof HideUnHideResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(AAnYcst.zDWsfFRp.aXYSYCVY(iJRPaytmDataModel)));
            }
        }
    }

    @Override // p476ph.MY3jR
    public Object eszJ2B0a(JsonObject jsonObject, String str, String str2, String str3, ApiRequestPriority apiRequestPriority, Continuation continuation) {
        String string;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        HashMap map = new HashMap();
        map.put("Authorization", "{userToken=" + str + "}");
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.put("client", "androidapp");
        String str4 = "";
        map.put("userId", str2 == null ? "" : str2);
        String str5 = str3 + "?pthVersion=103";
        C2131MY3jR c2131MY3jR = new C2131MY3jR(safeContinuation);
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName = Reflection.getOrCreateKotlinClass(MY3jR.class).getSimpleName();
        RFQ3AA8 rfq3aa8RtsRj = new RFQ3AA8(applicationContext, str5, methodType, userFacing, simpleName == null ? "" : simpleName, new HideUnHideResponse(null, null, null, null, null, null, 63, null), c2131MY3jR).rtsRj(map);
        if (jsonObject != null && (string = jsonObject.toString()) != null) {
            str4 = string;
        }
        rfq3aa8RtsRj.jAM6dcNA(str4).rJCQt16(apiRequestPriority).oZ7qYn();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
