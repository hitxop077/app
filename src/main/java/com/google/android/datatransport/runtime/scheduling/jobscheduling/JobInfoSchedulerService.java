package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import hd07qwtb.JmXmcSi;
import hd07qwtb.VI3TfJlk;
import p497q7.SFMiYa;
import ry9sq.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString(SFMiYa.EXTRAS);
        int i10 = jobParameters.getExtras().getInt("priority");
        int i11 = jobParameters.getExtras().getInt("attemptNumber");
        JmXmcSi.osx7Pl0E(getApplicationContext());
        VI3TfJlk.MY3jR mY3jRZDWsfFRp = VI3TfJlk.eszJ2B0a().aXYSYCVY(string).zDWsfFRp(MY3jR.aXYSYCVY(i10));
        if (string2 != null) {
            mY3jRZDWsfFRp.eLbhX59K(Base64.decode(string2, 0));
        }
        JmXmcSi.eLbhX59K().ivfTYNl().uTIfLNK0(mY3jRZDWsfFRp.eszJ2B0a(), i11, new Runnable() { // from class: k6vab.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
