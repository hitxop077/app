package net.one97.paytm.appManager.utility;

import Vb.AAnYcst;
import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0012\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004J7\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010 J3\u0010&\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020$H&¢\u0006\u0004\b*\u0010+J1\u0010/\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u000e2\b\u0010,\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000eH&¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u000e2\b\u0010,\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0007H&¢\u0006\u0004\b3\u0010\tJ\u000f\u00104\u001a\u00020$H&¢\u0006\u0004\b4\u00105¨\u00066"}, d2 = {"Lnet/one97/paytm/appManager/utility/AppManagerListener;", "", "", "getFetchDataURL", "()Ljava/lang/String;", "getAuthValue", "getLocalBinaryRawFileName", "", "getLocalRawFileVersion", "()J", "Landroid/content/Context;", "context", "getLocalJSONRawFileName", "(Landroid/content/Context;)Ljava/lang/String;", "", "isStaging", "()Z", "isDebug", "getBuildType", "LVb/AAnYcst$AAnYcst;", "fetchSource", "key", "type", "keyIOTime", "flow", "", "sendKeyIODataToLogger", "(LVb/AAnYcst$AAnYcst;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "customValue1", "customValue2", "customValue3", "sendThresholdDataToHawkEye", "(JJJLjava/lang/String;)V", "currentApiDataVersion", "backendVersion", "currentDataVersion", "", "pageIndex", "sendPageIndexChangeHawkEye", "(Ljava/lang/Long;JLjava/lang/Long;I)V", "isSuccess", "errorCode", "logFirebaseRealtimeRemoteConfigFetchCallEvent", "(Ljava/lang/String;ZI)V", "errorMsg", "duration", "isForceRefresh", "logFirebaseRemoteConfigFetchCallEvent", "(ZLjava/lang/String;JZ)V", "logFirebaseRemoteConfigActivateEvent", "(ZLjava/lang/String;)V", "getFirebaseRemoteConfigMinimumFetchInterval", "getFirebaseRemoteConfigMaxFetchAllowedCount", "()I", "appmanager_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AppManagerListener {
    String getAuthValue();

    String getBuildType();

    String getFetchDataURL();

    int getFirebaseRemoteConfigMaxFetchAllowedCount();

    long getFirebaseRemoteConfigMinimumFetchInterval();

    String getLocalBinaryRawFileName();

    String getLocalJSONRawFileName(Context context);

    long getLocalRawFileVersion();

    boolean isDebug();

    boolean isStaging();

    void logFirebaseRealtimeRemoteConfigFetchCallEvent(String key, boolean isSuccess, int errorCode);

    void logFirebaseRemoteConfigActivateEvent(boolean isSuccess, String errorMsg);

    void logFirebaseRemoteConfigFetchCallEvent(boolean isSuccess, String errorMsg, long duration, boolean isForceRefresh);

    void sendKeyIODataToLogger(AAnYcst.EnumC0211AAnYcst fetchSource, String key, String type, long keyIOTime, String flow);

    void sendPageIndexChangeHawkEye(Long currentApiDataVersion, long backendVersion, Long currentDataVersion, int pageIndex);

    void sendThresholdDataToHawkEye(long customValue1, long customValue2, long customValue3, String flow);
}
