package Ai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public enum MY3jR {
    APPLICATION_ON_CREATE("Android_Profiling_Application.onCreate()"),
    INITIALIZE_MODULES("Android_Profiling_initializeModules()"),
    EXECUTE_ON_MAIN_THREAD("Android_Profiling_executeOnMainThread()"),
    EXECUTE_ON_WORKER_THREAD("Android_Profiling_executeOnWorkerThread()"),
    INIT_NETWORK_MODULES("Android_Profiling_initNetworkModule()"),
    APP_MANAGER_INIT("Android_Profiling_mAppManager.init()"),
    AJR_MAIN_ON_CREATE("Android_Profiling_AJRMainActivity.onCreate()"),
    AFTER_HOME_SETTLE("Android_Profiling_afterHomeSettle()");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String traceName;

    MY3jR(String str) {
        this.traceName = str;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final String getTraceName() {
        return this.traceName;
    }
}
