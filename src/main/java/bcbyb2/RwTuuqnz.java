package bcbyb2;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.DGVjZrdA;
import com.google.android.gms.internal.measurement.LIN30P;
import com.google.android.gms.internal.measurement.OTXTuV;
import com.google.android.gms.internal.measurement.zzdt;
import com.google.android.gms.measurement.internal.zzak;
import com.google.android.gms.measurement.internal.zzr;
import java.net.URL;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RwTuuqnz implements QZbqw9bE {
    public static volatile RwTuuqnz ceTXybVl;
    public final String aXYSYCVY;
    public PGzD6265 bsO5Vo;
    public final GU39Hcg dUI84;
    public Boolean eImdmIyv;
    public final String eLbhX59K;
    public volatile Boolean eTQUrp;
    public final long egsKh;
    public final Context eszJ2B0a;
    public int fk0tr;
    public int gA0EO;
    public final boolean ivfTYNl;
    public final RZwu3 jAM6dcNA;
    public volatile boolean jdF33N;
    public long mK94T;
    public final QFe8e mTWLV;
    public Eu8HaRy n84TFkA9;
    public Boolean nyeBEo;
    public final JWMyM oZ7qYn;
    public final LNd998w osx7Pl0E;
    public Acgsei oyaOvpOs;
    public final UmEcNy q1ORKN;
    public final IeaDhWyT qLLw0g;
    public final MY3jR rJCQt16;
    public final O4dWSEah rjljd6i;
    public final String rtsRj;
    public JYfojWs sMxPLer;
    public final Xz7dCg uTIfLNK0;
    public final an89d.XbU7b uYRSwDm;
    public Boolean wtGiK9b;
    public final LQxb1W8 yxejkub;
    public final String zDWsfFRp;
    public final DbVfpSJ zPJpxWz;
    public boolean c1pvtY = false;
    public AtomicInteger z3luKc = new AtomicInteger(0);

    public RwTuuqnz(TjMcvU tjMcvU) {
        Bundle bundle;
        boolean z10 = false;
        f5zilcb.VVpVRy.uTIfLNK0(tjMcvU);
        LNd998w lNd998w = new LNd998w(tjMcvU.eszJ2B0a);
        this.osx7Pl0E = lNd998w;
        XyHtCm.eszJ2B0a = lNd998w;
        Context context = tjMcvU.eszJ2B0a;
        this.eszJ2B0a = context;
        this.aXYSYCVY = tjMcvU.aXYSYCVY;
        this.eLbhX59K = tjMcvU.eLbhX59K;
        this.zDWsfFRp = tjMcvU.zDWsfFRp;
        this.ivfTYNl = tjMcvU.oZ7qYn;
        this.eTQUrp = tjMcvU.ivfTYNl;
        this.rtsRj = tjMcvU.zPJpxWz;
        this.jdF33N = true;
        zzdt zzdtVar = tjMcvU.dUI84;
        if (zzdtVar != null && (bundle = zzdtVar.vskcqLTQ) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.nyeBEo = (Boolean) obj;
            }
            Object obj2 = zzdtVar.vskcqLTQ.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.wtGiK9b = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.QFe8e.q1ORKN(context);
        an89d.XbU7b xbU7bELbhX59K = an89d.HicDZW.eLbhX59K();
        this.uYRSwDm = xbU7bELbhX59K;
        Long l10 = tjMcvU.rjljd6i;
        this.egsKh = l10 != null ? l10.longValue() : xbU7bELbhX59K.currentTimeMillis();
        this.dUI84 = new GU39Hcg(this);
        JWMyM jWMyM = new JWMyM(this);
        jWMyM.yxejkub();
        this.oZ7qYn = jWMyM;
        O4dWSEah o4dWSEah = new O4dWSEah(this);
        o4dWSEah.yxejkub();
        this.rjljd6i = o4dWSEah;
        UmEcNy umEcNy = new UmEcNy(this);
        umEcNy.yxejkub();
        this.q1ORKN = umEcNy;
        this.uTIfLNK0 = new Xz7dCg(new Z0E0Z(tjMcvU, this));
        this.rJCQt16 = new MY3jR(this);
        LQxb1W8 lQxb1W8 = new LQxb1W8(this);
        lQxb1W8.n84TFkA9();
        this.yxejkub = lQxb1W8;
        QFe8e qFe8e = new QFe8e(this);
        qFe8e.n84TFkA9();
        this.mTWLV = qFe8e;
        IeaDhWyT ieaDhWyT = new IeaDhWyT(this);
        ieaDhWyT.n84TFkA9();
        this.qLLw0g = ieaDhWyT;
        RZwu3 rZwu3 = new RZwu3(this);
        rZwu3.yxejkub();
        this.jAM6dcNA = rZwu3;
        DbVfpSJ dbVfpSJ = new DbVfpSJ(this);
        dbVfpSJ.yxejkub();
        this.zPJpxWz = dbVfpSJ;
        zzdt zzdtVar2 = tjMcvU.dUI84;
        if (zzdtVar2 != null && zzdtVar2.vo5p9AUA != 0) {
            z10 = true;
        }
        boolean z11 = !z10;
        if (context.getApplicationContext() instanceof Application) {
            fk0tr().hFmLjv(z11);
        } else {
            dUI84().d3penA().eszJ2B0a("Application context is not an Application");
        }
        dbVfpSJ.nyeBEo(new IulfvIP(this, tjMcvU));
    }

    public static void eLbhX59K(JyjRhy jyjRhy) {
        if (jyjRhy == null) {
            throw new IllegalStateException("Component not created");
        }
        if (jyjRhy.c1pvtY()) {
            return;
        }
        throw new IllegalStateException("Component not initialized: " + String.valueOf(jyjRhy.getClass()));
    }

    public static RwTuuqnz eszJ2B0a(Context context, zzdt zzdtVar, Long l10) {
        Bundle bundle;
        if (zzdtVar != null && (zzdtVar.xINpNt2d == null || zzdtVar.fdmP9GD == null)) {
            zzdtVar = new zzdt(zzdtVar.njNibPNp, zzdtVar.vo5p9AUA, zzdtVar.gmzPK, zzdtVar.zYD7SXW6, null, null, zzdtVar.vskcqLTQ, null);
        }
        f5zilcb.VVpVRy.uTIfLNK0(context);
        f5zilcb.VVpVRy.uTIfLNK0(context.getApplicationContext());
        if (ceTXybVl == null) {
            synchronized (RwTuuqnz.class) {
                try {
                    if (ceTXybVl == null) {
                        ceTXybVl = new RwTuuqnz(new TjMcvU(context, zzdtVar, l10));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else if (zzdtVar != null && (bundle = zzdtVar.vskcqLTQ) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            f5zilcb.VVpVRy.uTIfLNK0(ceTXybVl);
            ceTXybVl.zPJpxWz(zzdtVar.vskcqLTQ.getBoolean("dataCollectionDefaultEnabled"));
        }
        f5zilcb.VVpVRy.uTIfLNK0(ceTXybVl);
        return ceTXybVl;
    }

    public static void ivfTYNl(IoNC2g6m ioNC2g6m) {
        if (ioNC2g6m == null) {
            throw new IllegalStateException("Component not created");
        }
        if (ioNC2g6m.rJCQt16()) {
            return;
        }
        throw new IllegalStateException("Component not initialized: " + String.valueOf(ioNC2g6m.getClass()));
    }

    public static void osx7Pl0E(KOcix7AQ kOcix7AQ) {
        if (kOcix7AQ == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static /* synthetic */ void zDWsfFRp(RwTuuqnz rwTuuqnz, TjMcvU tjMcvU) {
        rwTuuqnz.qLLw0g().q1ORKN();
        PGzD6265 pGzD6265 = new PGzD6265(rwTuuqnz);
        pGzD6265.yxejkub();
        rwTuuqnz.bsO5Vo = pGzD6265;
        JYfojWs jYfojWs = new JYfojWs(rwTuuqnz, tjMcvU.osx7Pl0E);
        jYfojWs.n84TFkA9();
        rwTuuqnz.sMxPLer = jYfojWs;
        Acgsei acgsei = new Acgsei(rwTuuqnz);
        acgsei.n84TFkA9();
        rwTuuqnz.oyaOvpOs = acgsei;
        Eu8HaRy eu8HaRy = new Eu8HaRy(rwTuuqnz);
        eu8HaRy.n84TFkA9();
        rwTuuqnz.n84TFkA9 = eu8HaRy;
        rwTuuqnz.q1ORKN.mTWLV();
        rwTuuqnz.oZ7qYn.mTWLV();
        rwTuuqnz.sMxPLer.bsO5Vo();
        rwTuuqnz.dUI84().egsKh().aXYSYCVY("App measurement initialized, version", 102001L);
        rwTuuqnz.dUI84().egsKh().eszJ2B0a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strJdF33N = jYfojWs.jdF33N();
        if (TextUtils.isEmpty(rwTuuqnz.aXYSYCVY)) {
            if (rwTuuqnz.d3penA().nZaGFW(strJdF33N, rwTuuqnz.dUI84.gOqrBax())) {
                rwTuuqnz.dUI84().egsKh().eszJ2B0a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                rwTuuqnz.dUI84().egsKh().eszJ2B0a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strJdF33N);
            }
        }
        rwTuuqnz.dUI84().jdF33N().eszJ2B0a("Debug-level message logging enabled");
        if (rwTuuqnz.gA0EO != rwTuuqnz.z3luKc.get()) {
            rwTuuqnz.dUI84().gA0EO().eLbhX59K("Not all components initialized", Integer.valueOf(rwTuuqnz.gA0EO), Integer.valueOf(rwTuuqnz.z3luKc.get()));
        }
        rwTuuqnz.c1pvtY = true;
    }

    public final void aNB31q() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    @Override // bcbyb2.QZbqw9bE
    public final LNd998w aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final int bsO5Vo() {
        qLLw0g().q1ORKN();
        if (this.dUI84.kOOHmYh()) {
            return 1;
        }
        Boolean bool = this.wtGiK9b;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        if (!yxejkub()) {
            return 8;
        }
        Boolean boolYdGaB1bU = jdF33N().ydGaB1bU();
        if (boolYdGaB1bU != null) {
            return boolYdGaB1bU.booleanValue() ? 0 : 3;
        }
        Boolean boolGA0EO = this.dUI84.gA0EO("firebase_analytics_collection_enabled");
        if (boolGA0EO != null) {
            return boolGA0EO.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.nyeBEo;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.eTQUrp == null || this.eTQUrp.booleanValue()) ? 0 : 7;
    }

    public final GU39Hcg c1pvtY() {
        return this.dUI84;
    }

    public final IeaDhWyT ceTXybVl() {
        eLbhX59K(this.qLLw0g);
        return this.qLLw0g;
    }

    public final UmEcNy d3penA() {
        osx7Pl0E(this.q1ORKN);
        return this.q1ORKN;
    }

    @Override // bcbyb2.QZbqw9bE
    public final O4dWSEah dUI84() {
        ivfTYNl(this.rjljd6i);
        return this.rjljd6i;
    }

    public final PGzD6265 eImdmIyv() {
        ivfTYNl(this.bsO5Vo);
        return this.bsO5Vo;
    }

    public final Acgsei eTQUrp() {
        eLbhX59K(this.oyaOvpOs);
        return this.oyaOvpOs;
    }

    public final Eu8HaRy egsKh() {
        eLbhX59K(this.n84TFkA9);
        return this.n84TFkA9;
    }

    public final String f4bPf() {
        return this.aXYSYCVY;
    }

    public final void fIz14cTt() {
        this.z3luKc.incrementAndGet();
    }

    public final QFe8e fk0tr() {
        eLbhX59K(this.mTWLV);
        return this.mTWLV;
    }

    public final DbVfpSJ gA0EO() {
        return this.zPJpxWz;
    }

    public final boolean jAM6dcNA() {
        return this.ivfTYNl;
    }

    public final JWMyM jdF33N() {
        osx7Pl0E(this.oZ7qYn);
        return this.oZ7qYn;
    }

    public final JYfojWs mK94T() {
        eLbhX59K(this.sMxPLer);
        return this.sMxPLer;
    }

    public final boolean mTWLV() {
        return TextUtils.isEmpty(this.aXYSYCVY);
    }

    public final String myMyVU() {
        return this.eLbhX59K;
    }

    public final void n84TFkA9(boolean z10) {
        qLLw0g().q1ORKN();
        this.jdF33N = z10;
    }

    public final Xz7dCg nyeBEo() {
        return this.uTIfLNK0;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0269 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0226  */
    /* JADX WARN: Code duplicated, block: B:90:0x0234 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x024c  */
    public final void oZ7qYn(zzdt zzdtVar) {
        MoZI6DVe moZI6DVe;
        Boolean boolIvfTYNl;
        LksRT6 lksRT6AXYSYCVY;
        qLLw0g().q1ORKN();
        if (LIN30P.eszJ2B0a() && this.dUI84.jAM6dcNA(Qq2TyU2J.pfHToxF) && d3penA().rxiMtKDl()) {
            UmEcNy umEcNyD3penA = d3penA();
            umEcNyD3penA.q1ORKN();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            fc6oya3h.RFQ3AA8.uYRSwDm(umEcNyD3penA.zza(), new zzr(umEcNyD3penA.eszJ2B0a), intentFilter, 2);
            umEcNyD3penA.dUI84().jdF33N().eszJ2B0a("Registered app receiver");
        }
        MoZI6DVe moZI6DVeF4bPf = jdF33N().f4bPf();
        int iAXYSYCVY = moZI6DVeF4bPf.aXYSYCVY();
        if (OTXTuV.eszJ2B0a() && this.dUI84.jAM6dcNA(Qq2TyU2J.pjLCAo)) {
            U8IuGi0 u8IuGi0NyeBEo = this.dUI84.nyeBEo("google_analytics_default_allow_ad_storage", false);
            U8IuGi0 u8IuGi0NyeBEo2 = this.dUI84.nyeBEo("google_analytics_default_allow_analytics_storage", false);
            U8IuGi0 u8IuGi0 = U8IuGi0.UNINITIALIZED;
            if (!(u8IuGi0NyeBEo == u8IuGi0 && u8IuGi0NyeBEo2 == u8IuGi0) && jdF33N().sMxPLer(-10)) {
                moZI6DVe = MoZI6DVe.dUI84(u8IuGi0NyeBEo, u8IuGi0NyeBEo2, -10);
            } else {
                if (!TextUtils.isEmpty(mK94T().gA0EO()) && (iAXYSYCVY == 0 || iAXYSYCVY == 30 || iAXYSYCVY == 10 || iAXYSYCVY == 30 || iAXYSYCVY == 30 || iAXYSYCVY == 40)) {
                    fk0tr().fIz14cTt(new MoZI6DVe(null, null, -10), this.egsKh, false);
                } else if (TextUtils.isEmpty(mK94T().gA0EO()) && zzdtVar != null && zzdtVar.vskcqLTQ != null && jdF33N().sMxPLer(30)) {
                    moZI6DVe = MoZI6DVe.osx7Pl0E(zzdtVar.vskcqLTQ, 30);
                    if (!moZI6DVe.wtGiK9b()) {
                    }
                }
                moZI6DVe = null;
            }
        } else {
            Boolean boolGA0EO = this.dUI84.gA0EO("google_analytics_default_allow_ad_storage");
            Boolean boolGA0EO2 = this.dUI84.gA0EO("google_analytics_default_allow_analytics_storage");
            if (!(boolGA0EO == null && boolGA0EO2 == null) && jdF33N().sMxPLer(-10)) {
                moZI6DVe = new MoZI6DVe(boolGA0EO, boolGA0EO2, -10);
            } else {
                if (!TextUtils.isEmpty(mK94T().gA0EO()) && (iAXYSYCVY == 0 || iAXYSYCVY == 30 || iAXYSYCVY == 10 || iAXYSYCVY == 30 || iAXYSYCVY == 30 || iAXYSYCVY == 40)) {
                    fk0tr().fIz14cTt(new MoZI6DVe(null, null, -10), this.egsKh, false);
                } else if (TextUtils.isEmpty(mK94T().gA0EO()) && zzdtVar != null && zzdtVar.vskcqLTQ != null && jdF33N().sMxPLer(30)) {
                    moZI6DVe = MoZI6DVe.osx7Pl0E(zzdtVar.vskcqLTQ, 30);
                    if (!moZI6DVe.wtGiK9b()) {
                    }
                }
                moZI6DVe = null;
            }
        }
        if (moZI6DVe != null) {
            fk0tr().fIz14cTt(moZI6DVe, this.egsKh, this.dUI84.jAM6dcNA(Qq2TyU2J.nCkWf));
            moZI6DVeF4bPf = moZI6DVe;
        }
        fk0tr().aNB31q(moZI6DVeF4bPf);
        int iEszJ2B0a = jdF33N().d3penA().eszJ2B0a();
        if (OTXTuV.eszJ2B0a() && this.dUI84.jAM6dcNA(Qq2TyU2J.pjLCAo)) {
            U8IuGi0 u8IuGi0NyeBEo3 = this.dUI84.nyeBEo("google_analytics_default_allow_ad_personalization_signals", true);
            U8IuGi0 u8IuGi1 = U8IuGi0.UNINITIALIZED;
            if (u8IuGi0NyeBEo3 != u8IuGi1) {
                dUI84().ceTXybVl().aXYSYCVY("Default ad personalization consent from Manifest", u8IuGi0NyeBEo3);
            }
            U8IuGi0 u8IuGi0NyeBEo4 = this.dUI84.nyeBEo("google_analytics_default_allow_ad_user_data", true);
            if (u8IuGi0NyeBEo4 != u8IuGi1 && MoZI6DVe.q1ORKN(-10, iEszJ2B0a)) {
                fk0tr().ydGaB1bU(LksRT6.eLbhX59K(u8IuGi0NyeBEo4, -10), this.dUI84.jAM6dcNA(Qq2TyU2J.nCkWf));
            } else if (TextUtils.isEmpty(mK94T().gA0EO())) {
                if (TextUtils.isEmpty(mK94T().gA0EO())) {
                    lksRT6AXYSYCVY = LksRT6.aXYSYCVY(zzdtVar.vskcqLTQ, 30);
                    if (lksRT6AXYSYCVY.qLLw0g()) {
                        fk0tr().ydGaB1bU(lksRT6AXYSYCVY, this.dUI84.jAM6dcNA(Qq2TyU2J.nCkWf));
                    }
                }
                if (TextUtils.isEmpty(mK94T().gA0EO())) {
                    fk0tr().supclA(zzdtVar.xINpNt2d, "allow_personalized_ads", boolIvfTYNl.toString(), false);
                }
            } else {
                if (TextUtils.isEmpty(mK94T().gA0EO())) {
                    lksRT6AXYSYCVY = LksRT6.aXYSYCVY(zzdtVar.vskcqLTQ, 30);
                    if (lksRT6AXYSYCVY.qLLw0g()) {
                        fk0tr().ydGaB1bU(lksRT6AXYSYCVY, this.dUI84.jAM6dcNA(Qq2TyU2J.nCkWf));
                    }
                }
                if (TextUtils.isEmpty(mK94T().gA0EO())) {
                    fk0tr().supclA(zzdtVar.xINpNt2d, "allow_personalized_ads", boolIvfTYNl.toString(), false);
                }
            }
        } else {
            Boolean boolGA0EO3 = this.dUI84.gA0EO("google_analytics_default_allow_ad_user_data");
            if (boolGA0EO3 != null && MoZI6DVe.q1ORKN(-10, iEszJ2B0a)) {
                fk0tr().ydGaB1bU(new LksRT6(boolGA0EO3, -10), this.dUI84.jAM6dcNA(Qq2TyU2J.nCkWf));
            } else if (TextUtils.isEmpty(mK94T().gA0EO()) || !(iEszJ2B0a == 0 || iEszJ2B0a == 30)) {
                if (TextUtils.isEmpty(mK94T().gA0EO()) && zzdtVar != null && zzdtVar.vskcqLTQ != null && MoZI6DVe.q1ORKN(30, iEszJ2B0a)) {
                    lksRT6AXYSYCVY = LksRT6.aXYSYCVY(zzdtVar.vskcqLTQ, 30);
                    if (lksRT6AXYSYCVY.qLLw0g()) {
                        fk0tr().ydGaB1bU(lksRT6AXYSYCVY, this.dUI84.jAM6dcNA(Qq2TyU2J.nCkWf));
                    }
                }
                if (TextUtils.isEmpty(mK94T().gA0EO()) && zzdtVar != null && zzdtVar.vskcqLTQ != null && jdF33N().yxejkub.eszJ2B0a() == null && (boolIvfTYNl = LksRT6.ivfTYNl(zzdtVar.vskcqLTQ)) != null) {
                    fk0tr().supclA(zzdtVar.xINpNt2d, "allow_personalized_ads", boolIvfTYNl.toString(), false);
                }
            } else {
                fk0tr().ydGaB1bU(new LksRT6(null, -10), this.dUI84.jAM6dcNA(Qq2TyU2J.nCkWf));
            }
        }
        Boolean boolGA0EO4 = this.dUI84.gA0EO("google_analytics_tcf_data_enabled");
        if (boolGA0EO4 == null ? true : boolGA0EO4.booleanValue()) {
            dUI84().jdF33N().eszJ2B0a("TCF client enabled.");
            fk0tr().jwHWK();
            fk0tr().oG3PNj();
        }
        if (jdF33N().dUI84.eszJ2B0a() == 0) {
            dUI84().ceTXybVl().aXYSYCVY("Persisting first open", Long.valueOf(this.egsKh));
            jdF33N().dUI84.aXYSYCVY(this.egsKh);
        }
        fk0tr().rJCQt16.eLbhX59K();
        if (rJCQt16()) {
            if (!TextUtils.isEmpty(mK94T().gA0EO()) || !TextUtils.isEmpty(mK94T().wtGiK9b())) {
                d3penA();
                if (UmEcNy.cn2fu(mK94T().gA0EO(), jdF33N().sVizei(), mK94T().wtGiK9b(), jdF33N().fIz14cTt())) {
                    dUI84().egsKh().eszJ2B0a("Rechecking which service to use due to a GMP App Id change");
                    jdF33N().m7KrVcu();
                    eTQUrp().fk0tr();
                    this.n84TFkA9.kOOHmYh();
                    this.n84TFkA9.jNLC3lHE();
                    jdF33N().dUI84.aXYSYCVY(this.egsKh);
                    jdF33N().rjljd6i.aXYSYCVY(null);
                }
                jdF33N().z3luKc(mK94T().gA0EO());
                jdF33N().jdF33N(mK94T().wtGiK9b());
            }
            if (!jdF33N().f4bPf().uTIfLNK0(MoZI6DVe.MY3jR.ANALYTICS_STORAGE)) {
                jdF33N().rjljd6i.aXYSYCVY(null);
            }
            fk0tr().pjLCAo(jdF33N().rjljd6i.eszJ2B0a());
            if (!d3penA().jQ1un5PA() && !TextUtils.isEmpty(jdF33N().c1pvtY.eszJ2B0a())) {
                dUI84().d3penA().eszJ2B0a("Remote config removed with active feature rollouts");
                jdF33N().c1pvtY.aXYSYCVY(null);
            }
            if (!TextUtils.isEmpty(mK94T().gA0EO()) || !TextUtils.isEmpty(mK94T().wtGiK9b())) {
                boolean zUYRSwDm = uYRSwDm();
                if (!jdF33N().nyeBEo() && !this.dUI84.kOOHmYh()) {
                    jdF33N().gA0EO(!zUYRSwDm);
                }
                if (zUYRSwDm) {
                    fk0tr().sgCXktTD();
                }
                ceTXybVl().ivfTYNl.eszJ2B0a();
                egsKh().aNB31q(new AtomicReference());
                egsKh().eTQUrp(jdF33N().eTQUrp.eszJ2B0a());
            }
        } else if (uYRSwDm()) {
            if (!d3penA().rE2D9ww("android.permission.INTERNET")) {
                dUI84().gA0EO().eszJ2B0a("App is missing INTERNET permission");
            }
            if (!d3penA().rE2D9ww("android.permission.ACCESS_NETWORK_STATE")) {
                dUI84().gA0EO().eszJ2B0a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!d3ujkzn.LNd998w.eszJ2B0a(this.eszJ2B0a).osx7Pl0E() && !this.dUI84.rtsRj()) {
                if (!UmEcNy.oqgjooY(this.eszJ2B0a)) {
                    dUI84().gA0EO().eszJ2B0a("AppMeasurementReceiver not registered/enabled");
                }
                if (!UmEcNy.htsFy(this.eszJ2B0a, false)) {
                    dUI84().gA0EO().eszJ2B0a("AppMeasurementService not registered/enabled");
                }
            }
            dUI84().gA0EO().eszJ2B0a("Uploading is not possible. App measurement disabled");
        }
        if (LIN30P.eszJ2B0a() && this.dUI84.jAM6dcNA(Qq2TyU2J.pfHToxF) && d3penA().rxiMtKDl()) {
            final QFe8e qFe8eFk0tr = fk0tr();
            Objects.requireNonNull(qFe8eFk0tr);
            new Thread(new Runnable() { // from class: bcbyb2.W8ZYB
                @Override // java.lang.Runnable
                public final void run() {
                    qFe8eFk0tr.nZaGFW();
                }
            }).start();
        }
        jdF33N().rJCQt16.eszJ2B0a(true);
    }

    public final RZwu3 oyaOvpOs() {
        ivfTYNl(this.jAM6dcNA);
        return this.jAM6dcNA;
    }

    public final void q1ORKN() {
        this.gA0EO++;
    }

    @Override // bcbyb2.QZbqw9bE
    public final DbVfpSJ qLLw0g() {
        ivfTYNl(this.zPJpxWz);
        return this.zPJpxWz;
    }

    public final boolean rJCQt16() {
        if (!this.c1pvtY) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        qLLw0g().q1ORKN();
        Boolean bool = this.eImdmIyv;
        if (bool == null || this.mK94T == 0 || (bool != null && !bool.booleanValue() && Math.abs(this.uYRSwDm.eszJ2B0a() - this.mK94T) > 1000)) {
            this.mK94T = this.uYRSwDm.eszJ2B0a();
            boolean z10 = true;
            Boolean boolValueOf = Boolean.valueOf(d3penA().rE2D9ww("android.permission.INTERNET") && d3penA().rE2D9ww("android.permission.ACCESS_NETWORK_STATE") && (d3ujkzn.LNd998w.eszJ2B0a(this.eszJ2B0a).osx7Pl0E() || this.dUI84.rtsRj() || (UmEcNy.oqgjooY(this.eszJ2B0a) && UmEcNy.htsFy(this.eszJ2B0a, false))));
            this.eImdmIyv = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!d3penA().gbFHS2(mK94T().gA0EO(), mK94T().wtGiK9b()) && TextUtils.isEmpty(mK94T().wtGiK9b())) {
                    z10 = false;
                }
                this.eImdmIyv = Boolean.valueOf(z10);
            }
        }
        return this.eImdmIyv.booleanValue();
    }

    public final /* synthetic */ void rjljd6i(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        if ((i10 != 200 && i10 != 204 && i10 != 304) || th2 != null) {
            dUI84().d3penA().eLbhX59K("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i10), th2);
            return;
        }
        jdF33N().bsO5Vo.eszJ2B0a(true);
        if (bArr == null || bArr.length == 0) {
            dUI84().jdF33N().eszJ2B0a("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String strOptString = jSONObject.optString("deeplink", "");
            if (TextUtils.isEmpty(strOptString)) {
                dUI84().jdF33N().eszJ2B0a("Deferred Deep Link is empty.");
                return;
            }
            String strOptString2 = jSONObject.optString(p497q7.SFMiYa.GCLID, "");
            String strOptString3 = jSONObject.optString("gbraid", "");
            String strOptString4 = jSONObject.optString("gad_source", "");
            double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
            Bundle bundle = new Bundle();
            if (DGVjZrdA.eszJ2B0a() && this.dUI84.jAM6dcNA(Qq2TyU2J.hFmLjv)) {
                if (!d3penA().cSo0B(strOptString)) {
                    dUI84().d3penA().zDWsfFRp("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                    return;
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    bundle.putString("gbraid", strOptString3);
                }
                if (!TextUtils.isEmpty(strOptString4)) {
                    bundle.putString("gad_source", strOptString4);
                }
            } else if (!d3penA().cSo0B(strOptString)) {
                dUI84().d3penA().eLbhX59K("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                return;
            }
            if (DGVjZrdA.eszJ2B0a()) {
                this.dUI84.jAM6dcNA(Qq2TyU2J.hFmLjv);
            }
            bundle.putString(p497q7.SFMiYa.GCLID, strOptString2);
            bundle.putString("_cis", "ddp");
            this.mTWLV.ixFdeR("auto", "_cmp", bundle);
            UmEcNy umEcNyD3penA = d3penA();
            if (TextUtils.isEmpty(strOptString) || !umEcNyD3penA.zlPyDfl(strOptString, dOptDouble)) {
                return;
            }
            umEcNyD3penA.zza().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
        } catch (JSONException e10) {
            dUI84().gA0EO().aXYSYCVY("Failed to parse the Deferred Deep Link response. exception", e10);
        }
    }

    public final boolean rtsRj() {
        qLLw0g().q1ORKN();
        ivfTYNl(oyaOvpOs());
        String strJdF33N = mK94T().jdF33N();
        Pair pairRtsRj = jdF33N().rtsRj(strJdF33N);
        if (!this.dUI84.bzHsCEa() || ((Boolean) pairRtsRj.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairRtsRj.first)) {
            dUI84().jdF33N().eszJ2B0a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return false;
        }
        if (!oyaOvpOs().n84TFkA9()) {
            dUI84().d3penA().eszJ2B0a("Network is not available for Deferred Deep Link request. Skipping");
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        Eu8HaRy eu8HaRyEgsKh = egsKh();
        eu8HaRyEgsKh.q1ORKN();
        eu8HaRyEgsKh.oyaOvpOs();
        if (!eu8HaRyEgsKh.gbFHS2() || eu8HaRyEgsKh.oZ7qYn().jwHWK() >= 234200) {
            zzak zzakVarYRhi0ouT = fk0tr().yRhi0ouT();
            Bundle bundle = zzakVarYRhi0ouT != null ? zzakVarYRhi0ouT.njNibPNp : null;
            if (bundle == null) {
                int i10 = this.fk0tr;
                this.fk0tr = i10 + 1;
                boolean z10 = i10 < 10;
                dUI84().jdF33N().aXYSYCVY("Failed to retrieve DMA consent from the service, " + (z10 ? "Retrying." : "Skipping.") + " retryCount", Integer.valueOf(this.fk0tr));
                return z10;
            }
            MoZI6DVe moZI6DVeOsx7Pl0E = MoZI6DVe.osx7Pl0E(bundle, 100);
            sb2.append("&gcs=");
            sb2.append(moZI6DVeOsx7Pl0E.eImdmIyv());
            LksRT6 lksRT6AXYSYCVY = LksRT6.aXYSYCVY(bundle, 100);
            sb2.append("&dma=");
            sb2.append(lksRT6AXYSYCVY.oZ7qYn() == Boolean.FALSE ? 0 : 1);
            if (!TextUtils.isEmpty(lksRT6AXYSYCVY.rjljd6i())) {
                sb2.append("&dma_cps=");
                sb2.append(lksRT6AXYSYCVY.rjljd6i());
            }
            int i11 = LksRT6.ivfTYNl(bundle) == Boolean.TRUE ? 0 : 1;
            sb2.append("&npa=");
            sb2.append(i11);
            dUI84().ceTXybVl().aXYSYCVY("Consent query parameters to Bow", sb2);
        }
        UmEcNy umEcNyD3penA = d3penA();
        mK94T();
        URL urlCeTXybVl = umEcNyD3penA.ceTXybVl(102001L, strJdF33N, (String) pairRtsRj.first, jdF33N().sMxPLer.eszJ2B0a() - 1, sb2.toString());
        if (urlCeTXybVl != null) {
            RZwu3 rZwu3OyaOvpOs = oyaOvpOs();
            ZbNvtLI zbNvtLI = new ZbNvtLI() { // from class: bcbyb2.AJaMBK
                @Override // bcbyb2.ZbNvtLI
                public final void eszJ2B0a(String str, int i12, Throwable th2, byte[] bArr, Map map) {
                    this.eszJ2B0a.rjljd6i(str, i12, th2, bArr, map);
                }
            };
            rZwu3OyaOvpOs.q1ORKN();
            rZwu3OyaOvpOs.uYRSwDm();
            f5zilcb.VVpVRy.uTIfLNK0(urlCeTXybVl);
            f5zilcb.VVpVRy.uTIfLNK0(zbNvtLI);
            rZwu3OyaOvpOs.qLLw0g().c1pvtY(new EknO3(rZwu3OyaOvpOs, strJdF33N, urlCeTXybVl, null, null, zbNvtLI));
        }
        return false;
    }

    public final MY3jR sMxPLer() {
        MY3jR mY3jR = this.rJCQt16;
        if (mY3jR != null) {
            return mY3jR;
        }
        throw new IllegalStateException("Component not created");
    }

    public final String sgXstV() {
        return this.zDWsfFRp;
    }

    public final boolean uTIfLNK0() {
        return this.eTQUrp != null && this.eTQUrp.booleanValue();
    }

    public final boolean uYRSwDm() {
        return bsO5Vo() == 0;
    }

    public final O4dWSEah wtGiK9b() {
        O4dWSEah o4dWSEah = this.rjljd6i;
        if (o4dWSEah == null || !o4dWSEah.rJCQt16()) {
            return null;
        }
        return this.rjljd6i;
    }

    public final String ydGaB1bU() {
        return this.rtsRj;
    }

    public final boolean yxejkub() {
        qLLw0g().q1ORKN();
        return this.jdF33N;
    }

    public final LQxb1W8 z3luKc() {
        eLbhX59K(this.yxejkub);
        return this.yxejkub;
    }

    public final void zPJpxWz(boolean z10) {
        this.eTQUrp = Boolean.valueOf(z10);
    }

    @Override // bcbyb2.QZbqw9bE
    public final Context zza() {
        return this.eszJ2B0a;
    }

    @Override // bcbyb2.QZbqw9bE
    public final an89d.XbU7b zzb() {
        return this.uYRSwDm;
    }
}
