package G8;

import android.content.Context;
import com.paytm.integrity.model.IntegrityInfo;
import com.paytm.integrity.model.IntegrityPayload;
import com.paytm.integrity.model.IntegrityResultPayload;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.activity.BankFlowActivity;
import com.paytmbank.paymentsBank.listeners.IPaymentsBankListener;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ItX6BnZf {
    public static final ItX6BnZf eszJ2B0a = new ItX6BnZf();
    public static final String aXYSYCVY = PaymentsBankHelper.getImplListener().getHostPackageName() + ".dynamic.module.bank.BankInitActivity";
    public static final String eLbhX59K = PaymentsBankHelper.getImplListener().getHostPackageName();
    public static final String zDWsfFRp = PaymentsBankHelper.getImplListener().getHostPackageName() + ".COMMON_BROADCAST_PERMISSION";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f157b;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements t5.RFQ3AA8.MY3jR {
            public final /* synthetic */ boolean aXYSYCVY;
            public final /* synthetic */ Context eszJ2B0a;

            public MY3jR(Context context, boolean z10) {
                this.eszJ2B0a = context;
                this.aXYSYCVY = z10;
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
                IPaymentsBankListener implListener = PaymentsBankHelper.getImplListener();
                Context context = this.eszJ2B0a;
                String name = BankFlowActivity.class.getName();
                String str = z10 != this.aXYSYCVY ? "Results not match" : "Results matched";
                implListener.logHawkEyeEventForRootedDeviceCheck(context, name, PaymentBankConstants.FLOW_NAME_BANK_ROOTED_DEVICE_CHECK, str, ItX6BnZf.eszJ2B0a.eLbhX59K(z10 + " IntegrityCode = " + integrityCode, this.aXYSYCVY, z11, zIsIntegrityResponse, this.eszJ2B0a));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, Continuation continuation) {
            super(2, continuation);
            this.f157b = z10;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AAnYcst(this.f157b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f156a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
            if (applicationContext != null) {
                p585t5.RFQ3AA8.sMxPLer(applicationContext, CJRCommonNetworkCall.VerticalId.PAYMENTSBANK, new MY3jR(applicationContext, this.f157b), false, 0L, 0, 56, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ OhhnIqrf njNibPNp;

        public MY3jR(OhhnIqrf ohhnIqrf) {
            this.njNibPNp = ohhnIqrf;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.eszJ2B0a(i10, pBNetworkDataModel, pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.a(pBNetworkDataModel);
        }
    }

    public final String aXYSYCVY() {
        return "paytmmp://";
    }

    public final String dUI84() {
        return "net.one97.paytm.dynamic.module.bank.PaymentsBankProviderHelper";
    }

    public final String eLbhX59K(String b10, boolean z10, boolean z11, boolean z12, Context application) throws JSONException {
        Intrinsics.checkNotNullParameter(b10, "b");
        Intrinsics.checkNotNullParameter(application, "application");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("PlayIntegrityRootedCheck", b10);
        jSONObject.put("LocalRootedCheck", z10);
        jSONObject.put("isOnlineResults", z11);
        jSONObject.put("isIntegrityResponse", z12);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final CpUzy eszJ2B0a(CpUzy builder, OhhnIqrf listener) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(listener, "listener");
        PBCommonNetworkCallBuilder paytmBankCommonApiListener = builder.setPaytmBankCommonApiListener(new MY3jR(listener));
        Intrinsics.checkNotNull(paytmBankCommonApiListener, "null cannot be cast to non-null type com.paytmbank.paymentsBank.pbwrapper.BankCJRCommonNetworkCallBuilder");
        return (CpUzy) paytmBankCommonApiListener;
    }

    public final String ivfTYNl() {
        return zDWsfFRp;
    }

    public final boolean osx7Pl0E() {
        return false;
    }

    public final void zDWsfFRp(boolean z10) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new AAnYcst(z10, null), 2, null);
    }
}
