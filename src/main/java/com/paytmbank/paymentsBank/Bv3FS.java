package com.paytmbank.paymentsBank;

import G8.EfnyevO;
import G8.O5Z56VT6;
import G8.PGzD6265;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Bv3FS implements EfnyevO {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static Bv3FS zDWsfFRp;
    public final EfnyevO aXYSYCVY;
    public final EfnyevO eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f1922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f1923b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1925d;

        public AAnYcst(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1923b = obj;
            this.f1925d |= Integer.MIN_VALUE;
            return Bv3FS.this.eszJ2B0a(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f1926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f1927b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1929d;

        public LNd998w(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1927b = obj;
            this.f1929d |= Integer.MIN_VALUE;
            return Bv3FS.this.osx7Pl0E(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bv3FS aXYSYCVY(EfnyevO localBankScopeTokenDataSource, EfnyevO remoteBankScopeTokenDataSource) {
            Intrinsics.checkNotNullParameter(localBankScopeTokenDataSource, "localBankScopeTokenDataSource");
            Intrinsics.checkNotNullParameter(remoteBankScopeTokenDataSource, "remoteBankScopeTokenDataSource");
            if (eszJ2B0a() == null) {
                synchronized (Bv3FS.class) {
                    try {
                        MY3jR mY3jR = Bv3FS.eLbhX59K;
                        if (mY3jR.eszJ2B0a() == null) {
                            mY3jR.eLbhX59K(new Bv3FS(localBankScopeTokenDataSource, remoteBankScopeTokenDataSource, null));
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Bv3FS bv3FSEszJ2B0a = eszJ2B0a();
            Intrinsics.checkNotNull(bv3FSEszJ2B0a);
            return bv3FSEszJ2B0a;
        }

        public final void eLbhX59K(Bv3FS bv3FS) {
            Bv3FS.zDWsfFRp = bv3FS;
        }

        public final Bv3FS eszJ2B0a() {
            return Bv3FS.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f1930a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1932c;

        public RFQ3AA8(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1930a = obj;
            this.f1932c |= Integer.MIN_VALUE;
            return Bv3FS.this.ivfTYNl(null, null, this);
        }
    }

    public /* synthetic */ Bv3FS(EfnyevO efnyevO, EfnyevO efnyevO2, DefaultConstructorMarker defaultConstructorMarker) {
        this(efnyevO, efnyevO2);
    }

    @Override // G8.EfnyevO
    public void a(String bankScopeToken, String bankRefreshToken) {
        Intrinsics.checkNotNullParameter(bankScopeToken, "bankScopeToken");
        Intrinsics.checkNotNullParameter(bankRefreshToken, "bankRefreshToken");
        this.eszJ2B0a.a(bankScopeToken, bankRefreshToken);
    }

    @Override // G8.EfnyevO
    public Object aXYSYCVY(String str, String str2, String str3, Continuation continuation) {
        return this.aXYSYCVY.aXYSYCVY(str, str2, str3, continuation);
    }

    @Override // G8.EfnyevO
    public Object eLbhX59K(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, String str8, JSONObject jSONObject, Boolean bool, Continuation continuation) {
        return this.aXYSYCVY.eLbhX59K(str, str2, str3, str4, str5, str6, str7, z10, str8, jSONObject, bool, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // G8.EfnyevO
    public Object eszJ2B0a(String str, Continuation continuation) {
        AAnYcst aAnYcst;
        Bv3FS bv3FS;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.f1925d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.f1925d = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objEszJ2B0a = aAnYcst.f1923b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.f1925d;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            EfnyevO efnyevO = this.aXYSYCVY;
            aAnYcst.f1922a = this;
            aAnYcst.f1925d = 1;
            objEszJ2B0a = efnyevO.eszJ2B0a(str, aAnYcst);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            bv3FS = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bv3FS = (Bv3FS) aAnYcst.f1922a;
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        U080F u080f = (U080F) objEszJ2B0a;
        if (u080f.eLbhX59K() == G8.U080F.SUCCESS) {
            bv3FS.a("");
            BankTokenManager.INSTANCE.clearToken();
        }
        return u080f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // G8.EfnyevO
    public Object ivfTYNl(String str, String str2, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.f1932c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.f1932c = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objIvfTYNl = rfq3aa8.f1930a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.f1932c;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            EfnyevO efnyevO = this.aXYSYCVY;
            rfq3aa8.f1932c = 1;
            objIvfTYNl = efnyevO.ivfTYNl(str, str2, rfq3aa8);
            if (objIvfTYNl == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objIvfTYNl);
        }
        return (U080F) objIvfTYNl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // G8.EfnyevO
    public Object osx7Pl0E(String str, String str2, Continuation continuation) {
        LNd998w lNd998w;
        Bv3FS bv3FS;
        Integer responseCode;
        O5Z56VT6 data;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.f1929d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.f1929d = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objOsx7Pl0E = lNd998w.f1927b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.f1929d;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOsx7Pl0E);
            EfnyevO efnyevO = this.aXYSYCVY;
            lNd998w.f1926a = this;
            lNd998w.f1929d = 1;
            objOsx7Pl0E = efnyevO.osx7Pl0E(str, str2, lNd998w);
            if (objOsx7Pl0E == coroutine_suspended) {
                return coroutine_suspended;
            }
            bv3FS = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bv3FS = (Bv3FS) lNd998w.f1926a;
            ResultKt.throwOnFailure(objOsx7Pl0E);
        }
        U080F u080f = (U080F) objOsx7Pl0E;
        if (u080f.eLbhX59K() == G8.U080F.SUCCESS) {
            Object objEszJ2B0a = u080f.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.ValidateTokenApiResponse");
            PGzD6265 pGzD6265 = (PGzD6265) objEszJ2B0a;
            if (pGzD6265.getResponseCode() != null && (responseCode = pGzD6265.getResponseCode()) != null && responseCode.intValue() == 200 && (data = pGzD6265.getData()) != null) {
                String accessToken = data.getAccessToken();
                if (accessToken == null) {
                    accessToken = "";
                }
                String refreshToken = data.getRefreshToken();
                bv3FS.a(accessToken, refreshToken != null ? refreshToken : "");
            }
        }
        return u080f;
    }

    @Override // G8.EfnyevO
    public Object zDWsfFRp(String str, String str2, VerifyPasscodeM verifyPasscodeM, Continuation continuation) {
        return this.aXYSYCVY.zDWsfFRp(str, str2, verifyPasscodeM, continuation);
    }

    public Bv3FS(EfnyevO efnyevO, EfnyevO efnyevO2) {
        this.eszJ2B0a = efnyevO;
        this.aXYSYCVY = efnyevO2;
    }

    @Override // G8.EfnyevO
    public void a(String bankScopeToken) {
        Intrinsics.checkNotNullParameter(bankScopeToken, "bankScopeToken");
        this.eszJ2B0a.a(bankScopeToken);
    }
}
