package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import androidx.legacy.content.WakefulBroadcastReceiver;
import bcbyb2.C5n1dZn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements C5n1dZn.MY3jR {
    public C5n1dZn gmzPK;

    @Override // bcbyb2.C5n1dZn.MY3jR
    public final void eszJ2B0a(Context context, Intent intent) {
        WakefulBroadcastReceiver.eLbhX59K(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.gmzPK == null) {
            this.gmzPK = new C5n1dZn(this);
        }
        this.gmzPK.eszJ2B0a(context, intent);
    }
}
