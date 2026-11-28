package com.paytmbank.upgradeKyc;

import S8.AfGFIA;
import S8.RNKsLmd;
import android.content.Context;
import com.paytm.integrity.model.IntegrityInfo;
import com.paytm.integrity.model.IntegrityPayload;
import com.paytm.integrity.model.IntegrityResultPayload;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.upgradeKyc.helper.GTMConstants;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycListener;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import p585t5.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: renamed from: com.paytmbank.upgradeKyc.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1279AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f2144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f2145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f2146d;

        /* JADX INFO: renamed from: com.paytmbank.upgradeKyc.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements RFQ3AA8.MY3jR {
            public final /* synthetic */ String aXYSYCVY;
            public final /* synthetic */ boolean eLbhX59K;
            public final /* synthetic */ Context eszJ2B0a;

            public MY3jR(Context context, String str, boolean z10) {
                this.eszJ2B0a = context;
                this.aXYSYCVY = str;
                this.eLbhX59K = z10;
            }

            @Override // t5.RFQ3AA8.MY3jR
            public void eszJ2B0a(IntegrityResultPayload integrityResultPayload) {
                List<String> deviceRecognitionVerdict;
                Intrinsics.checkNotNullParameter(integrityResultPayload, "integrityResultPayload");
                IntegrityPayload integrityPayloadOnline = integrityResultPayload.getIntegrityPayloadOnline();
                if (integrityPayloadOnline == null) {
                    integrityPayloadOnline = integrityResultPayload.getIntegrityPayloadOffline();
                }
                boolean z10 = false;
                boolean z11 = integrityResultPayload.getIntegrityPayloadOnline() != null;
                boolean zIsIntegrityResponse = integrityResultPayload.isIntegrityResponse();
                if ((integrityPayloadOnline != null ? integrityPayloadOnline.getDeviceRecognitionVerdict() : null) == null || ((deviceRecognitionVerdict = integrityPayloadOnline.getDeviceRecognitionVerdict()) != null && deviceRecognitionVerdict.isEmpty())) {
                    z10 = true;
                }
                IntegrityInfo integrityInfo = integrityResultPayload.getIntegrityInfo();
                String integrityCode = integrityInfo != null ? integrityInfo.getIntegrityCode() : null;
                UpgradeKycListener upgradeKycListener = UpgradeKycHelper.INSTANCE.getUpgradeKycListener();
                Context context = this.eszJ2B0a;
                String str = this.aXYSYCVY;
                String str2 = z10 != this.eLbhX59K ? "Results not match" : "Results matched";
                upgradeKycListener.logHawkEyeEventForRootedDeviceCheck(context, str, GTMConstants.KYC_ROOTED_DEVICE_CHECK, str2, com.paytmbank.upgradeKyc.MY3jR.eszJ2B0a.aXYSYCVY(z10 + " IntegrityCode = " + integrityCode, this.eLbhX59K, z11, zIsIntegrityResponse, this.eszJ2B0a));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1279AAnYcst(Context context, String str, boolean z10, Continuation continuation) {
            super(2, continuation);
            this.f2144b = context;
            this.f2145c = str;
            this.f2146d = z10;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((C1279AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C1279AAnYcst(this.f2144b, this.f2145c, this.f2146d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f2143a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.f2144b;
            RFQ3AA8.sMxPLer(context, CJRCommonNetworkCall.VerticalId.KYC, new MY3jR(context, this.f2145c, this.f2146d), false, 0L, 0, 48, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ AfGFIA njNibPNp;

        public MY3jR(AfGFIA afGFIA) {
            this.njNibPNp = afGFIA;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.njNibPNp.aXYSYCVY(i10, iJRPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            this.njNibPNp.eszJ2B0a(iJRPaytmDataModel);
        }
    }

    public final String aXYSYCVY() {
        return UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getHostPackageName();
    }

    public final void eLbhX59K(boolean z10, String activityName, Context applicationContext) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new C1279AAnYcst(applicationContext, activityName, z10, null), 2, null);
    }

    public final RNKsLmd eszJ2B0a(RNKsLmd builder, AfGFIA listener) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(listener, "listener");
        CJRCommonNetworkCallBuilder paytmCommonApiListener = builder.setPaytmCommonApiListener(new MY3jR(listener));
        Intrinsics.checkNotNull(paytmCommonApiListener, "null cannot be cast to non-null type com.paytmbank.upgradeKyc.kycwrapper.KYCCJRCommonNetworkCallBuilder");
        return (RNKsLmd) paytmCommonApiListener;
    }

    public final String ivfTYNl() {
        return "net.one97.paytm.upgradeKyc.helper.UpgradeKycProviderHelper";
    }

    public final String zDWsfFRp() {
        return "paytmmp://";
    }
}
