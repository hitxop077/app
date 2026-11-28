package p317ka;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import p409na.IMpOqqn;
import p409na.PGzD6265;
import p409na.U080F;
import p590ta.GMTDate;
import p590ta.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg {
    public final GMTDate aXYSYCVY;
    public final GMTDate dUI84;
    public final U080F eLbhX59K;
    public final PGzD6265 eszJ2B0a;
    public final Object ivfTYNl;
    public final CoroutineContext osx7Pl0E;
    public final IMpOqqn zDWsfFRp;

    public GU39Hcg(PGzD6265 statusCode, GMTDate requestTime, U080F headers, IMpOqqn version, Object body, CoroutineContext callContext) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(requestTime, "requestTime");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        this.eszJ2B0a = statusCode;
        this.aXYSYCVY = requestTime;
        this.eLbhX59K = headers;
        this.zDWsfFRp = version;
        this.ivfTYNl = body;
        this.osx7Pl0E = callContext;
        this.dUI84 = MY3jR.aXYSYCVY(null, 1, null);
    }

    public final CoroutineContext aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final IMpOqqn dUI84() {
        return this.zDWsfFRp;
    }

    public final U080F eLbhX59K() {
        return this.eLbhX59K;
    }

    public final Object eszJ2B0a() {
        return this.ivfTYNl;
    }

    public final GMTDate ivfTYNl() {
        return this.dUI84;
    }

    public final PGzD6265 osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "HttpResponseData=(statusCode=" + this.eszJ2B0a + ')';
    }

    public final GMTDate zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
