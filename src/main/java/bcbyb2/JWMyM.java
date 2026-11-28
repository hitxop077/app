package bcbyb2;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JWMyM extends IoNC2g6m {
    public static final Pair nyeBEo = new Pair("", 0L);
    public EqoNERY bsO5Vo;
    public final MF0hzK c1pvtY;
    public final PmBelf dUI84;
    public final MF0hzK eImdmIyv;
    public SharedPreferences eLbhX59K;
    public final Y1YjOjK6 eTQUrp;
    public SharedPreferences ivfTYNl;
    public final PmBelf jAM6dcNA;
    public final PmBelf mK94T;
    public final Y1YjOjK6 mTWLV;
    public EqoNERY n84TFkA9;
    public final PmBelf oZ7qYn;
    public Ln4GY osx7Pl0E;
    public boolean oyaOvpOs;
    public long q1ORKN;
    public boolean qLLw0g;
    public final EqoNERY rJCQt16;
    public final MF0hzK rjljd6i;
    public final PmBelf rtsRj;
    public PmBelf sMxPLer;
    public final PmBelf uTIfLNK0;
    public final EqoNERY uYRSwDm;
    public final MF0hzK yxejkub;
    public Object zDWsfFRp;
    public String zPJpxWz;

    public JWMyM(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.zDWsfFRp = new Object();
        this.uTIfLNK0 = new PmBelf(this, "session_timeout", 1800000L);
        this.uYRSwDm = new EqoNERY(this, "start_new_session", true);
        this.jAM6dcNA = new PmBelf(this, "last_pause_time", 0L);
        this.rtsRj = new PmBelf(this, p497q7.SFMiYa.SESSION_ID, 0L);
        this.yxejkub = new MF0hzK(this, "non_personalized_ads", null);
        this.mTWLV = new Y1YjOjK6(this, "last_received_uri_timestamps_by_source", null);
        this.rJCQt16 = new EqoNERY(this, "allow_remote_dynamite", false);
        this.dUI84 = new PmBelf(this, "first_open_time", 0L);
        this.oZ7qYn = new PmBelf(this, "app_install_time", 0L);
        this.rjljd6i = new MF0hzK(this, "app_instance_id", null);
        this.n84TFkA9 = new EqoNERY(this, "app_backgrounded", false);
        this.bsO5Vo = new EqoNERY(this, "deep_link_retrieval_complete", false);
        this.sMxPLer = new PmBelf(this, "deep_link_retrieval_attempts", 0L);
        this.c1pvtY = new MF0hzK(this, "firebase_feature_rollouts", null);
        this.eImdmIyv = new MF0hzK(this, "deferred_attribution_cache", null);
        this.mK94T = new PmBelf(this, "deferred_attribution_cache_timestamp", 0L);
        this.eTQUrp = new Y1YjOjK6(this, "default_event_parameters", null);
    }

    public final String aNB31q() {
        q1ORKN();
        String string = egsKh().getString("previous_os_version", null);
        zDWsfFRp().uYRSwDm();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor editorEdit = egsKh().edit();
            editorEdit.putString("previous_os_version", str);
            editorEdit.apply();
        }
        return string;
    }

    public final void bsO5Vo(boolean z10) {
        q1ORKN();
        SharedPreferences.Editor editorEdit = egsKh().edit();
        editorEdit.putBoolean("use_service", z10);
        editorEdit.apply();
    }

    public final boolean c1pvtY(long j10) {
        return j10 - this.uTIfLNK0.eszJ2B0a() > this.jAM6dcNA.eszJ2B0a();
    }

    public final SparseArray ceTXybVl() {
        Bundle bundleEszJ2B0a = this.mTWLV.eszJ2B0a();
        if (bundleEszJ2B0a == null) {
            return new SparseArray();
        }
        int[] intArray = bundleEszJ2B0a.getIntArray("uriSources");
        long[] longArray = bundleEszJ2B0a.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            dUI84().gA0EO().eszJ2B0a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i10 = 0; i10 < intArray.length; i10++) {
            sparseArray.put(intArray[i10], Long.valueOf(longArray[i10]));
        }
        return sparseArray;
    }

    public final LksRT6 d3penA() {
        q1ORKN();
        return LksRT6.zDWsfFRp(egsKh().getString("dma_consent_settings", null));
    }

    public final boolean eImdmIyv(LksRT6 lksRT6) {
        q1ORKN();
        if (!MoZI6DVe.q1ORKN(lksRT6.eszJ2B0a(), d3penA().eszJ2B0a())) {
            return false;
        }
        SharedPreferences.Editor editorEdit = egsKh().edit();
        editorEdit.putString("dma_consent_settings", lksRT6.zPJpxWz());
        editorEdit.apply();
        return true;
    }

    public final boolean eTQUrp(JM2ea8B jM2ea8B) {
        q1ORKN();
        String string = egsKh().getString("stored_tcf_param", "");
        String strDUI84 = jM2ea8B.dUI84();
        if (strDUI84.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = egsKh().edit();
        editorEdit.putString("stored_tcf_param", strDUI84);
        editorEdit.apply();
        return true;
    }

    public final SharedPreferences egsKh() {
        q1ORKN();
        uYRSwDm();
        f5zilcb.VVpVRy.uTIfLNK0(this.eLbhX59K);
        return this.eLbhX59K;
    }

    public final MoZI6DVe f4bPf() {
        q1ORKN();
        return MoZI6DVe.rjljd6i(egsKh().getString("consent_settings", "G1"), egsKh().getInt("consent_source", 100));
    }

    public final String fIz14cTt() {
        q1ORKN();
        return egsKh().getString("admob_app_id", null);
    }

    public final SharedPreferences fk0tr() {
        q1ORKN();
        uYRSwDm();
        if (this.ivfTYNl == null) {
            synchronized (this.zDWsfFRp) {
                try {
                    if (this.ivfTYNl == null) {
                        String str = zza().getPackageName() + "_preferences";
                        dUI84().ceTXybVl().aXYSYCVY("Default prefs file", str);
                        this.ivfTYNl = zza().getSharedPreferences(str, 0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.ivfTYNl;
    }

    public final void gA0EO(boolean z10) {
        q1ORKN();
        dUI84().ceTXybVl().aXYSYCVY("App measurement setting deferred collection", Boolean.valueOf(z10));
        SharedPreferences.Editor editorEdit = egsKh().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z10);
        editorEdit.apply();
    }

    @Override // bcbyb2.IoNC2g6m
    public final boolean jAM6dcNA() {
        return true;
    }

    public final void jdF33N(String str) {
        q1ORKN();
        SharedPreferences.Editor editorEdit = egsKh().edit();
        editorEdit.putString("admob_app_id", str);
        editorEdit.apply();
    }

    public final void m7KrVcu() {
        q1ORKN();
        Boolean boolYdGaB1bU = ydGaB1bU();
        SharedPreferences.Editor editorEdit = egsKh().edit();
        editorEdit.clear();
        editorEdit.apply();
        if (boolYdGaB1bU != null) {
            n84TFkA9(boolYdGaB1bU);
        }
    }

    public final boolean mK94T(MoZI6DVe moZI6DVe) {
        q1ORKN();
        int iAXYSYCVY = moZI6DVe.aXYSYCVY();
        if (!sMxPLer(iAXYSYCVY)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = egsKh().edit();
        editorEdit.putString("consent_settings", moZI6DVe.mK94T());
        editorEdit.putInt("consent_source", iAXYSYCVY);
        editorEdit.apply();
        return true;
    }

    public final Boolean myMyVU() {
        q1ORKN();
        if (egsKh().contains("use_service")) {
            return Boolean.valueOf(egsKh().getBoolean("use_service", false));
        }
        return null;
    }

    public final void n84TFkA9(Boolean bool) {
        q1ORKN();
        SharedPreferences.Editor editorEdit = egsKh().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    public final boolean nyeBEo() {
        SharedPreferences sharedPreferences = this.eLbhX59K;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    public final void oyaOvpOs(SparseArray sparseArray) {
        if (sparseArray == null) {
            this.mTWLV.aXYSYCVY(null);
            return;
        }
        int[] iArr = new int[sparseArray.size()];
        long[] jArr = new long[sparseArray.size()];
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            iArr[i10] = sparseArray.keyAt(i10);
            jArr[i10] = ((Long) sparseArray.valueAt(i10)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        this.mTWLV.aXYSYCVY(bundle);
    }

    public final Pair rtsRj(String str) {
        q1ORKN();
        if (!f4bPf().uTIfLNK0(MoZI6DVe.MY3jR.AD_STORAGE)) {
            return new Pair("", Boolean.FALSE);
        }
        long jEszJ2B0a = zzb().eszJ2B0a();
        if (this.zPJpxWz != null && jEszJ2B0a < this.q1ORKN) {
            return new Pair(this.zPJpxWz, Boolean.valueOf(this.qLLw0g));
        }
        this.q1ORKN = jEszJ2B0a + eLbhX59K().wtGiK9b(str);
        AdvertisingIdClient.aXYSYCVY(true);
        try {
            AdvertisingIdClient.MY3jR mY3jREszJ2B0a = AdvertisingIdClient.eszJ2B0a(zza());
            this.zPJpxWz = "";
            String strEszJ2B0a = mY3jREszJ2B0a.eszJ2B0a();
            if (strEszJ2B0a != null) {
                this.zPJpxWz = strEszJ2B0a;
            }
            this.qLLw0g = mY3jREszJ2B0a.aXYSYCVY();
        } catch (Exception e10) {
            dUI84().jdF33N().aXYSYCVY("Unable to get advertising id", e10);
            this.zPJpxWz = "";
        }
        AdvertisingIdClient.aXYSYCVY(false);
        return new Pair(this.zPJpxWz, Boolean.valueOf(this.qLLw0g));
    }

    public final boolean sMxPLer(int i10) {
        return MoZI6DVe.q1ORKN(i10, egsKh().getInt("consent_source", 100));
    }

    public final String sVizei() {
        q1ORKN();
        return egsKh().getString("gmp_app_id", null);
    }

    public final Boolean sgXstV() {
        q1ORKN();
        if (egsKh().contains("measurement_enabled_from_api")) {
            return Boolean.valueOf(egsKh().getBoolean("measurement_enabled_from_api", true));
        }
        return null;
    }

    @Override // bcbyb2.IoNC2g6m
    public final void uTIfLNK0() {
        SharedPreferences sharedPreferences = zza().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.eLbhX59K = sharedPreferences;
        boolean z10 = sharedPreferences.getBoolean("has_been_opened", false);
        this.oyaOvpOs = z10;
        if (!z10) {
            SharedPreferences.Editor editorEdit = this.eLbhX59K.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.osx7Pl0E = new Ln4GY(this, "health_monitor", Math.max(0L, ((Long) Qq2TyU2J.zDWsfFRp.eszJ2B0a(null)).longValue()));
    }

    public final void wtGiK9b(Boolean bool) {
        q1ORKN();
        SharedPreferences.Editor editorEdit = egsKh().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled_from_api");
        }
        editorEdit.apply();
    }

    public final Boolean ydGaB1bU() {
        q1ORKN();
        if (egsKh().contains("measurement_enabled")) {
            return Boolean.valueOf(egsKh().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    public final void z3luKc(String str) {
        q1ORKN();
        SharedPreferences.Editor editorEdit = egsKh().edit();
        editorEdit.putString("gmp_app_id", str);
        editorEdit.apply();
    }
}
