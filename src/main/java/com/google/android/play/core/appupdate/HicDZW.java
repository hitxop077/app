package com.google.android.play.core.appupdate;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.play.core.install.InstallState;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends a9xhjro.NUIvmoc {
    public HicDZW(Context context) {
        super(new a9xhjro.O5Z56VT6("AppUpdateListenerRegistry"), new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), context);
    }

    @Override // a9xhjro.NUIvmoc
    public final void eszJ2B0a(Context context, Intent intent) {
        if (!context.getPackageName().equals(intent.getStringExtra("package.name"))) {
            this.eszJ2B0a.eszJ2B0a("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", intent.getStringExtra("package.name"));
            return;
        }
        this.eszJ2B0a.eszJ2B0a("List of extras in received intent:", new Object[0]);
        for (String str : intent.getExtras().keySet()) {
            this.eszJ2B0a.eszJ2B0a("Key: %s; value: %s", str, intent.getExtras().get(str));
        }
        InstallState installStateOsx7Pl0E = InstallState.osx7Pl0E(intent, this.eszJ2B0a);
        this.eszJ2B0a.eszJ2B0a("ListenerRegistryBroadcastReceiver.onReceive: %s", installStateOsx7Pl0E);
        zDWsfFRp(installStateOsx7Pl0E);
    }
}
