package net.one97.paytm.passbook.uthdetails.data;

import Hg.PassbookTransactionHistoryResponse;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.passbook.uthdetails.PxxW8Q1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 implements net.one97.paytm.passbook.uthdetails.data.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;

        public MY3jR(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (iJRPaytmDataModel instanceof PassbookTransactionHistoryResponse) {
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
            if (iJRPaytmDataModel instanceof PassbookTransactionHistoryResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(iJRPaytmDataModel)));
            }
        }
    }

    @Override // net.one97.paytm.passbook.uthdetails.data.MY3jR
    public Object eszJ2B0a(String str, String str2, Long l10, String str3, String str4, String str5, String str6, int i10, Continuation continuation) {
        String str7;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        if (str2 != null) {
            str7 = ((Object) str5) + "/" + str2 + "/detail";
        } else {
            str7 = str5;
        }
        String str8 = ((Object) str7) + "?pthVersion=103";
        if (str != null) {
            str8 = ((Object) str8) + "&txnId=" + str;
        }
        if (str4.length() > 0) {
            str8 = ((Object) str8) + "&openSource=" + str4;
        }
        if (l10 != null) {
            str8 = ((Object) str8) + "&txnDate=" + l10.longValue();
        }
        String str9 = ((Object) str8) + "&theme=" + i10;
        HashMap map = new HashMap();
        map.put("Authorization", "{userToken=" + str3 + "}");
        map.put("Content-Type", "application/json");
        map.put("client", CJRConstants.APP);
        map.put("Accept-Encoding", "gzip,deflate");
        map.put("userId", str6);
        MY3jR mY3jR = new MY3jR(safeContinuation);
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName = Reflection.getOrCreateKotlinClass(PxxW8Q1.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        new p597th.RFQ3AA8(applicationContext, str9, methodType, userFacing, simpleName, new PassbookTransactionHistoryResponse(false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, 131071, null), mY3jR).rtsRj(map).oZ7qYn();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
