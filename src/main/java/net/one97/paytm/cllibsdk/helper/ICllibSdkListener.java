package net.one97.paytm.cllibsdk.helper;

import android.content.Context;
import kotlin.Metadata;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH&J\u001a\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH&J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\rH&¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/cllibsdk/helper/ICllibSdkListener;", "", "fireP2PGAEvent", "", "context", "Landroid/content/Context;", "pushHawkEyeEvent", "hawkEyeEvent", "Lnet/one97/paytm/cllibsdk/hawkeye/CLlibHawkeyeEventBuilder;", "sendGTMEvents", "analyticsEventBuilder", "Lnet/one97/paytm/cllibsdk/analytics/AnalyticsEventBuilder;", "getStringFromGTM", "", "key", "defaultValue", "getBooleanFromGTM", "", "getIntFromGTM", "", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ICllibSdkListener {
    void fireP2PGAEvent(Context context);

    boolean getBooleanFromGTM(String key, boolean defaultValue);

    int getIntFromGTM(String key);

    String getStringFromGTM(String key);

    String getStringFromGTM(String key, String defaultValue);

    void pushHawkEyeEvent(Context context, CLlibHawkeyeEventBuilder hawkEyeEvent);

    void sendGTMEvents(Context context, AnalyticsEventBuilder analyticsEventBuilder);
}
