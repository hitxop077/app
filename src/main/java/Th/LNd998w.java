package Th;

import Hg.PaymentHistoryResponse;
import Mg.PaymentHistoryTransactionItems;
import android.content.Context;
import com.google.gson.JsonObject;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w implements RFQ3AA8 {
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
            ArrayList arrayList;
            PaymentHistoryResponse paymentHistoryResponse = iJRPaytmDataModel instanceof PaymentHistoryResponse ? (PaymentHistoryResponse) iJRPaytmDataModel : null;
            if (paymentHistoryResponse != null) {
                SFMiYa sFMiYa = this.njNibPNp;
                if (StringsKt.equals("failure", paymentHistoryResponse.getStatus(), true)) {
                    th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                    NetworkCustomError networkCustomError = new NetworkCustomError();
                    networkCustomError.setErrorType(NetworkCustomError.ErrorType.ServerError);
                    networkCustomError.setmAlertTitle(paymentHistoryResponse.getStatus());
                    networkCustomError.setAlertMessage(paymentHistoryResponse.getMessage());
                    Boolean boolIsRetryAble = paymentHistoryResponse.isRetryAble();
                    networkCustomError.setRecoverable(boolIsRetryAble != null ? boolIsRetryAble.booleanValue() : false);
                    Unit unit = Unit.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(200, null, networkCustomError)));
                    return;
                }
                ArrayList<PaymentHistoryTransactionItems> txns = paymentHistoryResponse.getTxns();
                if (txns != null) {
                    arrayList = new ArrayList();
                    for (Object obj : txns) {
                        if (!Intrinsics.areEqual(((PaymentHistoryTransactionItems) obj).isHiddenTxn(), Boolean.TRUE)) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                paymentHistoryResponse.setTxns(arrayList != null ? (ArrayList) CollectionsKt.toCollection(arrayList, new ArrayList()) : null);
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(paymentHistoryResponse)));
            }
        }
    }

    public LNd998w(Context appContext, p140eh.MY3jR urlProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(urlProvider, "urlProvider");
        this.eszJ2B0a = appContext;
        this.aXYSYCVY = urlProvider;
    }

    @Override // Th.RFQ3AA8
    public Object eszJ2B0a(JsonObject jsonObject, JsonObject jsonObject2, String str, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        if (NUIvmoc.wtGiK9b(this.eszJ2B0a)) {
            String strQ1ORKN = NUIvmoc.q1ORKN(this.eszJ2B0a);
            if (strQ1ORKN == null || strQ1ORKN.length() == 0) {
                Result.Companion companion = Result.INSTANCE;
                vI3TfJlk.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.eszJ2B0a(401, null, new NetworkCustomError())));
            } else {
                String strUTIfLNK0 = NUIvmoc.uTIfLNK0(this.eszJ2B0a);
                String strEszJ2B0a = this.aXYSYCVY.eszJ2B0a(jsonObject2 != null ? ExtensionsKt.oZ7qYn(jsonObject2, "nextListingUrl") : null);
                if (str != null && str.length() != 0) {
                    strEszJ2B0a = strEszJ2B0a + "&openSource=" + str;
                }
                String str2 = strEszJ2B0a;
                Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("Authorization", "{userToken=" + strQ1ORKN + "}"), TuplesKt.to("client", "androidapp"), TuplesKt.to("Content-Type", "application/json"), TuplesKt.to("Accept-Encoding", "gzip"));
                if (strUTIfLNK0 != null) {
                    mapMutableMapOf.put("userId", strUTIfLNK0);
                }
                if (!jsonObject.has(CJRConstants.PAGE_NO)) {
                    jsonObject.addProperty(CJRConstants.PAGE_NO, Boxing.boxInt(1));
                }
                MY3jR mY3jR = new MY3jR(vI3TfJlk);
                Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
                CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
                CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
                String simpleName = Reflection.getOrCreateKotlinClass(net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.class).getSimpleName();
                if (simpleName == null) {
                    simpleName = "";
                }
                p597th.RFQ3AA8 rfq3aa8RtsRj = new p597th.RFQ3AA8(applicationContext, str2, methodType, userFacing, simpleName, new PaymentHistoryResponse(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null), mY3jR).rtsRj(mapMutableMapOf);
                String string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                rfq3aa8RtsRj.jAM6dcNA(string).oZ7qYn();
            }
        } else {
            th.AAnYcst.MY3jR mY3jR2 = p597th.AAnYcst.zDWsfFRp;
            NetworkCustomError networkCustomError = new NetworkCustomError();
            networkCustomError.setErrorType(NetworkCustomError.ErrorType.NoConnectionError);
            networkCustomError.setAlertMessage(this.eszJ2B0a.getString(Gyx10a.passbook_no_internet_msg));
            networkCustomError.setRecoverable(true);
            Unit unit = Unit.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(mY3jR2.eszJ2B0a(-1, null, networkCustomError)));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
