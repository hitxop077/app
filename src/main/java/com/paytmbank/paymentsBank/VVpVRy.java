package com.paytmbank.paymentsBank;

import G8.FtRxP0tp;
import G8.O5Z56VT6;
import G8.PGzD6265;
import G8.YcaGN;
import android.app.Activity;
import android.app.Application;
import com.paytmbank.bankCommon.utils.PasscodeEncryption;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VVpVRy extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f1963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Bv3FS f1964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ref.ObjectRef f1965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Fi.RFQ3AA8 f1966e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ H5Event f1967f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ VVpVRy f1968g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Application f1969h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Bv3FS bv3FS, Ref.ObjectRef objectRef, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, VVpVRy vVpVRy, Application application, Continuation continuation) {
            super(2, continuation);
            this.f1963b = str;
            this.f1964c = bv3FS;
            this.f1965d = objectRef;
            this.f1966e = rfq3aa8;
            this.f1967f = h5Event;
            this.f1968g = vVpVRy;
            this.f1969h = application;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new MY3jR(this.f1963b, this.f1964c, this.f1965d, this.f1966e, this.f1967f, this.f1968g, this.f1969h, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1962a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String encryptedString = PasscodeEncryption.INSTANCE.getEncryptedString(this.f1963b);
                Bv3FS bv3FS = this.f1964c;
                String strB = (String) this.f1965d.element;
                if (strB == null) {
                    strB = FtRxP0tp.BANK_TRANSACTION.b();
                }
                this.f1962a = 1;
                obj = bv3FS.aXYSYCVY(encryptedString, "BankLogin", strB, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            U080F u080f = (U080F) obj;
            if (u080f.eLbhX59K() == G8.U080F.SUCCESS) {
                Object objEszJ2B0a = u080f.eszJ2B0a();
                Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.ValidateTokenApiResponse");
                PGzD6265 pGzD6265 = (PGzD6265) objEszJ2B0a;
                Integer responseCode = pGzD6265.getResponseCode();
                if (responseCode == null || responseCode.intValue() != 200) {
                    Fi.RFQ3AA8 rfq3aa8 = this.f1966e;
                    H5Event h5Event = this.f1967f;
                    String message = pGzD6265.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    Boxing.boxBoolean(rfq3aa8.dUI84(h5Event, 401, message));
                } else {
                    Fi.RFQ3AA8 rfq3aa9 = this.f1966e;
                    if (rfq3aa9 != null) {
                        H5Event h5Event2 = this.f1967f;
                        VVpVRy vVpVRy = this.f1968g;
                        String message2 = pGzD6265.getMessage();
                        O5Z56VT6 data = pGzD6265.getData();
                        Boxing.boxBoolean(rfq3aa9.zDWsfFRp(h5Event2, vVpVRy.mTWLV(message2, data != null ? data.getAccessToken() : null)));
                    }
                }
            } else {
                Fi.RFQ3AA8 rfq3aa10 = this.f1966e;
                H5Event h5Event3 = this.f1967f;
                String string = this.f1969h.getString(YcaGN.some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Boxing.boxBoolean(rfq3aa10.dUI84(h5Event3, 401, string));
            }
            return Unit.INSTANCE;
        }
    }

    public VVpVRy() {
        super("getPaytmPassCode");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return false;
        }
        rJCQt16(event, bridgeContext);
        return true;
    }

    public final JSONObject mTWLV(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", str);
        jSONObject.put("token", str2);
        return jSONObject;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.lang.String] */
    public final void rJCQt16(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        JSONObject params = h5Event.getParams();
        Activity activity = h5Event.getActivity();
        if (params == null || activity == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = FtRxP0tp.BANK_TRANSACTION.b();
        if (params.has("bankscopetoken")) {
            params.getBoolean("bankscopetoken");
        }
        if (params.has(PaymentBankConstants.ARG_BANK_SCOPE_VALUE)) {
            objectRef.element = params.getString(PaymentBankConstants.ARG_BANK_SCOPE_VALUE);
        }
        String string = params.getString("passCode");
        Application application = activity.getApplication();
        Bv3FS.MY3jR mY3jR = Bv3FS.eLbhX59K;
        JQAVH.MY3jR mY3jR2 = JQAVH.aXYSYCVY;
        Intrinsics.checkNotNull(application);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, null, null, new MY3jR(string, mY3jR.aXYSYCVY(mY3jR2.eszJ2B0a(application), Lx1jI.aXYSYCVY.eszJ2B0a(application)), objectRef, rfq3aa8, h5Event, this, application, null), 3, null);
    }
}
