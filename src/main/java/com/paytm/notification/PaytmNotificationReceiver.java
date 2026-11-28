package com.paytm.notification;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.gson.Gson;
import com.paytm.notification.flash.FlashReceiver;
import com.paytm.notification.models.Buttons;
import com.paytm.notification.models.PushMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0010\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u000eJ!\u0010\u0013\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0015\u0010\u000eJ!\u0010\u0016\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\nJ!\u0010\u0017\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\nJ!\u0010\u0018\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\nJ!\u0010\u0019\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\nJ!\u0010\u001a\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\nJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/paytm/notification/PaytmNotificationReceiver;", "Lcom/paytm/notification/flash/FlashReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/paytm/notification/models/PushMessage;", "pushMessage", "ivfTYNl", "(Landroid/content/Context;Lcom/paytm/notification/models/PushMessage;)V", "dUI84", "osx7Pl0E", "Lcom/paytm/notification/models/Buttons;", "buttons", "zDWsfFRp", "(Landroid/content/Context;Lcom/paytm/notification/models/Buttons;)V", "uTIfLNK0", "rjljd6i", "qLLw0g", "oZ7qYn", "zPJpxWz", "q1ORKN", "uYRSwDm", "(Landroid/content/Intent;)Lcom/paytm/notification/models/PushMessage;", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PaytmNotificationReceiver extends FlashReceiver {
    public void dUI84(Context context, PushMessage pushMessage) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
    }

    public void ivfTYNl(Context context, PushMessage pushMessage) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
    }

    public final void oZ7qYn(Context context, Intent intent) {
        Buttons buttons;
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Action Button clicked", new Object[0]);
        try {
            Bundle extras = intent.getExtras();
            buttons = (Buttons) new Gson().fromJson(extras != null ? extras.getString("EXTRA_PUSH_SERIALIZED") : null, Buttons.class);
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            buttons = new Buttons();
        }
        Intrinsics.checkNotNull(buttons);
        zDWsfFRp(context, buttons);
    }

    public void osx7Pl0E(Context context, PushMessage pushMessage) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
    }

    public final void q1ORKN(Context context, Intent intent) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification Silent", new Object[0]);
        uTIfLNK0(context, uYRSwDm(intent));
    }

    public final void qLLw0g(Context context, Intent intent) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification Dismissed", new Object[0]);
        osx7Pl0E(context, uYRSwDm(intent));
    }

    public final void rjljd6i(Context context, Intent intent) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification Opened", new Object[0]);
        dUI84(context, uYRSwDm(intent));
    }

    public void uTIfLNK0(Context context, PushMessage pushMessage) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
    }

    public final PushMessage uYRSwDm(Intent intent) {
        Bundle bundle;
        PushMessage pushMessage;
        try {
            Bundle extras = intent.getExtras();
            bundle = extras != null ? extras.getBundle("MESSAGE_BUNDLE") : null;
        } catch (Exception unused) {
        }
        try {
            Bundle extras2 = intent.getExtras();
            String string = extras2 != null ? extras2.getString("EXTRA_PUSH_SERIALIZED") : null;
            pushMessage = (string == null || string.length() == 0) ? new PushMessage() : (PushMessage) new Gson().fromJson(string, PushMessage.class);
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            pushMessage = new PushMessage();
        }
        if (bundle != null) {
            pushMessage.setBundle(bundle);
        } else {
            pushMessage.setBundle(pushMessage.getPushBundle$paytmnotification_paytmRelease());
        }
        return pushMessage;
    }

    public void zDWsfFRp(Context context, Buttons buttons) {
        Intrinsics.checkNotNullParameter(buttons, "buttons");
    }

    public final void zPJpxWz(Context context, Intent intent) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification Received", new Object[0]);
        ivfTYNl(context, uYRSwDm(intent));
    }

    @Override // com.paytm.notification.flash.FlashReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        super.onReceive(context, intent);
        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL);
        String action2 = null;
        if (intent != null) {
            action = intent.getAction();
        } else {
            action = null;
        }
        c1573AAnYcstZDWsfFRp.eszJ2B0a("Received Intent " + action, new Object[0]);
        if (intent != null) {
            action2 = intent.getAction();
        }
        if (action2 != null) {
            switch (action2.hashCode()) {
                case 1081937920:
                    if (action2.equals("com.paytm.notification.DISMISSED")) {
                        qLLw0g(context, intent);
                        break;
                    }
                    break;
                case 1316554066:
                    if (action2.equals("com.paytm.notification.ACTION_BUTTON")) {
                        oZ7qYn(context, intent);
                        break;
                    }
                    break;
                case 1553370194:
                    if (action2.equals(SMGb.kajZMxepWi)) {
                        rjljd6i(context, intent);
                        break;
                    }
                    break;
                case 1661622334:
                    if (action2.equals("com.paytm.notification.SILENT")) {
                        q1ORKN(context, intent);
                        break;
                    }
                    break;
                case 2130531210:
                    if (action2.equals("com.paytm.notification.RECEIVED")) {
                        zPJpxWz(context, intent);
                        break;
                    }
                    break;
            }
        }
    }
}
