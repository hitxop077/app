package com.google.android.gms.measurement;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import bcbyb2.LWoSaCGL;
import bcbyb2.OF8EsBO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AppMeasurementJobService extends JobService implements OF8EsBO {
    public LWoSaCGL njNibPNp;

    public final LWoSaCGL eszJ2B0a() {
        if (this.njNibPNp == null) {
            this.njNibPNp = new LWoSaCGL(this);
        }
        return this.njNibPNp;
    }

    @Override // bcbyb2.OF8EsBO
    public final void oZ7qYn(JobParameters jobParameters, boolean z10) {
        jobFinished(jobParameters, false);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        eszJ2B0a().eLbhX59K();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        eszJ2B0a().oZ7qYn();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        eszJ2B0a().rjljd6i(intent);
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        return eszJ2B0a().dUI84(jobParameters);
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        return eszJ2B0a().qLLw0g(intent);
    }

    @Override // bcbyb2.OF8EsBO
    public final boolean osx7Pl0E(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // bcbyb2.OF8EsBO
    public final void dUI84(Intent intent) {
    }
}
