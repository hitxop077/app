package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface CadWAic extends IInterface {
    void beginAdUnitExposure(String str, long j10);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j10);

    void endAdUnitExposure(String str, long j10);

    void generateEventId(MkXy0K3 mkXy0K3);

    void getAppInstanceId(MkXy0K3 mkXy0K3);

    void getCachedAppInstanceId(MkXy0K3 mkXy0K3);

    void getConditionalUserProperties(String str, String str2, MkXy0K3 mkXy0K3);

    void getCurrentScreenClass(MkXy0K3 mkXy0K3);

    void getCurrentScreenName(MkXy0K3 mkXy0K3);

    void getGmpAppId(MkXy0K3 mkXy0K3);

    void getMaxUserProperties(String str, MkXy0K3 mkXy0K3);

    void getSessionId(MkXy0K3 mkXy0K3);

    void getTestFlag(MkXy0K3 mkXy0K3, int i10);

    void getUserProperties(String str, String str2, boolean z10, MkXy0K3 mkXy0K3);

    void initForTests(Map map);

    void initialize(i19vi2zz.AAnYcst aAnYcst, zzdt zzdtVar, long j10);

    void isDataCollectionEnabled(MkXy0K3 mkXy0K3);

    void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10);

    void logEventAndBundle(String str, String str2, Bundle bundle, MkXy0K3 mkXy0K3, long j10);

    void logHealthData(int i10, String str, i19vi2zz.AAnYcst aAnYcst, i19vi2zz.AAnYcst aAnYcst2, i19vi2zz.AAnYcst aAnYcst3);

    void onActivityCreated(i19vi2zz.AAnYcst aAnYcst, Bundle bundle, long j10);

    void onActivityDestroyed(i19vi2zz.AAnYcst aAnYcst, long j10);

    void onActivityPaused(i19vi2zz.AAnYcst aAnYcst, long j10);

    void onActivityResumed(i19vi2zz.AAnYcst aAnYcst, long j10);

    void onActivitySaveInstanceState(i19vi2zz.AAnYcst aAnYcst, MkXy0K3 mkXy0K3, long j10);

    void onActivityStarted(i19vi2zz.AAnYcst aAnYcst, long j10);

    void onActivityStopped(i19vi2zz.AAnYcst aAnYcst, long j10);

    void performAction(Bundle bundle, MkXy0K3 mkXy0K3, long j10);

    void registerOnMeasurementEventListener(UhFXwfhx uhFXwfhx);

    void resetAnalyticsData(long j10);

    void setConditionalUserProperty(Bundle bundle, long j10);

    void setConsent(Bundle bundle, long j10);

    void setConsentThirdParty(Bundle bundle, long j10);

    void setCurrentScreen(i19vi2zz.AAnYcst aAnYcst, String str, String str2, long j10);

    void setDataCollectionEnabled(boolean z10);

    void setDefaultEventParameters(Bundle bundle);

    void setDefaultEventParametersWithBackfill(Bundle bundle);

    void setEventInterceptor(UhFXwfhx uhFXwfhx);

    void setInstanceIdProvider(OTtpwH oTtpwH);

    void setMeasurementEnabled(boolean z10, long j10);

    void setMinimumSessionDuration(long j10);

    void setSessionTimeoutDuration(long j10);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j10);

    void setUserProperty(String str, String str2, i19vi2zz.AAnYcst aAnYcst, boolean z10, long j10);

    void unregisterOnMeasurementEventListener(UhFXwfhx uhFXwfhx);
}
