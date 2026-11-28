package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class JobIntentService extends Service {
    public MY3jR gmzPK;
    public AAnYcst njNibPNp;
    public GU39Hcg vo5p9AUA;
    public final ArrayList vskcqLTQ;
    public static final Object pz7TsV = new Object();
    public static final HashMap dNE3s = new HashMap();
    public boolean zYD7SXW6 = false;
    public boolean xINpNt2d = false;
    public boolean fdmP9GD = false;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        N1vNRFSd aXYSYCVY();

        IBinder eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w implements N1vNRFSd {
        public final int aXYSYCVY;
        public final Intent eszJ2B0a;

        public LNd998w(Intent intent, int i10) {
            this.eszJ2B0a = intent;
            this.aXYSYCVY = i10;
        }

        @Override // androidx.core.app.JobIntentService.N1vNRFSd
        public Intent getIntent() {
            return this.eszJ2B0a;
        }

        @Override // androidx.core.app.JobIntentService.N1vNRFSd
        public void ivfTYNl() {
            JobIntentService.this.stopSelf(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends AsyncTask {
        public MY3jR() {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r10) {
            JobIntentService.this.dUI84();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r10) {
            JobIntentService.this.dUI84();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                N1vNRFSd n1vNRFSdEszJ2B0a = JobIntentService.this.eszJ2B0a();
                if (n1vNRFSdEszJ2B0a == null) {
                    return null;
                }
                JobIntentService.this.ivfTYNl(n1vNRFSdEszJ2B0a.getIntent());
                n1vNRFSdEszJ2B0a.ivfTYNl();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        Intent getIntent();

        void ivfTYNl();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends GU39Hcg {
        public boolean dUI84;
        public final PowerManager.WakeLock ivfTYNl;
        public boolean oZ7qYn;
        public final PowerManager.WakeLock osx7Pl0E;
        public final Context zDWsfFRp;

        public RFQ3AA8(Context context, ComponentName componentName) {
            super(componentName);
            this.zDWsfFRp = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.ivfTYNl = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.osx7Pl0E = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.GU39Hcg
        public void aXYSYCVY() {
            synchronized (this) {
                try {
                    if (this.oZ7qYn) {
                        if (this.dUI84) {
                            this.ivfTYNl.acquire(60000L);
                        }
                        this.oZ7qYn = false;
                        this.osx7Pl0E.release();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.GU39Hcg
        public void eLbhX59K() {
            synchronized (this) {
                try {
                    if (!this.oZ7qYn) {
                        this.oZ7qYn = true;
                        this.osx7Pl0E.acquire(600000L);
                        this.ivfTYNl.release();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.GU39Hcg
        public void zDWsfFRp() {
            synchronized (this) {
                this.dUI84 = false;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends GU39Hcg {
        public final JobScheduler ivfTYNl;
        public final JobInfo zDWsfFRp;

        public W7Cnq5(Context context, ComponentName componentName, int i10) {
            super(componentName);
            eszJ2B0a(i10);
            this.zDWsfFRp = new JobInfo.Builder(i10, this.eszJ2B0a).setOverrideDeadline(0L).build();
            this.ivfTYNl = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends JobServiceEngine implements AAnYcst {
        public final Object aXYSYCVY;
        public JobParameters eLbhX59K;
        public final JobIntentService eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public final class MY3jR implements N1vNRFSd {
            public final JobWorkItem eszJ2B0a;

            public MY3jR(JobWorkItem jobWorkItem) {
                this.eszJ2B0a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.N1vNRFSd
            public Intent getIntent() {
                return this.eszJ2B0a.getIntent();
            }

            @Override // androidx.core.app.JobIntentService.N1vNRFSd
            public void ivfTYNl() {
                synchronized (XbU7b.this.aXYSYCVY) {
                    try {
                        JobParameters jobParameters = XbU7b.this.eLbhX59K;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.eszJ2B0a);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public XbU7b(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.aXYSYCVY = new Object();
            this.eszJ2B0a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.AAnYcst
        public N1vNRFSd aXYSYCVY() {
            synchronized (this.aXYSYCVY) {
                try {
                    JobParameters jobParameters = this.eLbhX59K;
                    if (jobParameters == null) {
                        return null;
                    }
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.eszJ2B0a.getClassLoader());
                    return new MY3jR(jobWorkItemDequeueWork);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.AAnYcst
        public IBinder eszJ2B0a() {
            return getBinder();
        }

        public boolean onStartJob(JobParameters jobParameters) {
            this.eLbhX59K = jobParameters;
            this.eszJ2B0a.eLbhX59K(false);
            return true;
        }

        public boolean onStopJob(JobParameters jobParameters) {
            boolean zAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
            synchronized (this.aXYSYCVY) {
                this.eLbhX59K = null;
            }
            return zAXYSYCVY;
        }
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.vskcqLTQ = null;
        } else {
            this.vskcqLTQ = new ArrayList();
        }
    }

    public static GU39Hcg zDWsfFRp(Context context, ComponentName componentName, boolean z10, int i10) {
        GU39Hcg rfq3aa8;
        HashMap map = dNE3s;
        GU39Hcg gU39Hcg = (GU39Hcg) map.get(componentName);
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        if (Build.VERSION.SDK_INT < 26) {
            rfq3aa8 = new RFQ3AA8(context, componentName);
        } else {
            if (!z10) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            rfq3aa8 = new W7Cnq5(context, componentName, i10);
        }
        map.put(componentName, rfq3aa8);
        return rfq3aa8;
    }

    public boolean aXYSYCVY() {
        MY3jR mY3jR = this.gmzPK;
        if (mY3jR != null) {
            mY3jR.cancel(this.zYD7SXW6);
        }
        this.xINpNt2d = true;
        return osx7Pl0E();
    }

    public void dUI84() {
        ArrayList arrayList = this.vskcqLTQ;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.gmzPK = null;
                    ArrayList arrayList2 = this.vskcqLTQ;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        eLbhX59K(false);
                    } else if (!this.fdmP9GD) {
                        this.vo5p9AUA.aXYSYCVY();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void eLbhX59K(boolean z10) {
        if (this.gmzPK == null) {
            this.gmzPK = new MY3jR();
            GU39Hcg gU39Hcg = this.vo5p9AUA;
            if (gU39Hcg != null && z10) {
                gU39Hcg.eLbhX59K();
            }
            this.gmzPK.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public N1vNRFSd eszJ2B0a() {
        AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst != null) {
            return aAnYcst.aXYSYCVY();
        }
        synchronized (this.vskcqLTQ) {
            try {
                if (this.vskcqLTQ.size() <= 0) {
                    return null;
                }
                return (N1vNRFSd) this.vskcqLTQ.remove(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract void ivfTYNl(Intent intent);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst != null) {
            return aAnYcst.eszJ2B0a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.njNibPNp = new XbU7b(this);
            this.vo5p9AUA = null;
        } else {
            this.njNibPNp = null;
            this.vo5p9AUA = zDWsfFRp(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.vskcqLTQ;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.fdmP9GD = true;
                this.vo5p9AUA.aXYSYCVY();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        if (this.vskcqLTQ == null) {
            return 2;
        }
        this.vo5p9AUA.zDWsfFRp();
        synchronized (this.vskcqLTQ) {
            ArrayList arrayList = this.vskcqLTQ;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new LNd998w(intent, i11));
            eLbhX59K(true);
        }
        return 3;
    }

    public boolean osx7Pl0E() {
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class GU39Hcg {
        public boolean aXYSYCVY;
        public int eLbhX59K;
        public final ComponentName eszJ2B0a;

        public GU39Hcg(ComponentName componentName) {
            this.eszJ2B0a = componentName;
        }

        public void eszJ2B0a(int i10) {
            if (!this.aXYSYCVY) {
                this.aXYSYCVY = true;
                this.eLbhX59K = i10;
            } else {
                if (this.eLbhX59K == i10) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i10 + " is different than previous " + this.eLbhX59K);
            }
        }

        public void aXYSYCVY() {
        }

        public void eLbhX59K() {
        }

        public void zDWsfFRp() {
        }
    }
}
