package S8;

import X7.KycOrderSummaryModel;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.upgradeKyc.helper.UpgradeKycGTMHelper;
import java.util.HashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final C0180MY3jR aXYSYCVY = new C0180MY3jR(null);
    public static MY3jR eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements AfGFIA {
        public final /* synthetic */ Continuation eszJ2B0a;

        public AAnYcst(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // S8.AfGFIA
        public void aXYSYCVY(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(Kuh1mAB7.MY3jR.eszJ2B0a(Kuh1mAB7.ivfTYNl, networkCustomError, false, 2, null)));
        }

        @Override // S8.AfGFIA
        public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
            Kuh1mAB7.MY3jR mY3jR = Kuh1mAB7.ivfTYNl;
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytmbank.common.entity.upgradeKyc.KycOrderSummaryModel");
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(Kuh1mAB7.MY3jR.aXYSYCVY(mY3jR, (KycOrderSummaryModel) iJRPaytmDataModel, false, 2, null)));
        }
    }

    /* JADX INFO: renamed from: S8.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0180MY3jR {
        public /* synthetic */ C0180MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Context appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            if (MY3jR.eLbhX59K == null) {
                MY3jR.eLbhX59K = new MY3jR(appContext);
            }
            MY3jR mY3jR = MY3jR.eLbhX59K;
            Intrinsics.checkNotNull(mY3jR);
            return mY3jR;
        }

        public C0180MY3jR() {
        }
    }

    public MY3jR(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    public final Object aXYSYCVY(String str, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        HashMap map = new HashMap();
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        Intrinsics.checkNotNull(companion);
        CJRCommonNetworkCallBuilder screenName = new RNKsLmd().setContext(this.eszJ2B0a).setVerticalId(CJRCommonNetworkCall.VerticalId.KYC).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setUrl(companion.getString("orderdetail") + str).setRetryCount(0).setType(CJRCommonNetworkCall.MethodType.GET).setRequestHeaders(map).setModel(new KycOrderSummaryModel(0, 0, null, null, 15, null)).setScreenName(KycOrderSummaryModel.class.getName());
        com.paytmbank.upgradeKyc.AAnYcst aAnYcst = com.paytmbank.upgradeKyc.AAnYcst.eszJ2B0a;
        Intrinsics.checkNotNull(screenName, "null cannot be cast to non-null type com.paytmbank.upgradeKyc.kycwrapper.KYCCJRCommonNetworkCallBuilder");
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = aAnYcst.eszJ2B0a((RNKsLmd) screenName, new AAnYcst(safeContinuation)).build();
        if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
