package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import bcbyb2.G3aFYR0;
import bcbyb2.LoWAB;
import bcbyb2.RwTuuqnz;
import com.google.android.gms.internal.measurement.zzdt;
import com.google.firebase.analytics.FirebaseAnalytics;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class AppMeasurement {
    public static volatile AppMeasurement aXYSYCVY;
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class ConditionalUserProperty {
        public boolean mActive;
        public String mAppId;
        public long mCreationTimestamp;
        public String mExpiredEventName;
        public Bundle mExpiredEventParams;
        public String mName;
        public String mOrigin;
        public long mTimeToLive;
        public String mTimedOutEventName;
        public Bundle mTimedOutEventParams;
        public String mTriggerEventName;
        public long mTriggerTimeout;
        public String mTriggeredEventName;
        public Bundle mTriggeredEventParams;
        public long mTriggeredTimestamp;
        public Object mValue;

        public ConditionalUserProperty(Bundle bundle) {
            VVpVRy.uTIfLNK0(bundle);
            this.mAppId = (String) G3aFYR0.eszJ2B0a(bundle, "app_id", String.class, null);
            this.mOrigin = (String) G3aFYR0.eszJ2B0a(bundle, "origin", String.class, null);
            this.mName = (String) G3aFYR0.eszJ2B0a(bundle, "name", String.class, null);
            this.mValue = G3aFYR0.eszJ2B0a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) G3aFYR0.eszJ2B0a(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) G3aFYR0.eszJ2B0a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) G3aFYR0.eszJ2B0a(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) G3aFYR0.eszJ2B0a(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) G3aFYR0.eszJ2B0a(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) G3aFYR0.eszJ2B0a(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) G3aFYR0.eszJ2B0a(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) G3aFYR0.eszJ2B0a(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) G3aFYR0.eszJ2B0a(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) G3aFYR0.eszJ2B0a(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) G3aFYR0.eszJ2B0a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) G3aFYR0.eszJ2B0a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR implements LoWAB {
        public MY3jR() {
        }
    }

    public AppMeasurement(RwTuuqnz rwTuuqnz) {
        this.eszJ2B0a = new com.google.android.gms.measurement.MY3jR(rwTuuqnz);
    }

    public static AppMeasurement aXYSYCVY(Context context, String str, String str2) {
        if (aXYSYCVY == null) {
            synchronized (AppMeasurement.class) {
                try {
                    if (aXYSYCVY == null) {
                        LoWAB loWABEszJ2B0a = eszJ2B0a(context, null);
                        if (loWABEszJ2B0a != null) {
                            aXYSYCVY = new AppMeasurement(loWABEszJ2B0a);
                        } else {
                            aXYSYCVY = new AppMeasurement(RwTuuqnz.eszJ2B0a(context, new zzdt(0L, 0L, true, null, null, null, null, null), null));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return aXYSYCVY;
    }

    public static LoWAB eszJ2B0a(Context context, Bundle bundle) {
        return (LoWAB) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
    }

    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        return aXYSYCVY(context, null, null);
    }

    public void beginAdUnitExposure(String str) {
        this.eszJ2B0a.uTIfLNK0(str);
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.eszJ2B0a.q1ORKN(str, str2, bundle);
    }

    public void endAdUnitExposure(String str) {
        this.eszJ2B0a.qLLw0g(str);
    }

    public long generateEventId() {
        return this.eszJ2B0a.zza();
    }

    public String getAppInstanceId() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List listEszJ2B0a = this.eszJ2B0a.eszJ2B0a(str, str2);
        ArrayList arrayList = new ArrayList(listEszJ2B0a == null ? 0 : listEszJ2B0a.size());
        Iterator it2 = listEszJ2B0a.iterator();
        while (it2.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it2.next()));
        }
        return arrayList;
    }

    public String getCurrentScreenClass() {
        return this.eszJ2B0a.ivfTYNl();
    }

    public String getCurrentScreenName() {
        return this.eszJ2B0a.zzh();
    }

    public String getGmpAppId() {
        return this.eszJ2B0a.oZ7qYn();
    }

    public int getMaxUserProperties(String str) {
        return this.eszJ2B0a.dUI84(str);
    }

    public Map<String, Object> getUserProperties(String str, String str2, boolean z10) {
        return this.eszJ2B0a.yxejkub(str, str2, z10);
    }

    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.eszJ2B0a.uYRSwDm(str, str2, bundle);
    }

    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        VVpVRy.uTIfLNK0(conditionalUserProperty);
        MY3jR mY3jR = this.eszJ2B0a;
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            G3aFYR0.aXYSYCVY(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        mY3jR.zPJpxWz(bundle);
    }

    public AppMeasurement(LoWAB loWAB) {
        this.eszJ2B0a = new AAnYcst(loWAB);
    }
}
