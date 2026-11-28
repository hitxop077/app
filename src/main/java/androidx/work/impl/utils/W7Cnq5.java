package androidx.work.impl.utils;

import android.text.TextUtils;
import androidx.work.CWlPQz9u;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.ZQB7k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {
    public static final String eszJ2B0a = androidx.work.H8UuVVi.rjljd6i("EnqueueRunnable");

    public static void aXYSYCVY(androidx.work.impl.EY5bX eY5bX) {
        if (!eY5bX.q1ORKN()) {
            if (eszJ2B0a(eY5bX)) {
                osx7Pl0E(eY5bX);
            }
        } else {
            throw new IllegalStateException("WorkContinuation has cycles (" + eY5bX + ")");
        }
    }

    public static boolean eLbhX59K(androidx.work.impl.EY5bX eY5bX) {
        boolean zZDWsfFRp = zDWsfFRp(eY5bX.qLLw0g(), eY5bX.zPJpxWz(), (String[]) androidx.work.impl.EY5bX.mTWLV(eY5bX).toArray(new String[0]), eY5bX.oZ7qYn(), eY5bX.osx7Pl0E());
        eY5bX.yxejkub();
        return zZDWsfFRp;
    }

    public static boolean eszJ2B0a(androidx.work.impl.EY5bX eY5bX) {
        ZQB7k zQB7kQLLw0g = eY5bX.qLLw0g();
        WorkDatabase workDatabaseJdF33N = zQB7kQLLw0g.jdF33N();
        workDatabaseJdF33N.beginTransaction();
        try {
            GU39Hcg.eszJ2B0a(workDatabaseJdF33N, zQB7kQLLw0g.sMxPLer(), eY5bX);
            boolean zIvfTYNl = ivfTYNl(eY5bX);
            workDatabaseJdF33N.setTransactionSuccessful();
            return zIvfTYNl;
        } finally {
            workDatabaseJdF33N.endTransaction();
        }
    }

    public static boolean ivfTYNl(androidx.work.impl.EY5bX eY5bX) {
        List<androidx.work.impl.EY5bX> listRjljd6i = eY5bX.rjljd6i();
        boolean zIvfTYNl = false;
        if (listRjljd6i != null) {
            for (androidx.work.impl.EY5bX eY5bX2 : listRjljd6i) {
                if (eY5bX2.uYRSwDm()) {
                    androidx.work.H8UuVVi.ivfTYNl().qLLw0g(eszJ2B0a, "Already enqueued work ids (" + TextUtils.join(", ", eY5bX2.dUI84()) + ")");
                } else {
                    zIvfTYNl |= ivfTYNl(eY5bX2);
                }
            }
        }
        return eLbhX59K(eY5bX) | zIvfTYNl;
    }

    public static void osx7Pl0E(androidx.work.impl.EY5bX eY5bX) {
        ZQB7k zQB7kQLLw0g = eY5bX.qLLw0g();
        androidx.work.impl.LksRT6.osx7Pl0E(zQB7kQLLw0g.sMxPLer(), zQB7kQLLw0g.jdF33N(), zQB7kQLLw0g.nyeBEo());
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0154  */
    public static boolean zDWsfFRp(ZQB7k zQB7k, List list, String[] strArr, String str, androidx.work.Lx1jI lx1jI) {
        boolean z10;
        boolean z11;
        boolean z12;
        ZQB7k zQB7k2;
        WorkDatabase workDatabase;
        boolean z13;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = zQB7k.sMxPLer().eszJ2B0a().currentTimeMillis();
        WorkDatabase workDatabaseJdF33N = zQB7k.jdF33N();
        boolean z14 = strArr2 != null && strArr2.length > 0;
        if (z14) {
            z10 = false;
            z11 = false;
            z12 = true;
            for (String str2 : strArr2) {
                weea2.JmXmcSi jmXmcSiSMxPLer = workDatabaseJdF33N.bsO5Vo().sMxPLer(str2);
                if (jmXmcSiSMxPLer == null) {
                    androidx.work.H8UuVVi.ivfTYNl().eLbhX59K(eszJ2B0a, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    return false;
                }
                androidx.work.QLaNltKD.RFQ3AA8 rfq3aa8 = jmXmcSiSMxPLer.aXYSYCVY;
                z12 &= rfq3aa8 == androidx.work.QLaNltKD.RFQ3AA8.SUCCEEDED;
                if (rfq3aa8 == androidx.work.QLaNltKD.RFQ3AA8.FAILED) {
                    z11 = true;
                } else if (rfq3aa8 == androidx.work.QLaNltKD.RFQ3AA8.CANCELLED) {
                    z10 = true;
                }
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z14) {
            zQB7k2 = zQB7k;
            workDatabase = workDatabaseJdF33N;
            z13 = false;
        } else {
            List<weea2.JmXmcSi.AAnYcst> listMK94T = workDatabaseJdF33N.bsO5Vo().mK94T(str);
            if (listMK94T.isEmpty()) {
                zQB7k2 = zQB7k;
                workDatabase = workDatabaseJdF33N;
            } else if (lx1jI == androidx.work.Lx1jI.APPEND || lx1jI == androidx.work.Lx1jI.APPEND_OR_REPLACE) {
                zQB7k2 = zQB7k;
                weea2.AAnYcst aAnYcstRJCQt16 = workDatabaseJdF33N.rJCQt16();
                List arrayList = new ArrayList();
                for (weea2.JmXmcSi.AAnYcst aAnYcst : listMK94T) {
                    if (!aAnYcstRJCQt16.zDWsfFRp(aAnYcst.eszJ2B0a)) {
                        androidx.work.QLaNltKD.RFQ3AA8 rfq3aa9 = aAnYcst.aXYSYCVY;
                        boolean z15 = (rfq3aa9 == androidx.work.QLaNltKD.RFQ3AA8.SUCCEEDED) & z12;
                        if (rfq3aa9 == androidx.work.QLaNltKD.RFQ3AA8.FAILED) {
                            z11 = true;
                        } else if (rfq3aa9 == androidx.work.QLaNltKD.RFQ3AA8.CANCELLED) {
                            z10 = true;
                        }
                        arrayList.add(aAnYcst.eszJ2B0a);
                        z12 = z15;
                    }
                    workDatabaseJdF33N = workDatabaseJdF33N;
                }
                workDatabase = workDatabaseJdF33N;
                if (lx1jI == androidx.work.Lx1jI.APPEND_OR_REPLACE && (z10 || z11)) {
                    weea2.Jg4Z0Io9 jg4Z0Io9BsO5Vo = workDatabase.bsO5Vo();
                    Iterator it2 = jg4Z0Io9BsO5Vo.mK94T(str).iterator();
                    while (it2.hasNext()) {
                        jg4Z0Io9BsO5Vo.delete(((weea2.JmXmcSi.AAnYcst) it2.next()).eszJ2B0a);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z10 = false;
                    z11 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z14 = strArr2.length > 0;
            } else {
                if (lx1jI == androidx.work.Lx1jI.KEEP) {
                    Iterator it3 = listMK94T.iterator();
                    while (it3.hasNext()) {
                        androidx.work.QLaNltKD.RFQ3AA8 rfq3aa10 = ((weea2.JmXmcSi.AAnYcst) it3.next()).aXYSYCVY;
                        if (rfq3aa10 == androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED || rfq3aa10 == androidx.work.QLaNltKD.RFQ3AA8.RUNNING) {
                            return false;
                        }
                    }
                }
                zQB7k2 = zQB7k;
                LNd998w.oZ7qYn(str, zQB7k2);
                weea2.Jg4Z0Io9 jg4Z0Io9BsO5Vo2 = workDatabaseJdF33N.bsO5Vo();
                Iterator it4 = listMK94T.iterator();
                while (it4.hasNext()) {
                    jg4Z0Io9BsO5Vo2.delete(((weea2.JmXmcSi.AAnYcst) it4.next()).eszJ2B0a);
                }
                workDatabase = workDatabaseJdF33N;
                z13 = true;
            }
            z13 = false;
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            CWlPQz9u cWlPQz9u = (CWlPQz9u) it5.next();
            weea2.JmXmcSi jmXmcSiZDWsfFRp = cWlPQz9u.zDWsfFRp();
            if (!z14 || z12) {
                jmXmcSiZDWsfFRp.uYRSwDm = jCurrentTimeMillis;
            } else if (z11) {
                jmXmcSiZDWsfFRp.aXYSYCVY = androidx.work.QLaNltKD.RFQ3AA8.FAILED;
            } else if (z10) {
                jmXmcSiZDWsfFRp.aXYSYCVY = androidx.work.QLaNltKD.RFQ3AA8.CANCELLED;
            } else {
                jmXmcSiZDWsfFRp.aXYSYCVY = androidx.work.QLaNltKD.RFQ3AA8.BLOCKED;
            }
            if (jmXmcSiZDWsfFRp.aXYSYCVY == androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED) {
                z13 = true;
            }
            workDatabase.bsO5Vo().eszJ2B0a(GU39Hcg.zDWsfFRp(zQB7k2.nyeBEo(), jmXmcSiZDWsfFRp));
            if (z14) {
                int length = strArr2.length;
                int i10 = 0;
                while (i10 < length) {
                    workDatabase.rJCQt16().eLbhX59K(new weea2.MY3jR(cWlPQz9u.aXYSYCVY(), strArr2[i10]));
                    i10++;
                    it5 = it5;
                    strArr2 = strArr2;
                }
            }
            String[] strArr3 = strArr2;
            Iterator it6 = it5;
            workDatabase.sMxPLer().aXYSYCVY(cWlPQz9u.aXYSYCVY(), cWlPQz9u.eLbhX59K());
            if (!zIsEmpty) {
                workDatabase.oyaOvpOs().aXYSYCVY(new weea2.SFMiYa(str, cWlPQz9u.aXYSYCVY()));
            }
            it5 = it6;
            strArr2 = strArr3;
        }
        return z13;
    }
}
