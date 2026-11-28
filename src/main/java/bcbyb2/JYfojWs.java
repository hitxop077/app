package bcbyb2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.Cg0uuc;
import com.google.android.gms.internal.measurement.LIN30P;
import com.google.android.gms.internal.measurement.OTXTuV;
import com.google.android.gms.internal.measurement.TcuEr;
import com.google.android.gms.measurement.internal.zzp;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JYfojWs extends JyjRhy {
    public long dUI84;
    public String eLbhX59K;
    public int ivfTYNl;
    public String mTWLV;
    public long oZ7qYn;
    public String osx7Pl0E;
    public String q1ORKN;
    public int qLLw0g;
    public List rjljd6i;
    public String uTIfLNK0;
    public String uYRSwDm;
    public long yxejkub;
    public String zDWsfFRp;
    public String zPJpxWz;

    public JYfojWs(RwTuuqnz rwTuuqnz, long j10) {
        super(rwTuuqnz);
        this.yxejkub = 0L;
        this.mTWLV = null;
        this.oZ7qYn = j10;
    }

    private final String egsKh() {
        if (Cg0uuc.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.pGHyP)) {
            dUI84().ceTXybVl().eszJ2B0a("Disabled IID for tests.");
            return null;
        }
        try {
            Class<?> clsLoadClass = zza().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
            if (clsLoadClass == null) {
                return null;
            }
            try {
                Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, zza());
                if (objInvoke == null) {
                    return null;
                }
                try {
                    return (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                } catch (Exception unused) {
                    dUI84().f4bPf().eszJ2B0a("Failed to retrieve Firebase Instance Id");
                    return null;
                }
            } catch (Exception unused2) {
                dUI84().myMyVU().eszJ2B0a("Failed to obtain Firebase Analytics instance");
                return null;
            }
        } catch (ClassNotFoundException unused3) {
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final boolean ceTXybVl(String str) {
        String str2 = this.mTWLV;
        boolean z10 = (str2 == null || str2.equals(str)) ? false : true;
        this.mTWLV = str;
        return z10;
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    @Override // bcbyb2.JyjRhy
    public final boolean eImdmIyv() {
        return true;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final int eTQUrp() {
        oyaOvpOs();
        return this.qLLw0g;
    }

    public final List fk0tr() {
        return this.rjljd6i;
    }

    public final String gA0EO() {
        q1ORKN();
        oyaOvpOs();
        f5zilcb.VVpVRy.uTIfLNK0(this.q1ORKN);
        return this.q1ORKN;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Eu8HaRy jAM6dcNA() {
        return super.jAM6dcNA();
    }

    public final String jdF33N() {
        oyaOvpOs();
        f5zilcb.VVpVRy.uTIfLNK0(this.eLbhX59K);
        return this.eLbhX59K;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x016b  */
    /* JADX WARN: Code duplicated, block: B:47:0x016d  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x0201  */
    public final zzp mK94T(String str) {
        String str2;
        String str3;
        Boolean boolGA0EO;
        boolean zBooleanValue;
        int iPIeOLUO0;
        String strELbhX59K;
        q1ORKN();
        String strJdF33N = jdF33N();
        String strGA0EO = gA0EO();
        oyaOvpOs();
        String str4 = this.zDWsfFRp;
        long jNyeBEo = nyeBEo();
        oyaOvpOs();
        f5zilcb.VVpVRy.uTIfLNK0(this.osx7Pl0E);
        String str5 = this.osx7Pl0E;
        oyaOvpOs();
        q1ORKN();
        if (this.dUI84 == 0) {
            this.dUI84 = this.eszJ2B0a.d3penA().c1pvtY(zza(), zza().getPackageName());
        }
        long j10 = this.dUI84;
        boolean zUYRSwDm = this.eszJ2B0a.uYRSwDm();
        boolean z10 = !osx7Pl0E().oyaOvpOs;
        q1ORKN();
        String str6 = null;
        String strEgsKh = !this.eszJ2B0a.uYRSwDm() ? null : egsKh();
        long jPfHToxF = 0;
        RwTuuqnz rwTuuqnz = this.eszJ2B0a;
        String str7 = strEgsKh;
        long jEszJ2B0a = rwTuuqnz.jdF33N().dUI84.eszJ2B0a();
        long jMin = jEszJ2B0a == 0 ? rwTuuqnz.egsKh : Math.min(rwTuuqnz.egsKh, jEszJ2B0a);
        int iETQUrp = eTQUrp();
        boolean zBzHsCEa = eLbhX59K().bzHsCEa();
        JWMyM jWMyMOsx7Pl0E = osx7Pl0E();
        jWMyMOsx7Pl0E.q1ORKN();
        boolean z11 = jWMyMOsx7Pl0E.egsKh().getBoolean("deferred_analytics_collection", false);
        String strWtGiK9b = wtGiK9b();
        Boolean boolGA0EO2 = eLbhX59K().gA0EO("google_analytics_default_allow_ad_personalization_signals");
        Boolean boolValueOf = boolGA0EO2 == null ? null : Boolean.valueOf(!boolGA0EO2.booleanValue());
        long j11 = this.oZ7qYn;
        List list = this.rjljd6i;
        String strMK94T = osx7Pl0E().f4bPf().mK94T();
        if (this.zPJpxWz == null) {
            this.zPJpxWz = oZ7qYn().sxIF4R1();
        }
        String str8 = this.zPJpxWz;
        if (TcuEr.eszJ2B0a()) {
            str2 = str8;
            str3 = strMK94T;
            if (!eLbhX59K().jAM6dcNA(Qq2TyU2J.wzitIAJ8) || osx7Pl0E().f4bPf().uTIfLNK0(MoZI6DVe.MY3jR.ANALYTICS_STORAGE)) {
            }
            boolGA0EO = eLbhX59K().gA0EO("google_analytics_sgtm_upload_enabled");
            if (boolGA0EO == null) {
                zBooleanValue = false;
            } else {
                zBooleanValue = boolGA0EO.booleanValue();
            }
            long jCNOKsX = oZ7qYn().cNOKsX(jdF33N());
            int iAXYSYCVY = osx7Pl0E().f4bPf().aXYSYCVY();
            String strZPJpxWz = osx7Pl0E().d3penA().zPJpxWz();
            if (LIN30P.eszJ2B0a() || !eLbhX59K().jAM6dcNA(Qq2TyU2J.pfHToxF)) {
                iPIeOLUO0 = 0;
            } else {
                oZ7qYn();
                iPIeOLUO0 = UmEcNy.pIeOLUO0();
            }
            if (LIN30P.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.pfHToxF)) {
                jPfHToxF = oZ7qYn().pfHToxF();
            }
            long j12 = jPfHToxF;
            String strGOqrBax = eLbhX59K().gOqrBax();
            if (OTXTuV.eszJ2B0a() || !eLbhX59K().jAM6dcNA(Qq2TyU2J.pjLCAo)) {
                strELbhX59K = "";
            } else {
                strELbhX59K = new ANa7XE(eLbhX59K().nyeBEo("google_analytics_default_allow_ad_personalization_signals", true)).eLbhX59K();
            }
            return new zzp(strJdF33N, strGA0EO, str4, jNyeBEo, str5, 102001L, j10, str, zUYRSwDm, z10, str7, 0L, jMin, iETQUrp, zBzHsCEa, z11, strWtGiK9b, boolValueOf, j11, list, (String) null, str3, str2, str6, zBooleanValue, jCNOKsX, iAXYSYCVY, strZPJpxWz, iPIeOLUO0, j12, strGOqrBax, strELbhX59K);
        }
        str2 = str8;
        str3 = strMK94T;
        q1ORKN();
        if (this.yxejkub != 0) {
            long jCurrentTimeMillis = zzb().currentTimeMillis() - this.yxejkub;
            if (this.uYRSwDm != null && jCurrentTimeMillis > BonusExtensionDefaults.MILLIS_PER_DAY && this.mTWLV == null) {
                z3luKc();
            }
        }
        if (this.uYRSwDm == null) {
            z3luKc();
        }
        str6 = this.uYRSwDm;
        boolGA0EO = eLbhX59K().gA0EO("google_analytics_sgtm_upload_enabled");
        if (boolGA0EO == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = boolGA0EO.booleanValue();
        }
        long jCNOKsX2 = oZ7qYn().cNOKsX(jdF33N());
        int iAXYSYCVY2 = osx7Pl0E().f4bPf().aXYSYCVY();
        String strZPJpxWz2 = osx7Pl0E().d3penA().zPJpxWz();
        if (LIN30P.eszJ2B0a()) {
            iPIeOLUO0 = 0;
        } else {
            iPIeOLUO0 = 0;
        }
        if (LIN30P.eszJ2B0a()) {
            jPfHToxF = oZ7qYn().pfHToxF();
        }
        long j13 = jPfHToxF;
        String strGOqrBax2 = eLbhX59K().gOqrBax();
        if (OTXTuV.eszJ2B0a()) {
            strELbhX59K = "";
        } else {
            strELbhX59K = "";
        }
        return new zzp(strJdF33N, strGA0EO, str4, jNyeBEo, str5, 102001L, j10, str, zUYRSwDm, z10, str7, 0L, jMin, iETQUrp, zBzHsCEa, z11, strWtGiK9b, boolValueOf, j11, list, (String) null, str3, str2, str6, zBooleanValue, jCNOKsX2, iAXYSYCVY2, strZPJpxWz2, iPIeOLUO0, j13, strGOqrBax2, strELbhX59K);
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ QFe8e mTWLV() {
        return super.mTWLV();
    }

    public final int nyeBEo() {
        oyaOvpOs();
        return this.ivfTYNl;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ LQxb1W8 rJCQt16() {
        return super.rJCQt16();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ IeaDhWyT rtsRj() {
        return super.rtsRj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bcbyb2.JyjRhy
    public final void sMxPLer() {
        String str;
        String packageName = zza().getPackageName();
        PackageManager packageManager = zza().getPackageManager();
        String str2 = "";
        String installerPackageName = SDKConstants.UNKNOWN;
        String str3 = SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
        int i10 = Integer.MIN_VALUE;
        if (packageManager == null) {
            dUI84().gA0EO().aXYSYCVY("PackageManager is null, app identity information might be inaccurate. appId", O4dWSEah.oyaOvpOs(packageName));
        } else {
            try {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                dUI84().gA0EO().aXYSYCVY("Error retrieving app installer package name. appId", O4dWSEah.oyaOvpOs(packageName));
            }
            if (installerPackageName == null) {
                installerPackageName = "manual_install";
            } else if (SFConstants.COM_ANDROID_VENDING.equals(installerPackageName)) {
                installerPackageName = "";
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(zza().getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    String string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
                    try {
                        str3 = packageInfo.versionName;
                        i10 = packageInfo.versionCode;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        str = str3;
                        str3 = string;
                        dUI84().gA0EO().eLbhX59K("Error retrieving package info. appId, appName", O4dWSEah.oyaOvpOs(packageName), str3);
                        str3 = str;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                str = SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
            }
        }
        this.eLbhX59K = packageName;
        this.osx7Pl0E = installerPackageName;
        this.zDWsfFRp = str3;
        this.ivfTYNl = i10;
        this.dUI84 = 0L;
        byte b10 = !TextUtils.isEmpty(this.eszJ2B0a.f4bPf()) && "am".equals(this.eszJ2B0a.myMyVU());
        int iBsO5Vo = this.eszJ2B0a.bsO5Vo();
        switch (iBsO5Vo) {
            case 0:
                dUI84().ceTXybVl().eszJ2B0a("App measurement collection enabled");
                break;
            case 1:
                dUI84().egsKh().eszJ2B0a("App measurement deactivated via the manifest");
                break;
            case 2:
                dUI84().ceTXybVl().eszJ2B0a("App measurement deactivated via the init parameters");
                break;
            case 3:
                dUI84().egsKh().eszJ2B0a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                dUI84().egsKh().eszJ2B0a("App measurement disabled via the manifest");
                break;
            case 5:
                dUI84().ceTXybVl().eszJ2B0a("App measurement disabled via the init parameters");
                break;
            case 6:
                dUI84().f4bPf().eszJ2B0a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                dUI84().egsKh().eszJ2B0a("App measurement disabled via the global data collection setting");
                break;
            case 8:
                dUI84().egsKh().eszJ2B0a("App measurement disabled due to denied storage consent");
                break;
            default:
                dUI84().egsKh().eszJ2B0a("App measurement disabled");
                dUI84().z3luKc().eszJ2B0a("Invalid scion state in identity");
                break;
        }
        boolean z10 = iBsO5Vo == 0;
        this.q1ORKN = "";
        this.uTIfLNK0 = "";
        if (b10 != false) {
            this.uTIfLNK0 = this.eszJ2B0a.f4bPf();
        }
        try {
            String strAXYSYCVY = new YcfoFJkg(zza(), this.eszJ2B0a.ydGaB1bU()).aXYSYCVY("google_app_id");
            if (!TextUtils.isEmpty(strAXYSYCVY)) {
                str2 = strAXYSYCVY;
            }
            this.q1ORKN = str2;
            if (!TextUtils.isEmpty(strAXYSYCVY)) {
                this.uTIfLNK0 = new YcfoFJkg(zza(), this.eszJ2B0a.ydGaB1bU()).aXYSYCVY("admob_app_id");
            }
            if (z10) {
                dUI84().ceTXybVl().eLbhX59K("App measurement enabled for app package, google app id", this.eLbhX59K, TextUtils.isEmpty(this.q1ORKN) ? this.uTIfLNK0 : this.q1ORKN);
            }
        } catch (IllegalStateException e10) {
            dUI84().gA0EO().eLbhX59K("Fetching Google App Id failed with exception. appId", O4dWSEah.oyaOvpOs(packageName), e10);
        }
        this.rjljd6i = null;
        List listD3penA = eLbhX59K().d3penA("analytics.safelisted_events");
        if (listD3penA == null) {
            this.rjljd6i = listD3penA;
        } else if (listD3penA.isEmpty()) {
            dUI84().f4bPf().eszJ2B0a("Safelisted event list is empty. Ignoring");
        } else {
            Iterator it2 = listD3penA.iterator();
            do {
                if (!it2.hasNext()) {
                    this.rjljd6i = listD3penA;
                }
            } while (oZ7qYn().asrpyB("safelisted event", (String) it2.next()));
        }
        if (packageManager != null) {
            this.qLLw0g = d3ujkzn.MY3jR.eszJ2B0a(zza()) ? 1 : 0;
        } else {
            this.qLLw0g = 0;
        }
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ MY3jR uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ JYfojWs uYRSwDm() {
        return super.uYRSwDm();
    }

    public final String wtGiK9b() {
        oyaOvpOs();
        return this.uTIfLNK0;
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Acgsei yxejkub() {
        return super.yxejkub();
    }

    public final void z3luKc() {
        String str;
        q1ORKN();
        if (osx7Pl0E().f4bPf().uTIfLNK0(MoZI6DVe.MY3jR.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            oZ7qYn().elpzZmY().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            dUI84().jdF33N().eszJ2B0a("Analytics Storage consent is not granted");
            str = null;
        }
        dUI84().jdF33N().eszJ2B0a(String.format("Resetting session stitching token to %s", str == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : "not null"));
        this.uYRSwDm = str;
        this.yxejkub = zzb().currentTimeMillis();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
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
