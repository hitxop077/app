package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.legacy.content.WakefulBroadcastReceiver;
import bcbyb2.LWoSaCGL;
import bcbyb2.OF8EsBO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AppMeasurementService extends Service implements OF8EsBO {
    public LWoSaCGL njNibPNp;

    private final LWoSaCGL eszJ2B0a() {
        if (this.njNibPNp == null) {
            this.njNibPNp = new LWoSaCGL(this);
        }
        return this.njNibPNp;
    }

    @Override // bcbyb2.OF8EsBO
    public final void dUI84(Intent intent) {
        WakefulBroadcastReceiver.aXYSYCVY(intent);
    }

    @Override // bcbyb2.OF8EsBO
    public final void oZ7qYn(JobParameters jobParameters, boolean z10) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return eszJ2B0a().aXYSYCVY(intent);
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

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        return eszJ2B0a().eszJ2B0a(intent, i10, i11);
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        return eszJ2B0a().qLLw0g(intent);
    }

    @Override // bcbyb2.OF8EsBO
    public final boolean osx7Pl0E(int i10) {
        return stopSelfResult(i10);
    }
}
