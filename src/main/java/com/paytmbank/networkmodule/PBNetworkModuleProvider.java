package com.paytmbank.networkmodule;

import android.content.Context;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\f\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u000eH&Jf\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH&J$\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u001b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\u001f\u001a\u00020 H&¨\u0006!"}, d2 = {"Lcom/paytmbank/networkmodule/PBNetworkModuleProvider;", "", "getDeviceBindingStatus", "", "()Ljava/lang/Boolean;", "getIntegrityLevel", "", "context", "Landroid/content/Context;", "isCallActive", "getAppTemperVerdict", "getCloneEnvironmentVerdict", "getMinCoresReqForBrotli", "getUserAgent", "", "logSignalEvent", "", "category", "action", "label", "label2", "label3", "transactionId", "value", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "getDefaultParamsV2AsMap", "", "isSsoTokenRequired", "getSimRegistryInfo", "getUniqueDeviceId", "currentTrueTimeMillis", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PBNetworkModuleProvider {
    long currentTrueTimeMillis();

    boolean getAppTemperVerdict(Context context);

    boolean getCloneEnvironmentVerdict(Context context);

    Map<String, String> getDefaultParamsV2AsMap(Context context, boolean isSsoTokenRequired);

    Boolean getDeviceBindingStatus();

    int getIntegrityLevel(Context context);

    int getMinCoresReqForBrotli();

    String getSimRegistryInfo(Context context);

    String getUniqueDeviceId(Context context);

    String getUserAgent();

    boolean isCallActive(Context context);

    void logSignalEvent(Context context, String category, String action, String label, String label2, String label3, String transactionId, String value, String screenName, String verticalId);
}
