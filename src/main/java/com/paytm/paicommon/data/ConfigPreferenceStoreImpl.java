package com.paytm.paicommon.data;

import C6.AAnYcst;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.paicommon.MY3jR;
import com.paytm.paicommon.O5Z56VT6;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import p282j6.Bv3FS;
import p282j6.RFQ3AA8;
import p466p6.JQAVH;
import p466p6.LNd998w;
import p466p6.N1vNRFSd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class ConfigPreferenceStoreImpl implements RFQ3AA8 {
    public String aNB31q;
    public final LNd998w.MY3jR aXYSYCVY;
    public String bsO5Vo;
    public String bzHsCEa;
    public String c1pvtY;
    public String ceTXybVl;
    public String d3penA;
    public String dUI84;
    public String eImdmIyv;
    public final boolean eLbhX59K;
    public String eTQUrp;
    public String egsKh;
    public final Context eszJ2B0a;
    public String f4bPf;
    public String fIz14cTt;
    public String fk0tr;
    public String gA0EO;
    public String gOqrBax;
    public String hOK23P5;
    public String ivfTYNl;
    public String jAM6dcNA;
    public AAnYcst jNLC3lHE;
    public String jdF33N;
    public SharedPreferences kOOHmYh;
    public String m7KrVcu;
    public String mK94T;
    public String mTWLV;
    public String myMyVU;
    public String n84TFkA9;
    public String nyeBEo;
    public String oZ7qYn;
    public String osx7Pl0E;
    public String oyaOvpOs;
    public String q1ORKN;
    public String qLLw0g;
    public String rJCQt16;
    public String rjljd6i;
    public String rrOpSI;
    public String rtsRj;
    public String sMxPLer;
    public String sVizei;
    public String sgXstV;
    public String uTIfLNK0;
    public String uYRSwDm;
    public final Gson wZvYQ;
    public String wtGiK9b;
    public String ydGaB1bU;
    public String yiLiUsMh;
    public String yxejkub;
    public String z3luKc;
    public String zDWsfFRp;
    public String zPJpxWz;

    public ConfigPreferenceStoreImpl(Context context, LNd998w.MY3jR sdkType, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        this.eszJ2B0a = context;
        this.aXYSYCVY = sdkType;
        this.eLbhX59K = z10;
        this.bzHsCEa = com.paytm.paicommon.AAnYcst.eszJ2B0a.eszJ2B0a(sdkType);
        this.wZvYQ = new Gson();
        oG3PNj();
        if (z10) {
            return;
        }
        yRhi0ouT();
    }

    public final void aB0u11(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zPJpxWz = str;
    }

    public final String aNB31q() {
        String str = this.mTWLV;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("LOCATION_NIGHT_START_HOUR");
        return null;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized String aXYSYCVY() {
        String strSMxPLer;
        strSMxPLer = AAnYcst.sMxPLer(supclA(), jAM6dcNA(), null, false, 4, null);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - getAdvertisementId() : [" + jAM6dcNA() + "] " + strSMxPLer, new Object[0]);
        return strSMxPLer;
    }

    public final String ajI4U() {
        String str = this.zDWsfFRp;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(CJRConstants.USER_ID);
        return null;
    }

    public final String akPTh9t() {
        String str = this.yxejkub;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SECRET_REQUESTER_ID");
        return null;
    }

    public final void asrpyB(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.m7KrVcu = str;
    }

    public final void ax4dV(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rrOpSI = str;
    }

    public final void bJd1xA(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rJCQt16 = str;
    }

    public final void bYzRfh(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.n84TFkA9 = str;
    }

    public final String baBvqf() {
        String str = this.eImdmIyv;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SHOW_DEBUG_LOG");
        return null;
    }

    public final String bsO5Vo() {
        String str = this.m7KrVcu;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("BANK_PUSH_END_POINT");
        return null;
    }

    public final String bzHsCEa() {
        String str = this.q1ORKN;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("RELEASE_VERSION");
        return null;
    }

    public final String c1pvtY() {
        String str = this.ydGaB1bU;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("BANK_SIGNAL_ON_SF");
        return null;
    }

    public final void cNOKsX(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aNB31q = str;
    }

    public final void cSo0B(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dUI84 = str;
    }

    public final String ceTXybVl() {
        String str = this.eTQUrp;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("LAST_LATITUDE");
        return null;
    }

    public final synchronized List cn2fu() {
        List list;
        try {
            String strSMxPLer = AAnYcst.sMxPLer(supclA(), gbFHS2(), null, false, 4, null);
            Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - getSslPinPairs() : [" + gbFHS2() + "] " + strSMxPLer, new Object[0]);
            if (strSMxPLer != null) {
                try {
                    if (strSMxPLer.length() == 0) {
                        list = null;
                    } else {
                        Object objFromJson = new Gson().fromJson(strSMxPLer, new TypeToken<List<? extends Pair<? extends String, ? extends String>>>() { // from class: com.paytm.paicommon.data.ConfigPreferenceStoreImpl$getSslPinPairs$turnsType$1
                        }.getType());
                        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Pair<kotlin.String, kotlin.String>>");
                        list = (List) objFromJson;
                    }
                } catch (Exception e10) {
                    Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).uYRSwDm(e10, "(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ") Error getting SslPinPairs from preference", new Object[0]);
                }
            } else {
                list = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return list;
    }

    public final String d3penA() {
        String str = this.nyeBEo;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("LAST_LONGITUDE");
        return null;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized void dUI84(String str) {
        supclA().wtGiK9b(yiLiUsMh(), str, false);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - setOSLanguage() : [" + yiLiUsMh() + "] " + str, new Object[0]);
    }

    public final String dhljW() {
        String str = this.myMyVU;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SERVER_END_POINTS_BANK");
        return null;
    }

    public final void e0iijGfH(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fk0tr = str;
    }

    public final String e13FQ6() {
        String str = this.mK94T;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("UPLOAD_ON_PAUSE");
        return null;
    }

    public final String eImdmIyv() {
        String str = this.aNB31q;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("BANK_SIGNAL_ON_VERTICAL");
        return null;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized void eLbhX59K(JQAVH jqavh) {
        Float longitude;
        Float latitude;
        Boolean gpslastState;
        Float lastDistanceDelta;
        Long l10;
        Float longitude2;
        Float latitude2;
        try {
            AAnYcst aAnYcstSupclA = supclA();
            float fFloatValue = 0.0f;
            aAnYcstSupclA.mK94T(ceTXybVl(), (jqavh == null || (latitude2 = jqavh.getLatitude()) == null) ? 0.0f : latitude2.floatValue(), false);
            aAnYcstSupclA.mK94T(d3penA(), (jqavh == null || (longitude2 = jqavh.getLongitude()) == null) ? 0.0f : longitude2.floatValue(), false);
            aAnYcstSupclA.nyeBEo(sVizei(), (jqavh == null || (l10 = jqavh.getNet.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns.COLUMN_TIME java.lang.String()) == null) ? 0L : l10.longValue(), false);
            aAnYcstSupclA.mK94T(egsKh(), (jqavh == null || (lastDistanceDelta = jqavh.getLastDistanceDelta()) == null) ? 0.0f : lastDistanceDelta.floatValue(), false);
            aAnYcstSupclA.eImdmIyv(z3luKc(), (jqavh == null || (gpslastState = jqavh.getGpslastState()) == null) ? false : gpslastState.booleanValue(), false);
            p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY);
            String strELbhX59K = LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY);
            String strCeTXybVl = ceTXybVl();
            float fFloatValue2 = (jqavh == null || (latitude = jqavh.getLatitude()) == null) ? 0.0f : latitude.floatValue();
            String strD3penA = d3penA();
            if (jqavh != null && (longitude = jqavh.getLongitude()) != null) {
                fFloatValue = longitude.floatValue();
            }
            c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + strELbhX59K + ")(SharedPref)(CommonConfig) - setLocation() : [" + strCeTXybVl + "] " + fFloatValue2 + " [" + strD3penA + "] " + fFloatValue, new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized List eTQUrp() {
        List list;
        try {
            String strSMxPLer = AAnYcst.sMxPLer(supclA(), zlPyDfl(), null, false, 4, null);
            if (strSMxPLer != null) {
                try {
                    if (strSMxPLer.length() == 0) {
                        list = null;
                    } else {
                        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] bank verticalNameString piacommon signal >>> " + strSMxPLer, new Object[0]);
                        Object objFromJson = new Gson().fromJson(strSMxPLer, new TypeToken<String>() { // from class: com.paytm.paicommon.data.ConfigPreferenceStoreImpl$getBankVerticalName$turnsType$1
                        }.getType());
                        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        list = (List) objFromJson;
                    }
                } catch (Exception e10) {
                    Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).uYRSwDm(e10, "(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ") Error getting verticalNames from preference", new Object[0]);
                }
            } else {
                list = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return list;
    }

    public final String egsKh() {
        String str = this.jdF33N;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("LAST_DISTANCE_DELTA");
        return null;
    }

    public final void elpzZmY(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jAM6dcNA = str;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized long eszJ2B0a() {
        long jOyaOvpOs;
        jOyaOvpOs = AAnYcst.oyaOvpOs(supclA(), gA0EO(), 0L, false, 4, null);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - getDatabaseCheckTime() : [" + gA0EO() + "] " + jOyaOvpOs, new Object[0]);
        return jOyaOvpOs;
    }

    public final String f4bPf() {
        String str = this.hOK23P5;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("LAUNCH_SOURCE");
        return null;
    }

    public final void fDw2PHn(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f4bPf = str;
    }

    public final String fIz14cTt() {
        String str = this.rtsRj;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("LOCATION_SCHEDULING");
        return null;
    }

    public final void fJF5ikJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mK94T = str;
    }

    public final String fk0tr() {
        String str = this.ivfTYNl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("DEVICE_UID");
        return null;
    }

    public final void g6RGH0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sgXstV = str;
    }

    public final String gA0EO() {
        String str = this.egsKh;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("DB_CHECK_TIME");
        return null;
    }

    public final void gGesuy64(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jdF33N = str;
    }

    public final SharedPreferences gOqrBax() {
        if (this.kOOHmYh == null) {
            synchronized (this) {
                try {
                    if (this.kOOHmYh == null) {
                        this.kOOHmYh = this.eszJ2B0a.getSharedPreferences(com.paytm.paicommon.AAnYcst.eszJ2B0a.aXYSYCVY(this.aXYSYCVY), 0);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        SharedPreferences sharedPreferences = this.kOOHmYh;
        Intrinsics.checkNotNull(sharedPreferences);
        return sharedPreferences;
    }

    public final String gbFHS2() {
        String str = this.f4bPf;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SSL_PIN_PAIRS");
        return null;
    }

    public final void h50zL1N(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.oyaOvpOs = str;
    }

    public final void hFmLjv(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.q1ORKN = str;
    }

    public final String hOK23P5() {
        String str = this.sVizei;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("OCL_SIGNAL_ON_VERTICAL");
        return null;
    }

    public final String htsFy() {
        String str = this.oZ7qYn;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SERVER_END_POINTS");
        return null;
    }

    public final void iQPti(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ceTXybVl = str;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized void ivfTYNl(String str) {
        supclA().wtGiK9b(ajI4U(), str, false);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - configLogin() : [" + ajI4U() + "] " + str, new Object[0]);
    }

    public final void ixFdeR(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.oZ7qYn = str;
    }

    public final String jAM6dcNA() {
        String str = this.c1pvtY;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("AD_ID");
        return null;
    }

    public final String jNLC3lHE() {
        String str = this.jAM6dcNA;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SAME_LOCATION_THRESHOLD");
        return null;
    }

    public final void jQ1un5PA(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uYRSwDm = str;
    }

    public synchronized Map jdF33N() {
        String strSMxPLer;
        strSMxPLer = AAnYcst.sMxPLer(supclA(), wtGiK9b(), null, false, 4, null);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - getCustomDimension() : [" + wtGiK9b() + "] " + strSMxPLer, new Object[0]);
        return (strSMxPLer == null || strSMxPLer.length() == 0) ? null : ((N1vNRFSd) this.wZvYQ.fromJson(strSMxPLer, N1vNRFSd.class)).eszJ2B0a();
    }

    public final void jwHWK(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eTQUrp = str;
    }

    public final void k1RnCK1W(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gOqrBax = str;
    }

    public final void k85yoboL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.yxejkub = str;
    }

    public final String kOOHmYh() {
        String str = this.uTIfLNK0;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SECRET");
        return null;
    }

    public final String m7KrVcu() {
        String str = this.oyaOvpOs;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("MESSAGE_VERSION");
        return null;
    }

    public final String mK94T() {
        String str = this.yiLiUsMh;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("BANK_SIGNAL_SECRET");
        return null;
    }

    public String mTWLV(List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        return this.wZvYQ.toJson(list);
    }

    public final String myMyVU() {
        String str = this.osx7Pl0E;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("LOCATION_ENABLE");
        return null;
    }

    public final String n84TFkA9() {
        String str = this.rrOpSI;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("BANK_PUSH_ENABLE");
        return null;
    }

    public final void nCkWf(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rjljd6i = str;
    }

    public final void nZaGFW(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ivfTYNl = str;
    }

    public final String nyeBEo() {
        String str = this.zPJpxWz;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("CLIENT_NAME");
        return null;
    }

    public final void o2Yc6s8(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.osx7Pl0E = str;
    }

    public final String oFBLnx7() {
        String str = this.n84TFkA9;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SIGNAL_BATCH_FREQUENCY");
        return null;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized JQAVH oZ7qYn() {
        JQAVH jqavh;
        AAnYcst aAnYcstSupclA = supclA();
        jqavh = new JQAVH(null, null, null, null, null, 31, null);
        jqavh.oZ7qYn(Float.valueOf(AAnYcst.uYRSwDm(aAnYcstSupclA, ceTXybVl(), 0.0f, false, 4, null)));
        jqavh.rjljd6i(Float.valueOf(AAnYcst.uYRSwDm(aAnYcstSupclA, d3penA(), 0.0f, false, 4, null)));
        jqavh.zPJpxWz(Long.valueOf(AAnYcst.oyaOvpOs(aAnYcstSupclA, sVizei(), 0L, false, 4, null)));
        jqavh.dUI84(Float.valueOf(AAnYcst.uYRSwDm(aAnYcstSupclA, egsKh(), 0.0f, false, 4, null)));
        jqavh.osx7Pl0E(Boolean.valueOf(AAnYcst.q1ORKN(aAnYcstSupclA, z3luKc(), false, false, 4, null)));
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - getLocation() : [" + ceTXybVl() + "] " + jqavh.getLatitude() + " [" + d3penA() + "] " + jqavh.getLongitude(), new Object[0]);
        return jqavh;
    }

    public final void oZuW0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mTWLV = str;
    }

    public final String oqgjooY() {
        String str = this.z3luKc;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SERVER_AND_DEVICE_TIME_DELTA");
        return null;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized p466p6.RFQ3AA8 osx7Pl0E() {
        p466p6.RFQ3AA8 rfq3aa8OZ7qYn;
        try {
            AAnYcst aAnYcstSupclA = supclA();
            String strSMxPLer = AAnYcst.sMxPLer(aAnYcstSupclA, htsFy(), null, false, 4, null);
            String strSMxPLer2 = AAnYcst.sMxPLer(aAnYcstSupclA, pXVfQS(), null, false, 4, null);
            String strSMxPLer3 = AAnYcst.sMxPLer(aAnYcstSupclA, nyeBEo(), null, false, 4, null);
            String strSMxPLer4 = AAnYcst.sMxPLer(aAnYcstSupclA, oyaOvpOs(), null, false, 4, null);
            String strSMxPLer5 = AAnYcst.sMxPLer(aAnYcstSupclA, bzHsCEa(), null, false, 4, null);
            String strSMxPLer6 = AAnYcst.sMxPLer(aAnYcstSupclA, kOOHmYh(), null, false, 4, null);
            if (AAnYcst.q1ORKN(aAnYcstSupclA, wZvYQ(), false, false, 4, null) && !TextUtils.isEmpty(strSMxPLer6)) {
                byte[] bArrDecode = Base64.decode(strSMxPLer6, 0);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                strSMxPLer6 = new String(bArrDecode, Charsets.UTF_8);
            }
            String strSMxPLer7 = AAnYcst.sMxPLer(aAnYcstSupclA, dhljW(), null, false, 4, null);
            String strSMxPLer8 = AAnYcst.sMxPLer(aAnYcstSupclA, mK94T(), null, false, 4, null);
            List listETQUrp = eTQUrp();
            boolean zQ1ORKN = AAnYcst.q1ORKN(aAnYcstSupclA, c1pvtY(), false, false, 4, null);
            boolean zQ1ORKN2 = AAnYcst.q1ORKN(aAnYcstSupclA, eImdmIyv(), false, false, 4, null);
            boolean zQ1ORKN3 = AAnYcst.q1ORKN(aAnYcstSupclA, rrOpSI(), false, false, 4, null);
            boolean zQ1ORKN4 = AAnYcst.q1ORKN(aAnYcstSupclA, hOK23P5(), false, false, 4, null);
            String strSMxPLer9 = AAnYcst.sMxPLer(aAnYcstSupclA, bsO5Vo(), null, false, 4, null);
            boolean zQ1ORKN5 = AAnYcst.q1ORKN(aAnYcstSupclA, n84TFkA9(), false, false, 4, null);
            rfq3aa8OZ7qYn = new p6.RFQ3AA8.MY3jR().gA0EO(strSMxPLer).jdF33N(strSMxPLer2).rjljd6i(strSMxPLer3).aXYSYCVY(strSMxPLer4).mK94T(strSMxPLer5).nyeBEo(strSMxPLer6).wtGiK9b(AAnYcst.sMxPLer(aAnYcstSupclA, akPTh9t(), null, false, 4, null)).eImdmIyv(Integer.valueOf(AAnYcst.jAM6dcNA(aAnYcstSupclA, m7KrVcu(), 0, false, 4, null))).f4bPf(AAnYcst.sMxPLer(aAnYcstSupclA, ajI4U(), null, false, 4, null)).qLLw0g(AAnYcst.sMxPLer(aAnYcstSupclA, fk0tr(), null, false, 4, null)).eszJ2B0a(AAnYcst.sMxPLer(aAnYcstSupclA, rtsRj(), null, false, 4, null)).ceTXybVl(Integer.valueOf(AAnYcst.jAM6dcNA(aAnYcstSupclA, oFBLnx7(), 0, false, 4, null))).rJCQt16(Boolean.valueOf(AAnYcst.q1ORKN(aAnYcstSupclA, myMyVU(), false, false, 4, null))).jAM6dcNA(Boolean.valueOf(AAnYcst.q1ORKN(aAnYcstSupclA, sgXstV(), false, false, 4, null))).sMxPLer(Integer.valueOf(AAnYcst.jAM6dcNA(aAnYcstSupclA, aNB31q(), 0, false, 4, null))).bsO5Vo(Integer.valueOf(AAnYcst.jAM6dcNA(aAnYcstSupclA, ydGaB1bU(), 0, false, 4, null))).c1pvtY(Integer.valueOf(AAnYcst.jAM6dcNA(aAnYcstSupclA, fIz14cTt(), 0, false, 4, null))).eTQUrp(Integer.valueOf(AAnYcst.jAM6dcNA(aAnYcstSupclA, jNLC3lHE(), 0, false, 4, null))).z3luKc(Integer.valueOf(AAnYcst.jAM6dcNA(aAnYcstSupclA, qCP0O(), 0, false, 4, null))).fk0tr(cn2fu()).zPJpxWz(jdF33N()).mTWLV(Boolean.valueOf(AAnYcst.q1ORKN(aAnYcstSupclA, baBvqf(), false, false, 4, null))).d3penA(Boolean.valueOf(AAnYcst.q1ORKN(aAnYcstSupclA, e13FQ6(), true, false, 4, null))).dUI84(listETQUrp).ivfTYNl(strSMxPLer7).osx7Pl0E(strSMxPLer8).uYRSwDm(Boolean.valueOf(zQ1ORKN)).yxejkub(Boolean.valueOf(zQ1ORKN2)).rtsRj(Boolean.valueOf(zQ1ORKN3)).oyaOvpOs(Boolean.valueOf(zQ1ORKN4)).eLbhX59K(strSMxPLer9).uTIfLNK0(Boolean.valueOf(zQ1ORKN5)).zDWsfFRp(AAnYcst.sMxPLer(aAnYcstSupclA, sMxPLer(), null, false, 4, null)).n84TFkA9(AAnYcst.sMxPLer(aAnYcstSupclA, f4bPf(), null, false, 4, null)).oZ7qYn();
            Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) loadConfig() : " + rfq3aa8OZ7qYn, new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
        return rfq3aa8OZ7qYn;
    }

    public final String oyaOvpOs() {
        String str = this.qLLw0g;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("APP_VERSION");
        return null;
    }

    public final void pGHyP(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sMxPLer = str;
    }

    public final void pIeOLUO0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ydGaB1bU = str;
    }

    public final String pXVfQS() {
        String str = this.rjljd6i;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SERVER_END_POINTS_FULL");
        return null;
    }

    public final void pfHToxF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hOK23P5 = str;
    }

    public final void pjLCAo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.z3luKc = str;
    }

    public final void pv6OM(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.egsKh = str;
    }

    public final void pwNLHN6(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.wtGiK9b = str;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized long q1ORKN() {
        long jOyaOvpOs;
        jOyaOvpOs = AAnYcst.oyaOvpOs(supclA(), rJCQt16(), 0L, false, 4, null);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - getAdvIdLookupTime() : [" + rJCQt16() + "] " + jOyaOvpOs, new Object[0]);
        return jOyaOvpOs;
    }

    public final String qCP0O() {
        String str = this.fk0tr;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("TIME_SYNC_FREQUENCY");
        return null;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized String qLLw0g() {
        String strSMxPLer;
        strSMxPLer = AAnYcst.sMxPLer(supclA(), yiLiUsMh(), null, false, 4, null);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - getOSLanguage() : [" + yiLiUsMh() + "] " + strSMxPLer, new Object[0]);
        return strSMxPLer;
    }

    public final void r5PETn(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nyeBEo = str;
    }

    public final void rCZ0V(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c1pvtY = str;
    }

    public final void rD35B(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rtsRj = str;
    }

    public final void rE2D9ww(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gA0EO = str;
    }

    public final String rJCQt16() {
        String str = this.ceTXybVl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ADV_ID_LOOK_UP_TIME");
        return null;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized void rjljd6i() {
        supclA().wtGiK9b(ajI4U(), null, false);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - configLogout() : [" + ajI4U() + "] null", new Object[0]);
    }

    public final String rrOpSI() {
        String str = this.fIz14cTt;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("OCL_SIGNAL_ON_SF");
        return null;
    }

    public final String rtsRj() {
        String str = this.sMxPLer;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("APP_LANGUAGE");
        return null;
    }

    public final void rxiMtKDl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uTIfLNK0 = str;
    }

    public final String sMxPLer() {
        String str = this.gOqrBax;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("BANK_PUSH_SIGNAL_SECRET");
        return null;
    }

    public final String sVizei() {
        String str = this.wtGiK9b;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("LOCATION_TIME");
        return null;
    }

    public final void sgCXktTD(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d3penA = str;
    }

    public final String sgXstV() {
        String str = this.dUI84;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("LOCATION_ENABLE_FOREGROUND_ONLY");
        return null;
    }

    public final AAnYcst supclA() {
        if (this.jNLC3lHE == null) {
            synchronized (this) {
                try {
                    if (this.jNLC3lHE == null) {
                        this.jNLC3lHE = AAnYcst.aXYSYCVY.osx7Pl0E(this.eszJ2B0a, O5Z56VT6.eszJ2B0a.eszJ2B0a(this.aXYSYCVY));
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        AAnYcst aAnYcst = this.jNLC3lHE;
        Intrinsics.checkNotNull(aAnYcst);
        return aAnYcst;
    }

    public final void sxIF4R1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bsO5Vo = str;
    }

    public final void tV9jQB5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sVizei = str;
    }

    public final void u4hrVG5i(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.yiLiUsMh = str;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized void uTIfLNK0(String str) {
        supclA().wtGiK9b(jAM6dcNA(), str, false);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - setAdvertisementId() : [" + jAM6dcNA() + "] " + str, new Object[0]);
    }

    @Override // p282j6.RFQ3AA8
    public synchronized void uYRSwDm(long j10) {
        supclA().nyeBEo(gA0EO(), j10, false);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - setDatabaseCheckTime() : [" + gA0EO() + "] " + j10, new Object[0]);
    }

    public final String wZvYQ() {
        String str = this.uYRSwDm;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SECRET_ENCODED");
        return null;
    }

    public final String wtGiK9b() {
        String str = this.d3penA;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("CUSTOM_DIMENSION");
        return null;
    }

    public final void wzitIAJ8(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eImdmIyv = str;
    }

    public final void xAepMXB(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fIz14cTt = str;
    }

    public final void xtDvlagA(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zDWsfFRp = str;
    }

    public final void yRhi0ouT() {
        SharedPreferences sharedPreferencesGOqrBax = gOqrBax();
        MY3jR mY3jR = new MY3jR(this.aXYSYCVY);
        boolean z10 = (sharedPreferencesGOqrBax == null || !sharedPreferencesGOqrBax.contains(mY3jR.eszJ2B0a(kOOHmYh(), this.bzHsCEa)) || sharedPreferencesGOqrBax.getString(mY3jR.eszJ2B0a(kOOHmYh(), this.bzHsCEa), null) == null) ? false : true;
        if (sharedPreferencesGOqrBax == null || !z10) {
            return;
        }
        AAnYcst aAnYcstSupclA = supclA();
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, ajI4U(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, fk0tr(), this.bzHsCEa);
        mY3jR.aXYSYCVY(sharedPreferencesGOqrBax, aAnYcstSupclA, myMyVU(), this.bzHsCEa);
        mY3jR.aXYSYCVY(sharedPreferencesGOqrBax, aAnYcstSupclA, sgXstV(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, htsFy(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, pXVfQS(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, nyeBEo(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, oyaOvpOs(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, bzHsCEa(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, kOOHmYh(), this.bzHsCEa);
        mY3jR.aXYSYCVY(sharedPreferencesGOqrBax, aAnYcstSupclA, wZvYQ(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, akPTh9t(), this.bzHsCEa);
        mY3jR.eLbhX59K(sharedPreferencesGOqrBax, aAnYcstSupclA, aNB31q(), this.bzHsCEa);
        mY3jR.eLbhX59K(sharedPreferencesGOqrBax, aAnYcstSupclA, ydGaB1bU(), this.bzHsCEa);
        mY3jR.eLbhX59K(sharedPreferencesGOqrBax, aAnYcstSupclA, jNLC3lHE(), this.bzHsCEa);
        mY3jR.eLbhX59K(sharedPreferencesGOqrBax, aAnYcstSupclA, fIz14cTt(), this.bzHsCEa);
        mY3jR.eLbhX59K(sharedPreferencesGOqrBax, aAnYcstSupclA, m7KrVcu(), this.bzHsCEa);
        mY3jR.eLbhX59K(sharedPreferencesGOqrBax, aAnYcstSupclA, oFBLnx7(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, yiLiUsMh(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, rtsRj(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, jAM6dcNA(), this.bzHsCEa);
        mY3jR.aXYSYCVY(sharedPreferencesGOqrBax, aAnYcstSupclA, baBvqf(), this.bzHsCEa);
        mY3jR.aXYSYCVY(sharedPreferencesGOqrBax, aAnYcstSupclA, e13FQ6(), this.bzHsCEa);
        mY3jR.eLbhX59K(sharedPreferencesGOqrBax, aAnYcstSupclA, qCP0O(), this.bzHsCEa);
        mY3jR.zDWsfFRp(sharedPreferencesGOqrBax, aAnYcstSupclA, oqgjooY(), this.bzHsCEa);
        mY3jR.zDWsfFRp(sharedPreferencesGOqrBax, aAnYcstSupclA, gA0EO(), this.bzHsCEa);
        mY3jR.zDWsfFRp(sharedPreferencesGOqrBax, aAnYcstSupclA, rJCQt16(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, wtGiK9b(), this.bzHsCEa);
        mY3jR.ivfTYNl(sharedPreferencesGOqrBax, aAnYcstSupclA, gbFHS2(), this.bzHsCEa);
    }

    public final String ydGaB1bU() {
        String str = this.rJCQt16;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("LOCATION_NIGHT_END_HOUR");
        return null;
    }

    public final void yeAakhkZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myMyVU = str;
    }

    public final String yiLiUsMh() {
        String str = this.bsO5Vo;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("OS_LANGUAGE");
        return null;
    }

    public final String yxejkub(Map map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        return this.wZvYQ.toJson(new N1vNRFSd(map));
    }

    public final String z3luKc() {
        String str = this.gA0EO;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("GPS_LAST_STATE");
        return null;
    }

    @Override // p282j6.RFQ3AA8
    public synchronized void zDWsfFRp(p466p6.RFQ3AA8 config) {
        boolean z10;
        try {
            Intrinsics.checkNotNullParameter(config, "config");
            AAnYcst aAnYcstSupclA = supclA();
            aAnYcstSupclA.wtGiK9b(htsFy(), config.getServerEndPoints(), false);
            aAnYcstSupclA.wtGiK9b(pXVfQS(), config.getServerEndPointFull(), false);
            aAnYcstSupclA.wtGiK9b(nyeBEo(), config.getClientName(), false);
            aAnYcstSupclA.wtGiK9b(oyaOvpOs(), config.getAppVersion(), false);
            aAnYcstSupclA.wtGiK9b(bzHsCEa(), config.getReleaseVersion(), false);
            String secret = config.getQ7.SFMiYa.KEY_SECRET java.lang.String();
            if (TextUtils.isEmpty(secret)) {
                z10 = false;
            } else {
                Intrinsics.checkNotNull(secret);
                Charset charset = Charsets.UTF_8;
                byte[] bytes = secret.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrEncode = Base64.encode(bytes, 0);
                Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
                String str = new String(bArrEncode, charset);
                z10 = true;
                secret = str;
            }
            aAnYcstSupclA.wtGiK9b(kOOHmYh(), secret, false);
            aAnYcstSupclA.wtGiK9b(akPTh9t(), config.getSecretRequesterID(), false);
            aAnYcstSupclA.eImdmIyv(wZvYQ(), z10, false);
            Integer messageVersion = config.getMessageVersion();
            if ((messageVersion != null ? messageVersion.intValue() : 0) > 0) {
                String strM7KrVcu = m7KrVcu();
                Integer messageVersion2 = config.getMessageVersion();
                aAnYcstSupclA.eTQUrp(strM7KrVcu, messageVersion2 != null ? messageVersion2.intValue() : 0, false);
            }
            if (config.getDeviceId() != null) {
                aAnYcstSupclA.wtGiK9b(fk0tr(), config.getDeviceId(), false);
            }
            if (config.getAppLanguage() != null) {
                aAnYcstSupclA.wtGiK9b(rtsRj(), config.getAppLanguage(), false);
            }
            Integer uploadFrequency = config.getUploadFrequency();
            if ((uploadFrequency != null ? uploadFrequency.intValue() : 0) > 0) {
                String strOFBLnx7 = oFBLnx7();
                Integer uploadFrequency2 = config.getUploadFrequency();
                aAnYcstSupclA.eTQUrp(strOFBLnx7, uploadFrequency2 != null ? uploadFrequency2.intValue() : 0, false);
            }
            if (config.getIsLocationEnable() != null) {
                String strMyMyVU = myMyVU();
                Boolean isLocationEnable = config.getIsLocationEnable();
                aAnYcstSupclA.eImdmIyv(strMyMyVU, isLocationEnable != null ? isLocationEnable.booleanValue() : false, false);
            }
            if (config.getIsLocationOnForegroundOnly() != null) {
                String strSgXstV = sgXstV();
                Boolean isLocationOnForegroundOnly = config.getIsLocationOnForegroundOnly();
                aAnYcstSupclA.eImdmIyv(strSgXstV, isLocationOnForegroundOnly != null ? isLocationOnForegroundOnly.booleanValue() : false, false);
            }
            Integer locationNightModeStartHour = config.getLocationNightModeStartHour();
            if ((locationNightModeStartHour != null ? locationNightModeStartHour.intValue() : 0) > 0) {
                String strANB31q = aNB31q();
                Integer locationNightModeStartHour2 = config.getLocationNightModeStartHour();
                aAnYcstSupclA.eTQUrp(strANB31q, locationNightModeStartHour2 != null ? locationNightModeStartHour2.intValue() : 0, false);
            }
            Integer locationNightModeEndHour = config.getLocationNightModeEndHour();
            if ((locationNightModeEndHour != null ? locationNightModeEndHour.intValue() : 0) > 0) {
                String strYdGaB1bU = ydGaB1bU();
                Integer locationNightModeEndHour2 = config.getLocationNightModeEndHour();
                aAnYcstSupclA.eTQUrp(strYdGaB1bU, locationNightModeEndHour2 != null ? locationNightModeEndHour2.intValue() : 0, false);
            }
            Integer sameLocationThreshold = config.getSameLocationThreshold();
            if ((sameLocationThreshold != null ? sameLocationThreshold.intValue() : 0) > 0) {
                String strJNLC3lHE = jNLC3lHE();
                Integer sameLocationThreshold2 = config.getSameLocationThreshold();
                aAnYcstSupclA.eTQUrp(strJNLC3lHE, sameLocationThreshold2 != null ? sameLocationThreshold2.intValue() : 0, false);
            }
            Integer locationSchedulingTime = config.getLocationSchedulingTime();
            if ((locationSchedulingTime != null ? locationSchedulingTime.intValue() : 0) > 0) {
                String strFIz14cTt = fIz14cTt();
                Integer locationSchedulingTime2 = config.getLocationSchedulingTime();
                aAnYcstSupclA.eTQUrp(strFIz14cTt, locationSchedulingTime2 != null ? locationSchedulingTime2.intValue() : 0, false);
            }
            Integer timeSyncFrequency = config.getTimeSyncFrequency();
            if ((timeSyncFrequency != null ? timeSyncFrequency.intValue() : 0) > 0) {
                String strQCP0O = qCP0O();
                Integer timeSyncFrequency2 = config.getTimeSyncFrequency();
                aAnYcstSupclA.eTQUrp(strQCP0O, timeSyncFrequency2 != null ? timeSyncFrequency2.intValue() : 0, false);
            }
            if (config.getCustomDimension() != null) {
                aAnYcstSupclA.wtGiK9b(wtGiK9b(), yxejkub(config.getCustomDimension()), false);
            }
            String strBaBvqf = baBvqf();
            Boolean showDebugLogs = config.getShowDebugLogs();
            aAnYcstSupclA.eImdmIyv(strBaBvqf, showDebugLogs != null ? showDebugLogs.booleanValue() : false, false);
            String strE13FQ6 = e13FQ6();
            Boolean uploadOnPause = config.getUploadOnPause();
            aAnYcstSupclA.eImdmIyv(strE13FQ6, uploadOnPause != null ? uploadOnPause.booleanValue() : true, false);
            if (config.getSslPinPairs() != null) {
                aAnYcstSupclA.wtGiK9b(gbFHS2(), mTWLV(config.getSslPinPairs()), false);
            }
            aAnYcstSupclA.wtGiK9b(dhljW(), config.getBankSignalEndpoint(), false);
            if (config.getBankVerticalList() != null) {
                List bankVerticalList = config.getBankVerticalList();
                Integer numValueOf = bankVerticalList != null ? Integer.valueOf(bankVerticalList.size()) : null;
                Intrinsics.checkNotNull(numValueOf);
                if (numValueOf.intValue() > 0) {
                    String strZlPyDfl = zlPyDfl();
                    List bankVerticalList2 = config.getBankVerticalList();
                    aAnYcstSupclA.wtGiK9b(strZlPyDfl, bankVerticalList2 != null ? bankVerticalList2.toString() : null, false);
                }
            }
            String strC1pvtY = c1pvtY();
            Boolean bankSignalOnSf = config.getBankSignalOnSf();
            aAnYcstSupclA.eImdmIyv(strC1pvtY, bankSignalOnSf != null ? bankSignalOnSf.booleanValue() : false, false);
            String strEImdmIyv = eImdmIyv();
            Boolean bankSignalOnVertical = config.getBankSignalOnVertical();
            aAnYcstSupclA.eImdmIyv(strEImdmIyv, bankSignalOnVertical != null ? bankSignalOnVertical.booleanValue() : false, false);
            String strRrOpSI = rrOpSI();
            Boolean oclSignalOnSf = config.getOclSignalOnSf();
            aAnYcstSupclA.eImdmIyv(strRrOpSI, oclSignalOnSf != null ? oclSignalOnSf.booleanValue() : false, false);
            String strHOK23P5 = hOK23P5();
            Boolean oclSignalOnVertical = config.getOclSignalOnVertical();
            aAnYcstSupclA.eImdmIyv(strHOK23P5, oclSignalOnVertical != null ? oclSignalOnVertical.booleanValue() : false, false);
            aAnYcstSupclA.wtGiK9b(bsO5Vo(), config.getBankPushEndPoint(), false);
            String strN84TFkA9 = n84TFkA9();
            Boolean isBankPushEnabled = config.getIsBankPushEnabled();
            aAnYcstSupclA.eImdmIyv(strN84TFkA9, isBankPushEnabled != null ? isBankPushEnabled.booleanValue() : false, false);
            aAnYcstSupclA.wtGiK9b(f4bPf(), config.getLaunchSource(), false);
            aAnYcstSupclA.wtGiK9b(mK94T(), config.getBankSignalSecret(), false);
            aAnYcstSupclA.wtGiK9b(sMxPLer(), config.getBankPushSecret(), false);
            Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - saveConfig() : " + config, new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p282j6.RFQ3AA8
    public synchronized void zPJpxWz() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        supclA().nyeBEo(rJCQt16(), jCurrentTimeMillis, false);
        Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(SharedPref)(CommonConfig) - setAdvertisementId() : [" + rJCQt16() + "] " + jCurrentTimeMillis, new Object[0]);
    }

    public final void zgyCN88q(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.qLLw0g = str;
    }

    public final String zlPyDfl() {
        String str = this.sgXstV;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("SIGNAL_BANK_VERTICAL_LIST");
        return null;
    }

    public final void oG3PNj() {
        xtDvlagA(this.bzHsCEa + "user_id");
        nZaGFW(this.bzHsCEa + "device_id");
        o2Yc6s8(this.bzHsCEa + "location_enable");
        cSo0B(this.bzHsCEa + "location_enable_foreground_only");
        ixFdeR(this.bzHsCEa + "server_end_points");
        nCkWf(this.bzHsCEa + "server_end_points_full");
        aB0u11(this.bzHsCEa + "client_name");
        zgyCN88q(this.bzHsCEa + SFMiYa.COUNTLY_KEY_APP_VERSION);
        hFmLjv(this.bzHsCEa + "releaseVersion");
        rxiMtKDl(this.bzHsCEa + SFMiYa.KEY_SECRET);
        jQ1un5PA(this.bzHsCEa + "secret_encoded");
        k85yoboL(this.bzHsCEa + "secret_requester_id");
        oZuW0(this.bzHsCEa + "start_hour");
        bJd1xA(this.bzHsCEa + "end_hour");
        elpzZmY(this.bzHsCEa + "same_location");
        rD35B(this.bzHsCEa + "location_scheduling");
        h50zL1N(this.bzHsCEa + "message_version");
        bYzRfh(this.bzHsCEa + "signal_batch_frequency");
        sxIF4R1(this.bzHsCEa + "os_language");
        pGHyP(this.bzHsCEa + "app_language");
        rCZ0V(this.bzHsCEa + "ad_id");
        wzitIAJ8(this.bzHsCEa + "is_enable_log");
        fJF5ikJ(this.bzHsCEa + "upload_on_pause");
        jwHWK(this.bzHsCEa + "last_latitude");
        r5PETn(this.bzHsCEa + "last_longitude");
        pwNLHN6(this.bzHsCEa + "location_time");
        gGesuy64(this.bzHsCEa + "last_distance_delta");
        rE2D9ww(this.bzHsCEa + "gps_last_state");
        e0iijGfH(this.bzHsCEa + "time_sync_frequency");
        pjLCAo(this.bzHsCEa + "server_device_time_delta");
        pv6OM(this.bzHsCEa + "db_check_time");
        iQPti(this.bzHsCEa + YXAkFhvmrjl.EJNGSqxUmvl);
        sgCXktTD(this.bzHsCEa + "custom_dimension");
        fDw2PHn(this.bzHsCEa + "ssl_pin_pairs");
        yeAakhkZ(this.bzHsCEa + "bank_signal_endpoint");
        g6RGH0(this.bzHsCEa + "bank_vertical_list");
        pIeOLUO0(this.bzHsCEa + "bank_signal_on_sf");
        cNOKsX(this.bzHsCEa + "bank_signal_on_vertical");
        xAepMXB(this.bzHsCEa + "ocl_signal_on_sf");
        tV9jQB5(this.bzHsCEa + "ocl_signal_on_vertical");
        asrpyB(this.bzHsCEa + "bank_push_end_point");
        ax4dV(this.bzHsCEa + "bank_push_enable");
        pfHToxF(this.bzHsCEa + "launch_source");
        u4hrVG5i(this.bzHsCEa + "bank_signal_secret");
        k1RnCK1W(this.bzHsCEa + "bank_push_signal_secret");
    }
}
