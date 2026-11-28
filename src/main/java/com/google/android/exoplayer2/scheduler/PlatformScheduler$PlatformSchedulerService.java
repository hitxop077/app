package com.google.android.exoplayer2.scheduler;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.PersistableBundle;
import t3jmd7k.MY3jR;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PlatformScheduler$PlatformSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        PersistableBundle extras = jobParameters.getExtras();
        int iAXYSYCVY = new Requirements(extras.getInt("requirements")).aXYSYCVY(this);
        if (iAXYSYCVY == 0) {
            String str = (String) MY3jR.ivfTYNl(extras.getString("service_action"));
            YcaGN.r5PETn(this, new Intent(str).setPackage((String) MY3jR.ivfTYNl(extras.getString("service_package"))));
            return false;
        }
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("Requirements not met: ");
        sb2.append(iAXYSYCVY);
        O5Z56VT6.rjljd6i("PlatformScheduler", sb2.toString());
        jobFinished(jobParameters, true);
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
