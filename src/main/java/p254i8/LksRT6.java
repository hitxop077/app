package p254i8;

import android.content.Context;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.models.PBHawkEyeConfigErrorSdk;
import com.paytmbank.erroranalytics.models.events.request.PBHawkEyeEventRequest;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LksRT6 {
    public final PBHawkEyeConfigErrorSdk aXYSYCVY;
    public final Context eLbhX59K;
    public final RkdvoZ eszJ2B0a;
    public final Map zDWsfFRp;

    public LksRT6(Context context, RkdvoZ rkdvoZ, PBHawkEyeConfigErrorSdk pBHawkEyeConfigErrorSdk, Map map) {
        this.eszJ2B0a = rkdvoZ;
        this.aXYSYCVY = pBHawkEyeConfigErrorSdk;
        this.eLbhX59K = context;
        this.zDWsfFRp = map;
    }

    public final boolean aXYSYCVY(PBHawkEyeEventRequest events, List list, String curl) throws Kuh1mAB7 {
        boolean z10;
        try {
            RkdvoZ rkdvoZ = this.eszJ2B0a;
            Context context = this.eLbhX59K;
            String authToken = this.aXYSYCVY.getAuthToken();
            Map secret = this.zDWsfFRp;
            I1KGSb0S i1KGSb0S = rkdvoZ.eszJ2B0a;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(curl, "curl");
            Intrinsics.checkNotNullParameter(secret, "secret");
            XR9Xco xR9Xco = i1KGSb0S.aXYSYCVY;
            AXWzg4r aXWzg4rEszJ2B0a = xR9Xco != null ? new N1vNRFSd(xR9Xco.eszJ2B0a).eszJ2B0a(events, curl, authToken, secret) : null;
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
            Objects.toString(aXWzg4rEszJ2B0a);
            if (aXWzg4rEszJ2B0a == null || !aXWzg4rEszJ2B0a.zDWsfFRp) {
                if (aXWzg4rEszJ2B0a == null || (!(z10 = aXWzg4rEszJ2B0a.eszJ2B0a) && aXWzg4rEszJ2B0a.eLbhX59K)) {
                    throw new Kuh1mAB7();
                }
                if (!z10) {
                    return false;
                }
            }
            ArrayList events2 = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                events2.add(Long.valueOf(((VX4rr) list.get(i10)).eszJ2B0a));
            }
            I1KGSb0S i1KGSb0S2 = this.eszJ2B0a.eszJ2B0a;
            Intrinsics.checkNotNullParameter(events2, "events");
            XR9Xco xR9Xco2 = i1KGSb0S2.aXYSYCVY;
            Intrinsics.checkNotNull(xR9Xco2);
            ((IJQvNt) xR9Xco2.aXYSYCVY.jAM6dcNA()).oZ7qYn(events2);
            PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
            return true;
        } catch (MalformedURLException e10) {
            PaytmBankErrorAnalytics.Companion companion3 = PaytmBankErrorAnalytics.INSTANCE;
            throw new Kuh1mAB7(e10.getMessage());
        }
    }

    public final boolean eszJ2B0a() {
        int batchSize = this.aXYSYCVY.getBatchSize();
        XR9Xco xR9Xco = this.eszJ2B0a.eszJ2B0a.aXYSYCVY;
        Intrinsics.checkNotNull(xR9Xco);
        List listIvfTYNl = ((IJQvNt) xR9Xco.aXYSYCVY.jAM6dcNA()).ivfTYNl(batchSize);
        Intrinsics.checkNotNullExpressionValue(listIvfTYNl, "getEvents(...)");
        if (listIvfTYNl != null) {
            listIvfTYNl.size();
        }
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        Objects.toString(listIvfTYNl);
        while (listIvfTYNl != null && !listIvfTYNl.isEmpty()) {
            try {
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < listIvfTYNl.size(); i10++) {
                    VX4rr vX4rr = (VX4rr) listIvfTYNl.get(i10);
                    if (vX4rr != null && vX4rr.ivfTYNl != null) {
                        arrayList.add(vX4rr);
                    }
                }
                map.put("ppbl", arrayList);
                List list = (List) map.get("ppbl");
                PBHawkEyeEventRequest pBHawkEyeEventRequestEszJ2B0a = LNd998w.eszJ2B0a(this.eLbhX59K, list, this.aXYSYCVY);
                PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
                list.size();
                Objects.toString(pBHawkEyeEventRequestEszJ2B0a);
                if (pBHawkEyeEventRequestEszJ2B0a == null) {
                    throw new Bv3FS();
                }
                if (!(list.size() > 0 ? aXYSYCVY(pBHawkEyeEventRequestEszJ2B0a, list, this.aXYSYCVY.getBankServerEndPoint()) : true)) {
                    return false;
                }
            } catch (Bv3FS e10) {
                PaytmBankErrorAnalytics.Companion companion3 = PaytmBankErrorAnalytics.INSTANCE;
                e10.getMessage();
            }
            listIvfTYNl.size();
            XR9Xco xR9Xco2 = this.eszJ2B0a.eszJ2B0a.aXYSYCVY;
            Intrinsics.checkNotNull(xR9Xco2);
            listIvfTYNl = ((IJQvNt) xR9Xco2.aXYSYCVY.jAM6dcNA()).ivfTYNl(batchSize);
            Intrinsics.checkNotNullExpressionValue(listIvfTYNl, "getEvents(...)");
        }
        PaytmBankErrorAnalytics.Companion companion4 = PaytmBankErrorAnalytics.INSTANCE;
        return true;
    }
}
