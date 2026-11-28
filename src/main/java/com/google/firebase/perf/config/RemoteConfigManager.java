package com.google.firebase.perf.config;

import Q.AAnYcst;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.perf.config.RemoteConfigManager;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p004a0.H8UuVVi;
import p004a0.LNd998w;
import p094d0.MY3jR;
import p183g.W7Cnq5;
import p369m0.Gyx10a;
import p369m0.JQAVH;
import p369m0.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RemoteConfigManager {
    private static final long FETCH_NEVER_HAPPENED_TIMESTAMP_MS = 0;
    private static final String FIREPERF_FRC_NAMESPACE_NAME = "fireperf";
    private static final long MIN_APP_START_CONFIG_FETCH_DELAY_MS = 5000;
    private static final int RANDOM_APP_START_CONFIG_FETCH_DELAY_MS = 25000;
    private final ConcurrentHashMap<String, Gyx10a> allRcConfigMap;
    private final long appStartConfigFetchDelayInMs;
    private final long appStartTimeInMs;
    private final H8UuVVi cache;
    private final Executor executor;
    private JQAVH firebaseRemoteConfig;
    private long firebaseRemoteConfigLastFetchTimestampMs;
    private AAnYcst firebaseRemoteConfigProvider;
    private static final MY3jR logger = MY3jR.ivfTYNl();
    private static final RemoteConfigManager instance = new RemoteConfigManager();
    private static final long TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS = TimeUnit.HOURS.toMillis(12);

    private RemoteConfigManager() {
        this(H8UuVVi.ivfTYNl(), new ThreadPoolExecutor(0, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue()), null, ((long) new Random().nextInt(RANDOM_APP_START_CONFIG_FETCH_DELAY_MS)) + 5000, getInitialStartupMillis());
    }

    public static /* synthetic */ void eszJ2B0a(RemoteConfigManager remoteConfigManager, Exception exc) {
        remoteConfigManager.getClass();
        logger.qLLw0g("Call to Remote Config failed: %s. This may cause a degraded experience with Firebase Performance. Please reach out to Firebase Support https://firebase.google.com/support/", exc);
        remoteConfigManager.firebaseRemoteConfigLastFetchTimestampMs = 0L;
    }

    public static long getInitialStartupMillis() {
        p183g.Gyx10a gyx10a = (p183g.Gyx10a) W7Cnq5.uYRSwDm().zPJpxWz(p183g.Gyx10a.class);
        return gyx10a != null ? gyx10a.eLbhX59K() : System.currentTimeMillis();
    }

    public static RemoteConfigManager getInstance() {
        return instance;
    }

    private Gyx10a getRemoteConfigValue(String str) {
        triggerRemoteConfigFetchIfNecessary();
        if (!isFirebaseRemoteConfigAvailable() || !this.allRcConfigMap.containsKey(str)) {
            return null;
        }
        Gyx10a gyx10a = this.allRcConfigMap.get(str);
        if (gyx10a.aXYSYCVY() != 2) {
            return null;
        }
        logger.aXYSYCVY("Fetched value: '%s' for key: '%s' from Firebase Remote Config.", gyx10a.zDWsfFRp(), str);
        return gyx10a;
    }

    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private boolean hasAppStartConfigFetchDelayElapsed(long j10) {
        return j10 - this.appStartTimeInMs >= this.appStartConfigFetchDelayInMs;
    }

    private boolean hasLastFetchBecomeStale(long j10) {
        return j10 - this.firebaseRemoteConfigLastFetchTimestampMs > TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS;
    }

    private boolean shouldFetchAndActivateRemoteConfigValues() {
        long currentSystemTimeMillis = getCurrentSystemTimeMillis();
        return hasAppStartConfigFetchDelayElapsed(currentSystemTimeMillis) && hasLastFetchBecomeStale(currentSystemTimeMillis);
    }

    private void triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch() {
        this.firebaseRemoteConfigLastFetchTimestampMs = getCurrentSystemTimeMillis();
        this.firebaseRemoteConfig.rjljd6i().rjljd6i(this.executor, new OnSuccessListener() { // from class: a0.LksRT6
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                RemoteConfigManager remoteConfigManager = this.eszJ2B0a;
                remoteConfigManager.syncConfigValues(remoteConfigManager.firebaseRemoteConfig.zPJpxWz());
            }
        }).osx7Pl0E(this.executor, new OnFailureListener() { // from class: a0.RkdvoZ
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                RemoteConfigManager.eszJ2B0a(this.eszJ2B0a, exc);
            }
        });
    }

    private void triggerRemoteConfigFetchIfNecessary() {
        if (isFirebaseRemoteConfigAvailable()) {
            if (this.allRcConfigMap.isEmpty()) {
                this.allRcConfigMap.putAll(this.firebaseRemoteConfig.zPJpxWz());
            }
            if (shouldFetchAndActivateRemoteConfigValues()) {
                triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch();
            }
        }
    }

    public com.google.firebase.perf.util.W7Cnq5 getBoolean(String str) {
        if (str == null) {
            logger.eszJ2B0a("The key to get Remote Config boolean value is null.");
            return com.google.firebase.perf.util.W7Cnq5.eszJ2B0a();
        }
        Gyx10a remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return com.google.firebase.perf.util.W7Cnq5.ivfTYNl(Boolean.valueOf(remoteConfigValue.ivfTYNl()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.zDWsfFRp().isEmpty()) {
                    logger.aXYSYCVY("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.zDWsfFRp(), str);
                }
            }
        }
        return com.google.firebase.perf.util.W7Cnq5.eszJ2B0a();
    }

    public long getCurrentSystemTimeMillis() {
        return System.currentTimeMillis();
    }

    public com.google.firebase.perf.util.W7Cnq5 getDouble(String str) {
        if (str == null) {
            logger.eszJ2B0a("The key to get Remote Config double value is null.");
            return com.google.firebase.perf.util.W7Cnq5.eszJ2B0a();
        }
        Gyx10a remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return com.google.firebase.perf.util.W7Cnq5.ivfTYNl(Double.valueOf(remoteConfigValue.eLbhX59K()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.zDWsfFRp().isEmpty()) {
                    logger.aXYSYCVY("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.zDWsfFRp(), str);
                }
            }
        }
        return com.google.firebase.perf.util.W7Cnq5.eszJ2B0a();
    }

    public com.google.firebase.perf.util.W7Cnq5 getLong(String str) {
        if (str == null) {
            logger.eszJ2B0a("The key to get Remote Config long value is null.");
            return com.google.firebase.perf.util.W7Cnq5.eszJ2B0a();
        }
        Gyx10a remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return com.google.firebase.perf.util.W7Cnq5.ivfTYNl(Long.valueOf(remoteConfigValue.eszJ2B0a()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.zDWsfFRp().isEmpty()) {
                    logger.aXYSYCVY("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.zDWsfFRp(), str);
                }
            }
        }
        return com.google.firebase.perf.util.W7Cnq5.eszJ2B0a();
    }

    public <T> T getRemoteConfigValueOrDefault(String str, T t10) {
        Gyx10a remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                if (t10 instanceof Boolean) {
                    return (T) Boolean.valueOf(remoteConfigValue.ivfTYNl());
                }
                if (t10 instanceof Double) {
                    return (T) Double.valueOf(remoteConfigValue.eLbhX59K());
                }
                if (!(t10 instanceof Long) && !(t10 instanceof Integer)) {
                    if (t10 instanceof String) {
                        return (T) remoteConfigValue.zDWsfFRp();
                    }
                    T t11 = (T) remoteConfigValue.zDWsfFRp();
                    try {
                        logger.aXYSYCVY("No matching type found for the defaultValue: '%s', using String.", t10);
                        return t11;
                    } catch (IllegalArgumentException unused) {
                        t10 = t11;
                        if (!remoteConfigValue.zDWsfFRp().isEmpty()) {
                            logger.aXYSYCVY("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.zDWsfFRp(), str);
                        }
                        return t10;
                    }
                }
                return (T) Long.valueOf(remoteConfigValue.eszJ2B0a());
            } catch (IllegalArgumentException unused2) {
            }
        }
        return t10;
    }

    public com.google.firebase.perf.util.W7Cnq5 getString(String str) {
        if (str == null) {
            logger.eszJ2B0a("The key to get Remote Config String value is null.");
            return com.google.firebase.perf.util.W7Cnq5.eszJ2B0a();
        }
        Gyx10a remoteConfigValue = getRemoteConfigValue(str);
        return remoteConfigValue != null ? com.google.firebase.perf.util.W7Cnq5.ivfTYNl(remoteConfigValue.zDWsfFRp()) : com.google.firebase.perf.util.W7Cnq5.eszJ2B0a();
    }

    public boolean isFirebaseRemoteConfigAvailable() {
        AAnYcst aAnYcst;
        JmXmcSi jmXmcSi;
        if (this.firebaseRemoteConfig == null && (aAnYcst = this.firebaseRemoteConfigProvider) != null && (jmXmcSi = (JmXmcSi) aAnYcst.get()) != null) {
            this.firebaseRemoteConfig = jmXmcSi.ivfTYNl(FIREPERF_FRC_NAMESPACE_NAME);
        }
        return this.firebaseRemoteConfig != null;
    }

    public boolean isLastFetchFailed() {
        JQAVH jqavh = this.firebaseRemoteConfig;
        return jqavh == null || jqavh.qLLw0g().eszJ2B0a() == 1 || this.firebaseRemoteConfig.qLLw0g().eszJ2B0a() == 2;
    }

    public void setFirebaseRemoteConfigProvider(AAnYcst aAnYcst) {
        this.firebaseRemoteConfigProvider = aAnYcst;
    }

    public void syncConfigValues(Map<String, Gyx10a> map) {
        this.allRcConfigMap.putAll(map);
        for (String str : this.allRcConfigMap.keySet()) {
            if (!map.containsKey(str)) {
                this.allRcConfigMap.remove(str);
            }
        }
        LNd998w lNd998wIvfTYNl = LNd998w.ivfTYNl();
        Gyx10a gyx10a = this.allRcConfigMap.get(lNd998wIvfTYNl.eLbhX59K());
        if (gyx10a == null) {
            logger.eszJ2B0a("ExperimentTTID remote config flag does not exist.");
            return;
        }
        try {
            this.cache.q1ORKN(lNd998wIvfTYNl.eszJ2B0a(), gyx10a.ivfTYNl());
        } catch (Exception unused) {
            logger.eszJ2B0a("ExperimentTTID remote config flag has invalid value, expected boolean.");
        }
    }

    public RemoteConfigManager(H8UuVVi h8UuVVi, Executor executor, JQAVH jqavh, long j10, long j11) {
        ConcurrentHashMap<String, Gyx10a> concurrentHashMap;
        this.firebaseRemoteConfigLastFetchTimestampMs = 0L;
        this.cache = h8UuVVi;
        this.executor = executor;
        this.firebaseRemoteConfig = jqavh;
        if (jqavh == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap = new ConcurrentHashMap<>((Map<? extends String, ? extends Gyx10a>) jqavh.zPJpxWz());
        }
        this.allRcConfigMap = concurrentHashMap;
        this.appStartTimeInMs = j11;
        this.appStartConfigFetchDelayInMs = j10;
    }
}
