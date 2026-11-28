package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class B7jyquGm extends ZQB7k implements CadWAic {
    public B7jyquGm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void beginAdUnitExposure(String str, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(23, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeString(str2);
        VX4rr.zDWsfFRp(parcelM8rcW6, bundle);
        jcL6PiUV(9, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void endAdUnitExposure(String str, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(24, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void generateEventId(MkXy0K3 mkXy0K3) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, mkXy0K3);
        jcL6PiUV(22, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void getAppInstanceId(MkXy0K3 mkXy0K3) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, mkXy0K3);
        jcL6PiUV(20, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void getCachedAppInstanceId(MkXy0K3 mkXy0K3) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, mkXy0K3);
        jcL6PiUV(19, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void getConditionalUserProperties(String str, String str2, MkXy0K3 mkXy0K3) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeString(str2);
        VX4rr.eLbhX59K(parcelM8rcW6, mkXy0K3);
        jcL6PiUV(10, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void getCurrentScreenClass(MkXy0K3 mkXy0K3) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, mkXy0K3);
        jcL6PiUV(17, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void getCurrentScreenName(MkXy0K3 mkXy0K3) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, mkXy0K3);
        jcL6PiUV(16, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void getGmpAppId(MkXy0K3 mkXy0K3) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, mkXy0K3);
        jcL6PiUV(21, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void getMaxUserProperties(String str, MkXy0K3 mkXy0K3) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        VX4rr.eLbhX59K(parcelM8rcW6, mkXy0K3);
        jcL6PiUV(6, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void getUserProperties(String str, String str2, boolean z10, MkXy0K3 mkXy0K3) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeString(str2);
        VX4rr.ivfTYNl(parcelM8rcW6, z10);
        VX4rr.eLbhX59K(parcelM8rcW6, mkXy0K3);
        jcL6PiUV(5, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void initialize(i19vi2zz.AAnYcst aAnYcst, zzdt zzdtVar, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        VX4rr.zDWsfFRp(parcelM8rcW6, zzdtVar);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(1, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeString(str2);
        VX4rr.zDWsfFRp(parcelM8rcW6, bundle);
        VX4rr.ivfTYNl(parcelM8rcW6, z10);
        VX4rr.ivfTYNl(parcelM8rcW6, z11);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(2, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void logHealthData(int i10, String str, i19vi2zz.AAnYcst aAnYcst, i19vi2zz.AAnYcst aAnYcst2, i19vi2zz.AAnYcst aAnYcst3) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeInt(i10);
        parcelM8rcW6.writeString(str);
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst2);
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst3);
        jcL6PiUV(33, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void onActivityCreated(i19vi2zz.AAnYcst aAnYcst, Bundle bundle, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        VX4rr.zDWsfFRp(parcelM8rcW6, bundle);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(27, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void onActivityDestroyed(i19vi2zz.AAnYcst aAnYcst, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(28, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void onActivityPaused(i19vi2zz.AAnYcst aAnYcst, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(29, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void onActivityResumed(i19vi2zz.AAnYcst aAnYcst, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(30, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void onActivitySaveInstanceState(i19vi2zz.AAnYcst aAnYcst, MkXy0K3 mkXy0K3, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        VX4rr.eLbhX59K(parcelM8rcW6, mkXy0K3);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(31, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void onActivityStarted(i19vi2zz.AAnYcst aAnYcst, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(25, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void onActivityStopped(i19vi2zz.AAnYcst aAnYcst, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(26, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void registerOnMeasurementEventListener(UhFXwfhx uhFXwfhx) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, uhFXwfhx);
        jcL6PiUV(35, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void setConditionalUserProperty(Bundle bundle, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.zDWsfFRp(parcelM8rcW6, bundle);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(8, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void setCurrentScreen(i19vi2zz.AAnYcst aAnYcst, String str, String str2, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeString(str2);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(15, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void setDataCollectionEnabled(boolean z10) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.ivfTYNl(parcelM8rcW6, z10);
        jcL6PiUV(39, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void setSgtmDebugInfo(Intent intent) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.zDWsfFRp(parcelM8rcW6, intent);
        jcL6PiUV(48, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public final void setUserProperty(String str, String str2, i19vi2zz.AAnYcst aAnYcst, boolean z10, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeString(str2);
        VX4rr.eLbhX59K(parcelM8rcW6, aAnYcst);
        VX4rr.ivfTYNl(parcelM8rcW6, z10);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(4, parcelM8rcW6);
    }
}
