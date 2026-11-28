package uted8rvi;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.cast.framework.media.MediaNotificationService;
import dklu2j7.AliKj1I;
import ypmo8tp.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc extends BroadcastReceiver {
    public final /* synthetic */ MediaNotificationService eszJ2B0a;

    public NUIvmoc(MediaNotificationService mediaNotificationService) {
        this.eszJ2B0a = mediaNotificationService;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        PendingIntent pendingIntentYxejkub;
        ComponentName componentName = (ComponentName) f5zilcb.VVpVRy.uTIfLNK0((ComponentName) intent.getParcelableExtra("targetActivity"));
        Intent intent2 = new Intent();
        intent2.setComponent(componentName);
        if (this.eszJ2B0a.xnFvJEz.osx7Pl0E()) {
            intent2.setFlags(603979776);
            pendingIntentYxejkub = AliKj1I.eszJ2B0a(context, 1, intent2, AliKj1I.eszJ2B0a | 134217728);
        } else {
            GMtmhHQ gMtmhHQDUI84 = GMtmhHQ.dUI84(this.eszJ2B0a);
            gMtmhHQDUI84.ivfTYNl(componentName);
            gMtmhHQDUI84.aXYSYCVY(intent2);
            pendingIntentYxejkub = gMtmhHQDUI84.yxejkub(1, AliKj1I.eszJ2B0a | 134217728);
        }
        try {
            ((PendingIntent) f5zilcb.VVpVRy.uTIfLNK0(pendingIntentYxejkub)).send(context, 1, new Intent().setFlags(268435456));
        } catch (PendingIntent.CanceledException e10) {
            MediaNotificationService.sRtu3PUY.aXYSYCVY(e10, "Sending PendingIntent failed", new Object[0]);
        }
    }
}
