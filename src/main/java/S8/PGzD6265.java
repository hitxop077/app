package S8;

import com.paytmbank.upgradeKyc.eventflux.OnBoardingCompletionStatus;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PGzD6265 implements com.paytm.eventflux.sdk.JQAVH {
    public static final PGzD6265 njNibPNp = new PGzD6265();
    public static final String vo5p9AUA = "EventFluxPublisherImpl";
    public static final List gmzPK = CollectionsKt.listOf(EventType.KYC_ONBOARDING);

    public final void aXYSYCVY(int i10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("brKey", 6);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("status", i10);
        jSONObject.put("brData", jSONObject2.toString());
        com.paytm.eventflux.sdk.N1vNRFSd n1vNRFSd = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        n1vNRFSd.uYRSwDm(this, string);
    }

    public final void eLbhX59K(OnBoardingCompletionStatus status) throws JSONException {
        Intrinsics.checkNotNullParameter(status, "status");
        aXYSYCVY(status.getStatusId());
    }

    public final void eszJ2B0a() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, gmzPK);
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return PassbookAppUtils.TYPE_KYC;
    }

    public final void zDWsfFRp() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }
}
