package m3u9lm;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.EY5bX;
import androidx.work.H8UuVVi;
import androidx.work.QLaNltKD;
import androidx.work.impl.Jg4Z0Io9;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.utils.U080F;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import weea2.JmXmcSi;
import weea2.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy implements Jg4Z0Io9 {
    public static final String fdmP9GD = H8UuVVi.rjljd6i("SystemJobScheduler");
    public final Lx1jI gmzPK;
    public final Context njNibPNp;
    public final JobScheduler vo5p9AUA;
    public final androidx.work.RFQ3AA8 xINpNt2d;
    public final WorkDatabase zYD7SXW6;

    public VVpVRy(Context context, WorkDatabase workDatabase, androidx.work.RFQ3AA8 rfq3aa8) {
        this(context, workDatabase, rfq3aa8, LNd998w.eLbhX59K(context), new Lx1jI(context, rfq3aa8.eszJ2B0a(), rfq3aa8.rtsRj()));
    }

    public static List dUI84(Context context, JobScheduler jobScheduler) {
        List<JobInfo> listAXYSYCVY = LNd998w.aXYSYCVY(jobScheduler);
        if (listAXYSYCVY == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listAXYSYCVY.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listAXYSYCVY) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static void eLbhX59K(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th2) {
            H8UuVVi.ivfTYNl().zDWsfFRp(fdmP9GD, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th2);
        }
    }

    public static void eszJ2B0a(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            LNd998w.eLbhX59K(context).cancelAll();
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List listDUI84 = dUI84(context, jobScheduler);
        if (listDUI84 == null || listDUI84.isEmpty()) {
            return;
        }
        Iterator it2 = listDUI84.iterator();
        while (it2.hasNext()) {
            eLbhX59K(jobScheduler, ((JobInfo) it2.next()).getId());
        }
    }

    public static weea2.VVpVRy oZ7qYn(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new weea2.VVpVRy(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static List osx7Pl0E(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listDUI84 = dUI84(context, jobScheduler);
        if (listDUI84 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listDUI84) {
            weea2.VVpVRy vVpVRyOZ7qYn = oZ7qYn(jobInfo);
            if (vVpVRyOZ7qYn != null && str.equals(vVpVRyOZ7qYn.aXYSYCVY())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    public static boolean rjljd6i(Context context, WorkDatabase workDatabase) {
        JobScheduler jobSchedulerELbhX59K = LNd998w.eLbhX59K(context);
        List<JobInfo> listDUI84 = dUI84(context, jobSchedulerELbhX59K);
        List listIvfTYNl = workDatabase.rtsRj().ivfTYNl();
        boolean z10 = false;
        HashSet hashSet = new HashSet(listDUI84 != null ? listDUI84.size() : 0);
        if (listDUI84 != null && !listDUI84.isEmpty()) {
            for (JobInfo jobInfo : listDUI84) {
                weea2.VVpVRy vVpVRyOZ7qYn = oZ7qYn(jobInfo);
                if (vVpVRyOZ7qYn != null) {
                    hashSet.add(vVpVRyOZ7qYn.aXYSYCVY());
                } else {
                    eLbhX59K(jobSchedulerELbhX59K, jobInfo.getId());
                }
            }
        }
        Iterator it2 = listIvfTYNl.iterator();
        while (it2.hasNext()) {
            if (!hashSet.contains((String) it2.next())) {
                H8UuVVi.ivfTYNl().eszJ2B0a(fdmP9GD, "Reconciling jobs");
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return z10;
        }
        workDatabase.beginTransaction();
        try {
            weea2.Jg4Z0Io9 jg4Z0Io9BsO5Vo = workDatabase.bsO5Vo();
            Iterator it3 = listIvfTYNl.iterator();
            while (it3.hasNext()) {
                jg4Z0Io9BsO5Vo.eImdmIyv((String) it3.next(), -1L);
            }
            workDatabase.setTransactionSuccessful();
            return z10;
        } finally {
            workDatabase.endTransaction();
        }
    }

    @Override // androidx.work.impl.Jg4Z0Io9
    public boolean aXYSYCVY() {
        return true;
    }

    @Override // androidx.work.impl.Jg4Z0Io9
    public void ivfTYNl(JmXmcSi... jmXmcSiArr) {
        U080F u080f = new U080F(this.zYD7SXW6);
        for (JmXmcSi jmXmcSi : jmXmcSiArr) {
            this.zYD7SXW6.beginTransaction();
            try {
                JmXmcSi jmXmcSiSMxPLer = this.zYD7SXW6.bsO5Vo().sMxPLer(jmXmcSi.eszJ2B0a);
                if (jmXmcSiSMxPLer == null) {
                    H8UuVVi.ivfTYNl().qLLw0g(fdmP9GD, "Skipping scheduling " + jmXmcSi.eszJ2B0a + " because it's no longer in the DB");
                    this.zYD7SXW6.setTransactionSuccessful();
                } else if (jmXmcSiSMxPLer.aXYSYCVY != QLaNltKD.RFQ3AA8.ENQUEUED) {
                    H8UuVVi.ivfTYNl().qLLw0g(fdmP9GD, "Skipping scheduling " + jmXmcSi.eszJ2B0a + " because it is no longer enqueued");
                    this.zYD7SXW6.setTransactionSuccessful();
                } else {
                    weea2.VVpVRy vVpVRyEszJ2B0a = RkdvoZ.eszJ2B0a(jmXmcSi);
                    weea2.HicDZW hicDZWELbhX59K = this.zYD7SXW6.rtsRj().eLbhX59K(vVpVRyEszJ2B0a);
                    int iIvfTYNl = hicDZWELbhX59K != null ? hicDZWELbhX59K.eLbhX59K : u080f.ivfTYNl(this.xINpNt2d.rjljd6i(), this.xINpNt2d.dUI84());
                    if (hicDZWELbhX59K == null) {
                        this.zYD7SXW6.rtsRj().zDWsfFRp(weea2.Bv3FS.eszJ2B0a(vVpVRyEszJ2B0a, iIvfTYNl));
                    }
                    zPJpxWz(jmXmcSi, iIvfTYNl);
                    this.zYD7SXW6.setTransactionSuccessful();
                }
                this.zYD7SXW6.endTransaction();
            } catch (Throwable th2) {
                this.zYD7SXW6.endTransaction();
                throw th2;
            }
        }
    }

    @Override // androidx.work.impl.Jg4Z0Io9
    public void zDWsfFRp(String str) {
        List listOsx7Pl0E = osx7Pl0E(this.njNibPNp, this.vo5p9AUA, str);
        if (listOsx7Pl0E == null || listOsx7Pl0E.isEmpty()) {
            return;
        }
        Iterator it2 = listOsx7Pl0E.iterator();
        while (it2.hasNext()) {
            eLbhX59K(this.vo5p9AUA, ((Integer) it2.next()).intValue());
        }
        this.zYD7SXW6.rtsRj().dUI84(str);
    }

    public void zPJpxWz(JmXmcSi jmXmcSi, int i10) {
        JobInfo jobInfoEszJ2B0a = this.gmzPK.eszJ2B0a(jmXmcSi, i10);
        H8UuVVi h8UuVViIvfTYNl = H8UuVVi.ivfTYNl();
        String str = fdmP9GD;
        h8UuVViIvfTYNl.eszJ2B0a(str, "Scheduling work ID " + jmXmcSi.eszJ2B0a + "Job ID " + i10);
        try {
            if (this.vo5p9AUA.schedule(jobInfoEszJ2B0a) == 0) {
                H8UuVVi.ivfTYNl().qLLw0g(str, "Unable to schedule work ID " + jmXmcSi.eszJ2B0a);
                if (jmXmcSi.rJCQt16 && jmXmcSi.jAM6dcNA == EY5bX.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    jmXmcSi.rJCQt16 = false;
                    H8UuVVi.ivfTYNl().eszJ2B0a(str, String.format("Scheduling a non-expedited job (work ID %s)", jmXmcSi.eszJ2B0a));
                    zPJpxWz(jmXmcSi, i10);
                }
            }
        } catch (IllegalStateException e10) {
            String strEszJ2B0a = LNd998w.eszJ2B0a(this.njNibPNp, this.zYD7SXW6, this.xINpNt2d);
            H8UuVVi.ivfTYNl().eLbhX59K(fdmP9GD, strEszJ2B0a);
            IllegalStateException illegalStateException = new IllegalStateException(strEszJ2B0a, e10);
            wodoxfe.MY3jR mY3jRQ1ORKN = this.xINpNt2d.q1ORKN();
            if (mY3jRQ1ORKN == null) {
                throw illegalStateException;
            }
            mY3jRQ1ORKN.accept(illegalStateException);
        } catch (Throwable th2) {
            H8UuVVi.ivfTYNl().zDWsfFRp(fdmP9GD, "Unable to schedule " + jmXmcSi, th2);
        }
    }

    public VVpVRy(Context context, WorkDatabase workDatabase, androidx.work.RFQ3AA8 rfq3aa8, JobScheduler jobScheduler, Lx1jI lx1jI) {
        this.njNibPNp = context;
        this.vo5p9AUA = jobScheduler;
        this.gmzPK = lx1jI;
        this.zYD7SXW6 = workDatabase;
        this.xINpNt2d = rfq3aa8;
    }
}
