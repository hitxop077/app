package p110dh;

import android.content.Context;
import com.google.gson.JsonObject;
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
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.utility.NUIvmoc;
import p170fh.PaginationParams;
import p170fh.UserTagSummaryResponse;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p477pi.Lx1jI;
import p597th.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst implements p110dh.MY3jR {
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
            UserTagSummaryResponse lNd998w = iJRPaytmDataModel instanceof UserTagSummaryResponse ? (UserTagSummaryResponse) iJRPaytmDataModel : null;
            if (lNd998w != null) {
                SFMiYa sFMiYa = this.njNibPNp;
                if (StringsKt.equals("SUCCESS", lNd998w.getStatus(), true)) {
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(lNd998w)));
                    return;
                }
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                NetworkCustomError networkCustomError = new NetworkCustomError();
                networkCustomError.setErrorType(NetworkCustomError.ErrorType.ServerError);
                networkCustomError.setmAlertTitle(lNd998w.getStatus());
                networkCustomError.setAlertMessage(lNd998w.getMessage());
                Boolean retryable = lNd998w.getRetryable();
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

    @Override // p110dh.MY3jR
    public Object aXYSYCVY(String str, List list, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        Map mapDUI84 = dUI84(vI3TfJlk);
        if (mapDUI84 != null) {
            String str2 = this.aXYSYCVY.zDWsfFRp() + "&month=" + str;
            JsonObject jsonObject = new JsonObject();
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                Lx1jI lx1jI = Lx1jI.eszJ2B0a;
                lx1jI.ivfTYNl(jsonObject, MapsKt.mapOf(TuplesKt.to("filterIdentifier", lx1jI.oZ7qYn(list))));
            }
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            new RFQ3AA8(this.eszJ2B0a, str2, CJRCommonNetworkCall.MethodType.POST, CJRCommonNetworkCall.UserFacing.USER_FACING, "TAG_SUMMARY_V2", new UserTagSummaryResponse(null, null, null, null, null, null, 63, null), oZ7qYn(vI3TfJlk)).rtsRj(mapDUI84).jAM6dcNA(string).oZ7qYn();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // p110dh.MY3jR
    public Object eszJ2B0a(String str, PaginationParams paginationParams, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        Map mapDUI84 = dUI84(vI3TfJlk);
        if (mapDUI84 != null) {
            new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY.eLbhX59K() + "&month=" + str + "&pageNo=" + paginationParams.getPageNo() + "&pageSize=" + paginationParams.getPageSize(), CJRCommonNetworkCall.MethodType.GET, CJRCommonNetworkCall.UserFacing.USER_FACING, "TAG_SUMMARY", new UserTagSummaryResponse(null, null, null, null, null, null, 63, null), oZ7qYn(vI3TfJlk)).rtsRj(mapDUI84).oZ7qYn();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final MY3jR oZ7qYn(SFMiYa sFMiYa) {
        return new MY3jR(sFMiYa);
    }

    public final Map dUI84(SFMiYa sFMiYa) {
        if (!NUIvmoc.wtGiK9b(this.eszJ2B0a)) {
            th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
            NetworkCustomError networkCustomError = new NetworkCustomError();
            networkCustomError.setErrorType(NetworkCustomError.ErrorType.NoConnectionError);
            networkCustomError.setAlertMessage(this.eszJ2B0a.getString(Gyx10a.passbook_no_internet_msg));
            networkCustomError.setRecoverable(true);
            Unit unit = Unit.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(-1, null, networkCustomError)));
            return null;
        }
        String strQ1ORKN = NUIvmoc.q1ORKN(this.eszJ2B0a);
        if (strQ1ORKN == null || strQ1ORKN.length() == 0) {
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.eszJ2B0a(401, null, new NetworkCustomError())));
            return null;
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("Authorization", "{userToken=" + strQ1ORKN + "}"), TuplesKt.to(LwAUqfUpxBRxY.oJAstei, "androidapp"), TuplesKt.to("Content-Type", "application/json"));
        String strUTIfLNK0 = NUIvmoc.uTIfLNK0(this.eszJ2B0a);
        if (strUTIfLNK0 != null) {
            mapMutableMapOf.put("userId", strUTIfLNK0);
        }
        return mapMutableMapOf;
    }
}
