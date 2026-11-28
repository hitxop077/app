package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import hd07qwtb.JmXmcSi;
import hd07qwtb.VI3TfJlk;
import p497q7.SFMiYa;
import ry9sq.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter(SFMiYa.EXTRAS);
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i10 = intent.getExtras().getInt("attemptNumber");
        JmXmcSi.osx7Pl0E(context);
        VI3TfJlk.MY3jR mY3jRZDWsfFRp = VI3TfJlk.eszJ2B0a().aXYSYCVY(queryParameter).zDWsfFRp(MY3jR.aXYSYCVY(iIntValue));
        if (queryParameter2 != null) {
            mY3jRZDWsfFRp.eLbhX59K(Base64.decode(queryParameter2, 0));
        }
        JmXmcSi.eLbhX59K().ivfTYNl().uTIfLNK0(mY3jRZDWsfFRp.eszJ2B0a(), i10, new Runnable() { // from class: k6vab.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                AlarmManagerSchedulerBroadcastReceiver.eszJ2B0a();
            }
        });
    }

    public static /* synthetic */ void eszJ2B0a() {
    }
}
