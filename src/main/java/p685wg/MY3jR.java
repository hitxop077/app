package p685wg;

import android.content.Context;
import com.paytm.network.utils.ErrorUtility;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.UjGBKKw;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p475pg.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final String aXYSYCVY = ErrorUtility.AUTH;

    public static /* synthetic */ void oZ7qYn(MY3jR mY3jR, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        mY3jR.dUI84(str);
    }

    public static /* synthetic */ void uYRSwDm(MY3jR mY3jR, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        mY3jR.uTIfLNK0(str, str2);
    }

    public static /* synthetic */ void zDWsfFRp(MY3jR mY3jR, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        mY3jR.eLbhX59K(str, str2, str3);
    }

    public final void aXYSYCVY(String checkpoint, JSONObject callSite, LNd998w snapshot) {
        Intrinsics.checkNotNullParameter(checkpoint, "checkpoint");
        Intrinsics.checkNotNullParameter(callSite, "callSite");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        String string = new JSONObject().put("checkpoint", checkpoint).put("rule", snapshot.aXYSYCVY()).put("type", snapshot.ivfTYNl()).put("vulnAction", snapshot.osx7Pl0E()).put("callSite", callSite).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        eszJ2B0a(new Gyx10a("ap-threat-detected", "/login_signup", string, "", (String) null, 0, aXYSYCVY, 48, (DefaultConstructorMarker) null));
    }

    public final void dUI84(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        uTIfLNK0("PI_launch_failed", errorMsg);
    }

    public final void eLbhX59K(String str, String str2, String str3) {
        eszJ2B0a(new Gyx10a(str, "/login_signup", "DeviceName: " + UjGBKKw.osx7Pl0E(OauthModule.uTIfLNK0().getApplicationContext()) + ", " + str2, str3, (String) null, 0, aXYSYCVY, 48, (DefaultConstructorMarker) null));
    }

    public final void eszJ2B0a(Gyx10a gyx10a) {
        try {
            OauthModule.uTIfLNK0().logHawEyeEvent(gyx10a);
        } catch (Exception e10) {
            gyx10a.zDWsfFRp();
            e10.getMessage();
        }
    }

    public final void ivfTYNl(Context context, String attributionKey, boolean z10, boolean z11, boolean z12, long j10, String errorMsg) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributionKey, "attributionKey");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        String str2 = "DeviceName: " + UjGBKKw.osx7Pl0E(context) + ", ";
        if (z10) {
            str = str2 + " mapDataResp, hasAttributionKey: " + z11 + ", hasLink: " + (z12 ? "Non empty" : "Empty");
        } else {
            str = str2 + " mapDataResp, key: " + attributionKey + ", platform: android";
        }
        eszJ2B0a(new Gyx10a("paytmGetData-resp", "/login_signup", str, errorMsg, null, 0, aXYSYCVY, null, z10 ? "status: success" : "status: failure", SFConstants.STATIC_COMBO_52_RATIO_WIDTH, null));
    }

    public final void mTWLV(String referralLink) {
        Intrinsics.checkNotNullParameter(referralLink, "referralLink");
        eszJ2B0a(new Gyx10a("referral_link_found", "/login_signup", referralLink, "", (String) null, 0, aXYSYCVY, 48, (DefaultConstructorMarker) null));
    }

    public final void q1ORKN() {
        uYRSwDm(this, "PI_retrieved", null, 2, null);
    }

    public final void qLLw0g(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        uTIfLNK0("PI_retrieved_failed", errorMsg);
    }

    public final void rjljd6i() {
        uYRSwDm(this, "PI_Launched", null, 2, null);
    }

    public final void uTIfLNK0(String customMessage, String errorMsg) {
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        eszJ2B0a(new Gyx10a("phone_number_hint", "/login_signup", customMessage, errorMsg, (String) null, 0, aXYSYCVY, 48, (DefaultConstructorMarker) null));
    }

    public final void yxejkub(boolean z10) {
        zDWsfFRp(this, "ReferralCodeReceived", z10 ? "Non empty" : "Empty", null, 4, null);
    }

    public final void zPJpxWz() {
        uYRSwDm(this, "mobile_number_sent_to_h5", null, 2, null);
    }
}
