package Wd;

import D7.AAnYcst;
import D7.LNd998w;
import D7.XbU7b;
import android.content.Context;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.utils.PI2oT3rO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements LNd998w {
    @Override // D7.LNd998w
    public void aXYSYCVY(AAnYcst hawkeyeTrace) {
        Intrinsics.checkNotNullParameter(hawkeyeTrace, "hawkeyeTrace");
        hawkeyeTrace.getTraceName();
        hawkeyeTrace.getTraceTime();
        String str = hawkeyeTrace.getTraceDynamicAttributes().get("start_point");
        String str2 = hawkeyeTrace.getTraceDynamicAttributes().get("customType");
        Objects.toString(str);
        Objects.toString(str2);
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.kuaYnerb(hawkeyeTrace);
        PI2oT3rO.qLLw0g(n1vNRFSd, PBHawkeyeErrorHandler.PERF_LOG, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // D7.LNd998w
    public void eszJ2B0a(XbU7b pulseTraceInfo) {
        Intrinsics.checkNotNullParameter(pulseTraceInfo, "pulseTraceInfo");
        pulseTraceInfo.getTraceName();
        pulseTraceInfo.getTraceTime();
        HashMap map = new HashMap();
        map.put("event_category", pulseTraceInfo.getTraceGroupName());
        map.put("event_action", pulseTraceInfo.getTraceName());
        map.put("event_label", Boolean.valueOf(p480pl.MY3jR.q1ORKN()));
        map.put("event_value", Long.valueOf(pulseTraceInfo.getTraceTime()));
        map.put("screenName", pulseTraceInfo.getFlowName());
        String vertical = pulseTraceInfo.getVertical();
        if (vertical == null) {
            vertical = "";
        }
        map.put("vertical_name", vertical);
        String str = pulseTraceInfo.getTraceDynamicAttributes().get("webLink");
        if (str == null) {
            str = "";
        }
        map.put("event_label2", str);
        String str2 = pulseTraceInfo.getTraceDynamicAttributes().get(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE);
        if (str2 == null) {
            str2 = "";
        }
        map.put("event_label3", str2);
        String str3 = pulseTraceInfo.getTraceDynamicAttributes().get("customType");
        map.put("event_label4", str3 != null ? str3 : "");
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // D7.LNd998w
    public Context getAppContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // D7.LNd998w
    public long getAppSessionTime() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY().getAppSessionTime();
    }
}
