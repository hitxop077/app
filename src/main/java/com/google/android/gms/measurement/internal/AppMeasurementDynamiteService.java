package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import bcbyb2.KvB4f;
import bcbyb2.LNzHhbfh;
import bcbyb2.MsY3Fb1M;
import bcbyb2.QFe8e;
import bcbyb2.QLQNwrw;
import bcbyb2.RwTuuqnz;
import bcbyb2.SvuYQNU;
import bcbyb2.UUkLID;
import bcbyb2.UmEcNy;
import bcbyb2.UyXz6Ev;
import com.google.android.gms.internal.measurement.F2eIDhA8;
import com.google.android.gms.internal.measurement.MkXy0K3;
import com.google.android.gms.internal.measurement.OTtpwH;
import com.google.android.gms.internal.measurement.UhFXwfhx;
import com.google.android.gms.internal.measurement.zzdt;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import f5zilcb.VVpVRy;
import i19vi2zz.RFQ3AA8;
import java.util.Map;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AppMeasurementDynamiteService extends F2eIDhA8 {
    public RwTuuqnz njNibPNp = null;
    public final Map vo5p9AUA = new androidx.collection.MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements UyXz6Ev {
        public UhFXwfhx eszJ2B0a;

        public AAnYcst(UhFXwfhx uhFXwfhx) {
            this.eszJ2B0a = uhFXwfhx;
        }

        @Override // bcbyb2.UyXz6Ev
        public final void eszJ2B0a(String str, String str2, Bundle bundle, long j10) {
            try {
                this.eszJ2B0a.pIeOLUO0(str, str2, bundle, j10);
            } catch (RemoteException e10) {
                RwTuuqnz rwTuuqnz = AppMeasurementDynamiteService.this.njNibPNp;
                if (rwTuuqnz != null) {
                    rwTuuqnz.dUI84().d3penA().aXYSYCVY("Event interceptor threw exception", e10);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements QLQNwrw {
        public UhFXwfhx eszJ2B0a;

        public MY3jR(UhFXwfhx uhFXwfhx) {
            this.eszJ2B0a = uhFXwfhx;
        }

        @Override // bcbyb2.QLQNwrw
        public final void eszJ2B0a(String str, String str2, Bundle bundle, long j10) {
            try {
                this.eszJ2B0a.pIeOLUO0(str, str2, bundle, j10);
            } catch (RemoteException e10) {
                RwTuuqnz rwTuuqnz = AppMeasurementDynamiteService.this.njNibPNp;
                if (rwTuuqnz != null) {
                    rwTuuqnz.dUI84().d3penA().aXYSYCVY("Event listener threw exception", e10);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void beginAdUnitExposure(String str, long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.sMxPLer().c1pvtY(str, j10);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().baBvqf(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void clearMeasurementEnabled(long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().wZvYQ(null);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void endAdUnitExposure(String str, long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.sMxPLer().nyeBEo(str, j10);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void generateEventId(MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        long jH50zL1N = this.njNibPNp.d3penA().h50zL1N();
        ouycaSm();
        this.njNibPNp.d3penA().rrOpSI(mkXy0K3, jH50zL1N);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void getAppInstanceId(MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        this.njNibPNp.qLLw0g().nyeBEo(new MsY3Fb1M(this, mkXy0K3));
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void getCachedAppInstanceId(MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        jcL6PiUV(mkXy0K3, this.njNibPNp.fk0tr().ax4dV());
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void getConditionalUserProperties(String str, String str2, MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        this.njNibPNp.qLLw0g().nyeBEo(new LNzHhbfh(this, mkXy0K3, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void getCurrentScreenClass(MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        jcL6PiUV(mkXy0K3, this.njNibPNp.fk0tr().asrpyB());
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void getCurrentScreenName(MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        jcL6PiUV(mkXy0K3, this.njNibPNp.fk0tr().k1RnCK1W());
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void getGmpAppId(MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        jcL6PiUV(mkXy0K3, this.njNibPNp.fk0tr().pIeOLUO0());
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void getMaxUserProperties(String str, MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr();
        QFe8e.wtGiK9b(str);
        ouycaSm();
        this.njNibPNp.d3penA().m7KrVcu(mkXy0K3, 25);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void getSessionId(MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().kOOHmYh(mkXy0K3);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void getUserProperties(String str, String str2, boolean z10, MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        this.njNibPNp.qLLw0g().nyeBEo(new SvuYQNU(this, mkXy0K3, str, str2, z10));
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void initForTests(Map map) throws RemoteException {
        ouycaSm();
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void initialize(i19vi2zz.AAnYcst aAnYcst, zzdt zzdtVar, long j10) throws RemoteException {
        RwTuuqnz rwTuuqnz = this.njNibPNp;
        if (rwTuuqnz == null) {
            this.njNibPNp = RwTuuqnz.eszJ2B0a((Context) VVpVRy.uTIfLNK0((Context) RFQ3AA8.jcL6PiUV(aAnYcst)), zzdtVar, Long.valueOf(j10));
        } else {
            rwTuuqnz.dUI84().d3penA().eszJ2B0a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void isDataCollectionEnabled(MkXy0K3 mkXy0K3) throws RemoteException {
        ouycaSm();
        this.njNibPNp.qLLw0g().nyeBEo(new KvB4f(this, mkXy0K3));
    }

    public final void jcL6PiUV(MkXy0K3 mkXy0K3, String str) {
        ouycaSm();
        this.njNibPNp.d3penA().yiLiUsMh(mkXy0K3, str);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().oFBLnx7(str, str2, bundle, z10, z11, j10);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void logEventAndBundle(String str, String str2, Bundle bundle, MkXy0K3 mkXy0K3, long j10) throws RemoteException {
        ouycaSm();
        VVpVRy.dUI84(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", CJRConstants.APP);
        this.njNibPNp.qLLw0g().nyeBEo(new UUkLID(this, mkXy0K3, new zzbh(str2, new zzbc(bundle), CJRConstants.APP, j10), str));
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void logHealthData(int i10, String str, i19vi2zz.AAnYcst aAnYcst, i19vi2zz.AAnYcst aAnYcst2, i19vi2zz.AAnYcst aAnYcst3) throws RemoteException {
        ouycaSm();
        this.njNibPNp.dUI84().c1pvtY(i10, true, false, str, aAnYcst == null ? null : RFQ3AA8.jcL6PiUV(aAnYcst), aAnYcst2 == null ? null : RFQ3AA8.jcL6PiUV(aAnYcst2), aAnYcst3 != null ? RFQ3AA8.jcL6PiUV(aAnYcst3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void onActivityCreated(i19vi2zz.AAnYcst aAnYcst, Bundle bundle, long j10) throws RemoteException {
        ouycaSm();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksAjI4U = this.njNibPNp.fk0tr().ajI4U();
        if (activityLifecycleCallbacksAjI4U != null) {
            this.njNibPNp.fk0tr().pv6OM();
            activityLifecycleCallbacksAjI4U.onActivityCreated((Activity) RFQ3AA8.jcL6PiUV(aAnYcst), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void onActivityDestroyed(i19vi2zz.AAnYcst aAnYcst, long j10) throws RemoteException {
        ouycaSm();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksAjI4U = this.njNibPNp.fk0tr().ajI4U();
        if (activityLifecycleCallbacksAjI4U != null) {
            this.njNibPNp.fk0tr().pv6OM();
            activityLifecycleCallbacksAjI4U.onActivityDestroyed((Activity) RFQ3AA8.jcL6PiUV(aAnYcst));
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void onActivityPaused(i19vi2zz.AAnYcst aAnYcst, long j10) throws RemoteException {
        ouycaSm();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksAjI4U = this.njNibPNp.fk0tr().ajI4U();
        if (activityLifecycleCallbacksAjI4U != null) {
            this.njNibPNp.fk0tr().pv6OM();
            activityLifecycleCallbacksAjI4U.onActivityPaused((Activity) RFQ3AA8.jcL6PiUV(aAnYcst));
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void onActivityResumed(i19vi2zz.AAnYcst aAnYcst, long j10) throws RemoteException {
        ouycaSm();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksAjI4U = this.njNibPNp.fk0tr().ajI4U();
        if (activityLifecycleCallbacksAjI4U != null) {
            this.njNibPNp.fk0tr().pv6OM();
            activityLifecycleCallbacksAjI4U.onActivityResumed((Activity) RFQ3AA8.jcL6PiUV(aAnYcst));
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void onActivitySaveInstanceState(i19vi2zz.AAnYcst aAnYcst, MkXy0K3 mkXy0K3, long j10) throws RemoteException {
        ouycaSm();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksAjI4U = this.njNibPNp.fk0tr().ajI4U();
        Bundle bundle = new Bundle();
        if (activityLifecycleCallbacksAjI4U != null) {
            this.njNibPNp.fk0tr().pv6OM();
            activityLifecycleCallbacksAjI4U.onActivitySaveInstanceState((Activity) RFQ3AA8.jcL6PiUV(aAnYcst), bundle);
        }
        try {
            mkXy0K3.zPJpxWz(bundle);
        } catch (RemoteException e10) {
            this.njNibPNp.dUI84().d3penA().aXYSYCVY("Error returning bundle value to wrapper", e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void onActivityStarted(i19vi2zz.AAnYcst aAnYcst, long j10) throws RemoteException {
        ouycaSm();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksAjI4U = this.njNibPNp.fk0tr().ajI4U();
        if (activityLifecycleCallbacksAjI4U != null) {
            this.njNibPNp.fk0tr().pv6OM();
            activityLifecycleCallbacksAjI4U.onActivityStarted((Activity) RFQ3AA8.jcL6PiUV(aAnYcst));
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void onActivityStopped(i19vi2zz.AAnYcst aAnYcst, long j10) throws RemoteException {
        ouycaSm();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacksAjI4U = this.njNibPNp.fk0tr().ajI4U();
        if (activityLifecycleCallbacksAjI4U != null) {
            this.njNibPNp.fk0tr().pv6OM();
            activityLifecycleCallbacksAjI4U.onActivityStopped((Activity) RFQ3AA8.jcL6PiUV(aAnYcst));
        }
    }

    public final void ouycaSm() {
        if (this.njNibPNp == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void performAction(Bundle bundle, MkXy0K3 mkXy0K3, long j10) throws RemoteException {
        ouycaSm();
        mkXy0K3.zPJpxWz(null);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void registerOnMeasurementEventListener(UhFXwfhx uhFXwfhx) throws RemoteException {
        QLQNwrw mY3jR;
        ouycaSm();
        synchronized (this.vo5p9AUA) {
            try {
                mY3jR = (QLQNwrw) this.vo5p9AUA.get(Integer.valueOf(uhFXwfhx.zza()));
                if (mY3jR == null) {
                    mY3jR = new MY3jR(uhFXwfhx);
                    this.vo5p9AUA.put(Integer.valueOf(uhFXwfhx.zza()), mY3jR);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.njNibPNp.fk0tr().m7KrVcu(mY3jR);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void resetAnalyticsData(long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().z3luKc(j10);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setConditionalUserProperty(Bundle bundle, long j10) throws RemoteException {
        ouycaSm();
        if (bundle == null) {
            this.njNibPNp.dUI84().gA0EO().eszJ2B0a("Conditional user property must not be null");
        } else {
            this.njNibPNp.fk0tr().oZuW0(bundle, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setConsent(Bundle bundle, long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().jQ1un5PA(bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setConsentThirdParty(Bundle bundle, long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().wzitIAJ8(bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setCurrentScreen(i19vi2zz.AAnYcst aAnYcst, String str, String str2, long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.z3luKc().fk0tr((Activity) RFQ3AA8.jcL6PiUV(aAnYcst), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setDataCollectionEnabled(boolean z10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().yeAakhkZ(z10);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setDefaultEventParameters(Bundle bundle) {
        ouycaSm();
        this.njNibPNp.fk0tr().nCkWf(bundle);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setDefaultEventParametersWithBackfill(Bundle bundle) {
        ouycaSm();
        this.njNibPNp.fk0tr().g6RGH0(bundle);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setEventInterceptor(UhFXwfhx uhFXwfhx) throws RemoteException {
        ouycaSm();
        AAnYcst aAnYcst = new AAnYcst(uhFXwfhx);
        if (this.njNibPNp.qLLw0g().egsKh()) {
            this.njNibPNp.fk0tr().sVizei(aAnYcst);
        } else {
            this.njNibPNp.qLLw0g().nyeBEo(new com.google.android.gms.measurement.internal.MY3jR(this, aAnYcst));
        }
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setInstanceIdProvider(OTtpwH oTtpwH) throws RemoteException {
        ouycaSm();
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setMeasurementEnabled(boolean z10, long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().wZvYQ(Boolean.valueOf(z10));
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setMinimumSessionDuration(long j10) throws RemoteException {
        ouycaSm();
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setSessionTimeoutDuration(long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().elpzZmY(j10);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setSgtmDebugInfo(Intent intent) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().ceTXybVl(intent);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setUserId(String str, long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().oqgjooY(str, j10);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void setUserProperty(String str, String str2, i19vi2zz.AAnYcst aAnYcst, boolean z10, long j10) throws RemoteException {
        ouycaSm();
        this.njNibPNp.fk0tr().cn2fu(str, str2, RFQ3AA8.jcL6PiUV(aAnYcst), z10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void unregisterOnMeasurementEventListener(UhFXwfhx uhFXwfhx) throws RemoteException {
        QLQNwrw mY3jR;
        ouycaSm();
        synchronized (this.vo5p9AUA) {
            mY3jR = (QLQNwrw) this.vo5p9AUA.remove(Integer.valueOf(uhFXwfhx.zza()));
        }
        if (mY3jR == null) {
            mY3jR = new MY3jR(uhFXwfhx);
        }
        this.njNibPNp.fk0tr().rD35B(mY3jR);
    }

    @Override // com.google.android.gms.internal.measurement.CadWAic
    public void getTestFlag(MkXy0K3 mkXy0K3, int i10) throws RemoteException {
        ouycaSm();
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            return;
                        }
                        this.njNibPNp.d3penA().bzHsCEa(mkXy0K3, this.njNibPNp.fk0tr().iQPti().booleanValue());
                        return;
                    }
                    this.njNibPNp.d3penA().m7KrVcu(mkXy0K3, this.njNibPNp.fk0tr().pGHyP().intValue());
                    return;
                }
                UmEcNy umEcNyD3penA = this.njNibPNp.d3penA();
                double dDoubleValue = this.njNibPNp.fk0tr().rCZ0V().doubleValue();
                Bundle bundle = new Bundle();
                bundle.putDouble(AKXHYEfN.jxdOBQXuISS, dDoubleValue);
                try {
                    mkXy0K3.zPJpxWz(bundle);
                    return;
                } catch (RemoteException e10) {
                    umEcNyD3penA.eszJ2B0a.dUI84().d3penA().aXYSYCVY("Error returning double value to wrapper", e10);
                    return;
                }
            }
            this.njNibPNp.d3penA().rrOpSI(mkXy0K3, this.njNibPNp.fk0tr().zgyCN88q().longValue());
            return;
        }
        this.njNibPNp.d3penA().yiLiUsMh(mkXy0K3, this.njNibPNp.fk0tr().cNOKsX());
    }
}
