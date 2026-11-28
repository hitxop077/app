package bcbyb2;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LQxb1W8 extends JyjRhy {
    public Activity dUI84;
    public volatile ZNtCTIY eLbhX59K;
    public ZNtCTIY ivfTYNl;
    public volatile boolean oZ7qYn;
    public final Map osx7Pl0E;
    public final Object q1ORKN;
    public boolean qLLw0g;
    public volatile ZNtCTIY rjljd6i;
    public volatile ZNtCTIY zDWsfFRp;
    public ZNtCTIY zPJpxWz;

    public LQxb1W8(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.q1ORKN = new Object();
        this.osx7Pl0E = new ConcurrentHashMap();
    }

    public static /* synthetic */ void egsKh(LQxb1W8 lQxb1W8, Bundle bundle, ZNtCTIY zNtCTIY, ZNtCTIY zNtCTIY2, long j10) {
        if (bundle != null) {
            bundle.remove("screen_name");
            bundle.remove(SprintAnalyticsParams.SCREEN_CLASS);
        }
        lQxb1W8.myMyVU(zNtCTIY, zNtCTIY2, j10, true, lQxb1W8.oZ7qYn().jdF33N(null, "screen_view", bundle, null, false));
    }

    public final void aNB31q(Activity activity) {
        synchronized (this.q1ORKN) {
            this.qLLw0g = false;
            this.oZ7qYn = true;
        }
        long jEszJ2B0a = zzb().eszJ2B0a();
        if (!eLbhX59K().jNLC3lHE()) {
            this.eLbhX59K = null;
            qLLw0g().nyeBEo(new H1bwTCnZ(this, jEszJ2B0a));
        } else {
            ZNtCTIY zNtCTIYM7KrVcu = m7KrVcu(activity);
            this.zDWsfFRp = this.eLbhX59K;
            this.eLbhX59K = null;
            qLLw0g().nyeBEo(new FKpFo(this, zNtCTIYM7KrVcu, jEszJ2B0a));
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    @Override // bcbyb2.JyjRhy
    public final boolean eImdmIyv() {
        return false;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final ZNtCTIY eTQUrp(boolean z10) {
        oyaOvpOs();
        q1ORKN();
        if (!z10) {
            return this.ivfTYNl;
        }
        ZNtCTIY zNtCTIY = this.ivfTYNl;
        return zNtCTIY != null ? zNtCTIY : this.zPJpxWz;
    }

    public final void fIz14cTt(Activity activity, Bundle bundle) {
        ZNtCTIY zNtCTIY;
        if (!eLbhX59K().jNLC3lHE() || bundle == null || (zNtCTIY = (ZNtCTIY) this.osx7Pl0E.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", zNtCTIY.eLbhX59K);
        bundle2.putString("name", zNtCTIY.eszJ2B0a);
        bundle2.putString("referrer_name", zNtCTIY.aXYSYCVY);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void fk0tr(Activity activity, String str, String str2) {
        if (!eLbhX59K().jNLC3lHE()) {
            dUI84().f4bPf().eszJ2B0a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        ZNtCTIY zNtCTIY = this.eLbhX59K;
        if (zNtCTIY == null) {
            dUI84().f4bPf().eszJ2B0a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (this.osx7Pl0E.get(activity) == null) {
            dUI84().f4bPf().eszJ2B0a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = nyeBEo(activity.getClass(), "Activity");
        }
        boolean zEquals = Objects.equals(zNtCTIY.aXYSYCVY, str2);
        boolean zEquals2 = Objects.equals(zNtCTIY.eszJ2B0a, str);
        if (zEquals && zEquals2) {
            dUI84().f4bPf().eszJ2B0a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > eLbhX59K().mTWLV(null, false))) {
            dUI84().f4bPf().aXYSYCVY("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > eLbhX59K().mTWLV(null, false))) {
            dUI84().f4bPf().aXYSYCVY("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        dUI84().ceTXybVl().eLbhX59K("Setting current screen to name, class", str == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str, str2);
        ZNtCTIY zNtCTIY2 = new ZNtCTIY(str, str2, oZ7qYn().h50zL1N());
        this.osx7Pl0E.put(activity, zNtCTIY2);
        gA0EO(activity, zNtCTIY2, true);
    }

    public final void gA0EO(Activity activity, ZNtCTIY zNtCTIY, boolean z10) {
        ZNtCTIY zNtCTIY2;
        ZNtCTIY zNtCTIY3 = this.eLbhX59K == null ? this.zDWsfFRp : this.eLbhX59K;
        if (zNtCTIY.aXYSYCVY == null) {
            zNtCTIY2 = new ZNtCTIY(zNtCTIY.eszJ2B0a, activity != null ? nyeBEo(activity.getClass(), "Activity") : null, zNtCTIY.eLbhX59K, zNtCTIY.ivfTYNl, zNtCTIY.osx7Pl0E);
        } else {
            zNtCTIY2 = zNtCTIY;
        }
        this.zDWsfFRp = this.eLbhX59K;
        this.eLbhX59K = zNtCTIY2;
        qLLw0g().nyeBEo(new N5qkh45(this, zNtCTIY2, zNtCTIY3, zzb().eszJ2B0a(), z10));
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Eu8HaRy jAM6dcNA() {
        return super.jAM6dcNA();
    }

    public final void jdF33N(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!eLbhX59K().jNLC3lHE() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.osx7Pl0E.put(activity, new ZNtCTIY(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final ZNtCTIY m7KrVcu(Activity activity) {
        f5zilcb.VVpVRy.uTIfLNK0(activity);
        ZNtCTIY zNtCTIY = (ZNtCTIY) this.osx7Pl0E.get(activity);
        if (zNtCTIY == null) {
            ZNtCTIY zNtCTIY2 = new ZNtCTIY(null, nyeBEo(activity.getClass(), "Activity"), oZ7qYn().h50zL1N());
            this.osx7Pl0E.put(activity, zNtCTIY2);
            zNtCTIY = zNtCTIY2;
        }
        return this.rjljd6i != null ? this.rjljd6i : zNtCTIY;
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ QFe8e mTWLV() {
        return super.mTWLV();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ad  */
    public final void myMyVU(ZNtCTIY zNtCTIY, ZNtCTIY zNtCTIY2, long j10, boolean z10, Bundle bundle) {
        long j11;
        q1ORKN();
        boolean z11 = false;
        boolean z12 = (zNtCTIY2 != null && zNtCTIY2.eLbhX59K == zNtCTIY.eLbhX59K && Objects.equals(zNtCTIY2.aXYSYCVY, zNtCTIY.aXYSYCVY) && Objects.equals(zNtCTIY2.eszJ2B0a, zNtCTIY.eszJ2B0a)) ? false : true;
        if (z10 && this.ivfTYNl != null) {
            z11 = true;
        }
        if (z12) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            UmEcNy.aNB31q(zNtCTIY, bundle2, true);
            if (zNtCTIY2 != null) {
                String str = zNtCTIY2.eszJ2B0a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = zNtCTIY2.aXYSYCVY;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", zNtCTIY2.eLbhX59K);
            }
            if (z11) {
                long jEszJ2B0a = rtsRj().osx7Pl0E.eszJ2B0a(j10);
                if (jEszJ2B0a > 0) {
                    oZ7qYn().f4bPf(bundle2, jEszJ2B0a);
                }
            }
            if (!eLbhX59K().jNLC3lHE()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = zNtCTIY.ivfTYNl ? CJRConstants.APP : "auto";
            long jCurrentTimeMillis = zzb().currentTimeMillis();
            if (zNtCTIY.ivfTYNl) {
                long j12 = zNtCTIY.osx7Pl0E;
                if (j12 != 0) {
                    j11 = j12;
                } else {
                    j11 = jCurrentTimeMillis;
                }
            } else {
                j11 = jCurrentTimeMillis;
            }
            mTWLV().htsFy(str3, "_vs", j11, bundle2);
        }
        if (z11) {
            sgXstV(this.ivfTYNl, true, j10);
        }
        this.ivfTYNl = zNtCTIY;
        if (zNtCTIY.ivfTYNl) {
            this.zPJpxWz = zNtCTIY;
        }
        jAM6dcNA().jdF33N(zNtCTIY);
    }

    public final String nyeBEo(Class cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return str;
        }
        String[] strArrSplit = canonicalName.split("\\.");
        String str2 = strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : "";
        return str2.length() > eLbhX59K().mTWLV(null, false) ? str2.substring(0, eLbhX59K().mTWLV(null, false)) : str2;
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

    public final void sVizei(Activity activity) {
        synchronized (this.q1ORKN) {
            this.qLLw0g = true;
            if (activity != this.dUI84) {
                synchronized (this.q1ORKN) {
                    this.dUI84 = activity;
                    this.oZ7qYn = false;
                }
                if (eLbhX59K().jNLC3lHE()) {
                    this.rjljd6i = null;
                    qLLw0g().nyeBEo(new XcQi3GR2(this));
                }
            }
        }
        if (!eLbhX59K().jNLC3lHE()) {
            this.eLbhX59K = this.rjljd6i;
            qLLw0g().nyeBEo(new QGXQfr23(this));
        } else {
            gA0EO(activity, m7KrVcu(activity), false);
            MY3jR mY3jRUTIfLNK0 = uTIfLNK0();
            mY3jRUTIfLNK0.qLLw0g().nyeBEo(new MHwrO(mY3jRUTIfLNK0, mY3jRUTIfLNK0.zzb().eszJ2B0a()));
        }
    }

    public final void sgXstV(ZNtCTIY zNtCTIY, boolean z10, long j10) {
        uTIfLNK0().oyaOvpOs(zzb().eszJ2B0a());
        if (!rtsRj().wtGiK9b(zNtCTIY != null && zNtCTIY.zDWsfFRp, z10, j10) || zNtCTIY == null) {
            return;
        }
        zNtCTIY.zDWsfFRp = false;
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ MY3jR uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ JYfojWs uYRSwDm() {
        return super.uYRSwDm();
    }

    public final void wtGiK9b(Activity activity) {
        synchronized (this.q1ORKN) {
            try {
                if (activity == this.dUI84) {
                    this.dUI84 = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (eLbhX59K().jNLC3lHE()) {
            this.osx7Pl0E.remove(activity);
        }
    }

    public final ZNtCTIY ydGaB1bU() {
        return this.eLbhX59K;
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Acgsei yxejkub() {
        return super.yxejkub();
    }

    public final void z3luKc(Bundle bundle, long j10) {
        String str;
        synchronized (this.q1ORKN) {
            try {
                if (!this.qLLw0g) {
                    dUI84().f4bPf().eszJ2B0a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String strNyeBEo = null;
                if (bundle != null) {
                    String string = bundle.getString("screen_name");
                    if (string != null && (string.length() <= 0 || string.length() > eLbhX59K().mTWLV(null, false))) {
                        dUI84().f4bPf().aXYSYCVY("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                        return;
                    }
                    String string2 = bundle.getString(SprintAnalyticsParams.SCREEN_CLASS);
                    if (string2 != null && (string2.length() <= 0 || string2.length() > eLbhX59K().mTWLV(null, false))) {
                        dUI84().f4bPf().aXYSYCVY("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                        return;
                    } else {
                        strNyeBEo = string2;
                        str = string;
                    }
                } else {
                    str = null;
                }
                if (strNyeBEo == null) {
                    Activity activity = this.dUI84;
                    strNyeBEo = activity != null ? nyeBEo(activity.getClass(), "Activity") : "Activity";
                }
                String str2 = strNyeBEo;
                ZNtCTIY zNtCTIY = this.eLbhX59K;
                if (this.oZ7qYn && zNtCTIY != null) {
                    this.oZ7qYn = false;
                    boolean zEquals = Objects.equals(zNtCTIY.aXYSYCVY, str2);
                    boolean zEquals2 = Objects.equals(zNtCTIY.eszJ2B0a, str);
                    if (zEquals && zEquals2) {
                        dUI84().f4bPf().eszJ2B0a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                dUI84().ceTXybVl().eLbhX59K("Logging screen view with name, class", str == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str, str2 == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str2);
                ZNtCTIY zNtCTIY2 = this.eLbhX59K == null ? this.zDWsfFRp : this.eLbhX59K;
                ZNtCTIY zNtCTIY3 = new ZNtCTIY(str, str2, oZ7qYn().h50zL1N(), true, j10);
                this.eLbhX59K = zNtCTIY3;
                this.zDWsfFRp = zNtCTIY2;
                this.rjljd6i = zNtCTIY3;
                qLLw0g().nyeBEo(new M9pTPo(this, bundle, zNtCTIY3, zNtCTIY2, zzb().eszJ2B0a()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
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
