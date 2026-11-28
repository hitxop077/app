package bcbyb2;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.FEpoa5w;
import com.google.android.gms.internal.measurement.IgMXFwQt;
import com.google.android.gms.internal.measurement.VPdoP;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BUkEd extends GJMKnq implements JQAVH {
    public final Map dUI84;
    public final Map ivfTYNl;
    public final Map oZ7qYn;
    public final Map osx7Pl0E;
    public final Map q1ORKN;
    public final IgMXFwQt qLLw0g;
    public final Map rjljd6i;
    public final Map uTIfLNK0;
    public final Map uYRSwDm;
    public final Map zDWsfFRp;
    public final androidx.collection.H8UuVVi zPJpxWz;

    public BUkEd(YTT5ppK yTT5ppK) {
        super(yTT5ppK);
        this.zDWsfFRp = new androidx.collection.MY3jR();
        this.ivfTYNl = new androidx.collection.MY3jR();
        this.osx7Pl0E = new androidx.collection.MY3jR();
        this.dUI84 = new androidx.collection.MY3jR();
        this.oZ7qYn = new androidx.collection.MY3jR();
        this.q1ORKN = new androidx.collection.MY3jR();
        this.uTIfLNK0 = new androidx.collection.MY3jR();
        this.uYRSwDm = new androidx.collection.MY3jR();
        this.rjljd6i = new androidx.collection.MY3jR();
        this.zPJpxWz = new XDcqeica(this, 20);
        this.qLLw0g = new N5eB4Pb(this);
    }

    public static MoZI6DVe.MY3jR eImdmIyv(com.google.android.gms.internal.measurement.QKCGraM.N1vNRFSd n1vNRFSd) {
        int i10 = MwFCYRl.aXYSYCVY[n1vNRFSd.ordinal()];
        if (i10 == 1) {
            return MoZI6DVe.MY3jR.AD_STORAGE;
        }
        if (i10 == 2) {
            return MoZI6DVe.MY3jR.ANALYTICS_STORAGE;
        }
        if (i10 == 3) {
            return MoZI6DVe.MY3jR.AD_USER_DATA;
        }
        if (i10 != 4) {
            return null;
        }
        return MoZI6DVe.MY3jR.AD_PERSONALIZATION;
    }

    public static /* synthetic */ com.google.android.gms.internal.measurement.AliKj1I mK94T(BUkEd bUkEd, String str) throws Throwable {
        bUkEd.rtsRj();
        f5zilcb.VVpVRy.dUI84(str);
        if (!bUkEd.gOqrBax(str)) {
            return null;
        }
        if (!bUkEd.oZ7qYn.containsKey(str) || bUkEd.oZ7qYn.get(str) == null) {
            bUkEd.baBvqf(str);
        } else {
            bUkEd.gA0EO(str, (com.google.android.gms.internal.measurement.XyHtCm) bUkEd.oZ7qYn.get(str));
        }
        return (com.google.android.gms.internal.measurement.AliKj1I) bUkEd.zPJpxWz.qLLw0g().get(str);
    }

    public static Map wtGiK9b(com.google.android.gms.internal.measurement.XyHtCm xyHtCm) {
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
        if (xyHtCm != null) {
            for (com.google.android.gms.internal.measurement.LuF0Mbnr luF0Mbnr : xyHtCm.yiLiUsMh()) {
                mY3jR.put(luF0Mbnr.gA0EO(), luF0Mbnr.fk0tr());
            }
        }
        return mY3jR;
    }

    public final String aNB31q(String str) {
        q1ORKN();
        return (String) this.uTIfLNK0.get(str);
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final boolean akPTh9t(String str) throws Throwable {
        q1ORKN();
        baBvqf(str);
        if (this.ivfTYNl.get(str) != null) {
            return ((Set) this.ivfTYNl.get(str)).contains("device_model") || ((Set) this.ivfTYNl.get(str)).contains("device_info");
        }
        return false;
    }

    public final void baBvqf(String str) throws Throwable {
        rtsRj();
        q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        if (this.oZ7qYn.get(str) == null) {
            SFMiYa sFMiYaBJd1xA = yxejkub().bJd1xA(str);
            if (sFMiYaBJd1xA != null) {
                com.google.android.gms.internal.measurement.XyHtCm.MY3jR mY3jR = (com.google.android.gms.internal.measurement.XyHtCm.MY3jR) eTQUrp(str, sFMiYaBJd1xA.eszJ2B0a).bsO5Vo();
                jdF33N(str, mY3jR);
                this.zDWsfFRp.put(str, wtGiK9b((com.google.android.gms.internal.measurement.XyHtCm) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm())));
                this.oZ7qYn.put(str, (com.google.android.gms.internal.measurement.XyHtCm) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm()));
                gA0EO(str, (com.google.android.gms.internal.measurement.XyHtCm) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm()));
                this.q1ORKN.put(str, mY3jR.sMxPLer());
                this.uTIfLNK0.put(str, sFMiYaBJd1xA.aXYSYCVY);
                this.uYRSwDm.put(str, sFMiYaBJd1xA.eLbhX59K);
                return;
            }
            this.zDWsfFRp.put(str, null);
            this.osx7Pl0E.put(str, null);
            this.ivfTYNl.put(str, null);
            this.dUI84.put(str, null);
            this.oZ7qYn.put(str, null);
            this.q1ORKN.put(str, null);
            this.uTIfLNK0.put(str, null);
            this.uYRSwDm.put(str, null);
            this.rjljd6i.put(str, null);
        }
    }

    @Override // bcbyb2.GJMKnq
    public final boolean bsO5Vo() {
        return false;
    }

    public final boolean bzHsCEa(String str) {
        return "1".equals(eszJ2B0a(str, "measurement.upload.blacklist_internal"));
    }

    public final U8IuGi0 c1pvtY(String str, MoZI6DVe.MY3jR mY3jR) {
        q1ORKN();
        baBvqf(str);
        com.google.android.gms.internal.measurement.QKCGraM qKCGraMCeTXybVl = ceTXybVl(str);
        if (qKCGraMCeTXybVl == null) {
            return U8IuGi0.UNINITIALIZED;
        }
        for (com.google.android.gms.internal.measurement.QKCGraM.AAnYcst aAnYcst : qKCGraMCeTXybVl.d3penA()) {
            if (eImdmIyv(aAnYcst.fk0tr()) == mY3jR) {
                int i10 = MwFCYRl.eLbhX59K[aAnYcst.gA0EO().ordinal()];
                if (i10 != 1) {
                    return i10 != 2 ? U8IuGi0.UNINITIALIZED : U8IuGi0.GRANTED;
                }
                return U8IuGi0.DENIED;
            }
        }
        return U8IuGi0.UNINITIALIZED;
    }

    public final com.google.android.gms.internal.measurement.QKCGraM ceTXybVl(String str) throws Throwable {
        q1ORKN();
        baBvqf(str);
        com.google.android.gms.internal.measurement.XyHtCm xyHtCmD3penA = d3penA(str);
        if (xyHtCmD3penA == null || !xyHtCmD3penA.bzHsCEa()) {
            return null;
        }
        return xyHtCmD3penA.d3penA();
    }

    public final com.google.android.gms.internal.measurement.XyHtCm d3penA(String str) {
        rtsRj();
        q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        baBvqf(str);
        return (com.google.android.gms.internal.measurement.XyHtCm) this.oZ7qYn.get(str);
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    public final boolean dhljW(String str) throws Throwable {
        q1ORKN();
        baBvqf(str);
        if (this.ivfTYNl.get(str) != null) {
            return ((Set) this.ivfTYNl.get(str)).contains("os_version") || ((Set) this.ivfTYNl.get(str)).contains("device_info");
        }
        return false;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final com.google.android.gms.internal.measurement.XyHtCm eTQUrp(String str, byte[] bArr) {
        if (bArr == null) {
            return com.google.android.gms.internal.measurement.XyHtCm.sgXstV();
        }
        try {
            com.google.android.gms.internal.measurement.XyHtCm xyHtCm = (com.google.android.gms.internal.measurement.XyHtCm) ((com.google.android.gms.internal.measurement.XxnYoM8) ((com.google.android.gms.internal.measurement.XyHtCm.MY3jR) A7mylo.gA0EO(com.google.android.gms.internal.measurement.XyHtCm.f4bPf(), bArr)).uYRSwDm());
            dUI84().ceTXybVl().eLbhX59K("Parsed config. version, gmp_app_id", xyHtCm.wZvYQ() ? Long.valueOf(xyHtCm.ceTXybVl()) : null, xyHtCm.jNLC3lHE() ? xyHtCm.aNB31q() : null);
            return xyHtCm;
        } catch (com.google.android.gms.internal.measurement.TcB7WRNu e10) {
            dUI84().d3penA().eLbhX59K("Unable to merge remote config. appId", O4dWSEah.oyaOvpOs(str), e10);
            return com.google.android.gms.internal.measurement.XyHtCm.sgXstV();
        } catch (RuntimeException e11) {
            dUI84().d3penA().eLbhX59K("Unable to merge remote config. appId", O4dWSEah.oyaOvpOs(str), e11);
            return com.google.android.gms.internal.measurement.XyHtCm.sgXstV();
        }
    }

    public final MoZI6DVe.MY3jR egsKh(String str, MoZI6DVe.MY3jR mY3jR) {
        q1ORKN();
        baBvqf(str);
        com.google.android.gms.internal.measurement.QKCGraM qKCGraMCeTXybVl = ceTXybVl(str);
        if (qKCGraMCeTXybVl == null) {
            return null;
        }
        for (com.google.android.gms.internal.measurement.QKCGraM.RFQ3AA8 rfq3aa8 : qKCGraMCeTXybVl.ceTXybVl()) {
            if (mY3jR == eImdmIyv(rfq3aa8.fk0tr())) {
                return eImdmIyv(rfq3aa8.gA0EO());
            }
        }
        return null;
    }

    @Override // bcbyb2.JQAVH
    public final String eszJ2B0a(String str, String str2) throws Throwable {
        q1ORKN();
        baBvqf(str);
        Map map = (Map) this.zDWsfFRp.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    public final boolean f4bPf(String str, MoZI6DVe.MY3jR mY3jR) throws Throwable {
        q1ORKN();
        baBvqf(str);
        com.google.android.gms.internal.measurement.QKCGraM qKCGraMCeTXybVl = ceTXybVl(str);
        if (qKCGraMCeTXybVl == null) {
            return false;
        }
        for (com.google.android.gms.internal.measurement.QKCGraM.AAnYcst aAnYcst : qKCGraMCeTXybVl.z3luKc()) {
            if (mY3jR == eImdmIyv(aAnYcst.fk0tr())) {
                if (aAnYcst.gA0EO() == com.google.android.gms.internal.measurement.QKCGraM.LNd998w.GRANTED) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String fIz14cTt(String str) {
        q1ORKN();
        baBvqf(str);
        return (String) this.q1ORKN.get(str);
    }

    public final boolean fk0tr(String str, byte[] bArr, String str2, String str3) {
        rtsRj();
        q1ORKN();
        f5zilcb.VVpVRy.dUI84(str);
        com.google.android.gms.internal.measurement.XyHtCm.MY3jR mY3jR = (com.google.android.gms.internal.measurement.XyHtCm.MY3jR) eTQUrp(str, bArr).bsO5Vo();
        if (mY3jR == null) {
            return false;
        }
        jdF33N(str, mY3jR);
        gA0EO(str, (com.google.android.gms.internal.measurement.XyHtCm) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm()));
        this.oZ7qYn.put(str, (com.google.android.gms.internal.measurement.XyHtCm) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm()));
        this.q1ORKN.put(str, mY3jR.sMxPLer());
        this.uTIfLNK0.put(str, str2);
        this.uYRSwDm.put(str, str3);
        this.zDWsfFRp.put(str, wtGiK9b((com.google.android.gms.internal.measurement.XyHtCm) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm())));
        yxejkub().wZvYQ(str, new ArrayList(mY3jR.c1pvtY()));
        try {
            mY3jR.bsO5Vo();
            bArr = ((com.google.android.gms.internal.measurement.XyHtCm) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm())).rjljd6i();
        } catch (RuntimeException e10) {
            dUI84().d3penA().eLbhX59K("Unable to serialize reduced-size config. Storing full config instead. appId", O4dWSEah.oyaOvpOs(str), e10);
        }
        Bv3FS bv3FSYxejkub = yxejkub();
        f5zilcb.VVpVRy.dUI84(str);
        bv3FSYxejkub.q1ORKN();
        bv3FSYxejkub.rtsRj();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (bv3FSYxejkub.mK94T().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                bv3FSYxejkub.dUI84().gA0EO().aXYSYCVY("Failed to update remote config (got 0). appId", O4dWSEah.oyaOvpOs(str));
            }
        } catch (SQLiteException e11) {
            bv3FSYxejkub.dUI84().gA0EO().eLbhX59K("Error storing remote config. appId", O4dWSEah.oyaOvpOs(str), e11);
        }
        this.oZ7qYn.put(str, (com.google.android.gms.internal.measurement.XyHtCm) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR.uYRSwDm()));
        return true;
    }

    public final boolean gOqrBax(String str) {
        com.google.android.gms.internal.measurement.XyHtCm xyHtCm;
        return (TextUtils.isEmpty(str) || (xyHtCm = (com.google.android.gms.internal.measurement.XyHtCm) this.oZ7qYn.get(str)) == null || xyHtCm.zPJpxWz() == 0) ? false : true;
    }

    public final void hOK23P5(String str) {
        q1ORKN();
        this.oZ7qYn.remove(str);
    }

    public final boolean htsFy(String str) throws Throwable {
        q1ORKN();
        baBvqf(str);
        return this.ivfTYNl.get(str) != null && ((Set) this.ivfTYNl.get(str)).contains("google_signals");
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ EAJDrZif jAM6dcNA() {
        return super.jAM6dcNA();
    }

    public final boolean jNLC3lHE(String str) {
        q1ORKN();
        baBvqf(str);
        com.google.android.gms.internal.measurement.QKCGraM qKCGraMCeTXybVl = ceTXybVl(str);
        return qKCGraMCeTXybVl == null || !qKCGraMCeTXybVl.myMyVU() || qKCGraMCeTXybVl.f4bPf();
    }

    public final void jdF33N(String str, com.google.android.gms.internal.measurement.XyHtCm.MY3jR mY3jR) {
        HashSet hashSet = new HashSet();
        androidx.collection.MY3jR mY3jR2 = new androidx.collection.MY3jR();
        androidx.collection.MY3jR mY3jR3 = new androidx.collection.MY3jR();
        androidx.collection.MY3jR mY3jR4 = new androidx.collection.MY3jR();
        if (mY3jR != null) {
            Iterator it2 = mY3jR.eImdmIyv().iterator();
            while (it2.hasNext()) {
                hashSet.add(((com.google.android.gms.internal.measurement.WK4bFH) it2.next()).gA0EO());
            }
            for (int i10 = 0; i10 < mY3jR.rtsRj(); i10++) {
                com.google.android.gms.internal.measurement.ZzUok5.MY3jR mY3jROyaOvpOs = (com.google.android.gms.internal.measurement.ZzUok5.MY3jR) mY3jR.oyaOvpOs(i10).bsO5Vo();
                if (mY3jROyaOvpOs.n84TFkA9().isEmpty()) {
                    dUI84().d3penA().eszJ2B0a("EventConfig contained null event name");
                } else {
                    String strN84TFkA9 = mY3jROyaOvpOs.n84TFkA9();
                    String strAXYSYCVY = GYgUjW6.aXYSYCVY(mY3jROyaOvpOs.n84TFkA9());
                    if (!TextUtils.isEmpty(strAXYSYCVY)) {
                        mY3jROyaOvpOs = mY3jROyaOvpOs.oyaOvpOs(strAXYSYCVY);
                        mY3jR.n84TFkA9(i10, mY3jROyaOvpOs);
                    }
                    if (mY3jROyaOvpOs.c1pvtY() && mY3jROyaOvpOs.bsO5Vo()) {
                        mY3jR2.put(strN84TFkA9, Boolean.TRUE);
                    }
                    if (mY3jROyaOvpOs.eImdmIyv() && mY3jROyaOvpOs.sMxPLer()) {
                        mY3jR3.put(mY3jROyaOvpOs.n84TFkA9(), Boolean.TRUE);
                    }
                    if (mY3jROyaOvpOs.mK94T()) {
                        if (mY3jROyaOvpOs.rtsRj() < 2 || mY3jROyaOvpOs.rtsRj() > 65535) {
                            dUI84().d3penA().eLbhX59K("Invalid sampling rate. Event name, sample rate", mY3jROyaOvpOs.n84TFkA9(), Integer.valueOf(mY3jROyaOvpOs.rtsRj()));
                        } else {
                            mY3jR4.put(mY3jROyaOvpOs.n84TFkA9(), Integer.valueOf(mY3jROyaOvpOs.rtsRj()));
                        }
                    }
                }
            }
        }
        this.ivfTYNl.put(str, hashSet);
        this.osx7Pl0E.put(str, mY3jR2);
        this.dUI84.put(str, mY3jR3);
        this.rjljd6i.put(str, mY3jR4);
    }

    public final boolean kOOHmYh(String str) {
        return "1".equals(eszJ2B0a(str, "measurement.upload.blacklist_public"));
    }

    public final SortedSet m7KrVcu(String str) {
        q1ORKN();
        baBvqf(str);
        TreeSet treeSet = new TreeSet();
        com.google.android.gms.internal.measurement.QKCGraM qKCGraMCeTXybVl = ceTXybVl(str);
        if (qKCGraMCeTXybVl != null) {
            Iterator it2 = qKCGraMCeTXybVl.fk0tr().iterator();
            while (it2.hasNext()) {
                treeSet.add(((com.google.android.gms.internal.measurement.QKCGraM.XbU7b) it2.next()).gA0EO());
            }
        }
        return treeSet;
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ BUkEd mTWLV() {
        return super.mTWLV();
    }

    public final boolean myMyVU(String str, String str2) throws Throwable {
        Boolean bool;
        q1ORKN();
        baBvqf(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.dUI84.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    public final boolean oqgjooY(String str) throws Throwable {
        q1ORKN();
        baBvqf(str);
        return this.ivfTYNl.get(str) != null && ((Set) this.ivfTYNl.get(str)).contains("enhanced_user_id");
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    public final boolean pXVfQS(String str) throws Throwable {
        q1ORKN();
        baBvqf(str);
        return this.ivfTYNl.get(str) != null && ((Set) this.ivfTYNl.get(str)).contains("user_id");
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ BCEZ1ax rJCQt16() {
        return super.rJCQt16();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    public final void rrOpSI(String str) {
        q1ORKN();
        this.uTIfLNK0.put(str, null);
    }

    public final long sMxPLer(String str) throws Throwable {
        String strEszJ2B0a = eszJ2B0a(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strEszJ2B0a)) {
            return 0L;
        }
        try {
            return Long.parseLong(strEszJ2B0a);
        } catch (NumberFormatException e10) {
            dUI84().d3penA().eLbhX59K("Unable to parse timezone offset. appId", O4dWSEah.oyaOvpOs(str), e10);
            return 0L;
        }
    }

    public final Set sVizei(String str) {
        q1ORKN();
        baBvqf(str);
        return (Set) this.ivfTYNl.get(str);
    }

    public final String sgXstV(String str) {
        q1ORKN();
        return (String) this.uYRSwDm.get(str);
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ A7mylo uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ ZM7caB uYRSwDm() {
        return super.uYRSwDm();
    }

    public final boolean wZvYQ(String str) throws Throwable {
        q1ORKN();
        baBvqf(str);
        return this.ivfTYNl.get(str) != null && ((Set) this.ivfTYNl.get(str)).contains("app_instance_id");
    }

    public final boolean ydGaB1bU(String str, String str2) throws Throwable {
        Boolean bool;
        q1ORKN();
        baBvqf(str);
        if (bzHsCEa(str) && UmEcNy.r5PETn(str2)) {
            return true;
        }
        if (kOOHmYh(str) && UmEcNy.o2Yc6s8(str2)) {
            return true;
        }
        Map map = (Map) this.osx7Pl0E.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean yiLiUsMh(String str) {
        q1ORKN();
        com.google.android.gms.internal.measurement.XyHtCm xyHtCmD3penA = d3penA(str);
        if (xyHtCmD3penA == null) {
            return false;
        }
        return xyHtCmD3penA.gOqrBax();
    }

    @Override // bcbyb2.W9gcuLk
    public final /* bridge */ /* synthetic */ Bv3FS yxejkub() {
        return super.yxejkub();
    }

    public final int z3luKc(String str, String str2) throws Throwable {
        Integer num;
        q1ORKN();
        baBvqf(str);
        Map map = (Map) this.rjljd6i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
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

    public final void gA0EO(final String str, com.google.android.gms.internal.measurement.XyHtCm xyHtCm) {
        if (xyHtCm.zPJpxWz() == 0) {
            this.zPJpxWz.dUI84(str);
            return;
        }
        dUI84().ceTXybVl().aXYSYCVY("EES programs found", Integer.valueOf(xyHtCm.zPJpxWz()));
        com.google.android.gms.internal.measurement.BlcPEwBI blcPEwBI = (com.google.android.gms.internal.measurement.BlcPEwBI) xyHtCm.hOK23P5().get(0);
        try {
            com.google.android.gms.internal.measurement.AliKj1I aliKj1I = new com.google.android.gms.internal.measurement.AliKj1I();
            aliKj1I.eLbhX59K("internal.remoteConfig", new Callable() { // from class: bcbyb2.Vq0zTrP6
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new com.google.android.gms.internal.measurement.PH21eun("internal.remoteConfig", new Mck3C6(this.njNibPNp, str));
                }
            });
            aliKj1I.eLbhX59K("internal.appMetadata", new Callable() { // from class: bcbyb2.OQ2mkx
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final BUkEd bUkEd = this.njNibPNp;
                    final String str2 = str;
                    return new FEpoa5w("internal.appMetadata", new Callable() { // from class: bcbyb2.J91M57db
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            BUkEd bUkEd2 = bUkEd;
                            String str3 = str2;
                            WNxFDvX wNxFDvXO2Yc6s8 = bUkEd2.yxejkub().o2Yc6s8(str3);
                            HashMap map = new HashMap();
                            map.put(PayUtility.PLATFORM, "android");
                            map.put(p497q7.SFMiYa.KEY_PACKAGE_NAME, str3);
                            map.put("gmp_version", 102001L);
                            if (wNxFDvXO2Yc6s8 != null) {
                                String strYxejkub = wNxFDvXO2Yc6s8.yxejkub();
                                if (strYxejkub != null) {
                                    map.put(p497q7.SFMiYa.COUNTLY_KEY_APP_VERSION, strYxejkub);
                                }
                                map.put("app_version_int", Long.valueOf(wNxFDvXO2Yc6s8.yiLiUsMh()));
                                map.put("dynamite_version", Long.valueOf(wNxFDvXO2Yc6s8.k1RnCK1W()));
                            }
                            return map;
                        }
                    });
                }
            });
            aliKj1I.eLbhX59K(jGfEYZZVjlBl.nQE, new Callable() { // from class: bcbyb2.OkJT6HP
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new VPdoP(this.njNibPNp.qLLw0g);
                }
            });
            aliKj1I.aXYSYCVY(blcPEwBI);
            this.zPJpxWz.osx7Pl0E(str, aliKj1I);
            dUI84().ceTXybVl().eLbhX59K("EES program loaded for appId, activities", str, Integer.valueOf(blcPEwBI.jdF33N().zPJpxWz()));
            Iterator it2 = blcPEwBI.jdF33N().fk0tr().iterator();
            while (it2.hasNext()) {
                dUI84().ceTXybVl().aXYSYCVY("EES program activity", ((com.google.android.gms.internal.measurement.UUkLID) it2.next()).gA0EO());
            }
        } catch (com.google.android.gms.internal.measurement.Db8eU7XV unused) {
            dUI84().gA0EO().aXYSYCVY("Failed to load EES program. appId", str);
        }
    }
}
