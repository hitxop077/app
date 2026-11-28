package com.paytm.erroranalytics.schedulers.jobs;

import W4.JQAVH;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytm.taskpilot.JTask;
import kotlinx.coroutines.ArqY6z;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SyncEventJob extends JTask {
    public static UjGBKKw eszJ2B0a = ArqY6z.aXYSYCVY("SyncEventJob");

    public SyncEventJob(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // com.paytm.taskpilot.JTask
    public XR9Xco.MY3jR eTQUrp() {
        return JQAVH.eszJ2B0a.eszJ2B0a(getApplicationContext());
    }

    @Override // androidx.work.CoroutineWorker
    public UjGBKKw getCoroutineContext() {
        return eszJ2B0a;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
