package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LksRT6 {
    public static final String eszJ2B0a = androidx.work.H8UuVVi.rjljd6i("Schedulers");

    public static /* synthetic */ void aXYSYCVY(List list, weea2.VVpVRy vVpVRy, androidx.work.RFQ3AA8 rfq3aa8, WorkDatabase workDatabase) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((Jg4Z0Io9) it2.next()).zDWsfFRp(vVpVRy.aXYSYCVY());
        }
        osx7Pl0E(rfq3aa8, workDatabase, list);
    }

    public static Jg4Z0Io9 eLbhX59K(Context context, WorkDatabase workDatabase, androidx.work.RFQ3AA8 rfq3aa8) {
        m3u9lm.VVpVRy vVpVRy = new m3u9lm.VVpVRy(context, workDatabase, rfq3aa8);
        androidx.work.impl.utils.AliKj1I.eLbhX59K(context, SystemJobService.class, true);
        androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(eszJ2B0a, "Created SystemJobScheduler and enabled SystemJobService");
        return vVpVRy;
    }

    public static void ivfTYNl(final List list, AXWzg4r aXWzg4r, final Executor executor, final WorkDatabase workDatabase, final androidx.work.RFQ3AA8 rfq3aa8) {
        aXWzg4r.ivfTYNl(new XbU7b() { // from class: androidx.work.impl.XR9Xco
            @Override // androidx.work.impl.XbU7b
            public final void eszJ2B0a(weea2.VVpVRy vVpVRy, boolean z10) {
                executor.execute(new Runnable() { // from class: androidx.work.impl.H8UuVVi
                    @Override // java.lang.Runnable
                    public final void run() {
                        LksRT6.aXYSYCVY(list, vVpVRy, rfq3aa8, workDatabase);
                    }
                });
            }
        });
    }

    public static void osx7Pl0E(androidx.work.RFQ3AA8 rfq3aa8, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        weea2.Jg4Z0Io9 jg4Z0Io9BsO5Vo = workDatabase.bsO5Vo();
        workDatabase.beginTransaction();
        try {
            List listYxejkub = jg4Z0Io9BsO5Vo.yxejkub();
            zDWsfFRp(jg4Z0Io9BsO5Vo, rfq3aa8.eszJ2B0a(), listYxejkub);
            List listNyeBEo = jg4Z0Io9BsO5Vo.nyeBEo(rfq3aa8.oZ7qYn());
            zDWsfFRp(jg4Z0Io9BsO5Vo, rfq3aa8.eszJ2B0a(), listNyeBEo);
            if (listYxejkub != null) {
                listNyeBEo.addAll(listYxejkub);
            }
            List listZPJpxWz = jg4Z0Io9BsO5Vo.zPJpxWz(200);
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (listNyeBEo.size() > 0) {
                weea2.JmXmcSi[] jmXmcSiArr = (weea2.JmXmcSi[]) listNyeBEo.toArray(new weea2.JmXmcSi[listNyeBEo.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) it2.next();
                    if (jg4Z0Io9.aXYSYCVY()) {
                        jg4Z0Io9.ivfTYNl(jmXmcSiArr);
                    }
                }
            }
            if (listZPJpxWz.size() > 0) {
                weea2.JmXmcSi[] jmXmcSiArr2 = (weea2.JmXmcSi[]) listZPJpxWz.toArray(new weea2.JmXmcSi[listZPJpxWz.size()]);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    Jg4Z0Io9 jg4Z0Io10 = (Jg4Z0Io9) it3.next();
                    if (!jg4Z0Io10.aXYSYCVY()) {
                        jg4Z0Io10.ivfTYNl(jmXmcSiArr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }

    public static void zDWsfFRp(weea2.Jg4Z0Io9 jg4Z0Io9, androidx.work.AAnYcst aAnYcst, List list) {
        if (list.size() > 0) {
            long jCurrentTimeMillis = aAnYcst.currentTimeMillis();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                jg4Z0Io9.eImdmIyv(((weea2.JmXmcSi) it2.next()).eszJ2B0a, jCurrentTimeMillis);
            }
        }
    }
}
