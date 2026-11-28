package rcdojyi7;

import android.os.Bundle;
import dwu4u.Bv3FS;
import dwu4u.GU39Hcg;
import dwu4u.RkdvoZ;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final String aXYSYCVY = N1vNRFSd.class.getSimpleName();

    public static final Bundle eszJ2B0a(N1vNRFSd.MY3jR eventType, String applicationId, List appEvents) {
        if (btgy23u.MY3jR.zDWsfFRp(LNd998w.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Bundle bundle = new Bundle();
            bundle.putString(GAUtil.EVENT, eventType.toString());
            bundle.putString("app_id", applicationId);
            if (N1vNRFSd.MY3jR.CUSTOM_APP_EVENTS != eventType) {
                return bundle;
            }
            JSONArray jSONArrayAXYSYCVY = eszJ2B0a.aXYSYCVY(appEvents, applicationId);
            if (jSONArrayAXYSYCVY.length() == 0) {
                return null;
            }
            bundle.putString("custom_events", jSONArrayAXYSYCVY.toString());
            return bundle;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, LNd998w.class);
            return null;
        }
    }

    public final JSONArray aXYSYCVY(List list, String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            List<besgcl9a.LNd998w> mutableList = CollectionsKt.toMutableList((Collection) list);
            jko0wcru.MY3jR.zDWsfFRp(mutableList);
            boolean zELbhX59K = eLbhX59K(str);
            for (besgcl9a.LNd998w lNd998w : mutableList) {
                if (!lNd998w.isChecksumValid()) {
                    RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                    RkdvoZ.akPTh9t(aXYSYCVY, Intrinsics.stringPlus("Event with invalid checksum: ", lNd998w));
                } else if (!lNd998w.isImplicit() || (lNd998w.isImplicit() && zELbhX59K)) {
                    jSONArray.put(lNd998w.getJsonObject());
                }
            }
            return jSONArray;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final boolean eLbhX59K(String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            GU39Hcg gU39HcgRJCQt16 = Bv3FS.rJCQt16(str, false);
            if (gU39HcgRJCQt16 != null) {
                return gU39HcgRJCQt16.mTWLV();
            }
            return false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }
}
