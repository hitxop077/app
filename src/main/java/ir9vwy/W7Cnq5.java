package ir9vwy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 extends fc6oya3h.RFQ3AA8 {
    public static Intent rtsRj(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (XbU7b.eszJ2B0a()) {
            return context.registerReceiver(broadcastReceiver, intentFilter, true != XbU7b.eszJ2B0a() ? 0 : 2);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
