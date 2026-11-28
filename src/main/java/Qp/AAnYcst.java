package Qp;

import Sp.GU39Hcg;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.common.entity.CJRDataModelItem;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements Sp.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class MY3jR extends CJRDataModelItem {
        public static final int $stable = 8;
        private String rawResponse;

        @Override // net.one97.paytm.common.entity.CJRDataModelItem
        public String getName() {
            String name = MY3jR.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }

        public final String getRawResponse() {
            return this.rawResponse;
        }

        @Override // com.paytm.network.model.IJRPaytmDataModel
        public IJRPaytmDataModel parseResponse(String str, Gson gson) {
            this.rawResponse = str;
            return this;
        }

        public final void setRawResponse(String str) {
            this.rawResponse = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ SFMiYa njNibPNp;

        public RFQ3AA8(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(model, "model");
            if (this.njNibPNp.isActive()) {
                SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(new GU39Hcg.MY3jR(i10, networkCustomError != null ? networkCustomError.getMessage() : null, model.getUniqueRequestId())));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel response) {
            String rawResponse;
            Intrinsics.checkNotNullParameter(response, "response");
            if (this.njNibPNp.isActive()) {
                String uniqueRequestId = response.getUniqueRequestId();
                MY3jR mY3jR = response instanceof MY3jR ? (MY3jR) response : null;
                if (mY3jR == null || (rawResponse = mY3jR.getRawResponse()) == null) {
                    rawResponse = "";
                }
                SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(new GU39Hcg.AAnYcst(rawResponse, uniqueRequestId)));
            }
        }
    }

    @Override // Sp.AAnYcst
    public Object eszJ2B0a(String str, String str2, Map map, String str3, Function1 function1, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = CommonMethods.eszJ2B0a.aNB31q().setType(StringsKt.equals(str, "POST", true) ? CJRCommonNetworkCall.MethodType.POST : CJRCommonNetworkCall.MethodType.GET).setUrl(str2).setVerticalId(CJRCommonNetworkCall.VerticalId.CASHBACK).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setScreenName("KmpNetworkCall").setRequestBody(str3).setRequestHeaders(map).setModel(new MY3jR()).setPaytmCommonApiListener(new RFQ3AA8(vI3TfJlk)).build();
        String strPerformNetworkRequestWithId = cJRCommonNetworkCallBuild != null ? cJRCommonNetworkCallBuild.performNetworkRequestWithId() : null;
        if (function1 != null) {
            function1.invoke(strPerformNetworkRequestWithId);
        }
        vI3TfJlk.wtGiK9b(C0173AAnYcst.njNibPNp);
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    /* JADX INFO: renamed from: Qp.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C0173AAnYcst implements Function1 {
        public static final C0173AAnYcst njNibPNp = new C0173AAnYcst();

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void eszJ2B0a(Throwable th2) {
        }
    }
}
