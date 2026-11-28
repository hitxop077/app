package com.paytmbank.paymentsBank;

import G8.EfnyevO;
import android.app.Application;
import java.nio.charset.Charset;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JQAVH implements EfnyevO {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static volatile JQAVH eLbhX59K;
    public Application eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JQAVH eszJ2B0a(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            if (JQAVH.eLbhX59K == null) {
                synchronized (Lx1jI.class) {
                    try {
                        if (JQAVH.eLbhX59K == null) {
                            JQAVH.eLbhX59K = new JQAVH(application, null);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            JQAVH jqavh = JQAVH.eLbhX59K;
            Intrinsics.checkNotNull(jqavh);
            return jqavh;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ JQAVH(Application application, DefaultConstructorMarker defaultConstructorMarker) {
        this(application);
    }

    @Override // G8.EfnyevO
    public void a(String bankScopeToken, String refreshToken) {
        Intrinsics.checkNotNullParameter(bankScopeToken, "bankScopeToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
        mY3jR.aXYSYCVY(bankScopeToken, this.eszJ2B0a);
        mY3jR.zDWsfFRp(refreshToken, this.eszJ2B0a);
    }

    @Override // G8.EfnyevO
    public Object aXYSYCVY(String str, String str2, String str3, Continuation continuation) {
        U080F.MY3jR mY3jR = U080F.zDWsfFRp;
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "SUCCESS".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return mY3jR.eszJ2B0a(new String(bytes, charset));
    }

    @Override // G8.EfnyevO
    public Object eLbhX59K(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, String str8, JSONObject jSONObject, Boolean bool, Continuation continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // G8.EfnyevO
    public Object eszJ2B0a(String str, Continuation continuation) {
        U080F.MY3jR mY3jR = U080F.zDWsfFRp;
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "SUCCESS".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return mY3jR.eszJ2B0a(new String(bytes, charset));
    }

    @Override // G8.EfnyevO
    public Object ivfTYNl(String str, String str2, Continuation continuation) {
        U080F.MY3jR mY3jR = U080F.zDWsfFRp;
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "SUCCESS".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return mY3jR.eszJ2B0a(new String(bytes, charset));
    }

    @Override // G8.EfnyevO
    public Object osx7Pl0E(String str, String str2, Continuation continuation) {
        U080F.MY3jR mY3jR = U080F.zDWsfFRp;
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "SUCCESS".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return mY3jR.eszJ2B0a(new String(bytes, charset));
    }

    @Override // G8.EfnyevO
    public Object zDWsfFRp(String str, String str2, VerifyPasscodeM verifyPasscodeM, Continuation continuation) {
        U080F.MY3jR mY3jR = U080F.zDWsfFRp;
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "SUCCESS".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return mY3jR.eszJ2B0a(new String(bytes, charset));
    }

    public JQAVH(Application application) {
        this.eszJ2B0a = application;
    }

    @Override // G8.EfnyevO
    public void a(String bankScopeToken) {
        Intrinsics.checkNotNullParameter(bankScopeToken, "bankScopeToken");
        W7Cnq5.eszJ2B0a.aXYSYCVY(bankScopeToken, this.eszJ2B0a);
    }
}
