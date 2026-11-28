package Og;

import Qg.BudgetApiResponse;
import Qg.ConfigureBudgetRequestBody;
import android.content.Context;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.List;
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
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import p597th.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst implements Og.MY3jR {
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ SFMiYa vo5p9AUA;

        public MY3jR(SFMiYa sFMiYa) {
            this.vo5p9AUA = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            SFMiYa sFMiYa = this.vo5p9AUA;
            Result.Companion companion = Result.INSTANCE;
            th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
            BudgetApiResponse mY3jR2 = iJRPaytmDataModel instanceof BudgetApiResponse ? (BudgetApiResponse) iJRPaytmDataModel : null;
            if (networkCustomError == null) {
                networkCustomError = new NetworkCustomError();
            }
            sFMiYa.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, mY3jR2, networkCustomError)));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            BudgetApiResponse mY3jR = iJRPaytmDataModel instanceof BudgetApiResponse ? (BudgetApiResponse) iJRPaytmDataModel : null;
            if (mY3jR != null && AAnYcst.this.zPJpxWz(mY3jR.getStatus())) {
                SFMiYa sFMiYa = this.vo5p9AUA;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(mY3jR)));
            } else if (mY3jR != null) {
                SFMiYa sFMiYa2 = this.vo5p9AUA;
                th.AAnYcst.MY3jR mY3jR2 = p597th.AAnYcst.zDWsfFRp;
                NetworkCustomError networkCustomError = new NetworkCustomError();
                networkCustomError.setmAlertTitle(mY3jR.getStatus());
                networkCustomError.setAlertMessage(mY3jR.getMessage());
                Boolean retryable = mY3jR.getRetryable();
                networkCustomError.setRecoverable(retryable != null ? retryable.booleanValue() : false);
                Unit unit = Unit.INSTANCE;
                sFMiYa2.resumeWith(Result.m429constructorimpl(mY3jR2.eszJ2B0a(200, mY3jR, networkCustomError)));
            }
        }
    }

    public AAnYcst(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    @Override // Og.MY3jR
    public Object aXYSYCVY(String str, Continuation continuation) {
        String strQ1ORKN = NUIvmoc.q1ORKN(this.eszJ2B0a);
        if (strQ1ORKN == null || strQ1ORKN.length() == 0) {
            return qLLw0g();
        }
        return rjljd6i(strQ1ORKN, GTMLoader.eszJ2B0a.fk0tr() + "?budgetMonth=" + str + "&pthVersion=103", "", "GET_BUDGET", continuation);
    }

    public final MY3jR dUI84(SFMiYa sFMiYa) {
        return new MY3jR(sFMiYa);
    }

    @Override // Og.MY3jR
    public Object eszJ2B0a(double d10, List list, Continuation continuation) {
        String strQ1ORKN = NUIvmoc.q1ORKN(this.eszJ2B0a);
        if (strQ1ORKN == null || strQ1ORKN.length() == 0) {
            return qLLw0g();
        }
        ConfigureBudgetRequestBody lNd998w = new ConfigureBudgetRequestBody(d10, list);
        String strOyaOvpOs = GTMLoader.eszJ2B0a.oyaOvpOs();
        String json = new Gson().toJson(lNd998w);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return rjljd6i(strQ1ORKN, strOyaOvpOs, json, "CONFIGURE_BUDGET", continuation);
    }

    public final Map oZ7qYn(String str) {
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("Authorization", "{userToken=" + str + "}"), TuplesKt.to("client", "androidapp"), TuplesKt.to("Content-Type", "application/json"));
        String strUTIfLNK0 = NUIvmoc.uTIfLNK0(this.eszJ2B0a);
        if (strUTIfLNK0 != null) {
            mapMutableMapOf.put("userId", strUTIfLNK0);
        }
        return mapMutableMapOf;
    }

    public final p597th.AAnYcst qLLw0g() {
        return p597th.AAnYcst.zDWsfFRp.eszJ2B0a(401, null, new NetworkCustomError());
    }

    public final Object rjljd6i(String str, String str2, String str3, String str4, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        new RFQ3AA8(this.eszJ2B0a, str2, CJRCommonNetworkCall.MethodType.POST, CJRCommonNetworkCall.UserFacing.USER_FACING, str4, new BudgetApiResponse(null, null, null, null, null, null, 63, null), dUI84(vI3TfJlk)).rtsRj(oZ7qYn(str)).jAM6dcNA(str3).oZ7qYn();
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final boolean zPJpxWz(String str) {
        return StringsKt.equals(str, "SUCCESS", true) || StringsKt.equals(str, "SUCCESS", true);
    }
}
