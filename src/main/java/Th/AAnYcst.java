package Th;

import Uh.TagSummaryResponse;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.Map;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.passbook.utility.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst implements Th.MY3jR {
    public final p140eh.MY3jR aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ SFMiYa njNibPNp;

        public MY3jR(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            SFMiYa sFMiYa = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
            if (networkCustomError == null) {
                networkCustomError = new NetworkCustomError();
            }
            sFMiYa.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, null, networkCustomError)));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            TagSummaryResponse aAnYcst = iJRPaytmDataModel instanceof TagSummaryResponse ? (TagSummaryResponse) iJRPaytmDataModel : null;
            if (aAnYcst != null) {
                SFMiYa sFMiYa = this.njNibPNp;
                if (StringsKt.equals("SUCCESS", aAnYcst.getStatus(), true)) {
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(aAnYcst)));
                    return;
                }
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                NetworkCustomError networkCustomError = new NetworkCustomError();
                networkCustomError.setmAlertTitle(aAnYcst.getStatus());
                networkCustomError.setAlertMessage(aAnYcst.getMessage());
                Boolean retryable = aAnYcst.getRetryable();
                networkCustomError.setRecoverable(retryable != null ? retryable.booleanValue() : false);
                Unit unit = Unit.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(200, null, networkCustomError)));
            }
        }
    }

    public AAnYcst(Context appContext, p140eh.MY3jR urlProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(urlProvider, "urlProvider");
        this.eszJ2B0a = appContext;
        this.aXYSYCVY = urlProvider;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    @Override // Th.MY3jR
    public Object eszJ2B0a(String str, String str2, Double d10, Continuation continuation) throws Throwable {
        String str3;
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        String strQ1ORKN = NUIvmoc.q1ORKN(this.eszJ2B0a);
        if (strQ1ORKN == null || strQ1ORKN.length() == 0) {
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.eszJ2B0a(401, null, new NetworkCustomError())));
        } else {
            String strUTIfLNK0 = NUIvmoc.uTIfLNK0(this.eszJ2B0a);
            if (d10 != null) {
                str3 = "&amount=" + d10.doubleValue();
                if (str3 == null) {
                    str3 = "";
                }
            } else {
                str3 = "";
            }
            String str4 = this.aXYSYCVY.aXYSYCVY() + "&month=" + str + "&tag=" + str2 + str3;
            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("Authorization", "{userToken=" + strQ1ORKN + "}"), TuplesKt.to("client", "androidapp"), TuplesKt.to("Content-Type", "application/json"));
            if (strUTIfLNK0 != null) {
                mapMutableMapOf.put("userId", strUTIfLNK0);
            }
            new p597th.RFQ3AA8(this.eszJ2B0a, str4, CJRCommonNetworkCall.MethodType.GET, CJRCommonNetworkCall.UserFacing.USER_FACING, "TAG_SUMMARY", new TagSummaryResponse(null, null, null, null, null, null, 63, null), new MY3jR(vI3TfJlk)).rtsRj(mapMutableMapOf).oZ7qYn();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
