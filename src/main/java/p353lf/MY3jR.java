package p353lf;

import Ik.XbU7b;
import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import Nj.UpiRefreshAccountResponse;
import Oj.UpiPluginServiceActionResponse;
import android.content.Context;
import java.util.HashMap;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final C1544MY3jR aXYSYCVY = new C1544MY3jR(null);
    public static final int eLbhX59K = 8;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ SFMiYa njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        public AAnYcst(SFMiYa sFMiYa, MY3jR mY3jR) {
            this.njNibPNp = sFMiYa;
            this.vo5p9AUA = mY3jR;
        }

        public final void eszJ2B0a(UpiPluginServiceActionResponse upiPluginServiceActionResponse, N1vNRFSd n1vNRFSd) {
            Object mY3jR;
            if (this.njNibPNp.isActive()) {
                if (upiPluginServiceActionResponse == null) {
                    SFMiYa sFMiYa = this.njNibPNp;
                    if (n1vNRFSd == null) {
                        n1vNRFSd = new N1vNRFSd();
                        n1vNRFSd.setAlertMessage("Bio-auth service action failed");
                        n1vNRFSd.setmErrorCode("BA_E_004");
                    }
                    sFMiYa.resumeWith(Result.m429constructorimpl(new if.RFQ3AA8.MY3jR(n1vNRFSd)));
                    return;
                }
                SFMiYa sFMiYa2 = this.njNibPNp;
                if (this.vo5p9AUA.qLLw0g(upiPluginServiceActionResponse)) {
                    mY3jR = new if.RFQ3AA8.AAnYcst(upiPluginServiceActionResponse);
                } else {
                    N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
                    n1vNRFSd2.setAlertMessage(upiPluginServiceActionResponse.getRespMessage());
                    n1vNRFSd2.setmErrorCode(upiPluginServiceActionResponse.getRespCode());
                    mY3jR = new if.RFQ3AA8.MY3jR(n1vNRFSd2);
                }
                sFMiYa2.resumeWith(Result.m429constructorimpl(mY3jR));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((UpiPluginServiceActionResponse) obj, (N1vNRFSd) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ SFMiYa eszJ2B0a;

        public LNd998w(SFMiYa sFMiYa, String str) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = str;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            UpiRespDetails upiRespDetails;
            UpiProfileDetail upiProfileDetail;
            UpiSinglePspBankAccount singlePspInstrumentByAccRefId;
            UpiBankPspDetail pspLinkedAccount;
            if (this.eszJ2B0a.isActive()) {
                String str = null;
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = sFMiYa instanceof UpiMultiPspProfileResponse ? (UpiMultiPspProfileResponse) sFMiYa : null;
                String pspName = (upiMultiPspProfileResponse == null || (upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails()) == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null || (singlePspInstrumentByAccRefId = upiProfileDetail.getSinglePspInstrumentByAccRefId(this.aXYSYCVY)) == null || (pspLinkedAccount = singlePspInstrumentByAccRefId.getPspLinkedAccount()) == null) ? null : pspLinkedAccount.getPspName();
                SFMiYa sFMiYa2 = this.eszJ2B0a;
                if (pspName != null && !StringsKt.isBlank(pspName)) {
                    str = pspName;
                }
                if (str == null) {
                    str = "";
                }
                sFMiYa2.resumeWith(Result.m429constructorimpl(str));
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            if (this.eszJ2B0a.isActive()) {
                this.eszJ2B0a.resumeWith(Result.m429constructorimpl(""));
            }
        }
    }

    /* JADX INFO: renamed from: lf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1544MY3jR {
        public /* synthetic */ C1544MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1544MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Df.MY3jR {
        public final /* synthetic */ MY3jR aXYSYCVY;
        public final /* synthetic */ SFMiYa eszJ2B0a;

        public RFQ3AA8(SFMiYa sFMiYa, MY3jR mY3jR) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = mY3jR;
        }

        @Override // Df.MY3jR
        public void eszJ2B0a(UpiRefreshAccountResponse response) {
            Object c1411MY3jR;
            Intrinsics.checkNotNullParameter(response, "response");
            if (this.eszJ2B0a.isActive()) {
                SFMiYa sFMiYa = this.eszJ2B0a;
                if (this.aXYSYCVY.zPJpxWz(response)) {
                    c1411MY3jR = new if.MY3jR.AAnYcst(response);
                } else {
                    N1vNRFSd n1vNRFSd = new N1vNRFSd();
                    n1vNRFSd.setAlertMessage(response.getRespMessage());
                    n1vNRFSd.setmErrorCode(response.getRespCode());
                    c1411MY3jR = new p001if.MY3jR.C1411MY3jR(n1vNRFSd);
                }
                sFMiYa.resumeWith(Result.m429constructorimpl(c1411MY3jR));
            }
        }

        @Override // Df.MY3jR
        public void onError(N1vNRFSd error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (this.eszJ2B0a.isActive()) {
                SFMiYa sFMiYa = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(new p001if.MY3jR.C1411MY3jR(error)));
            }
        }
    }

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public final Object dUI84(p001if.AAnYcst aAnYcst, String str, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        N1vNRFSd n1vNRFSdUYRSwDm = uYRSwDm(aAnYcst);
        if (n1vNRFSdUYRSwDm != null) {
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(new if.RFQ3AA8.MY3jR(n1vNRFSdUYRSwDm)));
        } else {
            Fe.AAnYcst.eszJ2B0a.osx7Pl0E("BioAuthActivationUseCase", "bio_auth_service_action_invoked", TuplesKt.to("screen", str));
            new XbU7b().zPJpxWz(this.eszJ2B0a, aAnYcst.eszJ2B0a(), aAnYcst.ivfTYNl(), aAnYcst.zDWsfFRp(), aAnYcst.aXYSYCVY(), str, true, oZ7qYn(aAnYcst.eLbhX59K()), new AAnYcst(vI3TfJlk, this));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final Ik.MY3jR oZ7qYn(String str) {
        HashMap map = new HashMap();
        map.putAll(net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(this.eszJ2B0a));
        map.put("requestId", str);
        HashMap map2 = new HashMap(net.one97.paytm.pluginupi.common.network.LNd998w.qLLw0g(this.eszJ2B0a));
        String strCS1hSU = UpiGTMLoader.pv6OM().cS1hSU();
        Intrinsics.checkNotNullExpressionValue(strCS1hSU, "getServiceActionApiUrl(...)");
        return new Ik.MY3jR(strCS1hSU, map, map2, "bio_auth_service_action");
    }

    public final Object q1ORKN(String str, String str2, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        if (StringsKt.isBlank(str)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setAlertMessage("accountRefId is required");
            n1vNRFSd.setmErrorCode("BA_MIS_001");
            vI3TfJlk.resumeWith(Result.m429constructorimpl(new p001if.MY3jR.C1411MY3jR(n1vNRFSd)));
        } else {
            Fe.AAnYcst.eszJ2B0a.osx7Pl0E("BioAuthActivationUseCase", "bio_auth_refresh_account_invoked", TuplesKt.to("screen", str2));
            rjljd6i().rJCQt16(this.eszJ2B0a, str, str2, new RFQ3AA8(vI3TfJlk, this));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final boolean qLLw0g(UpiPluginServiceActionResponse upiPluginServiceActionResponse) {
        return StringsKt.equals(upiPluginServiceActionResponse.getStatus(), "SUCCESS", true) && StringsKt.equals(upiPluginServiceActionResponse.getRespCode(), "0", true);
    }

    public final He.LNd998w rjljd6i() {
        He.LNd998w lNd998wEszJ2B0a = Ce.LNd998w.eszJ2B0a(this.eszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(lNd998wEszJ2B0a, "provideMoneyTransferRepository(...)");
        return lNd998wEszJ2B0a;
    }

    public final Object uTIfLNK0(String str, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        if (StringsKt.isBlank(str)) {
            vI3TfJlk.resumeWith(Result.m429constructorimpl(""));
        } else {
            Vj.MY3jR.zDWsfFRp(this.eszJ2B0a, null).sgXstV(new LNd998w(vI3TfJlk, str));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final N1vNRFSd uYRSwDm(p001if.AAnYcst aAnYcst) {
        if (StringsKt.isBlank(aAnYcst.eszJ2B0a())) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setAlertMessage("accountRefId is required");
            n1vNRFSd.setmErrorCode("BA_MIS_001");
            return n1vNRFSd;
        }
        if (StringsKt.isBlank(aAnYcst.ivfTYNl())) {
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
            n1vNRFSd2.setAlertMessage("virtualAddress is required");
            n1vNRFSd2.setmErrorCode("BA_MIS_002");
            return n1vNRFSd2;
        }
        if (StringsKt.isBlank(aAnYcst.zDWsfFRp())) {
            N1vNRFSd n1vNRFSd3 = new N1vNRFSd();
            n1vNRFSd3.setAlertMessage("verificationData is required");
            n1vNRFSd3.setmErrorCode("BA_MIS_003");
            return n1vNRFSd3;
        }
        if (StringsKt.isBlank(aAnYcst.aXYSYCVY())) {
            N1vNRFSd n1vNRFSd4 = new N1vNRFSd();
            n1vNRFSd4.setAlertMessage("bioAuthCred is required");
            n1vNRFSd4.setmErrorCode("BA_MIS_004");
            return n1vNRFSd4;
        }
        if (!StringsKt.isBlank(aAnYcst.eLbhX59K())) {
            return null;
        }
        N1vNRFSd n1vNRFSd5 = new N1vNRFSd();
        n1vNRFSd5.setAlertMessage("txnId is required");
        n1vNRFSd5.setmErrorCode("BA_E_004");
        return n1vNRFSd5;
    }

    public final boolean zPJpxWz(UpiRefreshAccountResponse upiRefreshAccountResponse) {
        return StringsKt.equals(upiRefreshAccountResponse.getStatus(), "SUCCESS", true) && StringsKt.equals(upiRefreshAccountResponse.getRespCode(), "0", true);
    }
}
