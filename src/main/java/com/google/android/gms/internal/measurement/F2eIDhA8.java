package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class F2eIDhA8 extends ZnYtB8l implements CadWAic {
    public F2eIDhA8() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static CadWAic asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof CadWAic ? (CadWAic) iInterfaceQueryLocalInterface : new B7jyquGm(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.ZnYtB8l
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        MkXy0K3 iGWlX = null;
        MkXy0K3 iGWlX2 = null;
        MkXy0K3 iGWlX3 = null;
        MkXy0K3 iGWlX4 = null;
        UhFXwfhx qeEV5ji = null;
        UhFXwfhx qeEV5ji2 = null;
        UhFXwfhx qeEV5ji3 = null;
        MkXy0K3 iGWlX5 = null;
        MkXy0K3 iGWlX6 = null;
        MkXy0K3 iGWlX7 = null;
        MkXy0K3 iGWlX8 = null;
        MkXy0K3 iGWlX9 = null;
        MkXy0K3 iGWlX10 = null;
        OTtpwH s104v = null;
        MkXy0K3 iGWlX11 = null;
        MkXy0K3 iGWlX12 = null;
        MkXy0K3 iGWlX13 = null;
        MkXy0K3 iGWlX14 = null;
        MkXy0K3 iGWlX15 = null;
        switch (i10) {
            case 1:
                i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                zzdt zzdtVar = (zzdt) VX4rr.eszJ2B0a(parcel, zzdt.CREATOR);
                long j10 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                initialize(aAnYcstOuycaSm, zzdtVar, j10);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                boolean zOZ7qYn = VX4rr.oZ7qYn(parcel);
                boolean zOZ7qYn2 = VX4rr.oZ7qYn(parcel);
                long j11 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                logEvent(string, string2, bundle, zOZ7qYn, zOZ7qYn2, j11);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX = iInterfaceQueryLocalInterface instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface : new IGWlX(strongBinder);
                }
                long j12 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                logEventAndBundle(string3, string4, bundle2, iGWlX, j12);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                i19vi2zz.AAnYcst aAnYcstOuycaSm2 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                boolean zOZ7qYn3 = VX4rr.oZ7qYn(parcel);
                long j13 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                setUserProperty(string5, string6, aAnYcstOuycaSm2, zOZ7qYn3, j13);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zOZ7qYn4 = VX4rr.oZ7qYn(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX15 = iInterfaceQueryLocalInterface2 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface2 : new IGWlX(strongBinder2);
                }
                VX4rr.osx7Pl0E(parcel);
                getUserProperties(string7, string8, zOZ7qYn4, iGWlX15);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX14 = iInterfaceQueryLocalInterface3 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface3 : new IGWlX(strongBinder3);
                }
                VX4rr.osx7Pl0E(parcel);
                getMaxUserProperties(string9, iGWlX14);
                break;
            case 7:
                String string10 = parcel.readString();
                long j14 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                setUserId(string10, j14);
                break;
            case 8:
                Bundle bundle3 = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                long j15 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                setConditionalUserProperty(bundle3, j15);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                VX4rr.osx7Pl0E(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX13 = iInterfaceQueryLocalInterface4 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface4 : new IGWlX(strongBinder4);
                }
                VX4rr.osx7Pl0E(parcel);
                getConditionalUserProperties(string13, string14, iGWlX13);
                break;
            case 11:
                boolean zOZ7qYn5 = VX4rr.oZ7qYn(parcel);
                long j16 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                setMeasurementEnabled(zOZ7qYn5, j16);
                break;
            case 12:
                long j17 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                resetAnalyticsData(j17);
                break;
            case 13:
                long j18 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                setMinimumSessionDuration(j18);
                break;
            case 14:
                long j19 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                setSessionTimeoutDuration(j19);
                break;
            case 15:
                i19vi2zz.AAnYcst aAnYcstOuycaSm3 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j20 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                setCurrentScreen(aAnYcstOuycaSm3, string15, string16, j20);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX12 = iInterfaceQueryLocalInterface5 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface5 : new IGWlX(strongBinder5);
                }
                VX4rr.osx7Pl0E(parcel);
                getCurrentScreenName(iGWlX12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX11 = iInterfaceQueryLocalInterface6 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface6 : new IGWlX(strongBinder6);
                }
                VX4rr.osx7Pl0E(parcel);
                getCurrentScreenClass(iGWlX11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    s104v = iInterfaceQueryLocalInterface7 instanceof OTtpwH ? (OTtpwH) iInterfaceQueryLocalInterface7 : new S104V(strongBinder7);
                }
                VX4rr.osx7Pl0E(parcel);
                setInstanceIdProvider(s104v);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX10 = iInterfaceQueryLocalInterface8 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface8 : new IGWlX(strongBinder8);
                }
                VX4rr.osx7Pl0E(parcel);
                getCachedAppInstanceId(iGWlX10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX9 = iInterfaceQueryLocalInterface9 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface9 : new IGWlX(strongBinder9);
                }
                VX4rr.osx7Pl0E(parcel);
                getAppInstanceId(iGWlX9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX8 = iInterfaceQueryLocalInterface10 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface10 : new IGWlX(strongBinder10);
                }
                VX4rr.osx7Pl0E(parcel);
                getGmpAppId(iGWlX8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX7 = iInterfaceQueryLocalInterface11 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface11 : new IGWlX(strongBinder11);
                }
                VX4rr.osx7Pl0E(parcel);
                generateEventId(iGWlX7);
                break;
            case 23:
                String string17 = parcel.readString();
                long j21 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                beginAdUnitExposure(string17, j21);
                break;
            case 24:
                String string18 = parcel.readString();
                long j22 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                endAdUnitExposure(string18, j22);
                break;
            case 25:
                i19vi2zz.AAnYcst aAnYcstOuycaSm4 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                long j23 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                onActivityStarted(aAnYcstOuycaSm4, j23);
                break;
            case 26:
                i19vi2zz.AAnYcst aAnYcstOuycaSm5 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                long j24 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                onActivityStopped(aAnYcstOuycaSm5, j24);
                break;
            case 27:
                i19vi2zz.AAnYcst aAnYcstOuycaSm6 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                long j25 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                onActivityCreated(aAnYcstOuycaSm6, bundle5, j25);
                break;
            case 28:
                i19vi2zz.AAnYcst aAnYcstOuycaSm7 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                long j26 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                onActivityDestroyed(aAnYcstOuycaSm7, j26);
                break;
            case 29:
                i19vi2zz.AAnYcst aAnYcstOuycaSm8 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                long j27 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                onActivityPaused(aAnYcstOuycaSm8, j27);
                break;
            case 30:
                i19vi2zz.AAnYcst aAnYcstOuycaSm9 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                long j28 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                onActivityResumed(aAnYcstOuycaSm9, j28);
                break;
            case 31:
                i19vi2zz.AAnYcst aAnYcstOuycaSm10 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX6 = iInterfaceQueryLocalInterface12 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface12 : new IGWlX(strongBinder12);
                }
                long j29 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                onActivitySaveInstanceState(aAnYcstOuycaSm10, iGWlX6, j29);
                break;
            case 32:
                Bundle bundle6 = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX5 = iInterfaceQueryLocalInterface13 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface13 : new IGWlX(strongBinder13);
                }
                long j30 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                performAction(bundle6, iGWlX5, j30);
                break;
            case 33:
                int i12 = parcel.readInt();
                String string19 = parcel.readString();
                i19vi2zz.AAnYcst aAnYcstOuycaSm11 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                i19vi2zz.AAnYcst aAnYcstOuycaSm12 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                i19vi2zz.AAnYcst aAnYcstOuycaSm13 = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
                VX4rr.osx7Pl0E(parcel);
                logHealthData(i12, string19, aAnYcstOuycaSm11, aAnYcstOuycaSm12, aAnYcstOuycaSm13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    qeEV5ji3 = iInterfaceQueryLocalInterface14 instanceof UhFXwfhx ? (UhFXwfhx) iInterfaceQueryLocalInterface14 : new QeEV5ji(strongBinder14);
                }
                VX4rr.osx7Pl0E(parcel);
                setEventInterceptor(qeEV5ji3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    qeEV5ji2 = iInterfaceQueryLocalInterface15 instanceof UhFXwfhx ? (UhFXwfhx) iInterfaceQueryLocalInterface15 : new QeEV5ji(strongBinder15);
                }
                VX4rr.osx7Pl0E(parcel);
                registerOnMeasurementEventListener(qeEV5ji2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    qeEV5ji = iInterfaceQueryLocalInterface16 instanceof UhFXwfhx ? (UhFXwfhx) iInterfaceQueryLocalInterface16 : new QeEV5ji(strongBinder16);
                }
                VX4rr.osx7Pl0E(parcel);
                unregisterOnMeasurementEventListener(qeEV5ji);
                break;
            case 37:
                HashMap mapAXYSYCVY = VX4rr.aXYSYCVY(parcel);
                VX4rr.osx7Pl0E(parcel);
                initForTests(mapAXYSYCVY);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX4 = iInterfaceQueryLocalInterface17 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface17 : new IGWlX(strongBinder17);
                }
                int i13 = parcel.readInt();
                VX4rr.osx7Pl0E(parcel);
                getTestFlag(iGWlX4, i13);
                break;
            case 39:
                boolean zOZ7qYn6 = VX4rr.oZ7qYn(parcel);
                VX4rr.osx7Pl0E(parcel);
                setDataCollectionEnabled(zOZ7qYn6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX3 = iInterfaceQueryLocalInterface18 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface18 : new IGWlX(strongBinder18);
                }
                VX4rr.osx7Pl0E(parcel);
                isDataCollectionEnabled(iGWlX3);
                break;
            case 41:
            case 47:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                VX4rr.osx7Pl0E(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j31 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                clearMeasurementEnabled(j31);
                break;
            case 44:
                Bundle bundle8 = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                long j32 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                setConsent(bundle8, j32);
                break;
            case 45:
                Bundle bundle9 = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                long j33 = parcel.readLong();
                VX4rr.osx7Pl0E(parcel);
                setConsentThirdParty(bundle9, j33);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    iGWlX2 = iInterfaceQueryLocalInterface19 instanceof MkXy0K3 ? (MkXy0K3) iInterfaceQueryLocalInterface19 : new IGWlX(strongBinder19);
                }
                VX4rr.osx7Pl0E(parcel);
                getSessionId(iGWlX2);
                break;
            case 48:
                Intent intent = (Intent) VX4rr.eszJ2B0a(parcel, Intent.CREATOR);
                VX4rr.osx7Pl0E(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 49:
                Bundle bundle10 = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
                VX4rr.osx7Pl0E(parcel);
                setDefaultEventParametersWithBackfill(bundle10);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
