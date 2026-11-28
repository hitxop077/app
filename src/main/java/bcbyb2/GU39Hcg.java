package bcbyb2;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.Rm1daV;
import com.google.android.gms.internal.measurement.WuqP1;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends KOcix7AQ {
    public Boolean aXYSYCVY;
    public String eLbhX59K;
    public Boolean ivfTYNl;
    public JQAVH zDWsfFRp;

    public GU39Hcg(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.zDWsfFRp = new JQAVH() { // from class: bcbyb2.W7Cnq5
            @Override // bcbyb2.JQAVH
            public final String eszJ2B0a(String str, String str2) {
                return null;
            }
        };
    }

    private final String eszJ2B0a(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod(CJRConstants.KEY_ACTION_GET, String.class, String.class).invoke(null, str, str2);
            f5zilcb.VVpVRy.uTIfLNK0(str3);
            return str3;
        } catch (ClassNotFoundException e10) {
            dUI84().gA0EO().aXYSYCVY("Could not find SystemProperties class", e10);
            return str2;
        } catch (IllegalAccessException e11) {
            dUI84().gA0EO().aXYSYCVY("Could not access SystemProperties.get()", e11);
            return str2;
        } catch (NoSuchMethodException e12) {
            dUI84().gA0EO().aXYSYCVY("Could not find SystemProperties.get() method", e12);
            return str2;
        } catch (InvocationTargetException e13) {
            dUI84().gA0EO().aXYSYCVY("SystemProperties.get() threw an exception", e13);
            return str2;
        }
    }

    public static long f4bPf() {
        return ((Long) Qq2TyU2J.ivfTYNl.eszJ2B0a(null)).longValue();
    }

    public static long fIz14cTt() {
        return ((Long) Qq2TyU2J.z3luKc.eszJ2B0a(null)).longValue();
    }

    public static long m7KrVcu() {
        return ((Long) Qq2TyU2J.fk0tr.eszJ2B0a(null)).longValue();
    }

    public static long rrOpSI() {
        return ((Long) Qq2TyU2J.eTQUrp.eszJ2B0a(null)).longValue();
    }

    public static long sVizei() {
        return ((Integer) Qq2TyU2J.q1ORKN.eszJ2B0a(null)).intValue();
    }

    public final boolean aNB31q(String str) {
        return "1".equals(this.zDWsfFRp.eszJ2B0a(str, "measurement.event_sampling_enabled"));
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final int bsO5Vo(String str) {
        return yxejkub(str, Qq2TyU2J.myMyVU, 25, 100);
    }

    public final boolean bzHsCEa() {
        Boolean boolGA0EO = gA0EO("google_analytics_adid_collection_enabled");
        return boolGA0EO == null || boolGA0EO.booleanValue();
    }

    public final int c1pvtY(String str, boolean z10) {
        return Math.max(mTWLV(str, z10), 256);
    }

    public final int ceTXybVl() {
        return oZ7qYn().akPTh9t(201500000, true) ? 100 : 25;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x003e A[Catch: NotFoundException -> 0x0043, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0043, blocks: (B:12:0x002b, B:15:0x003e), top: B:20:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:20:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final List d3penA(String str) {
        Integer numValueOf;
        String[] stringArray;
        f5zilcb.VVpVRy.dUI84(str);
        Bundle bundleN84TFkA9 = n84TFkA9();
        if (bundleN84TFkA9 != null) {
            if (bundleN84TFkA9.containsKey(str)) {
                numValueOf = Integer.valueOf(bundleN84TFkA9.getInt(str));
            }
            if (numValueOf == null) {
                return null;
            }
            try {
                stringArray = zza().getResources().getStringArray(numValueOf.intValue());
                if (stringArray == null) {
                    return null;
                }
                return Arrays.asList(stringArray);
            } catch (Resources.NotFoundException e10) {
                dUI84().gA0EO().aXYSYCVY("Failed to load string array from metadata: resource not found", e10);
                return null;
            }
        }
        dUI84().gA0EO().eszJ2B0a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf == null) {
            return null;
        }
        stringArray = zza().getResources().getStringArray(numValueOf.intValue());
        if (stringArray == null) {
            return null;
        }
        return Arrays.asList(stringArray);
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    public final int eImdmIyv() {
        return (Rm1daV.eszJ2B0a() && eLbhX59K().egsKh(null, Qq2TyU2J.gGesuy64) && oZ7qYn().akPTh9t(231100000, true)) ? 35 : 0;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final long eTQUrp(String str, TeLT1 teLT1) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) teLT1.eszJ2B0a(null)).longValue();
        }
        String strEszJ2B0a = this.zDWsfFRp.eszJ2B0a(str, teLT1.aXYSYCVY());
        if (TextUtils.isEmpty(strEszJ2B0a)) {
            return ((Long) teLT1.eszJ2B0a(null)).longValue();
        }
        try {
            return ((Long) teLT1.eszJ2B0a(Long.valueOf(Long.parseLong(strEszJ2B0a)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) teLT1.eszJ2B0a(null)).longValue();
        }
    }

    public final boolean egsKh(String str, TeLT1 teLT1) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) teLT1.eszJ2B0a(null)).booleanValue();
        }
        String strEszJ2B0a = this.zDWsfFRp.eszJ2B0a(str, teLT1.aXYSYCVY());
        return TextUtils.isEmpty(strEszJ2B0a) ? ((Boolean) teLT1.eszJ2B0a(null)).booleanValue() : ((Boolean) teLT1.eszJ2B0a(Boolean.valueOf("1".equals(strEszJ2B0a)))).booleanValue();
    }

    public final boolean fk0tr(String str, TeLT1 teLT1) {
        return egsKh(str, teLT1);
    }

    public final Boolean gA0EO(String str) {
        f5zilcb.VVpVRy.dUI84(str);
        Bundle bundleN84TFkA9 = n84TFkA9();
        if (bundleN84TFkA9 == null) {
            dUI84().gA0EO().eszJ2B0a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleN84TFkA9.containsKey(str)) {
            return Boolean.valueOf(bundleN84TFkA9.getBoolean(str));
        }
        return null;
    }

    public final String gOqrBax() {
        return this.eLbhX59K;
    }

    public final String hOK23P5() {
        return eszJ2B0a("debug.firebase.analytics.app", "");
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    public final boolean jAM6dcNA(TeLT1 teLT1) {
        return egsKh(null, teLT1);
    }

    public final boolean jNLC3lHE() {
        Boolean boolGA0EO = gA0EO("google_analytics_automatic_screen_reporting_enabled");
        return boolGA0EO == null || boolGA0EO.booleanValue();
    }

    public final String jdF33N(String str, TeLT1 teLT1) {
        return TextUtils.isEmpty(str) ? (String) teLT1.eszJ2B0a(null) : (String) teLT1.eszJ2B0a(this.zDWsfFRp.eszJ2B0a(str, teLT1.aXYSYCVY()));
    }

    public final boolean kOOHmYh() {
        Boolean boolGA0EO = gA0EO("firebase_analytics_collection_deactivated");
        return boolGA0EO != null && boolGA0EO.booleanValue();
    }

    public final int mK94T(String str) {
        return sMxPLer(str, Qq2TyU2J.mTWLV);
    }

    public final int mTWLV(String str, boolean z10) {
        if (!WuqP1.eszJ2B0a() || !eLbhX59K().egsKh(null, Qq2TyU2J.rxiMtKDl)) {
            return 100;
        }
        if (z10) {
            return yxejkub(str, Qq2TyU2J.yiLiUsMh, 100, 500);
        }
        return 500;
    }

    public final void myMyVU(String str) {
        this.eLbhX59K = str;
    }

    public final Bundle n84TFkA9() {
        try {
            if (zza().getPackageManager() == null) {
                dUI84().gA0EO().eszJ2B0a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoELbhX59K = d3ujkzn.LNd998w.eszJ2B0a(zza()).eLbhX59K(zza().getPackageName(), 128);
            if (applicationInfoELbhX59K != null) {
                return applicationInfoELbhX59K.metaData;
            }
            dUI84().gA0EO().eszJ2B0a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            dUI84().gA0EO().aXYSYCVY("Failed to load metadata: Package name not found", e10);
            return null;
        }
    }

    public final U8IuGi0 nyeBEo(String str, boolean z10) {
        Object obj;
        f5zilcb.VVpVRy.dUI84(str);
        Bundle bundleN84TFkA9 = n84TFkA9();
        if (bundleN84TFkA9 == null) {
            dUI84().gA0EO().eszJ2B0a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleN84TFkA9.get(str);
        }
        if (obj == null) {
            return U8IuGi0.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return U8IuGi0.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return U8IuGi0.DENIED;
        }
        if (z10 && "eu_consent_policy".equals(obj)) {
            return U8IuGi0.POLICY;
        }
        dUI84().d3penA().aXYSYCVY("Invalid manifest metadata for", str);
        return U8IuGi0.UNINITIALIZED;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    public final boolean oyaOvpOs() {
        if (this.ivfTYNl == null) {
            synchronized (this) {
                try {
                    if (this.ivfTYNl == null) {
                        ApplicationInfo applicationInfo = zza().getApplicationInfo();
                        String strEszJ2B0a = an89d.Gyx10a.eszJ2B0a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            this.ivfTYNl = Boolean.valueOf(str != null && str.equals(strEszJ2B0a));
                        }
                        if (this.ivfTYNl == null) {
                            this.ivfTYNl = Boolean.TRUE;
                            dUI84().gA0EO().eszJ2B0a("My process not in the list of running processes");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.ivfTYNl.booleanValue();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    public final void rJCQt16(JQAVH jqavh) {
        this.zDWsfFRp = jqavh;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    public final boolean rtsRj() {
        if (this.aXYSYCVY == null) {
            Boolean boolGA0EO = gA0EO("app_measurement_lite");
            this.aXYSYCVY = boolGA0EO;
            if (boolGA0EO == null) {
                this.aXYSYCVY = Boolean.FALSE;
            }
        }
        return this.aXYSYCVY.booleanValue() || !this.eszJ2B0a.jAM6dcNA();
    }

    public final int sMxPLer(String str, TeLT1 teLT1) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) teLT1.eszJ2B0a(null)).intValue();
        }
        String strEszJ2B0a = this.zDWsfFRp.eszJ2B0a(str, teLT1.aXYSYCVY());
        if (TextUtils.isEmpty(strEszJ2B0a)) {
            return ((Integer) teLT1.eszJ2B0a(null)).intValue();
        }
        try {
            return ((Integer) teLT1.eszJ2B0a(Integer.valueOf(Integer.parseInt(strEszJ2B0a)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) teLT1.eszJ2B0a(null)).intValue();
        }
    }

    public final boolean sgXstV(String str) {
        return egsKh(str, Qq2TyU2J.ydGaB1bU);
    }

    public final double uTIfLNK0(String str, TeLT1 teLT1) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) teLT1.eszJ2B0a(null)).doubleValue();
        }
        String strEszJ2B0a = this.zDWsfFRp.eszJ2B0a(str, teLT1.aXYSYCVY());
        if (TextUtils.isEmpty(strEszJ2B0a)) {
            return ((Double) teLT1.eszJ2B0a(null)).doubleValue();
        }
        try {
            return ((Double) teLT1.eszJ2B0a(Double.valueOf(Double.parseDouble(strEszJ2B0a)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) teLT1.eszJ2B0a(null)).doubleValue();
        }
    }

    public final int uYRSwDm(String str) {
        return yxejkub(str, Qq2TyU2J.f4bPf, 500, 2000);
    }

    public final long wtGiK9b(String str) {
        return eTQUrp(str, Qq2TyU2J.aXYSYCVY);
    }

    public final boolean ydGaB1bU(String str) {
        return "1".equals(this.zDWsfFRp.eszJ2B0a(str, "gaia_collection_enabled"));
    }

    public final String yiLiUsMh() {
        return eszJ2B0a("debug.deferred.deeplink", "");
    }

    public final int yxejkub(String str, TeLT1 teLT1, int i10, int i11) {
        return Math.max(Math.min(sMxPLer(str, teLT1), i11), i10);
    }

    public final String z3luKc(String str) {
        return jdF33N(str, Qq2TyU2J.aNB31q);
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }
}
