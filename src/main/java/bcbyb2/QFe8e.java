package bcbyb2;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.internal.measurement.LIN30P;
import com.google.android.gms.internal.measurement.OTXTuV;
import com.google.android.gms.internal.measurement.Sl9a6Nc;
import com.google.android.gms.internal.measurement.TcuEr;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzak;
import com.google.android.gms.measurement.internal.zzbc;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zznk;
import com.google.android.gms.measurement.internal.zzok;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QFe8e extends JyjRhy {
    public final LcwHaE bsO5Vo;
    public final AtomicReference dUI84;
    public ZDPWXd eLbhX59K;
    public final Set ivfTYNl;
    public boolean jAM6dcNA;
    public long mTWLV;
    public XR9Xco n84TFkA9;
    public final Object oZ7qYn;
    public boolean osx7Pl0E;
    public SharedPreferences.OnSharedPreferenceChangeListener oyaOvpOs;
    public PriorityQueue q1ORKN;
    public XR9Xco qLLw0g;
    public final Y90ykx rJCQt16;
    public boolean rjljd6i;
    public XR9Xco rtsRj;
    public boolean uTIfLNK0;
    public MoZI6DVe uYRSwDm;
    public final AtomicLong yxejkub;
    public UyXz6Ev zDWsfFRp;
    public int zPJpxWz;

    public QFe8e(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.ivfTYNl = new CopyOnWriteArraySet();
        this.oZ7qYn = new Object();
        this.rjljd6i = false;
        this.zPJpxWz = 1;
        this.jAM6dcNA = true;
        this.bsO5Vo = new UWNdZ28P(this);
        this.dUI84 = new AtomicReference();
        this.uYRSwDm = MoZI6DVe.eLbhX59K;
        this.mTWLV = -1L;
        this.yxejkub = new AtomicLong(0L);
        this.rJCQt16 = new Y90ykx(rwTuuqnz);
    }

    public static /* synthetic */ int eTQUrp(QFe8e qFe8e, Throwable th2) {
        String message = th2.getMessage();
        qFe8e.uTIfLNK0 = false;
        if (message == null) {
            return 2;
        }
        if (!(th2 instanceof IllegalStateException) && !message.contains("garbage collected") && !th2.getClass().getSimpleName().equals("ServiceUnavailableException")) {
            return (!(th2 instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
        }
        if (message.contains(QrScanSessionLogger.ACTION_BACKGROUND)) {
            qFe8e.uTIfLNK0 = true;
        }
        return 1;
    }

    public static /* synthetic */ void gOqrBax(QFe8e qFe8e, MoZI6DVe moZI6DVe, MoZI6DVe moZI6DVe2) {
        if (TcuEr.eszJ2B0a() && qFe8e.eLbhX59K().jAM6dcNA(Qq2TyU2J.wzitIAJ8)) {
            return;
        }
        MoZI6DVe.MY3jR mY3jR = MoZI6DVe.MY3jR.ANALYTICS_STORAGE;
        MoZI6DVe.MY3jR mY3jR2 = MoZI6DVe.MY3jR.AD_STORAGE;
        boolean zUYRSwDm = moZI6DVe.uYRSwDm(moZI6DVe2, mY3jR, mY3jR2);
        boolean zRtsRj = moZI6DVe.rtsRj(moZI6DVe2, mY3jR, mY3jR2);
        if (zUYRSwDm || zRtsRj) {
            qFe8e.uYRSwDm().z3luKc();
        }
    }

    public static /* synthetic */ void h50zL1N(QFe8e qFe8e, Bundle bundle) {
        qFe8e.q1ORKN();
        qFe8e.oyaOvpOs();
        f5zilcb.VVpVRy.uTIfLNK0(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        f5zilcb.VVpVRy.dUI84(string);
        f5zilcb.VVpVRy.dUI84(string2);
        f5zilcb.VVpVRy.uTIfLNK0(bundle.get("value"));
        if (!qFe8e.eszJ2B0a.uYRSwDm()) {
            qFe8e.dUI84().ceTXybVl().eszJ2B0a("Conditional property not set since app measurement is disabled");
            return;
        }
        zzok zzokVar = new zzok(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            zzbh zzbhVarFk0tr = qFe8e.oZ7qYn().fk0tr(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            qFe8e.jAM6dcNA().f4bPf(new zzaf(bundle.getString("app_id"), string2, zzokVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), qFe8e.oZ7qYn().fk0tr(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), zzbhVarFk0tr, bundle.getLong("time_to_live"), qFe8e.oZ7qYn().fk0tr(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }

    public static /* synthetic */ void hOK23P5(QFe8e qFe8e, Bundle bundle) {
        qFe8e.q1ORKN();
        qFe8e.oyaOvpOs();
        f5zilcb.VVpVRy.uTIfLNK0(bundle);
        String strDUI84 = f5zilcb.VVpVRy.dUI84(bundle.getString("name"));
        if (!qFe8e.eszJ2B0a.uYRSwDm()) {
            qFe8e.dUI84().ceTXybVl().eszJ2B0a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            qFe8e.jAM6dcNA().f4bPf(new zzaf(bundle.getString("app_id"), "", new zzok(strDUI84, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), qFe8e.oZ7qYn().fk0tr(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }

    public static /* synthetic */ void pwNLHN6(QFe8e qFe8e, int i10) {
        if (qFe8e.qLLw0g == null) {
            qFe8e.qLLw0g = new VsPVe(qFe8e, qFe8e.eszJ2B0a);
        }
        qFe8e.qLLw0g.aXYSYCVY(i10 * 1000);
    }

    public static int wtGiK9b(String str) {
        f5zilcb.VVpVRy.dUI84(str);
        return 25;
    }

    public static /* synthetic */ void yiLiUsMh(QFe8e qFe8e, MoZI6DVe moZI6DVe, long j10, boolean z10, boolean z11) {
        qFe8e.q1ORKN();
        qFe8e.oyaOvpOs();
        MoZI6DVe moZI6DVeF4bPf = qFe8e.osx7Pl0E().f4bPf();
        if (j10 <= qFe8e.mTWLV && MoZI6DVe.q1ORKN(moZI6DVeF4bPf.aXYSYCVY(), moZI6DVe.aXYSYCVY())) {
            qFe8e.dUI84().egsKh().aXYSYCVY("Dropped out-of-date consent setting, proposed settings", moZI6DVe);
            return;
        }
        if (!qFe8e.osx7Pl0E().mK94T(moZI6DVe)) {
            qFe8e.dUI84().egsKh().aXYSYCVY("Lower precedence consent source ignored, proposed source", Integer.valueOf(moZI6DVe.aXYSYCVY()));
            return;
        }
        qFe8e.dUI84().ceTXybVl().aXYSYCVY("Setting storage consent(FE)", moZI6DVe);
        qFe8e.mTWLV = j10;
        if (qFe8e.jAM6dcNA().oFBLnx7()) {
            qFe8e.jAM6dcNA().ajI4U(z10);
        } else {
            qFe8e.jAM6dcNA().rrOpSI(z10);
        }
        if (z11) {
            qFe8e.jAM6dcNA().aNB31q(new AtomicReference());
        }
    }

    public final void aB0u11() {
        q1ORKN();
        oyaOvpOs();
        if (eLbhX59K().jAM6dcNA(Qq2TyU2J.xtDvlagA)) {
            Eu8HaRy eu8HaRyJAM6dcNA = jAM6dcNA();
            eu8HaRyJAM6dcNA.q1ORKN();
            eu8HaRyJAM6dcNA.oyaOvpOs();
            if (eu8HaRyJAM6dcNA.gbFHS2() && eu8HaRyJAM6dcNA.oZ7qYn().jwHWK() < 242600) {
                return;
            }
            jAM6dcNA().gOqrBax();
        }
    }

    public final void aNB31q(MoZI6DVe moZI6DVe) {
        q1ORKN();
        boolean z10 = (moZI6DVe.nyeBEo() && moZI6DVe.eTQUrp()) || jAM6dcNA().zlPyDfl();
        if (z10 != this.eszJ2B0a.yxejkub()) {
            this.eszJ2B0a.n84TFkA9(z10);
            Boolean boolSgXstV = osx7Pl0E().sgXstV();
            if (!z10 || boolSgXstV == null || boolSgXstV.booleanValue()) {
                akPTh9t(Boolean.valueOf(z10), false);
            }
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final Application.ActivityLifecycleCallbacks ajI4U() {
        return this.eLbhX59K;
    }

    public final void akPTh9t(Boolean bool, boolean z10) {
        q1ORKN();
        oyaOvpOs();
        dUI84().jdF33N().aXYSYCVY("Setting app measurement enabled (FE)", bool);
        osx7Pl0E().n84TFkA9(bool);
        if (z10) {
            osx7Pl0E().wtGiK9b(bool);
        }
        if (this.eszJ2B0a.yxejkub() || !(bool == null || bool.booleanValue())) {
            pfHToxF();
        }
    }

    public final String asrpyB() {
        ZNtCTIY zNtCTIYYdGaB1bU = this.eszJ2B0a.z3luKc().ydGaB1bU();
        if (zNtCTIYYdGaB1bU != null) {
            return zNtCTIYYdGaB1bU.aXYSYCVY;
        }
        return null;
    }

    public final String ax4dV() {
        return (String) this.dUI84.get();
    }

    public final /* synthetic */ void bJd1xA(Bundle bundle) {
        if (!bundle.isEmpty()) {
            bundle = bYzRfh(bundle);
        }
        osx7Pl0E().eTQUrp.aXYSYCVY(bundle);
        Eu8HaRy eu8HaRyJAM6dcNA = jAM6dcNA();
        eu8HaRyJAM6dcNA.q1ORKN();
        eu8HaRyJAM6dcNA.oyaOvpOs();
        if (eu8HaRyJAM6dcNA.gbFHS2() && eu8HaRyJAM6dcNA.oZ7qYn().jwHWK() < 243100) {
            return;
        }
        jAM6dcNA().e13FQ6(bundle);
    }

    public final Bundle bYzRfh(Bundle bundle) {
        Bundle bundleEszJ2B0a = osx7Pl0E().eTQUrp.eszJ2B0a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                oZ7qYn();
                if (UmEcNy.baBvqf(obj)) {
                    oZ7qYn();
                    UmEcNy.fIz14cTt(this.bsO5Vo, 27, null, null, 0);
                }
                dUI84().f4bPf().eLbhX59K("Invalid default event parameter type. Name, value", str, obj);
            } else if (UmEcNy.r5PETn(str)) {
                dUI84().f4bPf().aXYSYCVY("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleEszJ2B0a.remove(str);
            } else if (oZ7qYn().supclA(PMConstants.PARAM, str, eLbhX59K().mTWLV(null, false), obj)) {
                oZ7qYn().sgXstV(bundleEszJ2B0a, str, obj);
            }
        }
        oZ7qYn();
        if (UmEcNy.pXVfQS(bundleEszJ2B0a, eLbhX59K().ceTXybVl())) {
            oZ7qYn();
            UmEcNy.fIz14cTt(this.bsO5Vo, 26, null, null, 0);
            dUI84().f4bPf().eszJ2B0a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        return bundleEszJ2B0a;
    }

    public final void baBvqf(String str, String str2, Bundle bundle) {
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        f5zilcb.VVpVRy.dUI84(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        qLLw0g().nyeBEo(new HQRREN(this, bundle2));
    }

    public final String cNOKsX() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) qLLw0g().oyaOvpOs(atomicReference, 15000L, "String test flag value", new PURLX(this, atomicReference));
    }

    public final void cSo0B(long j10) {
        egsKh(j10, true);
    }

    public final void ceTXybVl(Intent intent) {
        if (Sl9a6Nc.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.u4hrVG5i)) {
            Uri data = intent.getData();
            if (data == null) {
                dUI84().egsKh().eszJ2B0a("Activity intent has no data. Preview Mode was not enabled.");
                return;
            }
            String queryParameter = data.getQueryParameter("sgtm_debug_enable");
            if (queryParameter == null || !queryParameter.equals("1")) {
                dUI84().egsKh().eszJ2B0a("Preview Mode was not enabled.");
                eLbhX59K().myMyVU(null);
                return;
            }
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            dUI84().egsKh().aXYSYCVY("Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            eLbhX59K().myMyVU(queryParameter2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public final void cn2fu(String str, String str2, Object obj, boolean z10, long j10) {
        int iIQPti;
        int length;
        if (str == null) {
            str = CJRConstants.APP;
        }
        String str3 = str;
        if (z10) {
            iIQPti = oZ7qYn().iQPti(str2);
        } else {
            UmEcNy umEcNyOZ7qYn = oZ7qYn();
            if (!umEcNyOZ7qYn.sgCXktTD("user property", str2)) {
                iIQPti = 6;
            } else if (!umEcNyOZ7qYn.e13FQ6("user property", EIrKRl7y.eszJ2B0a, str2)) {
                iIQPti = 15;
            } else if (umEcNyOZ7qYn.oFBLnx7("user property", 24, str2)) {
                iIQPti = 0;
            } else {
                iIQPti = 6;
            }
        }
        if (iIQPti != 0) {
            oZ7qYn();
            String strEgsKh = UmEcNy.egsKh(str2, 24, true);
            length = str2 != null ? str2.length() : 0;
            this.eszJ2B0a.d3penA();
            UmEcNy.fIz14cTt(this.bsO5Vo, iIQPti, "_ev", strEgsKh, length);
            return;
        }
        if (obj == null) {
            pXVfQS(str3, str2, j10, null);
            return;
        }
        int iN84TFkA9 = oZ7qYn().n84TFkA9(str2, obj);
        if (iN84TFkA9 == 0) {
            Object objU4hrVG5i = oZ7qYn().u4hrVG5i(str2, obj);
            if (objU4hrVG5i != null) {
                pXVfQS(str3, str2, j10, objU4hrVG5i);
                return;
            }
            return;
        }
        oZ7qYn();
        String strEgsKh2 = UmEcNy.egsKh(str2, 24, true);
        length = ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0;
        this.eszJ2B0a.d3penA();
        UmEcNy.fIz14cTt(this.bsO5Vo, iN84TFkA9, "_ev", strEgsKh2, length);
    }

    public final /* synthetic */ void d3penA(SharedPreferences sharedPreferences, String str) {
        if ("IABTCF_TCString".equals(str)) {
            dUI84().ceTXybVl().eszJ2B0a("IABTCF_TCString change picked up in listener.");
            ((XR9Xco) f5zilcb.VVpVRy.uTIfLNK0(this.n84TFkA9)).aXYSYCVY(500L);
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    public final void dhljW(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        boolean z13;
        long j11;
        long j12;
        String str4;
        Object obj;
        int length;
        String str5 = str;
        f5zilcb.VVpVRy.dUI84(str5);
        f5zilcb.VVpVRy.uTIfLNK0(bundle);
        q1ORKN();
        oyaOvpOs();
        if (!this.eszJ2B0a.uYRSwDm()) {
            dUI84().jdF33N().eszJ2B0a("Event not sent since app measurement is disabled");
            return;
        }
        List listFk0tr = uYRSwDm().fk0tr();
        if (listFk0tr != null && !listFk0tr.contains(str2)) {
            dUI84().jdF33N().eLbhX59K("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!this.osx7Pl0E) {
            this.osx7Pl0E = true;
            try {
                try {
                    (!this.eszJ2B0a.jAM6dcNA() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, zza().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, zza());
                } catch (Exception e10) {
                    dUI84().d3penA().aXYSYCVY("Failed to invoke Tag Manager's initialize() method", e10);
                }
            } catch (ClassNotFoundException unused) {
                dUI84().egsKh().eszJ2B0a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey(p497q7.SFMiYa.GCLID)) {
            gbFHS2("auto", "_lgclid", bundle.getString(p497q7.SFMiYa.GCLID), zzb().currentTimeMillis());
        }
        QFe8e qFe8e = this;
        if (z10 && UmEcNy.bJd1xA(str2)) {
            qFe8e.oZ7qYn().myMyVU(bundle, qFe8e.osx7Pl0E().eTQUrp.eszJ2B0a());
        }
        if (!z12 && !"_iap".equals(str2)) {
            UmEcNy umEcNyD3penA = qFe8e.eszJ2B0a.d3penA();
            int i10 = 2;
            if (umEcNyD3penA.sgCXktTD(GAUtil.EVENT, str2)) {
                if (!umEcNyD3penA.ajI4U(GAUtil.EVENT, GYgUjW6.eszJ2B0a, GYgUjW6.aXYSYCVY, str2)) {
                    i10 = 13;
                } else if (umEcNyD3penA.oFBLnx7(GAUtil.EVENT, 40, str2)) {
                    i10 = 0;
                }
            }
            if (i10 != 0) {
                qFe8e.dUI84().fk0tr().aXYSYCVY("Invalid public event name. Event will not be logged (FE)", qFe8e.ivfTYNl().eLbhX59K(str2));
                qFe8e.eszJ2B0a.d3penA();
                String strEgsKh = UmEcNy.egsKh(str2, 40, true);
                length = str2 != null ? str2.length() : 0;
                qFe8e.eszJ2B0a.d3penA();
                UmEcNy.fIz14cTt(qFe8e.bsO5Vo, i10, "_ev", strEgsKh, length);
                return;
            }
        }
        ZNtCTIY zNtCTIYETQUrp = qFe8e.rJCQt16().eTQUrp(false);
        if (zNtCTIYETQUrp != null && !bundle.containsKey("_sc")) {
            zNtCTIYETQUrp.zDWsfFRp = true;
        }
        UmEcNy.aNB31q(zNtCTIYETQUrp, bundle, z10 && !z12);
        boolean zEquals = "am".equals(str5);
        boolean zR5PETn = UmEcNy.r5PETn(str2);
        if (z10 && qFe8e.zDWsfFRp != null && !zR5PETn && !zEquals) {
            qFe8e.dUI84().jdF33N().eLbhX59K("Passing event to registered event handler (FE)", qFe8e.ivfTYNl().eLbhX59K(str2), qFe8e.ivfTYNl().eszJ2B0a(bundle));
            f5zilcb.VVpVRy.uTIfLNK0(qFe8e.zDWsfFRp);
            qFe8e.zDWsfFRp.eszJ2B0a(str5, str2, bundle, j10);
            return;
        }
        long j13 = j10;
        if (qFe8e.eszJ2B0a.rJCQt16()) {
            int iOyaOvpOs = qFe8e.oZ7qYn().oyaOvpOs(str2);
            if (iOyaOvpOs != 0) {
                qFe8e.dUI84().fk0tr().aXYSYCVY("Invalid event name. Event will not be logged (FE)", qFe8e.ivfTYNl().eLbhX59K(str2));
                qFe8e.oZ7qYn();
                String strEgsKh2 = UmEcNy.egsKh(str2, 40, true);
                length = str2 != null ? str2.length() : 0;
                qFe8e.eszJ2B0a.d3penA();
                UmEcNy.sVizei(qFe8e.bsO5Vo, str3, iOyaOvpOs, "_ev", strEgsKh2, length);
                return;
            }
            Bundle bundleJdF33N = qFe8e.oZ7qYn().jdF33N(str3, str2, bundle, an89d.W7Cnq5.eLbhX59K("_o", "_sn", "_sc", "_si"), z12);
            f5zilcb.VVpVRy.uTIfLNK0(bundleJdF33N);
            if (qFe8e.rJCQt16().eTQUrp(false) == null || !"_ae".equals(str2)) {
                z13 = zEquals;
                j11 = 0;
            } else {
                OCAzv oCAzv = qFe8e.rtsRj().osx7Pl0E;
                j11 = 0;
                long jEszJ2B0a = oCAzv.zDWsfFRp.zzb().eszJ2B0a();
                z13 = zEquals;
                long j14 = jEszJ2B0a - oCAzv.aXYSYCVY;
                oCAzv.aXYSYCVY = jEszJ2B0a;
                if (j14 > 0) {
                    qFe8e.oZ7qYn().f4bPf(bundleJdF33N, j14);
                }
            }
            if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                UmEcNy umEcNyOZ7qYn = qFe8e.oZ7qYn();
                String string = bundleJdF33N.getString("_ffr");
                if (an89d.NUIvmoc.eszJ2B0a(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                if (Objects.equals(string, umEcNyOZ7qYn.osx7Pl0E().c1pvtY.eszJ2B0a())) {
                    umEcNyOZ7qYn.dUI84().jdF33N().eszJ2B0a("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                umEcNyOZ7qYn.osx7Pl0E().c1pvtY.aXYSYCVY(string);
            } else if ("_ae".equals(str2)) {
                String strEszJ2B0a = qFe8e.oZ7qYn().osx7Pl0E().c1pvtY.eszJ2B0a();
                if (!TextUtils.isEmpty(strEszJ2B0a)) {
                    bundleJdF33N.putString("_ffr", strEszJ2B0a);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleJdF33N);
            boolean zJdF33N = qFe8e.eLbhX59K().jAM6dcNA(Qq2TyU2J.pwNLHN6) ? qFe8e.rtsRj().jdF33N() : qFe8e.osx7Pl0E().n84TFkA9.aXYSYCVY();
            if (qFe8e.osx7Pl0E().jAM6dcNA.eszJ2B0a() > j11 && qFe8e.osx7Pl0E().c1pvtY(j13) && zJdF33N) {
                qFe8e.dUI84().ceTXybVl().eszJ2B0a("Current session is expired, remove the session number, ID, and engagement time");
                j12 = j11;
                str4 = "_ae";
                gbFHS2("auto", "_sid", null, qFe8e.zzb().currentTimeMillis());
                gbFHS2("auto", "_sno", null, zzb().currentTimeMillis());
                gbFHS2("auto", "_se", null, zzb().currentTimeMillis());
                qFe8e = this;
                qFe8e.osx7Pl0E().rtsRj.aXYSYCVY(j12);
            } else {
                j12 = j11;
                str4 = "_ae";
            }
            if (bundleJdF33N.getLong("extend_session", j12) == 1) {
                qFe8e.dUI84().ceTXybVl().eszJ2B0a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                qFe8e.eszJ2B0a.ceTXybVl().ivfTYNl.aXYSYCVY(j13, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleJdF33N.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                String str6 = (String) obj2;
                if (str6 != null) {
                    qFe8e.oZ7qYn();
                    Bundle[] bundleArrK1RnCK1W = UmEcNy.k1RnCK1W(bundleJdF33N.get(str6));
                    if (bundleArrK1RnCK1W != null) {
                        bundleJdF33N.putParcelableArray(str6, bundleArrK1RnCK1W);
                    }
                }
            }
            int i12 = 0;
            while (i12 < arrayList.size()) {
                ArrayList arrayList3 = arrayList;
                Bundle bundleWtGiK9b = (Bundle) arrayList3.get(i12);
                String str7 = i12 != 0 ? "_ep" : str2;
                bundleWtGiK9b.putString("_o", str5);
                if (z11) {
                    obj = null;
                    bundleWtGiK9b = qFe8e.oZ7qYn().wtGiK9b(bundleWtGiK9b, null);
                } else {
                    obj = null;
                }
                String str8 = str5;
                Bundle bundle2 = bundleWtGiK9b;
                qFe8e.jAM6dcNA().myMyVU(new zzbh(str7, new zzbc(bundleWtGiK9b), str8, j13), str3);
                if (!z13) {
                    Iterator it2 = qFe8e.ivfTYNl.iterator();
                    while (it2.hasNext()) {
                        ((QLQNwrw) it2.next()).eszJ2B0a(str, str2, new Bundle(bundle2), j10);
                    }
                }
                i12++;
                str5 = str;
                j13 = j10;
                arrayList = arrayList3;
            }
            if (qFe8e.rJCQt16().eTQUrp(false) == null || !str4.equals(str2)) {
                return;
            }
            qFe8e.rtsRj().wtGiK9b(true, true, qFe8e.zzb().eszJ2B0a());
        }
    }

    public final /* synthetic */ void e13FQ6(AtomicReference atomicReference) {
        Bundle bundleEszJ2B0a = osx7Pl0E().mTWLV.eszJ2B0a();
        Eu8HaRy eu8HaRyJAM6dcNA = jAM6dcNA();
        if (bundleEszJ2B0a == null) {
            bundleEszJ2B0a = new Bundle();
        }
        eu8HaRyJAM6dcNA.fIz14cTt(atomicReference, bundleEszJ2B0a);
    }

    @Override // bcbyb2.JyjRhy
    public final boolean eImdmIyv() {
        return false;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final void egsKh(long j10, boolean z10) {
        q1ORKN();
        oyaOvpOs();
        dUI84().jdF33N().eszJ2B0a("Resetting analytics data (FE)");
        IeaDhWyT ieaDhWyTRtsRj = rtsRj();
        ieaDhWyTRtsRj.q1ORKN();
        ieaDhWyTRtsRj.osx7Pl0E.aXYSYCVY();
        uYRSwDm().z3luKc();
        boolean zUYRSwDm = this.eszJ2B0a.uYRSwDm();
        JWMyM jWMyMOsx7Pl0E = osx7Pl0E();
        jWMyMOsx7Pl0E.dUI84.aXYSYCVY(j10);
        if (!TextUtils.isEmpty(jWMyMOsx7Pl0E.osx7Pl0E().c1pvtY.eszJ2B0a())) {
            jWMyMOsx7Pl0E.c1pvtY.aXYSYCVY(null);
        }
        jWMyMOsx7Pl0E.jAM6dcNA.aXYSYCVY(0L);
        jWMyMOsx7Pl0E.rtsRj.aXYSYCVY(0L);
        if (!jWMyMOsx7Pl0E.eLbhX59K().kOOHmYh()) {
            jWMyMOsx7Pl0E.gA0EO(!zUYRSwDm);
        }
        jWMyMOsx7Pl0E.eImdmIyv.aXYSYCVY(null);
        jWMyMOsx7Pl0E.mK94T.aXYSYCVY(0L);
        jWMyMOsx7Pl0E.eTQUrp.aXYSYCVY(null);
        if (z10) {
            jAM6dcNA().oqgjooY();
        }
        rtsRj().ivfTYNl.eszJ2B0a();
        this.jAM6dcNA = !zUYRSwDm;
    }

    public final void elpzZmY(long j10) {
        qLLw0g().nyeBEo(new MYv3LMK(this, j10));
    }

    public final /* synthetic */ void f4bPf(Bundle bundle) {
        Bundle bundleBYzRfh = bundle.isEmpty() ? bundle : bYzRfh(bundle);
        osx7Pl0E().eTQUrp.aXYSYCVY(bundleBYzRfh);
        if (!bundle.isEmpty() || eLbhX59K().jAM6dcNA(Qq2TyU2J.k3b39g5)) {
            jAM6dcNA().eTQUrp(bundleBYzRfh);
        }
    }

    public final void fIz14cTt(MoZI6DVe moZI6DVe, long j10, boolean z10) {
        MoZI6DVe moZI6DVe2;
        boolean z11;
        MoZI6DVe moZI6DVeMTWLV;
        boolean zN84TFkA9;
        boolean z12;
        oyaOvpOs();
        int iAXYSYCVY = moZI6DVe.aXYSYCVY();
        if (OTXTuV.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.pjLCAo)) {
            if (iAXYSYCVY != -10) {
                U8IuGi0 u8IuGi0OyaOvpOs = moZI6DVe.oyaOvpOs();
                U8IuGi0 u8IuGi0 = U8IuGi0.UNINITIALIZED;
                if (u8IuGi0OyaOvpOs == u8IuGi0 && moZI6DVe.bsO5Vo() == u8IuGi0) {
                    dUI84().f4bPf().eszJ2B0a("Ignoring empty consent settings");
                    return;
                }
            }
        } else if (iAXYSYCVY != -10 && moZI6DVe.sMxPLer() == null && moZI6DVe.c1pvtY() == null) {
            dUI84().f4bPf().eszJ2B0a("Discarding empty consent settings");
            return;
        }
        synchronized (this.oZ7qYn) {
            try {
                moZI6DVe2 = this.uYRSwDm;
                z11 = false;
                if (MoZI6DVe.q1ORKN(iAXYSYCVY, moZI6DVe2.aXYSYCVY())) {
                    zN84TFkA9 = moZI6DVe.n84TFkA9(this.uYRSwDm);
                    if (moZI6DVe.nyeBEo() && !this.uYRSwDm.nyeBEo()) {
                        z11 = true;
                    }
                    moZI6DVeMTWLV = moZI6DVe.mTWLV(this.uYRSwDm);
                    this.uYRSwDm = moZI6DVeMTWLV;
                    z12 = z11;
                    z11 = true;
                } else {
                    moZI6DVeMTWLV = moZI6DVe;
                    zN84TFkA9 = false;
                    z12 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z11) {
            dUI84().egsKh().aXYSYCVY("Ignoring lower-priority consent settings, proposed settings", moZI6DVeMTWLV);
            return;
        }
        long andIncrement = this.yxejkub.getAndIncrement();
        if (zN84TFkA9) {
            pjLCAo(null);
            JdrFMi jdrFMi = new JdrFMi(this, moZI6DVeMTWLV, j10, andIncrement, z12, moZI6DVe2);
            if (!z10) {
                qLLw0g().gA0EO(jdrFMi);
                return;
            } else {
                q1ORKN();
                jdrFMi.run();
                return;
            }
        }
        MOQYNQe mOQYNQe = new MOQYNQe(this, moZI6DVeMTWLV, andIncrement, z12, moZI6DVe2);
        if (z10) {
            q1ORKN();
            mOQYNQe.run();
        } else if (iAXYSYCVY == 30 || iAXYSYCVY == -10) {
            qLLw0g().gA0EO(mOQYNQe);
        } else {
            qLLw0g().nyeBEo(mOQYNQe);
        }
    }

    public final Map fk0tr(String str, String str2, boolean z10) {
        if (qLLw0g().egsKh()) {
            dUI84().gA0EO().eszJ2B0a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (LNd998w.eszJ2B0a()) {
            dUI84().gA0EO().eszJ2B0a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.eszJ2B0a.qLLw0g().oyaOvpOs(atomicReference, SprintConfig.DEFAULT_CACHE_TIMEOUT, "get user properties", new QYn9P(this, atomicReference, null, str, str2, z10));
        List<zzok> list = (List) atomicReference.get();
        if (list == null) {
            dUI84().gA0EO().aXYSYCVY("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z10));
            return Collections.EMPTY_MAP;
        }
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR(list.size());
        for (zzok zzokVar : list) {
            Object objZza = zzokVar.zza();
            if (objZza != null) {
                mY3jR.put(zzokVar.vo5p9AUA, objZza);
            }
        }
        return mY3jR;
    }

    public final void g6RGH0(Bundle bundle) {
        if (eLbhX59K().jAM6dcNA(Qq2TyU2J.iQJlO)) {
            final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
            qLLw0g().nyeBEo(new Runnable() { // from class: bcbyb2.WywG0aI
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.bJd1xA(bundle2);
                }
            });
        }
    }

    public final ArrayList gA0EO(String str, String str2) {
        if (qLLw0g().egsKh()) {
            dUI84().gA0EO().eszJ2B0a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (LNd998w.eszJ2B0a()) {
            dUI84().gA0EO().eszJ2B0a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.eszJ2B0a.qLLw0g().oyaOvpOs(atomicReference, SprintConfig.DEFAULT_CACHE_TIMEOUT, "get conditional user properties", new I6nB5EO(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return UmEcNy.pGHyP(list);
        }
        dUI84().gA0EO().aXYSYCVY("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final void gGesuy64() {
        zznk zznkVar;
        androidx.privacysandbox.ads.adservices.java.measurement.MY3jR mY3jRXAepMXB;
        q1ORKN();
        this.uTIfLNK0 = false;
        if (u4hrVG5i().isEmpty() || this.rjljd6i || (zznkVar = (zznk) u4hrVG5i().poll()) == null || (mY3jRXAepMXB = oZ7qYn().xAepMXB()) == null) {
            return;
        }
        this.rjljd6i = true;
        dUI84().ceTXybVl().aXYSYCVY("Registering trigger URI", zznkVar.njNibPNp);
        kh5243.N1vNRFSd n1vNRFSdELbhX59K = mY3jRXAepMXB.eLbhX59K(Uri.parse(zznkVar.njNibPNp));
        if (n1vNRFSdELbhX59K == null) {
            this.rjljd6i = false;
            u4hrVG5i().add(zznkVar);
            return;
        }
        if (!eLbhX59K().jAM6dcNA(Qq2TyU2J.rD35B)) {
            SparseArray sparseArrayCeTXybVl = osx7Pl0E().ceTXybVl();
            sparseArrayCeTXybVl.put(zznkVar.gmzPK, Long.valueOf(zznkVar.vo5p9AUA));
            osx7Pl0E().oyaOvpOs(sparseArrayCeTXybVl);
        }
        kh5243.RFQ3AA8.eszJ2B0a(n1vNRFSdELbhX59K, new TtSjNo(this, zznkVar), new U7YhE89I(this));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    public final void gbFHS2(String str, String str2, Object obj, long j10) {
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.dUI84(str2);
        q1ORKN();
        oyaOvpOs();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    String lowerCase = str3.toLowerCase(Locale.ENGLISH);
                    String str4 = SDKConstants.FALSE;
                    Long lValueOf = Long.valueOf(SDKConstants.FALSE.equals(lowerCase) ? 1L : 0L);
                    MF0hzK mF0hzK = osx7Pl0E().yxejkub;
                    if (lValueOf.longValue() == 1) {
                        str4 = "true";
                    }
                    mF0hzK.aXYSYCVY(str4);
                    obj = lValueOf;
                } else if (obj == null) {
                    osx7Pl0E().yxejkub.aXYSYCVY("unset");
                }
                str2 = "_npa";
            } else if (obj == null) {
                osx7Pl0E().yxejkub.aXYSYCVY("unset");
                str2 = "_npa";
            }
            dUI84().ceTXybVl().eLbhX59K("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
        }
        String str5 = str2;
        Object obj2 = obj;
        if (!this.eszJ2B0a.uYRSwDm()) {
            dUI84().ceTXybVl().eszJ2B0a("User property not set since app measurement is disabled");
        } else if (this.eszJ2B0a.rJCQt16()) {
            jAM6dcNA().sgXstV(new zzok(str5, j10, obj2, str));
        }
    }

    public final void hFmLjv(boolean z10) {
        if (zza().getApplicationContext() instanceof Application) {
            Application application = (Application) zza().getApplicationContext();
            if (this.eLbhX59K == null) {
                this.eLbhX59K = new ZDPWXd(this);
            }
            if (z10) {
                application.unregisterActivityLifecycleCallbacks(this.eLbhX59K);
                application.registerActivityLifecycleCallbacks(this.eLbhX59K);
                dUI84().ceTXybVl().eszJ2B0a("Registered activity lifecycle callback");
            }
        }
    }

    public final void htsFy(String str, String str2, long j10, Bundle bundle) {
        q1ORKN();
        dhljW(str, str2, j10, bundle, true, this.zDWsfFRp == null || UmEcNy.r5PETn(str2), true, null);
    }

    public final Boolean iQPti() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) qLLw0g().oyaOvpOs(atomicReference, 15000L, "boolean test flag value", new OeX8efFe(this, atomicReference));
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    public final void ixFdeR(String str, String str2, Bundle bundle) {
        q1ORKN();
        htsFy(str, str2, zzb().currentTimeMillis(), bundle);
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Eu8HaRy jAM6dcNA() {
        return super.jAM6dcNA();
    }

    public final void jQ1un5PA(final Bundle bundle, final long j10) {
        qLLw0g().gA0EO(new Runnable() { // from class: bcbyb2.DztMZac
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.sgXstV(bundle, j10);
            }
        });
    }

    public final void jwHWK() {
        q1ORKN();
        dUI84().jdF33N().eszJ2B0a("Register tcfPrefChangeListener.");
        if (this.oyaOvpOs == null) {
            this.n84TFkA9 = new PYjlD(this, this.eszJ2B0a);
            this.oyaOvpOs = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: bcbyb2.SbVH8J
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    this.njNibPNp.d3penA(sharedPreferences, str);
                }
            };
        }
        osx7Pl0E().fk0tr().registerOnSharedPreferenceChangeListener(this.oyaOvpOs);
    }

    public final String k1RnCK1W() {
        ZNtCTIY zNtCTIYYdGaB1bU = this.eszJ2B0a.z3luKc().ydGaB1bU();
        if (zNtCTIYYdGaB1bU != null) {
            return zNtCTIYYdGaB1bU.eszJ2B0a;
        }
        return null;
    }

    public final void kOOHmYh(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3) {
        qLLw0g().nyeBEo(new RB7yZ(this, mkXy0K3));
    }

    public final void m7KrVcu(QLQNwrw qLQNwrw) {
        oyaOvpOs();
        f5zilcb.VVpVRy.uTIfLNK0(qLQNwrw);
        if (this.ivfTYNl.add(qLQNwrw)) {
            return;
        }
        dUI84().d3penA().eszJ2B0a("OnEventListener already registered");
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ QFe8e mTWLV() {
        return super.mTWLV();
    }

    public final void myMyVU(Bundle bundle, int i10, long j10) {
        oyaOvpOs();
        String strQLLw0g = MoZI6DVe.qLLw0g(bundle);
        if (strQLLw0g != null) {
            dUI84().f4bPf().aXYSYCVY("Ignoring invalid consent setting", strQLLw0g);
            dUI84().f4bPf().eszJ2B0a("Valid consent values are 'granted', 'denied'");
        }
        boolean zEgsKh = qLLw0g().egsKh();
        MoZI6DVe moZI6DVeOsx7Pl0E = MoZI6DVe.osx7Pl0E(bundle, i10);
        if (moZI6DVeOsx7Pl0E.wtGiK9b()) {
            fIz14cTt(moZI6DVeOsx7Pl0E, j10, zEgsKh);
        }
        LksRT6 lksRT6AXYSYCVY = LksRT6.aXYSYCVY(bundle, i10);
        if (lksRT6AXYSYCVY.qLLw0g()) {
            ydGaB1bU(lksRT6AXYSYCVY, zEgsKh);
        }
        Boolean boolIvfTYNl = LksRT6.ivfTYNl(bundle);
        if (boolIvfTYNl != null) {
            supclA(i10 == -30 ? "tcf" : CJRConstants.APP, "allow_personalized_ads", boolIvfTYNl.toString(), false);
        }
    }

    public final void nCkWf(Bundle bundle) {
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        qLLw0g().nyeBEo(new Runnable() { // from class: bcbyb2.Vaeqw
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.f4bPf(bundle2);
            }
        });
    }

    public final void nZaGFW() {
        if (LIN30P.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.pfHToxF)) {
            if (qLLw0g().egsKh()) {
                dUI84().gA0EO().eszJ2B0a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (LNd998w.eszJ2B0a()) {
                dUI84().gA0EO().eszJ2B0a("Cannot get trigger URIs from main thread");
                return;
            }
            oyaOvpOs();
            dUI84().ceTXybVl().eszJ2B0a("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            qLLw0g().oyaOvpOs(atomicReference, SprintConfig.DEFAULT_CACHE_TIMEOUT, "get trigger URIs", new Runnable() { // from class: bcbyb2.AZpXlk8
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.e13FQ6(atomicReference);
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                dUI84().gA0EO().eszJ2B0a("Timed out waiting for get trigger URIs");
            } else {
                qLLw0g().nyeBEo(new Runnable() { // from class: bcbyb2.FUFQHvXg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.qCP0O(list);
                    }
                });
            }
        }
    }

    public final void oFBLnx7(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        if (str == null) {
            str = CJRConstants.APP;
        }
        String str3 = str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            rJCQt16().z3luKc(bundle2, j10);
        } else {
            tV9jQB5(str3, str2, j10, bundle2, z11, !z11 || this.zDWsfFRp == null || UmEcNy.r5PETn(str2), z10, null);
        }
    }

    public final void oG3PNj() {
        q1ORKN();
        dUI84().jdF33N().eszJ2B0a("Handle tcf update.");
        JM2ea8B jM2ea8BELbhX59K = JM2ea8B.eLbhX59K(osx7Pl0E().fk0tr());
        dUI84().ceTXybVl().aXYSYCVY("Tcf preferences read", jM2ea8BELbhX59K);
        if (osx7Pl0E().eTQUrp(jM2ea8BELbhX59K)) {
            Bundle bundleAXYSYCVY = jM2ea8BELbhX59K.aXYSYCVY();
            dUI84().ceTXybVl().aXYSYCVY("Consent generated from Tcf", bundleAXYSYCVY);
            if (bundleAXYSYCVY != Bundle.EMPTY) {
                myMyVU(bundleAXYSYCVY, -30, zzb().currentTimeMillis());
            }
            Bundle bundle = new Bundle();
            bundle.putString("_tcfd", jM2ea8BELbhX59K.ivfTYNl());
            ixFdeR("auto", "_tcf", bundle);
        }
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    public final void oZuW0(Bundle bundle, long j10) {
        f5zilcb.VVpVRy.uTIfLNK0(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            dUI84().d3penA().eszJ2B0a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        f5zilcb.VVpVRy.uTIfLNK0(bundle2);
        G3aFYR0.eszJ2B0a(bundle2, "app_id", String.class, null);
        G3aFYR0.eszJ2B0a(bundle2, "origin", String.class, null);
        G3aFYR0.eszJ2B0a(bundle2, "name", String.class, null);
        G3aFYR0.eszJ2B0a(bundle2, "value", Object.class, null);
        G3aFYR0.eszJ2B0a(bundle2, "trigger_event_name", String.class, null);
        G3aFYR0.eszJ2B0a(bundle2, "trigger_timeout", Long.class, 0L);
        G3aFYR0.eszJ2B0a(bundle2, "timed_out_event_name", String.class, null);
        G3aFYR0.eszJ2B0a(bundle2, "timed_out_event_params", Bundle.class, null);
        G3aFYR0.eszJ2B0a(bundle2, "triggered_event_name", String.class, null);
        G3aFYR0.eszJ2B0a(bundle2, "triggered_event_params", Bundle.class, null);
        G3aFYR0.eszJ2B0a(bundle2, "time_to_live", Long.class, 0L);
        G3aFYR0.eszJ2B0a(bundle2, "expired_event_name", String.class, null);
        G3aFYR0.eszJ2B0a(bundle2, "expired_event_params", Bundle.class, null);
        f5zilcb.VVpVRy.dUI84(bundle2.getString("name"));
        f5zilcb.VVpVRy.dUI84(bundle2.getString("origin"));
        f5zilcb.VVpVRy.uTIfLNK0(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j10);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (oZ7qYn().iQPti(string) != 0) {
            dUI84().gA0EO().aXYSYCVY("Invalid conditional user property name", ivfTYNl().dUI84(string));
            return;
        }
        if (oZ7qYn().n84TFkA9(string, obj) != 0) {
            dUI84().gA0EO().eLbhX59K("Invalid conditional user property value", ivfTYNl().dUI84(string), obj);
            return;
        }
        Object objU4hrVG5i = oZ7qYn().u4hrVG5i(string, obj);
        if (objU4hrVG5i == null) {
            dUI84().gA0EO().eLbhX59K("Unable to normalize conditional user property value", ivfTYNl().dUI84(string), obj);
            return;
        }
        G3aFYR0.aXYSYCVY(bundle2, objU4hrVG5i);
        long j11 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j11 > 15552000000L || j11 < 1)) {
            dUI84().gA0EO().eLbhX59K("Invalid conditional user property timeout", ivfTYNl().dUI84(string), Long.valueOf(j11));
            return;
        }
        long j12 = bundle2.getLong("time_to_live");
        if (j12 > 15552000000L || j12 < 1) {
            dUI84().gA0EO().eLbhX59K("Invalid conditional user property time to live", ivfTYNl().dUI84(string), Long.valueOf(j12));
        } else {
            qLLw0g().nyeBEo(new W5mV2ako(this, bundle2));
        }
    }

    public final void oqgjooY(final String str, long j10) {
        if (str != null && TextUtils.isEmpty(str)) {
            this.eszJ2B0a.dUI84().d3penA().eszJ2B0a("User ID must be non-empty or null");
        } else {
            qLLw0g().nyeBEo(new Runnable() { // from class: bcbyb2.D04vrp
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.xAepMXB(str);
                }
            });
            cn2fu(null, "_id", str, true, j10);
        }
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    public final Integer pGHyP() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) qLLw0g().oyaOvpOs(atomicReference, 15000L, "int test flag value", new ZT9LCB5(this, atomicReference));
    }

    public final String pIeOLUO0() {
        if (this.eszJ2B0a.f4bPf() != null) {
            return this.eszJ2B0a.f4bPf();
        }
        try {
            return new YcfoFJkg(zza(), this.eszJ2B0a.ydGaB1bU()).aXYSYCVY("google_app_id");
        } catch (IllegalStateException e10) {
            this.eszJ2B0a.dUI84().gA0EO().aXYSYCVY("getGoogleAppId failed with exception", e10);
            return null;
        }
    }

    public final void pXVfQS(String str, String str2, long j10, Object obj) {
        qLLw0g().nyeBEo(new SQB1Upd(this, str, str2, obj, j10));
    }

    public final void pfHToxF() {
        QFe8e qFe8e;
        q1ORKN();
        String strEszJ2B0a = osx7Pl0E().yxejkub.eszJ2B0a();
        if (strEszJ2B0a == null) {
            qFe8e = this;
        } else if ("unset".equals(strEszJ2B0a)) {
            qFe8e = this;
            qFe8e.gbFHS2(CJRConstants.APP, "_npa", null, zzb().currentTimeMillis());
        } else {
            gbFHS2(CJRConstants.APP, "_npa", Long.valueOf("true".equals(strEszJ2B0a) ? 1L : 0L), zzb().currentTimeMillis());
            qFe8e = this;
        }
        if (!qFe8e.eszJ2B0a.uYRSwDm() || !qFe8e.jAM6dcNA) {
            dUI84().jdF33N().eszJ2B0a("Updating Scion state (FE)");
            jAM6dcNA().dhljW();
        } else {
            dUI84().jdF33N().eszJ2B0a("Recording app launch after enabling measurement for the first time (FE)");
            sgCXktTD();
            rtsRj().ivfTYNl.eszJ2B0a();
            qLLw0g().nyeBEo(new Htm2j0A(this));
        }
    }

    public final void pjLCAo(String str) {
        this.dUI84.set(str);
    }

    public final void pv6OM() {
        if (!(zza().getApplicationContext() instanceof Application) || this.eLbhX59K == null) {
            return;
        }
        ((Application) zza().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.eLbhX59K);
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    public final /* synthetic */ void qCP0O(List list) {
        q1ORKN();
        if (Build.VERSION.SDK_INT >= 30) {
            SparseArray sparseArrayCeTXybVl = osx7Pl0E().ceTXybVl();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                zznk zznkVar = (zznk) it2.next();
                if (!sparseArrayCeTXybVl.contains(zznkVar.gmzPK) || ((Long) sparseArrayCeTXybVl.get(zznkVar.gmzPK)).longValue() < zznkVar.vo5p9AUA) {
                    u4hrVG5i().add(zznkVar);
                }
            }
            gGesuy64();
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    public final boolean r5PETn() {
        return this.uTIfLNK0;
    }

    public final Double rCZ0V() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) qLLw0g().oyaOvpOs(atomicReference, 15000L, "double test flag value", new F0vTb(this, atomicReference));
    }

    public final void rD35B(QLQNwrw qLQNwrw) {
        oyaOvpOs();
        f5zilcb.VVpVRy.uTIfLNK0(qLQNwrw);
        if (this.ivfTYNl.remove(qLQNwrw)) {
            return;
        }
        dUI84().d3penA().eszJ2B0a("OnEventListener had not been registered");
    }

    public final void rE2D9ww() {
        q1ORKN();
        if (osx7Pl0E().bsO5Vo.aXYSYCVY()) {
            dUI84().jdF33N().eszJ2B0a("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jEszJ2B0a = osx7Pl0E().sMxPLer.eszJ2B0a();
        osx7Pl0E().sMxPLer.aXYSYCVY(1 + jEszJ2B0a);
        if (jEszJ2B0a >= 5) {
            dUI84().d3penA().eszJ2B0a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            osx7Pl0E().bsO5Vo.eszJ2B0a(true);
        } else {
            if (this.rtsRj == null) {
                this.rtsRj = new PwmNtje(this, this.eszJ2B0a);
            }
            this.rtsRj.aXYSYCVY(0L);
        }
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

    public final void rxiMtKDl(Bundle bundle) {
        oZuW0(bundle, zzb().currentTimeMillis());
    }

    public final void sVizei(UyXz6Ev uyXz6Ev) {
        UyXz6Ev uyXz6Ev2;
        q1ORKN();
        oyaOvpOs();
        if (uyXz6Ev != null && uyXz6Ev != (uyXz6Ev2 = this.zDWsfFRp)) {
            f5zilcb.VVpVRy.jAM6dcNA(uyXz6Ev2 == null, "EventInterceptor already set.");
        }
        this.zDWsfFRp = uyXz6Ev;
    }

    public final void sgCXktTD() {
        q1ORKN();
        oyaOvpOs();
        if (this.eszJ2B0a.rJCQt16()) {
            Boolean boolGA0EO = eLbhX59K().gA0EO("google_analytics_deferred_deep_link_enabled");
            if (boolGA0EO != null && boolGA0EO.booleanValue()) {
                dUI84().jdF33N().eszJ2B0a("Deferred Deep Link feature enabled.");
                qLLw0g().nyeBEo(new Runnable() { // from class: bcbyb2.GSI43m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.rE2D9ww();
                    }
                });
            }
            jAM6dcNA().bzHsCEa();
            this.jAM6dcNA = false;
            String strANB31q = osx7Pl0E().aNB31q();
            if (TextUtils.isEmpty(strANB31q)) {
                return;
            }
            zDWsfFRp().uYRSwDm();
            if (strANB31q.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", strANB31q);
            ixFdeR("auto", "_ou", bundle);
        }
    }

    public final /* synthetic */ void sgXstV(Bundle bundle, long j10) {
        if (TextUtils.isEmpty(uYRSwDm().gA0EO())) {
            myMyVU(bundle, 0, j10);
        } else {
            dUI84().f4bPf().eszJ2B0a("Using developer consent only; google app id found");
        }
    }

    public final void supclA(String str, String str2, Object obj, boolean z10) {
        cn2fu(str, str2, obj, z10, zzb().currentTimeMillis());
    }

    public final void sxIF4R1(String str, String str2, Bundle bundle) {
        oFBLnx7(str, str2, bundle, true, true, zzb().currentTimeMillis());
    }

    public final void tV9jQB5(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        qLLw0g().nyeBEo(new WhHljYR(this, str, str2, j10, UmEcNy.nyeBEo(bundle), z10, z11, z12, str3));
    }

    public final PriorityQueue u4hrVG5i() {
        if (this.q1ORKN == null) {
            this.q1ORKN = new PriorityQueue(Comparator.comparing(new Function() { // from class: bcbyb2.NZ3tK
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(((zznk) obj).vo5p9AUA);
                }
            }, new Comparator() { // from class: bcbyb2.HhNhs
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            }));
        }
        return this.q1ORKN;
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ MY3jR uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ JYfojWs uYRSwDm() {
        return super.uYRSwDm();
    }

    public final void wZvYQ(Boolean bool) {
        oyaOvpOs();
        qLLw0g().nyeBEo(new AX5tPR(this, bool));
    }

    public final void wzitIAJ8(Bundle bundle, long j10) {
        myMyVU(bundle, -20, j10);
    }

    public final /* synthetic */ void xAepMXB(String str) {
        if (uYRSwDm().ceTXybVl(str)) {
            uYRSwDm().z3luKc();
        }
    }

    public final zzak yRhi0ouT() {
        q1ORKN();
        return jAM6dcNA().hOK23P5();
    }

    public final void ydGaB1bU(LksRT6 lksRT6, boolean z10) {
        Wn5N6LvC wn5N6LvC = new Wn5N6LvC(this, lksRT6);
        if (!z10) {
            qLLw0g().nyeBEo(wn5N6LvC);
        } else {
            q1ORKN();
            wn5N6LvC.run();
        }
    }

    public final void yeAakhkZ(boolean z10) {
        oyaOvpOs();
        qLLw0g().nyeBEo(new ER8B1J(this, z10));
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Acgsei yxejkub() {
        return super.yxejkub();
    }

    public final void z3luKc(long j10) {
        pjLCAo(null);
        qLLw0g().nyeBEo(new X6H9XP(this, j10));
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    public final Long zgyCN88q() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) qLLw0g().oyaOvpOs(atomicReference, 15000L, "long test flag value", new LDeUE(this, atomicReference));
    }

    public final void zlPyDfl(String str, String str2, Bundle bundle, String str3) {
        zPJpxWz();
        tV9jQB5(str, str2, zzb().currentTimeMillis(), bundle, false, true, true, str3);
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
