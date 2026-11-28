package com.paytmbank.paymentsBank;

import G8.O5Z56VT6;
import G8.PGzD6265;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class o0 extends Q5YIo {
    public boolean fdmP9GD;
    public final ZKBAd gmzPK;
    public final Bv3FS njNibPNp;
    public final AfGFIA vo5p9AUA;
    public boolean xINpNt2d;
    public String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1974a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f1977d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f1978e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, String str2, String str3, Continuation continuation) {
            super(2, continuation);
            this.f1976c = str;
            this.f1977d = str2;
            this.f1978e = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return o0.this.new AAnYcst(this.f1976c, this.f1977d, this.f1978e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1974a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Bv3FS bv3FS = o0.this.njNibPNp;
                String str = this.f1976c;
                String str2 = this.f1977d;
                String str3 = this.f1978e;
                this.f1974a = 1;
                obj = bv3FS.aXYSYCVY(str, str2, str3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            o0.this.mdZSo((U080F) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f1980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ o0 f1982d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f1983e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f1984f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f1985g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f1986h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f1987i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f1988j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ String f1989k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ JSONObject f1990l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ Boolean f1991m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, o0 o0Var, String str3, String str4, String str5, String str6, String str7, boolean z10, String str8, JSONObject jSONObject, Boolean bool, Continuation continuation) {
            super(2, continuation);
            this.f1980b = str;
            this.f1981c = str2;
            this.f1982d = o0Var;
            this.f1983e = str3;
            this.f1984f = str4;
            this.f1985g = str5;
            this.f1986h = str6;
            this.f1987i = str7;
            this.f1988j = z10;
            this.f1989k = str8;
            this.f1990l = jSONObject;
            this.f1991m = bool;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new MY3jR(this.f1980b, this.f1981c, this.f1982d, this.f1983e, this.f1984f, this.f1985g, this.f1986h, this.f1987i, this.f1988j, this.f1989k, this.f1990l, this.f1991m, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objELbhX59K;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1979a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Bv3FS bv3FS = this.f1982d.njNibPNp;
                String str = this.f1983e;
                String str2 = this.f1984f;
                String str3 = this.f1980b;
                String str4 = this.f1985g;
                String str5 = this.f1981c;
                String str6 = this.f1986h;
                String str7 = this.f1987i;
                boolean z10 = this.f1988j;
                String str8 = this.f1989k;
                JSONObject jSONObject = this.f1990l;
                Boolean bool = this.f1991m;
                this.f1979a = 1;
                objELbhX59K = bv3FS.eLbhX59K(str, str2, str3, str4, str5, str6, str7, z10, str8, jSONObject, bool, this);
                if (objELbhX59K == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objELbhX59K = obj;
            }
            this.f1982d.hk3cm(!StringsKt.equals$default(this.f1986h, "login", false, 2, null));
            this.f1982d.mdZSo((U080F) objELbhX59K);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1992a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f1995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ VerifyPasscodeM f1996e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, String str2, VerifyPasscodeM verifyPasscodeM, Continuation continuation) {
            super(2, continuation);
            this.f1994c = str;
            this.f1995d = str2;
            this.f1996e = verifyPasscodeM;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return o0.this.new RFQ3AA8(this.f1994c, this.f1995d, this.f1996e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1992a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Bv3FS bv3FS = o0.this.njNibPNp;
                String str = this.f1994c;
                String str2 = this.f1995d;
                VerifyPasscodeM verifyPasscodeM = this.f1996e;
                this.f1992a = 1;
                obj = bv3FS.zDWsfFRp(str, str2, verifyPasscodeM, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            o0.this.mdZSo((U080F) obj);
            return Unit.INSTANCE;
        }
    }

    public o0(Bv3FS bankScopeTokenRepository) {
        Intrinsics.checkNotNullParameter(bankScopeTokenRepository, "bankScopeTokenRepository");
        this.njNibPNp = bankScopeTokenRepository;
        AfGFIA afGFIA = new AfGFIA();
        this.vo5p9AUA = afGFIA;
        this.gmzPK = afGFIA;
        this.zYD7SXW6 = new String();
        this.fdmP9GD = true;
    }

    public final void hk3cm(boolean z10) {
        this.fdmP9GD = z10;
    }

    public final void i8UtiT(boolean z10) {
        this.xINpNt2d = z10;
    }

    public final void mdZSo(U080F u080f) {
        Integer responseCode;
        if (u080f.eLbhX59K() != G8.U080F.SUCCESS) {
            Throwable thAXYSYCVY = u080f.aXYSYCVY();
            Intrinsics.checkNotNull(thAXYSYCVY, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
            PBNetworkCustomError pBNetworkCustomError = (PBNetworkCustomError) thAXYSYCVY;
            if (pBNetworkCustomError.getStatusCode() == 1917) {
                this.vo5p9AUA.setValue(U080F.zDWsfFRp.eLbhX59K(pBNetworkCustomError));
                return;
            }
            AfGFIA afGFIA = this.vo5p9AUA;
            U080F.MY3jR mY3jR = U080F.zDWsfFRp;
            Throwable thAXYSYCVY2 = u080f.aXYSYCVY();
            Intrinsics.checkNotNull(thAXYSYCVY2, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
            afGFIA.setValue(mY3jR.aXYSYCVY((PBNetworkCustomError) thAXYSYCVY2));
            return;
        }
        Object objEszJ2B0a = u080f.eszJ2B0a();
        Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.ValidateTokenApiResponse");
        PGzD6265 pGzD6265 = (PGzD6265) objEszJ2B0a;
        pGzD6265.getResponseCode();
        if (pGzD6265.getResponseCode() != null && (responseCode = pGzD6265.getResponseCode()) != null && responseCode.intValue() == 200) {
            AfGFIA afGFIA2 = this.vo5p9AUA;
            U080F.MY3jR mY3jR2 = U080F.zDWsfFRp;
            O5Z56VT6 data = pGzD6265.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.TokenData");
            afGFIA2.setValue(mY3jR2.eszJ2B0a(data));
            return;
        }
        String message = pGzD6265.getMessage();
        if (message == null) {
            message = "";
        }
        Integer responseCode2 = pGzD6265.getResponseCode();
        int iIntValue = responseCode2 != null ? responseCode2.intValue() : -1;
        PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError("");
        pBNetworkCustomError2.setAlertMessage(message);
        pBNetworkCustomError2.setStatusCode(iIntValue);
        this.vo5p9AUA.setValue(U080F.zDWsfFRp.aXYSYCVY(pBNetworkCustomError2));
    }

    public final void n40GqHTQ(String passcode, String screenName, VerifyPasscodeM verifyPasscodeM) {
        Intrinsics.checkNotNullParameter(passcode, "passcode");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verifyPasscodeM, "verifyPasscodeM");
        verifyPasscodeM.getClientId();
        verifyPasscodeM.getClientSecret();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RFQ3AA8(passcode, screenName, verifyPasscodeM, null), 3, null);
    }

    public final boolean p5ixf7A() {
        return this.xINpNt2d;
    }

    public final void pRC4y(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zYD7SXW6 = str;
    }

    public final boolean pYrsb() {
        return this.fdmP9GD;
    }

    public final String q621agW() {
        return this.zYD7SXW6;
    }

    public final void t6NhO2() {
        this.vo5p9AUA.setValue(null);
    }

    public final void ueK9oLv(String passcode, String screenName, String str) {
        Intrinsics.checkNotNullParameter(passcode, "passcode");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(passcode, screenName, str, null), 3, null);
    }

    public final void vY04b(String enteredPassCode, String screenName, String str, String str2, String str3, String str4, String str5, boolean z10, String str6, JSONObject jSONObject, Boolean bool) {
        Intrinsics.checkNotNullParameter(enteredPassCode, "enteredPassCode");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(str, str3, this, enteredPassCode, screenName, str2, str4, str5, z10, str6, jSONObject, bool, null), 3, null);
    }

    public final ZKBAd vZ7b2() {
        return this.gmzPK;
    }
}
