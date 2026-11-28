package net.one97.paytm.oauth.sprint.login.layout;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Lx1jI implements VVpVRy {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public final AtomicInteger eszJ2B0a = new AtomicInteger(0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final String aXYSYCVY(Gyx10a gyx10a) {
        if (gyx10a instanceof Gyx10a.RFQ3AA8) {
            Gyx10a.RFQ3AA8 rfq3aa8 = (Gyx10a.RFQ3AA8) gyx10a;
            return "too_new;layout=" + rfq3aa8.aXYSYCVY() + ";supported=" + rfq3aa8.eszJ2B0a();
        }
        if (gyx10a instanceof Gyx10a.AAnYcst) {
            return "invalid;" + ((Gyx10a.AAnYcst) gyx10a).eszJ2B0a();
        }
        if (!(gyx10a instanceof Gyx10a.MY3jR)) {
            throw new NoWhenBranchMatchedException();
        }
        return "accepted;layout=" + ((Gyx10a.MY3jR) gyx10a).eszJ2B0a();
    }

    @Override // net.one97.paytm.oauth.sprint.login.layout.VVpVRy
    public void eszJ2B0a(SFMiYa stage, String url, Gyx10a verdict) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(verdict, "verdict");
        int iIncrementAndGet = this.eszJ2B0a.incrementAndGet();
        String strAXYSYCVY = aXYSYCVY(verdict);
        stage.getLabel();
        try {
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("native_login_layout", "oauth_login", "layout_schema_discarded_" + stage.getLabel(), strAXYSYCVY + ";count=" + iIncrementAndGet, url, 0, (String) null, 96, (DefaultConstructorMarker) null));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
