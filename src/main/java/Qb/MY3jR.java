package Qb;

import androidx.work.XbU7b;
import com.paytm.taskpilot.JQAVH;
import java.util.Map;
import java.util.Objects;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.LNd998w;
import net.one97.paytm.storefront.FireSignalOnFinishWork;
import net.one97.storefront.ads.SfAdsSDKSignalEventListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR implements SfAdsSDKSignalEventListener {
    @Override // net.one97.storefront.ads.SfAdsSDKSignalEventListener
    public void onSignalEventsReceived(Map map) {
        Objects.toString(map);
        CJRJarvisApplication.getAppContext().getIsMainActivityCreated();
        LNd998w.cSo0B(map, CJRJarvisApplication.getAppContext());
    }

    @Override // net.one97.storefront.ads.SfAdsSDKSignalEventListener
    public void onSignalEventsReceivedForWorkManager(Map map) {
        Objects.toString(map);
        CJRJarvisApplication.getAppContext().getIsMainActivityCreated();
        if (CJRJarvisApplication.getAppContext().getIsMainActivityCreated()) {
            Objects.toString(map);
            LNd998w.cSo0B(map, CJRJarvisApplication.getAppContext());
            return;
        }
        Objects.toString(map);
        XbU7b.MY3jR mY3jR = new XbU7b.MY3jR();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                mY3jR.q1ORKN(str, (String) value);
            } else if (value instanceof Integer) {
                mY3jR.rjljd6i(str, ((Integer) value).intValue());
            } else if (value instanceof Boolean) {
                mY3jR.ivfTYNl(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Float) {
                mY3jR.oZ7qYn(str, ((Float) value).floatValue());
            } else if (value instanceof Long) {
                mY3jR.zPJpxWz(str, ((Long) value).longValue());
            } else if (value instanceof Double) {
                mY3jR.dUI84(str, ((Double) value).doubleValue());
            }
        }
        JQAVH.oZ7qYn(CJRJarvisApplication.getAppContext()).osx7Pl0E(p376m7.MY3jR.FIRE_SIGNAL_ON_FINISH, p345l7.MY3jR.KEEP, new p437o7.MY3jR.C2138MY3jR(FireSignalOnFinishWork.class).rJCQt16(mY3jR.eszJ2B0a()).aXYSYCVY());
    }
}
