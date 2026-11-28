package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.H8UuVVi;
import androidx.work.WorkerParameters;
import androidx.work.impl.AXWzg4r;
import androidx.work.impl.ECK8f;
import androidx.work.impl.FsJiNjAN;
import androidx.work.impl.IMpOqqn;
import androidx.work.impl.RkdvoZ;
import androidx.work.impl.XbU7b;
import androidx.work.impl.ZQB7k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import weea2.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements XbU7b {
    public static final String xINpNt2d = H8UuVVi.rjljd6i("SystemJobService");
    public ZQB7k njNibPNp;
    public FsJiNjAN zYD7SXW6;
    public final Map vo5p9AUA = new HashMap();
    public final IMpOqqn gmzPK = IMpOqqn.ivfTYNl(false);

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Network eszJ2B0a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static Uri[] aXYSYCVY(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }

        public static String[] eszJ2B0a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 {
        public static int eszJ2B0a(JobParameters jobParameters) {
            return SystemJobService.eLbhX59K(jobParameters.getStopReason());
        }
    }

    public static void aXYSYCVY(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    public static int eLbhX59K(int i10) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return i10;
            default:
                return -512;
        }
    }

    public static VVpVRy zDWsfFRp(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new VVpVRy(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.XbU7b
    public void eszJ2B0a(VVpVRy vVpVRy, boolean z10) {
        aXYSYCVY("onExecuted");
        H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, vVpVRy.aXYSYCVY() + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.vo5p9AUA.remove(vVpVRy);
        this.gmzPK.zDWsfFRp(vVpVRy);
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            ZQB7k zQB7kEImdmIyv = ZQB7k.eImdmIyv(getApplicationContext());
            this.njNibPNp = zQB7kEImdmIyv;
            AXWzg4r aXWzg4rETQUrp = zQB7kEImdmIyv.eTQUrp();
            this.zYD7SXW6 = new ECK8f(aXWzg4rETQUrp, this.njNibPNp.gA0EO());
            aXWzg4rETQUrp.ivfTYNl(this);
        } catch (IllegalStateException e10) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
            }
            H8UuVVi.ivfTYNl().qLLw0g(xINpNt2d, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ZQB7k zQB7k = this.njNibPNp;
        if (zQB7k != null) {
            zQB7k.eTQUrp().uTIfLNK0(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        aXYSYCVY("onStartJob");
        if (this.njNibPNp == null) {
            H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        VVpVRy vVpVRyZDWsfFRp = zDWsfFRp(jobParameters);
        if (vVpVRyZDWsfFRp == null) {
            H8UuVVi.ivfTYNl().eLbhX59K(xINpNt2d, "WorkSpec id not found!");
            return false;
        }
        if (this.vo5p9AUA.containsKey(vVpVRyZDWsfFRp)) {
            H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "Job is already being executed by SystemJobService: " + vVpVRyZDWsfFRp);
            return false;
        }
        H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "onStartJob for " + vVpVRyZDWsfFRp);
        this.vo5p9AUA.put(vVpVRyZDWsfFRp, jobParameters);
        int i10 = Build.VERSION.SDK_INT;
        WorkerParameters.MY3jR mY3jR = new WorkerParameters.MY3jR();
        if (MY3jR.aXYSYCVY(jobParameters) != null) {
            mY3jR.aXYSYCVY = Arrays.asList(MY3jR.aXYSYCVY(jobParameters));
        }
        if (MY3jR.eszJ2B0a(jobParameters) != null) {
            mY3jR.eszJ2B0a = Arrays.asList(MY3jR.eszJ2B0a(jobParameters));
        }
        if (i10 >= 28) {
            mY3jR.eLbhX59K = AAnYcst.eszJ2B0a(jobParameters);
        }
        this.zYD7SXW6.eLbhX59K(this.gmzPK.eLbhX59K(vVpVRyZDWsfFRp), mY3jR);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        aXYSYCVY("onStopJob");
        if (this.njNibPNp == null) {
            H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        VVpVRy vVpVRyZDWsfFRp = zDWsfFRp(jobParameters);
        if (vVpVRyZDWsfFRp == null) {
            H8UuVVi.ivfTYNl().eLbhX59K(xINpNt2d, "WorkSpec id not found!");
            return false;
        }
        H8UuVVi.ivfTYNl().eszJ2B0a(xINpNt2d, "onStopJob for " + vVpVRyZDWsfFRp);
        this.vo5p9AUA.remove(vVpVRyZDWsfFRp);
        RkdvoZ rkdvoZZDWsfFRp = this.gmzPK.zDWsfFRp(vVpVRyZDWsfFRp);
        if (rkdvoZZDWsfFRp != null) {
            this.zYD7SXW6.eszJ2B0a(rkdvoZZDWsfFRp, Build.VERSION.SDK_INT >= 31 ? RFQ3AA8.eszJ2B0a(jobParameters) : -512);
        }
        return !this.njNibPNp.eTQUrp().zPJpxWz(vVpVRyZDWsfFRp.aXYSYCVY());
    }
}
