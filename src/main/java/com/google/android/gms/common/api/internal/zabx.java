package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import jcwfs78.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zabx extends BroadcastReceiver {
    private final BcXKTU aXYSYCVY;
    Context eszJ2B0a;

    public zabx(BcXKTU bcXKTU) {
        this.aXYSYCVY = bcXKTU;
    }

    public final synchronized void aXYSYCVY() {
        try {
            Context context = this.eszJ2B0a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.eszJ2B0a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void eszJ2B0a(Context context) {
        this.eszJ2B0a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.aXYSYCVY.eszJ2B0a();
            aXYSYCVY();
        }
    }
}
