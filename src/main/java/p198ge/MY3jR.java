package p198ge;

import defpackage.LNd998w;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final p167fe.MY3jR eszJ2B0a;

    public MY3jR(p167fe.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public final void aXYSYCVY(String authCode, String email, p107de.MY3jR listener) {
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(listener, "listener");
        p167fe.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.zPJpxWz("ConnectEmail", "authCode:" + authCode);
            String str = "{\"token\":\"" + authCode + "\",\"email\":\"" + email + "\"}";
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("sso-token", this.eszJ2B0a.ivfTYNl()), TuplesKt.to("cid", this.eszJ2B0a.getUserId()), TuplesKt.to("deviceType", p047be.MY3jR.aXYSYCVY()), TuplesKt.to("Content-Type", "application/json"));
            p167fe.MY3jR mY3jR2 = this.eszJ2B0a;
            p077ce.MY3jR mY3jR3 = p077ce.MY3jR.eszJ2B0a;
            mY3jR2.uYRSwDm(str, mapMapOf, "", mY3jR3.aXYSYCVY(mY3jR3.eLbhX59K()), "POST", listener);
        }
    }

    public final void eszJ2B0a(p107de.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        p167fe.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.zPJpxWz("is_reconsent", "authCode:");
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("sso-token", this.eszJ2B0a.ivfTYNl()));
            String str = "?email=" + this.eszJ2B0a.q1ORKN(LNd998w.eszJ2B0a.ivfTYNl());
            p167fe.MY3jR mY3jR2 = this.eszJ2B0a;
            p077ce.MY3jR mY3jR3 = p077ce.MY3jR.eszJ2B0a;
            mY3jR2.uYRSwDm("", mapMapOf, str, mY3jR3.aXYSYCVY(mY3jR3.eszJ2B0a()), "GET", listener);
        }
    }
}
