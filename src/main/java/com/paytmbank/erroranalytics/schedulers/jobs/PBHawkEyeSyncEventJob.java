package com.paytmbank.erroranalytics.schedulers.jobs;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytmbank.erroranalytics.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBHawkEyeSyncEventJob extends Worker {
    public PBHawkEyeSyncEventJob(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public final XR9Xco.MY3jR eszJ2B0a() {
        return AAnYcst.eszJ2B0a(getApplicationContext());
    }
}
